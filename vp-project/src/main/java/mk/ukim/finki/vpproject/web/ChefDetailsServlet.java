package mk.ukim.finki.vpproject.web;

import mk.ukim.finki.vpproject.model.Chef;
import mk.ukim.finki.vpproject.service.ChefService;
import mk.ukim.finki.vpproject.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ChefDetailsServlet {

    private final ChefService chefService;
    private final DishService dishService;

    public ChefDetailsServlet(ChefService chefService, DishService dishService) {
        this.chefService = chefService;
        this.dishService = dishService;
    }

    @PostMapping("/chefDetails")
    public String showChefDetails(@RequestParam Long chefId, @RequestParam String dishId, Model model) {

        Chef chef = chefService.addDishToChef(chefId, dishId);
        model.addAttribute("chef", chef);
        return "chefDetails";
    }
    @PostMapping("/removeDish")
    public String removeDish(@RequestParam Long chefId, @RequestParam String dishId, Model model) {
        Chef chef = chefService.removeDishFromChef(chefId, dishId);
        model.addAttribute("chef", chef);
        return "chefDetails";

    }
}
