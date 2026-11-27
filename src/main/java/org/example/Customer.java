package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

import static java.lang.Double.MAX_VALUE;
import static java.lang.Double.MIN_VALUE;

/**
 * Class of Customer
 * @author John Carlo Fabro
 */
@EqualsAndHashCode
@Getter
public class Customer {
    private String id;
    @Setter
    private String name;
    private ArrayList<Dish> dishes;

    int nextId = 1;

    public Customer (String name, ArrayList<Dish> dishes) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
        this.dishes = dishes;
    }

    /**
     * Calculates the total price
     * @return the total price
     */
    public double calcTotalPrice() {
        double price = 0;
        for (Dish dish : dishes) {
            price += dish.calcPrice();
        }
        return price;
    }

    /**
     * Finds the minimum price
     * @return minimum price
     */
    public double minPrice() {
        double price = MAX_VALUE;
        for (Dish dish : dishes) {
            if (dish.calcPrice() < price) {
                price = dish.calcPrice();
            }
        }
        return price;
    }

    /**
     * Finds the maximum price
     * @return minimum price
     */
    public double maxPrice() {
        double price = MIN_VALUE;
        for (Dish dish : dishes) {
            if (dish.calcPrice() > price) {
                price = dish.calcPrice();
            }
        }
        return price;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", dishes=" + dishes +
                ", nextId=" + nextId +
                ", totalPrice" + calcTotalPrice() +
                ", minPrice" + minPrice() +
                ", maxPrice" + maxPrice() +
                '}';
    }
}
