package poly.cafe.dao.impl;
import java.util.List;
import poly.cafe.dao.CardDAO;
import poly.cafe.entity.*;
import poly.cafe.util.*;

public class CardDAOImpl implements CardDAO{
    String createSql = "INSERT INTO Cards(id, status) VALUES(?, ?)"; 
    String updateSql = "UPDATE Cards SET status=? WHERE id=?"; 
    String deleteSql = "DELETE FROM Cards WHERE id=?"; 
    String findAllSql = "SELECT * FROM Cards"; 
    String findByIdSql = "SELECT * FROM Cards WHERE id=?"; 
 
    @Override 
    public Card create(Card entity) { 
        Object[] values = { 
            entity.getId(), 
            entity.getStatus()
        }; 
        XJdbc.executeUpdate(createSql, values); 
        return entity; 
    } 
    @Override 
    public void update(Card entity) { 
        Object[] values = { 
            entity.getStatus(), 
            entity.getId() 
        }; 
        XJdbc.executeUpdate(updateSql, values); 
    } 
    @Override 
    public void deleteById(Integer id) { 
        XJdbc.executeUpdate(deleteSql, id); 
    } 
    @Override 
    public List<Card> findAll() { 
        return XQuery.getBeanList(Card.class, findAllSql); 
    } 
    @Override 
    public Card findById(Integer id) { 
        return XQuery.getSingleBean(Card.class, findByIdSql, id); 
    } 
}