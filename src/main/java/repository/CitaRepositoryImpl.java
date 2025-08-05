package repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import repository.modelo.Cita;

@Transactional
@ApplicationScoped
public class CitaRepositoryImpl implements ICitaRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void guardar(Cita cita) {
        this.entityManager.persist(cita);
    }

    @Override
    public List<Cita> obtenerTodas() {
        TypedQuery<Cita> mQ = this.entityManager.createQuery("SELECT c FROM Cita c", Cita.class);
        return mQ.getResultList();
    }

}
