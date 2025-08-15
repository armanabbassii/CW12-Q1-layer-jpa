package repository.impl;

import base.repository.impl.BaseRepositoryImpl;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Movie;
import org.glassfish.jaxb.core.v2.model.core.ID;
import repository.MovieRepository;

import java.util.Optional;

public class MovieRepositoryImpl extends BaseRepositoryImpl<Movie, Long > implements MovieRepository {

    @Override
    public String getTableName() {
        return "movie";
    }

    @Override
    public void updateTitleById(Long id, String newTitle) {
       EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Movie movie = em.find(Movie.class,id);
        movie.setTitle(newTitle);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void updateRatingById(Long id, Double newRating) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Movie movie = em.find(Movie.class,id);
        movie.setRating(newRating);
        em.getTransaction().commit();
        em.close();
    }
}
