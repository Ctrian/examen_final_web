package service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repository.IDoctorRepository;
import repository.modelo.Doctor;

@ApplicationScoped
public class DoctorServiceImpl implements IDoctorService {

    @Inject
    private IDoctorRepository doctorRepository;

    @Override
    public Doctor encontrarPorId(Integer id) {
        return this.doctorRepository.buscarPorId(id);
    }

    @Override
    public List<Doctor> encontrarTodos() {
        return this.doctorRepository.buscarTodos();
    }

    @Override
    public void guardar(Doctor doctor) {
        this.doctorRepository.insertar(doctor);
    }

    @Override
    public void actualizar(Doctor doctor) {
        this.doctorRepository.actualizar(doctor);
    }

    @Override
    public void borrar(Integer id) {
        this.doctorRepository.eliminar(id);
    }

    @Override
    public Doctor encontrarPorCedula(String cedula) {
        return this.doctorRepository.buscarPorCedula(cedula);
    }

}
