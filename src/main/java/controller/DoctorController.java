package controller;

import java.util.List;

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
    @Path("")
    public List<Doctor> encontrarTodos() {
        return this.doctorService.encontrarTodos();
    }

    @POST
    @Path("")
    public void crearDoctor(Doctor doctor) {
        this.doctorService.guardar(doctor);
    }
}