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
import repository.modelo.Doctor;
import service.IDoctorService;

@Path("/doctores")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class DoctorController {

    @Inject
    private IDoctorService doctorService;

    @GET
    @Path("/{id}")
    public Doctor encontrarPorId(@PathParam("id") Integer id) {
        return this.doctorService.encontrarPorId(id);
    }

    @GET
    @Path("/cedula/{cedula}")
    public Doctor encontrarPorCedula(@PathParam("cedula") String cedula) {
        return this.doctorService.encontrarPorCedula(cedula);
    }

    @GET
    @Path("")
    public List<Doctor> encontrarTodos() {
        return this.doctorService.encontrarTodos();
    }

    @POST
    @Path("")
    public void crearDoctor(@RequestBody Doctor doctor) {
        this.doctorService.guardar(doctor);
    }
}