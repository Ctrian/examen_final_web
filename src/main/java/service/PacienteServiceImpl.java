package service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repository.IPacienteRepository;
import repository.modelo.Paciente;

@ApplicationScoped
public class PacienteServiceImpl implements IPacienteService {

    @Inject
    private IPacienteRepository pacienteRepository;

    @Override
    public Paciente encontrarPorId(Integer id) {
        return this.pacienteRepository.buscarPorId(id);
    }

    @Override
    public List<Paciente> encontrarTodos() {
        return this.pacienteRepository.buscarTodos();
    }

    @Override
    public void guardar(Paciente Paciente) {
        this.pacienteRepository.insertar(Paciente);
    }

    @Override
    public void actualizar(Paciente Paciente) {
        this.pacienteRepository.actualizar(Paciente);
    }

    @Override
    public void borrar(Integer id) {
        this.pacienteRepository.eliminar(id);
    }

    @Override
    public Paciente encontrarPorCedula(String cedula) {
        return this.pacienteRepository.buscarPorCedula(cedula);
    }

}
