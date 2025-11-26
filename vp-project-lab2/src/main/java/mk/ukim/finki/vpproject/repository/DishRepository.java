package mk.ukim.finki.vpproject.repository;
import java.util.*;
import mk.ukim.finki.vpproject.model.Dish;

public interface DishRepository {
    List<Dish> findAll();
    Dish findByDishId(String dishId);
    Optional<Dish> findById(Long id);
    Dish save(Dish dish);
    void deleteById(Long id);
}
