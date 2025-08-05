package service;

import java.util.List;

import repository.modelo.Paciente;

public interface IPacienteService {
    public Paciente encontrarPorId(Integer id);

    public Paciente encontrarPorCedula(String cedula);

    public List<Paciente> encontrarTodos();

    public void guardar(Paciente Paciente);

    public void actualizar(Paciente Paciente);

    public void borrar(Integer id);
}
