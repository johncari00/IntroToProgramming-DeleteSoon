package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Class of Dish
 * @author John Carlo Fabro
 */
@EqualsAndHashCode
@Getter
public class Dish {
    private String id;
    @Setter private String name;
    @Setter private double basePrice;
    @Setter private Size size;

    public enum Size {
        SMALL, MEDIUM, LARGE
    }
    int nextId = 1;

    public Dish(String name, double basePrice, Size size) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
        this.basePrice = basePrice;
        this.size = size;
    }

    /**
     * Calculates the price of the dish
     * @return the price of the dish
     */
    public double calcPrice() {
        switch (getSize()) {
            case SMALL -> basePrice = basePrice * 0.8;
            case LARGE -> basePrice = basePrice * 1.2;
            default -> basePrice = getBasePrice();
        }
        return basePrice;
    }

    @Override
    public String toString() {
        return "Dish{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", basePrice=" + basePrice +
                ", size=" + size +
                ", nextId=" + nextId +
                ", calculatedPrice" + calcPrice() +
                '}';
    }
}
