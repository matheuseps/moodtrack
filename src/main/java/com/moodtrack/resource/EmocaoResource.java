package com.moodtrack.resource;

import com.moodtrack.domain.Emocao;
import com.moodtrack.dto.EmocaoDTO;
import com.moodtrack.service.EmocaoService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;

@Path("/emocoes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class EmocaoResource {

    @Inject
    EmocaoService service;

    @GET
    public Response listarTodos() {
        return Response.ok(service.listarTodos()).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        return service.buscarPorId(id)
                .map(e -> Response.ok(e).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    @Path("/colaborador/{colaboradorId}")
    @Transactional
    public Response salvar(@PathParam("colaboradorId") Long colaboradorId, @Valid EmocaoDTO dto) {
        Emocao e = new Emocao();
        e.setTipo(dto.tipo);
        e.setIntensidade(dto.intensidade);

        try {
            Emocao salvo = service.salvar(e, colaboradorId);
            return Response.created(URI.create("/emocoes/" + salvo.getId())).entity(salvo).build();
        } catch (IllegalArgumentException ex) {
            return Response.status(Response.Status.BAD_REQUEST).entity(ex.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deletar(@PathParam("id") Long id) {
        boolean ok = service.deletar(id);
        return ok ? Response.noContent().build() : Response.status(Response.Status.NOT_FOUND).build();
    }
}
