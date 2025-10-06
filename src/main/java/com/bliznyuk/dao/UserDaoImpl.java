package com.bliznyuk.dao;

import com.bliznyuk.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void addUser(User user) {
        entityManager.persist(user);
    }

    @Override
    public void updateUser(User userWithNewData) {
        User userToUpdate = entityManager.find(User.class, userWithNewData.getId());
        userToUpdate.setName(userWithNewData.getName());
        userToUpdate.setLastName(userWithNewData.getLastName());
        userToUpdate.setEmail(userWithNewData.getEmail());

        entityManager.merge(userToUpdate);
    }

    @Override
    public void deleteUserById(int id) {
        entityManager.remove(entityManager.find(User.class, id));
    }

    @Override
    public User getUserById(int id) {
        return entityManager.find(User.class, id);
    }

    @Override
    public List<User> getUsers() {
        return entityManager.createQuery("from User", User.class).getResultList();
    }
}
