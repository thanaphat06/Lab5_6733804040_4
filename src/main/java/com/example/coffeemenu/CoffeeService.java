package com.example.coffeemenu;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CoffeeService {
    private final List<Coffee> coffees = new ArrayList<>();
    private Long nextId = 1L;

    public CoffeeService() {
        coffees.add(new Coffee(nextId++, "Espresso", 45.0));
        coffees.add(new Coffee(nextId++, "Latte", 55.0));
    }

    public List<Coffee> getAllCoffees() {
        return coffees;
    }

    public Optional<Coffee> getCoffeeById(Long id) {
        return coffees.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Coffee addCoffee(Coffee coffee) {
        coffee.setId(nextId++);
        coffees.add(coffee);
        return coffee;
    }

    public Optional<Coffee> updateCoffee(Long id, Coffee updated) {
        return getCoffeeById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setPrice(updated.getPrice());
            return existing;
        });
    }

    public boolean deleteCoffee(Long id) {
        return coffees.removeIf(c -> c.getId().equals(id));
    }
}
