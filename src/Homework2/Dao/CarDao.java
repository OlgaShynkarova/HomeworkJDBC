package Homework2.Dao;

import Homework2.Entity.Car;

import java.util.List;

public interface CarDao {

    void insert(Car var1);

    Car findById(int var1);

    List<Car> findAll();

    void update(Car var1);

    void deleteById(int var1);
}