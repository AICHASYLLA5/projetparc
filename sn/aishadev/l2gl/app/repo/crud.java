package sn.aishadev.l2gl.app.repo;

import sn.aishadev.l2gl.app.model.Identifiable;
import java.util.List;

public interface Crud<T extends Identifiable> {

    void create(T t);

    T read(Long id);

    void update(T t);

    void delete(Long id);

    List<T> findAll();
}