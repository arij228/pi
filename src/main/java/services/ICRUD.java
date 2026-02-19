package services;


import java.util.List;

public interface ICRUD<T> {

    T create(T obj);

    T update(T obj);

    boolean delete(Long id);

    T findById(Long id);

    List<T> findAll();
}

