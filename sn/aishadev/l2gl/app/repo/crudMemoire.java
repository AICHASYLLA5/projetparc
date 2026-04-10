package sn.aishadev.l2gl.app.repo;

import sn.aishadev.l2gl.app.model.Identifiable;
import sn.aishadev.l2gl.app.repo.Crud;

import java.util.*;
import java.util.Optional;

public class CrudMemoire<T extends Identifiable> implements Crud<T> {

    private Map<Long, T> storage = new HashMap<>();

    @Override
    public void create(T t) {
        if (storage.containsKey(t.getId())) {
            throw new IllegalArgumentException("ID déjà existant");
        }
        storage.put(t.getId(), t);
    }

    @Override
    public T read(Long id) {
        if (!storage.containsKey(id)) {
            throw new IllegalArgumentException("ID introuvable");
        }
        return storage.get(id);
    }

    public Optional<T> readOpt(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void update(T t) {
        if (!storage.containsKey(t.getId())) {
            throw new IllegalArgumentException("ID inexistant");
        }
        storage.put(t.getId(), t);
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }
}