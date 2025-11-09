/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6dan7.inheritance;

/**
 *
 * @author Bravo 15
 */

class Vehicle {
    String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    void start() {
        System.out.println("Kendaraan dinyalakan.");
    }
}

class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + " mobil MENYALA dengan suara mesin: trintintinnggg!");
    }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + " motor MENYALAAA dengan suara mesin: icikiwir!!!!!");
    }
}
public class latihan1Kendaraan {
    public static void main(String[] args) {
        Vehicle[] kendaraan = {
            new Car("Toyota"),
            new Motorcycle("Yamaha"),
            new Car("Honda"),
            new Motorcycle("Suzuki")
        };

        for (Vehicle k : kendaraan) {
            k.start();
            System.out.println();
        }
    }
}

