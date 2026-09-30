package oop;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CrudRepository<T> {

    void save(T entity);

    void saveAll(List<User> users) throws SQLException;

    List<T> findAll() throws SQLException;

    Optional<T> findById(Long id);

    void update(T entity);

    void remove(T entity);

    void removeById(Long id);
}
