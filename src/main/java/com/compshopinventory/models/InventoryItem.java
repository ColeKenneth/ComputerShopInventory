package com.compshopinventory.models;

import com.compshopinventory.exceptions.InvalidAmountException;
import com.compshopinventory.exceptions.InvalidArgumentException;
import com.compshopinventory.exceptions.InvalidDataException;

import java.time.LocalDate;
import java.util.Objects;

public record InventoryItem(HardwareProduct product, int quantity, LocalDate lastRestocked, String warehouseLocation) {
    public InventoryItem {
        Objects.requireNonNull(product, "Product cannot be null.");
        Objects.requireNonNull(lastRestocked, "Date of product last restocked cannot be null.");
        Objects.requireNonNull(warehouseLocation, "Warehouse location cannot be null.");
        warehouseLocation = warehouseLocation.trim();

        if (quantity < 0) {
            throw new InvalidAmountException("Quantity cannot be negative.");
        }

        if (lastRestocked.isAfter(LocalDate.now())) {
            throw new InvalidArgumentException("Date of last restocked cannot be in the future.");
        }

        if (warehouseLocation.isBlank()) {
            throw new InvalidDataException("Warehouse location is required.");
        }
    }
}
