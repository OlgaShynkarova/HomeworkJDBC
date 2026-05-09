package Homework1.Task4_5;

import java.net.URL;
import java.sql.*;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/myjoinsdb";
    private static final String LOGIN = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) throws SQLException {
        registerDriver();

        Connection connection = null;
        Statement statement = null;

        try {
            connection = DriverManager.getConnection(URL, LOGIN, PASSWORD);
            statement = connection.createStatement();
            String sql1 = "select employees.*, PersonalInfo.residence from employees\n" +
                    "join PersonalInfo\n" +
                    "on employees.employee_id = PersonalInfo.employee_id;";
            ResultSet resultSet = statement.executeQuery(sql1);
            while (resultSet.next()) {
                System.out.println("Id: " + resultSet.getInt(1) +
                        ", Name: " + resultSet.getString("full_name") +
                        ", Phone: " + resultSet.getString("phone") +
                        ", Residence: " + resultSet.getString("residence"));
            }
            System.out.println();

            String sql2 = "select employees.*, PersonalInfo.marital_status, PersonalInfo.birth_date from employees\n" +
                    "join PersonalInfo\n" +
                    "on employees.employee_id = PersonalInfo.employee_id\n" +
                    "where marital_status = 'unmarried';";
            resultSet = statement.executeQuery(sql2);
            while (resultSet.next()) {
                System.out.println("Id: " + resultSet.getInt(1) +
                        ", Name: " + resultSet.getString("full_name") +
                        ", Phone: " + resultSet.getString("phone") +
                        ", Birthday: " + resultSet.getDate("birth_date") +
                        ", Marital status: " + resultSet.getString("marital_status"));
            }
            System.out.println();

            String sql3 = "select employees.*, Positions.job_title, PersonalInfo.birth_date from employees\n" +
                    "join Positions\n" +
                    "on employees.employee_id = Positions.employee_id\n" +
                    "join PersonalInfo\n" +
                    "on employees.employee_id = PersonalInfo.employee_id\n" +
                    "where Positions.job_title = 'Manager';";
            resultSet = statement.executeQuery(sql3);
            while (resultSet.next()) {
                System.out.println("Id: " + resultSet.getInt(1) +
                        ", Name: " + resultSet.getString("full_name") +
                        ", Phone: " + resultSet.getString("phone") +
                        ", Birthday: " + resultSet.getDate("birth_date") +
                        ", Position: " + resultSet.getString("job_title"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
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