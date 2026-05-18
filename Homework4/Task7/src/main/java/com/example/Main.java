package com.example;

import com.example.Animal;
import com.example.AnimalHelper;

public class Main {
    public static void main(String[] args) {
        AnimalHelper helper = new AnimalHelper();

        Animal cat = new Animal();
        cat.setName("Jerry");
        cat.setAge(5);
        cat.setTail(true);
        helper.create(cat);
        System.out.println("Створено нового кота: " + cat.getName());

        Animal found = helper.read(2);
        System.out.println("Знайдено: " + found.getName() + ", вік: " + found.getAge());

        found.setAge(4);
        helper.update(found);
        System.out.println("Оновлено вік кота: " + found.getAge());

        System.out.println("Усі тварини в базі:");
        for (Animal a : helper.readAll()) {
            System.out.println(a.getId() + " - " + a.getName() + " (" + a.getAge() + ")");
        }

        helper.delete(2);

    }
}