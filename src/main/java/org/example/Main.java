package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.awt.Desktop;
import java.net.URI;
import java.util.List;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(Main.class);
        app.setHeadless(false);
        app.run(args);
    }

    @Bean
    public GarageService garageService() {
        return new GarageService();
    }

    @Bean
    public BrowserOpener browserOpener() {
        return new BrowserOpener();
    }

    public static class BrowserOpener {
        public void open() {
            try {
                Thread.sleep(3000);
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().browse(new URI("http://localhost:8080"));
                }
            } catch (Exception e) {
                System.err.println("Не удалось открыть браузер");
            }
        }
    }
}

@Controller
class GarageController {

    private final GarageService service;
    private final Main.BrowserOpener opener;

    public GarageController(GarageService service, Main.BrowserOpener opener) {
        this.service = service;
        this.opener = opener;
        new Thread(opener::open).start();
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("garages", service.getAllGarages());
        return "index";
    }

    @GetMapping("/garage/{number}")
    public String garageDetail(@PathVariable Integer number, Model model) {
        model.addAttribute("garage", service.findGarage(number).orElse(new Garage()));
        return "garage-detail";
    }

    @PostMapping("/garage/save")
    public String saveGarage(Garage garage) {
        service.saveGarage(garage);
        return "redirect:/";
    }

    @PostMapping("/garage/delete/{number}")
    public String deleteGarage(@PathVariable Integer number) {
        service.deleteGarage(number);
        return "redirect:/";
    }

    @PostMapping("/garage/{number}/payment")
    public String addPayment(@PathVariable Integer number,
                             @RequestParam double amount,
                             @RequestParam String period,
                             @RequestParam String type) {
        service.addPayment(number, amount, period, type);
        return "redirect:/garage/" + number;
    }
}