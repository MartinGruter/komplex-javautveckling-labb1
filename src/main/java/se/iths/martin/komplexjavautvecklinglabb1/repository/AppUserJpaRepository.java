package se.iths.martin.komplexjavautvecklinglabb1.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import se.iths.martin.komplexjavautvecklinglabb1.model.AppUser;

import java.util.List;

@ApplicationScoped
public class AppUserJpaRepository implements AppUserRepository {
    @PersistenceContext(unitName = "neonlabb_database")
    private EntityManager entityManager;


    @Override
    @Transactional
    public AppUser save(AppUser user) {
        entityManager.persist(user);
        return user;
    }

    @Override
    public List<AppUser> findAll() {
        return entityManager.createQuery(
                "SELECT m FROM AppUser m", AppUser.class).getResultList();
    }

    @Override
    public AppUser findByUsernameAndPassword(String username, String password) {
        try {
            return entityManager.createQuery(
                            "SELECT u FROM AppUser u WHERE u.username = :username AND u.password = :password", AppUser.class)
                    .setParameter("username", username)
                    .setParameter("password", password)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
