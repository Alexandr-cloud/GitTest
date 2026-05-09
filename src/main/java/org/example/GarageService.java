package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GarageService {
    private static final String DATA_FILE = "garages.json";
    private List<Garage> garages = new ArrayList<>();
    private ObjectMapper objectMapper;

    public GarageService() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        loadGarages();
    }

    private void loadGarages() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try {
                garages = objectMapper.readValue(file, new TypeReference<List<Garage>>(){});
            } catch (IOException e) {
                garages = new ArrayList<>();
            }
        } else {
            initDemoData();
            saveGarages();
        }
    }

    private void initDemoData() {
        Garage g1 = new Garage();
        g1.setNumber(1);
        g1.setOwnerName("Иванов И.И.");
        g1.getPhones().add("+79001112233");
        g1.setAddress("ул. Ленина, д. 10");
        g1.setDebt(2500.0);
        g1.addPayment(new Payment(1000, "Январь 2026", "Аренда"));
        g1.addPayment(new Payment(500, "Декабрь 2025", "Взнос на ремонт"));

        Garage g2 = new Garage();
        g2.setNumber(2);
        g2.setOwnerName("Петров П.П.");
        g2.getPhones().add("+79004445566");
        g2.setAddress("пр. Мира, д. 5");
        g2.setDebt(0.0);

        garages.add(g1);
        garages.add(g2);
    }

    private void saveGarages() {
        try {
            objectMapper.writeValue(new File(DATA_FILE), garages);
        } catch (IOException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public List<Garage> getAllGarages() {
        return new ArrayList<>(garages);
    }

    public Optional<Garage> findGarage(Integer number) {
        if (number == null) return Optional.empty();
        return garages.stream()
                .filter(g -> number.equals(g.getNumber()))
                .findFirst();
    }

    public void saveGarage(Garage updated) {
        if (updated.getNumber() == null) {
            int max = garages.stream()
                    .mapToInt(g -> g.getNumber() != null ? g.getNumber() : 0)
                    .max()
                    .orElse(0);
            updated.setNumber(max + 1);
        }

        for (int i = 0; i < garages.size(); i++) {
            Garage existing = garages.get(i);
            if (existing.getNumber() != null && existing.getNumber().equals(updated.getNumber())) {
                garages.set(i, updated);
                saveGarages();
                return;
            }
        }
        garages.add(updated);
        saveGarages();
    }

    public void deleteGarage(Integer number) {
        if (number != null) {
            garages.removeIf(g -> number.equals(g.getNumber()));
            saveGarages();
        }
    }

    public void addPayment(Integer garageNumber, double amount, String period, String type) {
        Optional<Garage> garageOpt = findGarage(garageNumber);
        if (garageOpt.isPresent()) {
            Garage g = garageOpt.get();
            g.addPayment(new Payment(amount, period, type));
            saveGarages();
        }
    }
}