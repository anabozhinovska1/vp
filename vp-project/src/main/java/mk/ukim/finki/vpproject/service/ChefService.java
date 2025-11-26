package mk.ukim.finki.vpproject.service;
import mk.ukim.finki.vpproject.model.Chef;
import java.util.*;


public interface ChefService {
    List<Chef> listChefs();
    Chef findById(Long id);
    Chef addDishToChef(Long chefId, String dishId);
    Chef removeDishFromChef(Long chefId, String dishId);
}
