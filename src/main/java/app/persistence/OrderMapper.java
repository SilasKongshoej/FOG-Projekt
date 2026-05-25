package app.persistence;

import app.entities.Order;;
import app.entities.User;
import app.exceptions.DatabaseException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class OrderMapper
{

    public static List<Order> getAllOrdersPerUser(int userId, ConnectionPool connectionPool) throws DatabaseException
    {
        List<Order> orderList = new ArrayList<>();
        String sql = "select * from orders where user_id=? order by order_id";

        try (
                Connection connection = connectionPool.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        )
        {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next())
            {
                int orderId = rs.getInt("order_id");
                int userID = rs.getInt("user_id");
                int materialId = rs.getInt("material_id");

                orderList.add(new Order(orderId, materialId, userId));
            }
        }
        catch (SQLException e)
        {
            throw new DatabaseException("Fejl!!!!", e.getMessage());
        }
        return orderList;
    }

    public static Order addOrder(int orderId, int materialId, int userId, ConnectionPool connectionPool) throws DatabaseException
    {
        Order newOrder = null;

        String sql = "insert into orders (order_id, material_id, user_id) values (?,?,?)";

        try (
                Connection connection = connectionPool.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        )
        {
            ps.setInt(1, orderId);
            ps.setInt(2, materialId);
            ps.setInt(3, userId);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 1)
            {
                ResultSet rs = ps.getGeneratedKeys();
                rs.next();
                int newId = rs.getInt(1);
                newOrder = new Order(newId, userId, materialId);
            } else
            {
                throw new DatabaseException("Fejl under indsætning af ordre: " + orderId);
            }
        }
        catch (SQLException e)
        {
            throw new DatabaseException("Fejl i DB connection", e.getMessage());
        }
        return newOrder;
    }

    public static void updateOrder(int orderId, int materialId, ConnectionPool connectionPool) throws DatabaseException
    {
        String sql = "update orders set material_id = ? where order_id = ?";

        try (
                Connection connection = connectionPool.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        )
        {
            ps.setInt(1, materialId);
            ps.setInt(2, orderId);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected != 1)
            {
                throw new DatabaseException("Fejl i opdatering af en ordre");
            }
        }
        catch (SQLException e)
        {
            throw new DatabaseException("Fejl i opdatering af en ordre");
        }
    }

    public static void delete(int orderId, ConnectionPool connectionPool) throws DatabaseException
    {
        String sql = "delete from orders where order_id = ?";

        try (
                Connection connection = connectionPool.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        )
        {
            ps.setInt(1, orderId);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected != 1)
            {
                throw new DatabaseException("Fejl i opdatering af en ordre");
            }
        }
        catch (SQLException e)
        {
            throw new DatabaseException("Fejl ved sletning af en ordre", e.getMessage());
        }
    }

    public static Order getOrderById(int orderId, ConnectionPool connectionPool) throws DatabaseException
    {
        Order order = null;

        String sql = "select * from orders where order_id = ?";

        try (
                Connection connection = connectionPool.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        )
        {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
            {
                int orderID = rs.getInt("order_id");
                int userId = rs.getInt("user_id");
                int materialId = rs.getInt("material_id");
                order = new Order(orderId, userId, materialId);
            }
        }
        catch (SQLException e)
        {
            throw new DatabaseException("Fejl ved hentning af task med id = " + orderId, e.getMessage());
        }
        return order;
    }

    public static void update(int orderId, int userId, ConnectionPool connectionPool) throws DatabaseException
    {
        String sql = "update orders set user_id = ? where order_id = ?";

        try (
                Connection connection = connectionPool.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        )
        {
            ps.setInt(1, userId);
            ps.setInt(2, orderId);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected != 1)
            {
                throw new DatabaseException("Fejl i opdatering af en ordre");
            }
        }
        catch (SQLException e)
        {
            throw new DatabaseException("Fejl i opdatering af en ordre", e.getMessage());
        }
    }
}
