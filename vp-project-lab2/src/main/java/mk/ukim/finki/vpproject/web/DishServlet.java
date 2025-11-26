package mk.ukim.finki.vpproject.web;

import mk.ukim.finki.vpproject.model.Chef;
import mk.ukim.finki.vpproject.model.Dish;
import mk.ukim.finki.vpproject.service.ChefService;
import mk.ukim.finki.vpproject.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class DishServlet {

    private final DishService dishService;
    private final ChefService chefService;

    public DishServlet(DishService dishService, ChefService chefService) {
        this.dishService = dishService;
        this.chefService = chefService;
    }

    @PostMapping("/dish")
    public String getDishesPage(@RequestParam Long chefId, Model model) {
        Chef chef = chefService.findById(chefId);
        List<Dish> dishes = dishService.listDishes();

        model.addAttribute("chef", chef);
        model.addAttribute("dishes", dishes);

        return "dishesList";
    }
}
