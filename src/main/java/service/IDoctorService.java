package service;

import java.util.List;

import repository.modelo.Doctor;

public interface IDoctorService {
    public Doctor encontrarPorId(Integer id);

    public Doctor encontrarPorCedula(String cedula);

    public List<Doctor> encontrarTodos();

    public void guardar(Doctor doctor);

    public void actualizar(Doctor doctor);

    public void borrar(Integer id);
}
