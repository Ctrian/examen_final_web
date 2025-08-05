package service;

import java.util.List;

import service.to.CitaTo;

public interface ICitaService {

    public void agendarCita(CitaTo citaTo);

    public List<CitaTo> obtenerTodas();
}
