package repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import repository.modelo.Doctor;

@Transactional
@ApplicationScoped
public class DoctorRepositoryImpl implements IDoctorRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Doctor buscarPorId(Integer id) {
        return this.entityManager.find(Doctor.class, id);
    }

    @Override
    public List<Doctor> buscarTodos() {
        TypedQuery<Doctor> mQ = this.entityManager.createQuery("SELECT d FROM Doctor d", Doctor.class);
        return mQ.getResultList();
    }

    @Override
    public void insertar(Doctor doctor) {
        this.entityManager.persist(doctor);
    }

    @Override
    public void actualizar(Doctor doctor) {
        this.entityManager.merge(doctor);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public Doctor buscarPorCedula(String cedula) {
        TypedQuery<Doctor> mQ = this.entityManager.createQuery("SELECT d FROM Doctor d WHERE d.cedula = :cedula",
                Doctor.class);
        mQ.setParameter("cedula", cedula);
        return mQ.getSingleResult();
    }

}
