package com.thirdparty.supplier.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/thirdparty/suppliers")
public class SupplierController {
    @GetMapping("/list")
    public List<String> getSuppliers() {
        System.out.println("Fetching supplier list");
        return List.of(
            "Samsung Electronics", "LG Corporation", "Sony Pictures", "Panasonic", "Philips",
            "Whirlpool", "Electrolux", "Bosch", "Siemens", "Arçelik",
            "Haier", "Midea", "Gree Electric", "Daikin Industries", "Hitachi",
            "Toshiba", "Mitsubishi Electric", "Fujitsu", "Sharp Corporation", "Sanyo",
            "BenQ", "ASUS", "Dell Technologies", "HP Inc.", "Lenovo",
            "Apple Inc.", "Microsoft", "Intel", "AMD", "NVIDIA",
            "Corsair", "G.Skill", "Kingston Technology", "Crucial", "Western Digital",
            "Seagate Technology", "Samsung SSD", "SK Hynix", "Micron Technology", "Kioxia",
            "LG Display", "BOE Technology", "AU Optronics", "Innolux", "Japan Display",
            "Canon", "Nikon", "Sony Alpha", "Fujifilm", "Olympus",
            "GoPro", "DJI", "Parrot", "3DR", "Autel Robotics",
            "Bose", "Sennheiser", "Audio-Technica", "Shure", "Beyerdynamic",
            "Bang & Olufsen", "Harman Kardon", "JBL", "Skullcandy", "Beats Electronics",
            "Logitech", "Razer", "SteelSeries", "Mad Catz", "Corsair Peripherals",
            "Thermal Grizzly", "Noctua", "be quiet!", "ARCTIC", "Cooler Master",
            "NZXT", "Lian Li", "Fractal Design", "Corsair Cases", "Thermaltake",
            "EVGA", "MSI", "ASUS ROG", "Gigabyte", "ASRock",
            "Asus ProArt", "AKG", "Rode Microphones", "Electro-Voice", "Soundcraft",
            "Behringer", "Yamaha Pro Audio", "Roland Corporation", "Korg", "Nord Keyboards"
        );
    }

}
