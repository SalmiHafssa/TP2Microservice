package com.microservice.ServiceCours.Repository;

import com.microservice.ServiceCours.Model.Cours;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
@Repository
public class CoursRepository {
    private final Map<Integer, Cours> store = new HashMap<>();
    private final AtomicInteger seq = new AtomicInteger(1);
    public List<Cours> findAll() { return new ArrayList<>(store.values()); }
    public Optional<Cours> findById(int id) { return Optional.ofNullable(store.get(id)); }
    public Cours save(Cours cours) {
        if (cours.getId() == null) cours.setId(seq.getAndIncrement());
        store.put(cours.getId(), cours);
        return cours;
    }
    public void delete(int id) { store.remove(id); }
}