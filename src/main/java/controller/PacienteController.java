package controller;

import java.util.List;

import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import repository.modelo.Paciente;
import service.IPacienteService;

@Path("/pacientes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PacienteController {

    @Inject
    private IPacienteService pacienteService;

    @GET
    @Path("/{id}")
    public Paciente encontrarPorId(@PathParam("id") Integer id) {
        return this.pacienteService.encontrarPorId(id);
    }

    @GET
    @Path("/cedula/{cedula}")
    public Paciente encontrarPorId(@PathParam("cedula") String cedula) {
        return this.pacienteService.encontrarPorCedula(cedula);
    }

    @GET
    @Path("")
    public List<Paciente> encontrarTodos() {
        return this.pacienteService.encontrarTodos();
    }

    @POST
    @Path("")
    public void crearPaciente(@RequestBody Paciente Paciente) {
        this.pacienteService.guardar(Paciente);
    }
}