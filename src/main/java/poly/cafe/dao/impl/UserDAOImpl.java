package poly.cafe.dao.impl;

import java.util.List;
import poly.cafe.dao.*;
import poly.cafe.entity.User;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class UserDAOImpl implements UserDAO {

    String createSql = "INSERT INTO Users(username, password, enable, fullname, photo, manager) VALUES(?, ?, ?, ?, ?, ?)";
    String updateSql = "UPDATE Users SET password=?, enable=?, fullname=?, photo=?, manager=? WHERE username=?";
    String deleteSql = "DELETE FROM Users WHERE username=?";
    String findAllSql = "SELECT * FROM Users";
    String findByIdSql = "SELECT * FROM Users WHERE username=?";

    @Override
    public User create(User entiny) {
        Object[] values = {
            entiny.getUsername(),
            entiny.getPassword(),
            entiny.isEnabled(),
            entiny.getFullname(),
            entiny.getPhoto(),
            entiny.isManager()
        };
        XJdbc.executeUpdate(createSql, values);
        return entiny;
    }

    @Override
    public void update(User entity) {
        Object[] values = {
            entity.getPassword(),
            entity.isEnabled(),
            entity.getFullname(),
            entity.getPhoto(),
            entity.isManager(),
            entity.getUsername()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<User> findAll() {
        return XQuery.getBeanList(User.class, findAllSql);
    }

    @Override
    public User findById(String username) {
        return XQuery.getSingleBean(User.class, findByIdSql,username);
    }
}
