package mk.ukim.finki.vpproject.repository;

import mk.ukim.finki.vpproject.bootstrap.DataHolder;
import mk.ukim.finki.vpproject.model.Dish;
import org.springframework.stereotype.Repository;

import javax.xml.crypto.Data;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryDishRepository implements DishRepository {
    @Override
    public List<Dish> findAll() {
        return DataHolder.dishes;
    }

    @Override
    public Dish findByDishId(String dishId) {
        return DataHolder.dishes.stream()
                .filter(d -> d.getDishId().equals(dishId))
                .findFirst().orElse(null);
    }
    @Override
    public Optional<Dish> findById(Long id) {
        return DataHolder.dishes.stream()
                .filter(d-> d.getId().equals(id))
                .findFirst();
    }
    @Override
    public Dish save(Dish dish) {
        this.deleteById(dish.getId());
        DataHolder.dishes.add(dish);
        return dish;
    }
    @Override
    public void deleteById(Long id) {
        DataHolder.dishes.removeIf(d -> d.getId().equals(id));
    }
}
