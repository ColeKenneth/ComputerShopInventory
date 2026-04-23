package com.compshopinventory.service;

import com.compshopinventory.constants.ShopConstants;
import com.compshopinventory.contracts.CPU;
import com.compshopinventory.contracts.GPU;
import com.compshopinventory.contracts.RAM;
import com.compshopinventory.contracts.Storage;
import com.compshopinventory.exceptions.ShopException;
import com.compshopinventory.models.HardwareProduct;
import com.compshopinventory.models.InventoryItem;
import com.compshopinventory.repository.InventoryRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class InventoryMenu {
    private final InventoryRepository repository = new InventoryRepository();
    private final InventoryService service = new InventoryService();
    private final Scanner sc = new Scanner(System.in);
    private final DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public void run() {
        String choice;
        do {
            showMenu();
            choice = sc.nextLine().trim().toUpperCase();
            try {
                switch (choice) {
                    case "A" -> save();
                    case "B" -> findByID();
                    case "C" -> findBySKU();
                    case "D" -> findByCategory();
                    case "E" -> findAll();
                    case "F" -> update();
                    case "G" -> delete();
                    case "H" -> checkIfItemExists();
                    case "I" -> count();
                    case "J" -> getHighMaintenanceItems();
                    case "K" -> printWarranty();
                    case "L" -> calculateTotalAssetValue();
                    case "M" -> criticalStockAlert();
                    case "N" -> groupByBrand();
                    case "O" -> getHighestValue();
                    case "P" -> calculatePriceWithVAT();
                    default -> System.out.println("Invalid choice.");
                }
            } catch (ShopException e) {
                System.out.println("ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("SYSTEM ERROR: " + e.getMessage());
            }


        } while (!choice.equals("X"));
    }

    private void showMenu() {
        System.out.println("======COMPUTER SHOP INVENTORY======");
        System.out.println("""
                A. Save/Add Item
                B. Find by ID
                C. Find by SKU
                D. Find by Category
                E. Find All
                F. Update Item
                G. Delete Item
                H. Check If Item Exists
                I. Count Total Items
                J. Get High Maintenance Items
                K. Print Warranty Report
                L. Calculate Total Asset Value
                M. Get Critical Stock Alert
                N. Group Items by Brand
                O. Get Item with Highest Value
                P. Calculate Price with VAT
                X. Exit
                """);
        System.out.print("Enter choice: ");
    }

    private int getNumber(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String inputValue = sc.nextLine().trim();
                return Integer.parseInt(inputValue);
            } catch (NumberFormatException e) {
                System.out.println("Please input a number.");
            }
        }
    }

    private InventoryItem createInventoryItem(HardwareProduct product) {
        int quantity = getNumber("Enter quantity: ");
        LocalDate lastRestocked = LocalDate.now();
        System.out.print("Enter location: ");
        String location = sc.nextLine();

        return new InventoryItem(product, quantity, lastRestocked, location);
    }

    private void save() {
        System.out.print("Enter SKU: ");
        String sku = sc.nextLine();

        System.out.print("Enter brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter model: ");
        String model = sc.nextLine();

        BigDecimal basePrice = null;
        while (basePrice == null) {
            try {
                System.out.print("Enter base price: ");
                String input = sc.nextLine().trim();
                if (input.isBlank()) {
                    System.out.println("Please enter an amount.");
                    continue;
                }
                BigDecimal value = new BigDecimal(input);
                if (value.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Amount must be positive.");
                } else {
                    basePrice = value;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        int tdpWatts = getNumber("Enter TDP Watts: ");
        System.out.print("Category: ");
        String category = sc.nextLine().trim().toUpperCase();

        switch (category) {
            case "CPU" -> {
                System.out.print("Socket: ");
                String socket = sc.nextLine();

                int cores = getNumber("Number of cores: ");

                System.out.print("Base clock: ");
                double baseClock = Double.parseDouble(sc.nextLine().trim());

                System.out.print("Is Unlocked? (true/false): ");
                boolean isUnlocked = Boolean.parseBoolean(sc.nextLine());

                CPU cpu = new CPU(socket, cores, baseClock, isUnlocked);
                HardwareProduct product = new HardwareProduct(sku, brand, model, basePrice, tdpWatts, cpu);
                InventoryItem item = createInventoryItem(product);
                repository.save(item);
                System.out.println("CPU saved to repository.");
            }
            case "GPU" -> {
                int vramGB = getNumber("VRAM GB: ");

                System.out.print("PCIe Generation: ");
                String pcieGen = sc.nextLine();

                int lengthMm = getNumber("Length in mm: ");

                int powerPins = getNumber("Number of power pins: ");

                GPU gpu = new GPU(vramGB, pcieGen, lengthMm, powerPins);
                HardwareProduct product = new HardwareProduct(sku, brand, model, basePrice, tdpWatts, gpu);
                InventoryItem item = createInventoryItem(product);
                repository.save(item);
                System.out.println("GPU saved to repository.");

            }
            case "RAM" -> {
                System.out.print("DDR Type: ");
                String ddrType = sc.nextLine();

                int speedMTs = getNumber("Speed MTs: ");
                int modules = getNumber("Number of modules: ");
                int totalGB = getNumber("Total GBs: ");

                RAM ram = new RAM(ddrType, speedMTs, modules, totalGB);
                HardwareProduct product = new HardwareProduct(sku, brand, model, basePrice, tdpWatts, ram);
                InventoryItem item = createInventoryItem(product);
                repository.save(item);
                System.out.println("RAM saved to repository.");
            }
            case "STORAGE" -> {
                System.out.print("Storage Type: ");
                String storageType = sc.nextLine();

                System.out.print("Form Factor: ");
                String formFactor = sc.nextLine();

                int capacityGB = getNumber("Capacity (in GB): ");

                System.out.print("Is NVMe? (true/false): ");
                boolean isNVMe = Boolean.parseBoolean(sc.nextLine().trim());

                int tbwRating = getNumber("Total Bytes Written: ");

                Storage storage = new Storage(storageType, formFactor, capacityGB, isNVMe, tbwRating);
                HardwareProduct product = new HardwareProduct(sku, brand, model, basePrice, tdpWatts, storage);
                InventoryItem item = createInventoryItem(product);
                repository.save(item);
                System.out.println("Storage saved to repository.");
            }
            default -> System.out.println("Invalid category.");
        }

    }

    private void findByID() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine().trim();

        repository.findById(id).ifPresentOrElse(System.out::println,
                () -> System.out.println("Product with an ID of " + id + " was not found."));
    }

    private void findBySKU() {
        System.out.print("Enter SKU: ");
        String sku = sc.nextLine().trim().toUpperCase();

        repository.findBySKU(sku).ifPresentOrElse(System.out::println,
                () -> System.out.println("Product with a SKU of " + sku + " was not found."));
    }

    private void findByCategory() {
        System.out.println("""
                CATEGORIES
                A. CPU
                B. GPU
                C. RAM
                D. STORAGE
                """);
        System.out.print("Select category: ");
        String category = sc.nextLine().trim().toUpperCase();

        Class<?> categoryClass = switch (category) {
            case "A" -> CPU.class;
            case "B" -> GPU.class;
            case "C" -> RAM.class;
            case "D" -> Storage.class;
            default -> null;
        };

        if (categoryClass == null) {
            System.out.println("Invalid category.");
            return;
        }

        Collection<InventoryItem> results = repository.findByCategory(categoryClass);

        if (results.isEmpty()) {
            System.out.println("No results found.");
            return;
        }

        results.forEach(System.out::println);
    }

    private void findAll() {
        Collection<InventoryItem> items = repository.findAll();

        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }

        items.forEach(System.out::println);
    }

    private void update() {
        System.out.print("Enter ID to update: ");
        String id = sc.nextLine().trim();

        repository.findById(id).ifPresentOrElse(existingItem -> {
            System.out.println("Current Item:");
            System.out.println(existingItem);

            System.out.println("What do you want to update?");
            System.out.println("""
                    A. Quantity
                    B. Warehouse Location
                    C. Last Restocked Date
                    """);
            System.out.print("Select: ");
            String choice = sc.nextLine().trim();

            InventoryItem updated = switch (choice) {
                case "A" -> {
                    int quantity = getNumber("Enter new quantity: ");
                    yield new InventoryItem(existingItem.product(), quantity, existingItem.lastRestocked(), existingItem.warehouseLocation());
                }
                case "B" -> {
                    System.out.print("Enter updated warehouse location: ");
                    String location = sc.nextLine().trim();
                    yield new InventoryItem(existingItem.product(), existingItem.quantity(), existingItem.lastRestocked(), location);
                }
                case "C" -> {
                    System.out.print("Enter new date of last restock (YYYY-MM-DD): ");
                    try {
                        LocalDate date = LocalDate.parse(sc.nextLine().trim());
                        yield new InventoryItem(existingItem.product(), existingItem.quantity(), date, existingItem.warehouseLocation());
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format. Update cancelled.");
                        yield existingItem;
                    }
                }
                default -> {
                    System.out.println("Invalid choice.");
                    yield existingItem;
                }
            };

            repository.update(id, updated);
        }, () -> System.out.println("Item with ID of " + id + " was not found."));
    }

    private void delete() {
        System.out.println("Enter ID to remove: ");
        String id = sc.nextLine().trim();

        repository.findById(id).ifPresentOrElse(item -> {
            repository.delete(id);
            System.out.println("Item removed successfully.");
        }, () -> System.out.println("Item with ID of " + id + " was not found."));
    }

    private void checkIfItemExists() {
        System.out.println("Enter ID to check: ");
        String id = sc.nextLine().trim();

        repository.findById(id).ifPresentOrElse(item -> {
            System.out.println("Item with ID of " + id + " exists.");
            System.out.println(item);

        }, () -> System.out.println("Item with ID of " + id + " doesn't exist in our repository."));
    }

    private void count() {
        System.out.println("Total number of items: " + repository.count());
    }

    private void getHighMaintenanceItems() {
        List<InventoryItem> allItems = new ArrayList<>(repository.findAll());
        List<InventoryItem> highMaintenance = service.getHighMaintenanceItems(allItems);

        if (highMaintenance.isEmpty()) {
            System.out.println("No high maintenance items found.");
            return;
        }

        System.out.println("High Maintenance Items:");
        highMaintenance.forEach(System.out::println);
    }

    private void printWarranty() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine().trim();

        repository.findById(id).ifPresentOrElse(service::printWarrantyReport,
                () -> System.out.println("Item with ID of " + id + " was not found."));
    }

    private void calculateTotalAssetValue() {
        List<InventoryItem> items = new ArrayList<>(repository.findAll());
        BigDecimal total = service.calculateTotalAssetValue(items);
        System.out.println("Total Asset Value: " + ShopConstants.CURRENCY_FORMAT.format(total));
    }

    private void criticalStockAlert() {
        List<InventoryItem> items = new ArrayList<>(repository.findAll());
        int threshold = getNumber("Enter minimum stock threshold: ");

        List<InventoryItem> critical = service.getCriticalStockAlert(items, threshold);

        if (critical.isEmpty()) {
            System.out.println("No items found with threshold of " + threshold);
            return;
        }

        System.out.println("Critical Stock Items (below " + threshold + "):");
        critical.forEach(System.out::println);
    }

    private void groupByBrand() {
        Map<String, List<InventoryItem>> groupedBrands = service.groupByBrand(repository.findAll());

        if (groupedBrands.isEmpty()) {
            System.out.println("No items in inventory.");
            return;
        }

        groupedBrands.forEach((brand, items) -> {
            System.out.println("\n==== " + brand + " ====");
            items.forEach(System.out::println);
        });
    }

    private void getHighestValue() {
        Optional<InventoryItem> highestValue = service.getItemWithHighestValue(repository.findAll());

        highestValue.ifPresentOrElse(item -> {
            BigDecimal totalValue = item.product().basePrice()
                    .multiply(BigDecimal.valueOf(item.quantity()));
            System.out.println("ITEM WITH HIGHEST VALUE: ");
            String output = String.format("""
                    Model: %s
                    Brand: %s
                    Quantity: %d
                    Unit Price: %s
                    Total Value: %s
                    """, item.product().model(), item.product().brand(), item.quantity(), item.product().basePrice(),
                    totalValue);
            System.out.println(output);
        }, () -> System.out.println("No items in inventory."));
    }

    private void calculatePriceWithVAT() {
        System.out.print("Enter SKU: ");
        String sku = sc.nextLine().trim();

        Optional<InventoryItem> itemResult = repository.findBySKU(sku);

        itemResult.ifPresentOrElse(item -> {
            HardwareProduct product = item.product();
            BigDecimal vat = service.calculatePriceWithVAT(product);
            System.out.printf("Product: %s%n", product.model());
            System.out.printf("Base Price: ₱%s%n", product.basePrice());
            System.out.printf("Price with VAT (12%%): ₱%s%n", vat);
        }, () -> System.out.println("Product not found."));


    }
}
