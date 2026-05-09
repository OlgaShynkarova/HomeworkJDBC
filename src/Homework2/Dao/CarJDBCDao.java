package Homework2.Dao;

import Homework2.Entity.Car;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarJDBCDao implements CarDao {
    public CarJDBCDao() {
    }

    @Override
    public void insert(Car car) {
        Connection connection = this.getConnection();
        try {
            PreparedStatement statement = connection.prepareStatement("INSERT INTO car(model, modelYear) VALUES (?, ?)");
            statement.setString(1, car.getModel());
            statement.setInt(2, car.getModelYear());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Car findById(int id) {
        Connection connection = this.getConnection();
        Car car = null;
        try {
            PreparedStatement statement = connection.prepareStatement("SELECT id, model, modelYear FROM car WHERE id = ?");
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            if (rs.next()){
                id = rs.getInt("id");
                String model = rs.getString("model");
                Integer modelYear = rs.getInt("modelYear");
                car = new Car();
                car.setId(id);
                car.setModel(model);
                car.setModelYear(modelYear);
                return car;
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return car;
    }

    @Override
    public List<Car> findAll() {
        List<Car> allCars = new ArrayList();
        Connection connection = null;
        PreparedStatement statement = null;
        try {
            connection = this.getConnection();
            statement = connection.prepareStatement("SELECT id, model, modelYear FROM car");
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Integer id = rs.getInt("id");
                String model = rs.getString("model");
                Integer modelYear = rs.getInt("modelYear");
                Car car = new Car();
                car.setId(id);
                car.setModel(model);
                car.setModelYear(modelYear);
                allCars.add(car);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return allCars;
    }

    @Override
    public void update(Car car) {
        Connection connection = this.getConnection();
        try {
            PreparedStatement statement = connection.prepareStatement("UPDATE car SET model = ?, modelYear = ? WHERE id = ?");
            statement.setString(1, car.getModel());
            statement.setInt(2, car.getModelYear());
            statement.setInt(3, car.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(int id) {
        Connection connection = this.getConnection();
        try {
            PreparedStatement statement = connection.prepareStatement("DELETE FROM car WHERE id = ?");
            statement.setInt(1, id);
            int deletedValues = statement.executeUpdate();
            System.out.println("Values deleted: " + deletedValues);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Connection getConnection() {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/carshop", "root", "root");
            return connection;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}