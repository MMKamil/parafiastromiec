package parafiastromiec.api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping("/")
    public String index() {
        return "stromiec";
    }
    @GetMapping("/aktualnosci")
    public String aktualnosci() {
        return "aktualnosci";
    }
}
