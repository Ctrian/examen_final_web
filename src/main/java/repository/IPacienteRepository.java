package repository;

import java.util.List;

import repository.modelo.Paciente;

public interface IPacienteRepository {
    public Paciente buscarPorId(Integer id);

    public Paciente buscarPorCedula(String cedula);

    public List<Paciente> buscarTodos();

    public void insertar(Paciente Paciente);

    public void actualizar(Paciente Paciente);

    public void eliminar(Integer id);
}