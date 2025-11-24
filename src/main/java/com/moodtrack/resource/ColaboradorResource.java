package com.moodtrack.resource;

import com.moodtrack.domain.Colaborador;
import com.moodtrack.dto.ColaboradorDTO;
import com.moodtrack.service.ColaboradorService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;

@Path("/colaboradores")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ColaboradorResource {

    @Inject
    ColaboradorService service;

    @GET
    public Response listarTodos() {
        return Response.ok(service.listarTodos()).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        return service.buscarPorId(id)
                .map(c -> Response.ok(c).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    @Transactional
    public Response salvar(@Valid ColaboradorDTO dto) {
        Colaborador novo = new Colaborador();
        novo.setNome(dto.nome);
        novo.setEmail(dto.email);
        novo.setCargo(dto.cargo);

        Colaborador salvo = service.salvar(novo);

        return Response.created(URI.create("/colaboradores/" + salvo.getId())).entity(salvo).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deletar(@PathParam("id") Long id) {
        boolean removido = service.deletar(id);
        return removido ? Response.noContent().build() : Response.status(Response.Status.NOT_FOUND).build();
    }
}
