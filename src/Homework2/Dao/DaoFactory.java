package Homework2.Dao;

public class DaoFactory implements IDaoFactory {
    private static IDaoFactory factory;

    private DaoFactory(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loading success!");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static synchronized IDaoFactory getInstance() {
        if (factory == null) {
            factory = new DaoFactory();
        }

        return factory;
    }

    public CarDao getCarDAO() {
        return new CarJDBCDao();
    }

}