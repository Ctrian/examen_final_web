package service;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import repository.ICitaRepository;
import repository.IDoctorRepository;
import repository.IPacienteRepository;
import repository.modelo.Cita;
import repository.modelo.Doctor;
import repository.modelo.Paciente;
import service.mapper.CitaMapper;
import service.to.CitaTo;

@ApplicationScoped
public class CitaServiceImpl implements ICitaService {

    @Inject
    private ICitaRepository citaRepository;

    @Inject
    private IDoctorRepository doctorRepository;

    @Inject
    private IPacienteRepository pacienteRepository;

    @Override
    public void agendarCita(CitaTo citaTo) {
        Doctor doctor = this.doctorRepository.buscarPorCedula(citaTo.getCedulaDoctor());
        if (doctor == null) {
            throw new WebApplicationException("Doctor no encontrado", 404);
        }
        Paciente paciente = this.pacienteRepository.buscarPorCedula(citaTo.getCedulaPaciente());
        if (paciente == null) {
            throw new WebApplicationException("Paciente no encontrado", 404);
        }

        Cita cita = CitaMapper.toEntity(citaTo, doctor, paciente);

        this.citaRepository.guardar(cita);
    }

    @Override
    public List<CitaTo> obtenerTodas() {
        List<Cita> citas = this.citaRepository.obtenerTodas();
        return citas.stream().map(CitaMapper::toTo).collect(Collectors.toList());
    }

}
