package pixel.academy.exercitiu.thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import pixel.academy.exercitiu.thymeleaf.model.Dish;

@Controller
public class MenuController {

    @GetMapping("/add-dish")
    public String showAddDishForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "add-dish";
    }

    @PostMapping("/add-dish")
    public String processDish(
            @ModelAttribute("dish") Dish dish,
            Model model) {
        String message = "Dish '" + dish.getName() + "' - '"
                + dish.getPrice() + "' lei is ready!";


        model.addAttribute("message", message);

        return "add-dish";
    }

}
