package mk.ukim.finki.vpproject.service;

import mk.ukim.finki.vpproject.model.Chef;
import mk.ukim.finki.vpproject.model.Dish;
import mk.ukim.finki.vpproject.repository.ChefRepository;
import mk.ukim.finki.vpproject.repository.DishRepository;
import mk.ukim.finki.vpproject.service.ChefService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.*;

@Service
public class ChefServiceImpl implements ChefService {

    private final ChefRepository chefRepository;
    private final DishRepository dishRepository;

    public ChefServiceImpl(ChefRepository chefRepository, DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }


    @Override
    public List<Chef> listChefs() {
        return chefRepository.findAll();
    }

    @Override
    public Chef findById(Long id) {
        return chefRepository.findById(id).orElse(null);
    }


    @Override
    public Chef addDishToChef(Long chefId, String dishId) {
        Chef chef = chefRepository.findById(chefId).orElse(null);
        Dish dish = dishRepository.findByDishId(dishId);

        if (chef != null && dish != null) {
            List<Dish> dishes = chef.getDishes();
            if (dishes == null) {
                dishes = new ArrayList<>();
            } else {
                dishes = new ArrayList<>(dishes);
            }
            dishes.add(dish);
            chef.setDishes(dishes);

            chefRepository.save(chef);
        }

        return chef;
    }

    @Override
    public Chef removeDishFromChef(Long chefId, String dishId) {
        Chef chef = chefRepository.findById(chefId).orElse(null);
        Dish dish = dishRepository.findByDishId(dishId);
        if (chef != null && dish != null) {
            List<Dish> dishes = chef.getDishes();
            if (dishes != null) {
                dishes.remove(dish);
            }
            chef.setDishes(dishes);
            chefRepository.save(chef);
        }
        return chef;
    }


}
