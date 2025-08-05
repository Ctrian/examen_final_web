package controller;

import java.util.List;
import java.util.stream.Collectors;

import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import service.ICitaService;
import service.to.CitaTo;

@Path("/citas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CitaController {

    @Inject
    private ICitaService citaService;

    @GET
    @Path("")
    public Response listarCitas() {
        List<CitaTo> citaTos = this.citaService.obtenerTodas().stream()
                .collect(Collectors.toList());
        return Response.ok(citaTos).build();
    }

    @POST
    @Path("")
    public Response agendarCita(@RequestBody CitaTo citaTo) {
        this.citaService.agendarCita(citaTo);
        return Response.status(Response.Status.OK).build();
    }
}
