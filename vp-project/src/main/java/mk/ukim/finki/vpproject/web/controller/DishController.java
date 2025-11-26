package mk.ukim.finki.vpproject.web.controller;

import mk.ukim.finki.vpproject.model.Dish;
import mk.ukim.finki.vpproject.service.ChefService;
import mk.ukim.finki.vpproject.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dishes")
public class DishController {

    private final DishService dishService;
    private final ChefService chefService;

    public DishController(DishService dishService, ChefService chefService) {
        this.dishService = dishService;
        this.chefService = chefService;
    }

    // LIST ALL DISHES
    @GetMapping
    public String getDishesPage(@RequestParam(required = false) String error, Model model) {
        model.addAttribute("dishes", dishService.listDishes());
        model.addAttribute("chefs", chefService.listChefs());
        if (error != null)
            model.addAttribute("error", error);
        return "listDishes"; // прикажува listDishes.html
    }

    // SHOW FORM FOR ADDING NEW DISH
    @GetMapping("/dish-form")
    public String getAddDishPage(Model model) {
        model.addAttribute("dish", null);
        return "dish-form"; // празна форма
    }

    // SHOW FORM FOR EDITING EXISTING DISH
    @GetMapping("/dish-form/{id}")
    public String getEditDishForm(@PathVariable Long id, Model model) {
        Dish dish = dishService.findById(id);
        if (dish == null) {
            return "redirect:/dishes?error=DishNotFound";
        }
        model.addAttribute("dish", dish);
        return "dish-form"; // форма со пополнети податоци
    }

    // ADD NEW DISH
    @PostMapping("/add")
    public String saveDish(@RequestParam String dishId,
                           @RequestParam String name,
                           @RequestParam String cuisine,
                           @RequestParam int preparationTime) {
        dishService.create(dishId, name, cuisine, preparationTime);
        return "redirect:/dishes";
    }

    // UPDATE EXISTING DISH
    @PostMapping("/edit/{id}")
    public String editDish(@PathVariable Long id,
                           @RequestParam String dishId,
                           @RequestParam String name,
                           @RequestParam String cuisine,
                           @RequestParam int preparationTime) {
        dishService.update(id, dishId, name, cuisine, preparationTime);
        return "redirect:/dishes";
    }

    // DELETE DISH
    @PostMapping("/delete/{id}")
    public String deleteDish(@PathVariable Long id) {
        dishService.delete(id);
        return "redirect:/dishes";
    }

    // ASSIGN DISH TO CHEF
    @PostMapping("/add-to-chef")
    public String addDishToChef(@RequestParam Long chefId,
                                @RequestParam String dishId) {
        chefService.addDishToChef(chefId, dishId);
        return "redirect:/dishes";
    }
}
