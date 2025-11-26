package mk.ukim.finki.vpproject.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.vpproject.model.Dish;
import mk.ukim.finki.vpproject.model.Chef;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {

    public static List<Chef> chefs = new ArrayList<>();
    public static List<Dish> dishes = new ArrayList<>();

    @PostConstruct
    public void init() {

        dishes.add(new Dish("D1", "Spaghetti Carbonara", "Italian", 25));
        dishes.add(new Dish("D2", "Sushi Roll", "Japanese", 40));
        dishes.add(new Dish("D3", "Tacos al Pastor", "Mexican", 30));
        dishes.add(new Dish("D4", "Chicken Curry", "Indian", 35));
        dishes.add(new Dish("D5", "Greek Salad", "Greek", 15));


        chefs.add(new Chef(1L, "Mario", "Rossi", "Expert in Italian cuisine", List.of(dishes.get(0))));
        chefs.add(new Chef(2L, "Yuki", "Tanaka", "Loves making sushi and ramen", List.of(dishes.get(1))));
        chefs.add(new Chef(3L, "Carlos", "Mendez", "Master of tacos", List.of(dishes.get(2))));
        chefs.add(new Chef(4L, "Priya", "Kumar", "Passionate about spices and curry", List.of(dishes.get(3))));
        chefs.add(new Chef(5L, "Nikos", "Papadopoulos", "Salad and seafood specialist", List.of(dishes.get(4))));
    }
}
