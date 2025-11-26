package mk.ukim.finki.vpproject.web;

import mk.ukim.finki.vpproject.model.Chef;
import mk.ukim.finki.vpproject.service.ChefService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ChefListServlet {

    private final ChefService chefService;

    public ChefListServlet(ChefService chefService) {
        this.chefService = chefService;
    }

    @GetMapping("/listChefs")
    public String getChefsPage(Model model) {
        List<Chef> chefs = chefService.listChefs();
        model.addAttribute("chefs", chefs);
        return "listChefs"; 
    }
}
