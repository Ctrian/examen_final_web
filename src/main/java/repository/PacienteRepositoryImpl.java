package repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import repository.modelo.Paciente;

@Transactional
@ApplicationScoped
public class PacienteRepositoryImpl implements IPacienteRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Paciente buscarPorId(Integer id) {
        return this.entityManager.find(Paciente.class, id);
    }

    @Override
    public List<Paciente> buscarTodos() {
        TypedQuery<Paciente> mQ = this.entityManager.createQuery("SELECT d FROM Paciente d", Paciente.class);
        return mQ.getResultList();
    }

    @Override
    public void insertar(Paciente Paciente) {
        this.entityManager.persist(Paciente);
    }

    @Override
    public void actualizar(Paciente Paciente) {
        this.entityManager.merge(Paciente);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public Paciente buscarPorCedula(String cedula) {
        try {
            TypedQuery<Paciente> mQ = this.entityManager.createQuery(
                    "SELECT p FROM Paciente p WHERE p.cedula = :cedula",
                    Paciente.class);
            mQ.setParameter("cedula", cedula);
            return mQ.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

}
