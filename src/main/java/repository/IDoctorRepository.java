package repository;

import java.util.List;

import repository.modelo.Doctor;

public interface IDoctorRepository {
    public Doctor buscarPorId(Integer id);

    public Doctor buscarPorCedula(String cedula);

    public List<Doctor> buscarTodos();

    public void insertar(Doctor doctor);

    public void actualizar(Doctor doctor);

    public void eliminar(Integer id);
}