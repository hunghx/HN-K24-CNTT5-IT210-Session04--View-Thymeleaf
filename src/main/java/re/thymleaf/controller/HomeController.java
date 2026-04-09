package re.thymleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import re.thymleaf.model.Student;

@Controller
public class HomeController {

    @GetMapping
    public String homePage(Model model) {
        model.addAttribute("name", "Hùng HX");
        model.addAttribute("url", "https://th.bing.com/th/id/R.63ec5b33d4f9f684fd8ede333bdeeb21?rik=1JLiRpMTThRnFg&pid=ImgRaw&r=0");
        model.addAttribute("student", new Student("nguyen Van A", 18));
        model.addAttribute("array", new int[]{1,3,5,7,9});
        return "home";
    }
    @GetMapping("/sum")
    public String sumPage() {
        return "calculate";
    }
    @PostMapping("/calculate")
    public String cal(
            @RequestParam("a") double a,
            @RequestParam("b") double b, Model model
    ){
        model.addAttribute("sum", a+b);
        model.addAttribute("a",a);
        model.addAttribute("b",b);
        return "calculate";
    }
}
