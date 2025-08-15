package base.repository.impl;

import base.repository.BaseRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Movie;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public abstract class BaseRepositoryImpl <T, ID> implements BaseRepository <T,ID> {

    public abstract String getTableName();
    protected EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgresql-pu");

    @Override
    public void add(T entity) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
        em.close();
//        List list = new LinkedList();
//        ArrayList list2 = new ArrayList();
    }

    @Override
    public void deleteById(ID id) {
    }

    @Override
    public List<T> findAll() {
        return List.of();
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.empty();
    }
}
