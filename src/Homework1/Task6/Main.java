package Homework1.Task6;

import java.io.FileNotFoundException;
import java.sql.*;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String LOGIN = "root";
    private static final String PASSWORD = "root";

    private static final String GET_ALL = "SELECT * FROM TestTable";
    private static final String INSERT_NEW = "INSERT INTO TestTable (name, age, city) " +
                                            "VALUES (?, ?, ?)";
    private static final String DELETE = "DELETE FROM TestTable WHERE id = ?";

    public static void main(String[] args) throws SQLException {
        registerDriver();

        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = DriverManager.getConnection(URL, LOGIN, PASSWORD);

            statement = connection.prepareStatement(GET_ALL);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("id")
                        + ", Name: " + resultSet.getString("name")
                        + ", Age: " + resultSet.getInt("age")
                        + ", City: " + resultSet.getString("city"));
            }

            statement = connection.prepareStatement(INSERT_NEW);
            statement.setString(1, "Олександр Сидоренко");
            statement.setInt(2, 28);
            statement.setString(3, "Харків");
            statement.execute();

            String sqlUpdate = "UPDATE TestTable SET city = ? WHERE name = ?";
            statement = connection.prepareStatement(sqlUpdate);
            statement.setString(1, "Дніпро");
            statement.setString(2, "Марія Коваленко");
            int rows = statement.executeUpdate();
            System.out.println("\nОновлено рядків: " + rows);

            statement = connection.prepareStatement(DELETE);
            statement.setInt(1,2);
            statement.executeUpdate();

        }catch (SQLException e) {
            e.printStackTrace();
        }  finally {
            try {
                connection.close();
                statement.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }

        }
    }

    private static void registerDriver() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loading success!");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}