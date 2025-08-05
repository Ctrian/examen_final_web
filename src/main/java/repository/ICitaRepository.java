package repository;

import java.util.List;

import repository.modelo.Cita;

public interface ICitaRepository {

    public void guardar(Cita cita);

    public List<Cita> obtenerTodas();

}
