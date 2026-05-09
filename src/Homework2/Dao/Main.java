package Homework2.Dao;

import Homework2.Entity.Car;

public class Main {
    public static void main(String[] args) {
        IDaoFactory factory = DaoFactory.getInstance();
        CarDao carDAO = factory.getCarDAO();
        carDAO.insert(new Car(1,"Toyota Corolla", 2020));
        carDAO.insert(new Car(2,"Honda Civic", 2019));
        carDAO.insert(new Car(3,"Toyota Camry", 2012));
        System.out.println(carDAO.findById(2));
        System.out.println(carDAO.findAll());
        carDAO.update(new Car(3,"Nissan Rouge", 2022));
        carDAO.deleteById(1);
    }
}