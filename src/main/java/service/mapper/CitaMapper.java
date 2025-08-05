package service.mapper;

import repository.modelo.Cita;
import repository.modelo.Doctor;
import repository.modelo.Paciente;
import service.to.CitaTo;

public class CitaMapper {

    public static CitaTo toTo(Cita cita) {
        if (cita == null) {
            return null;
        }

        CitaTo citaTo = new CitaTo();
        if (cita.getDoctor() != null) {
            citaTo.setCedulaDoctor(cita.getDoctor().getCedula());
        }
        if (cita.getPaciente() != null) {
            citaTo.setCedulaPaciente(cita.getPaciente().getCedula());
        }
        citaTo.setFechaCita(cita.getFecha());

        return citaTo;
    }

    public static Cita toEntity(CitaTo citaTo, Doctor doctor, Paciente paciente) {
        if (citaTo == null) {
            return null;
        }

        Cita cita = new Cita();
        cita.setDoctor(doctor);
        cita.setPaciente(paciente);
        cita.setFecha(citaTo.getFechaCita());

        return cita;
    }

}
