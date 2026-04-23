package com.compshopinventory.models;

import com.compshopinventory.constants.ShopConstants;
import com.compshopinventory.contracts.Category;
import com.compshopinventory.exceptions.InvalidDataException;
import com.compshopinventory.exceptions.InvalidFormatException;

import java.math.BigDecimal;
import java.util.Objects;

public record HardwareProduct(String sku, String brand, String model, BigDecimal basePrice, int tdpWatts, Category category) {
    public HardwareProduct {
        Objects.requireNonNull(sku, "SKU cannot be null.");
        Objects.requireNonNull(brand, "Hardware brand cannot be null.");
        Objects.requireNonNull(model, "Hardware model cannot be null.");
        Objects.requireNonNull(basePrice, "Base price cannot be null.");
        Objects.requireNonNull(category, "Hardware category cannot be null.");
        sku = sku.trim().toUpperCase();
        brand = brand.trim();
        model = model.trim();

        if (sku.isBlank()) {
            throw new InvalidDataException("SKU is required.");
        }

        if (!ShopConstants.SKU_FORMAT.matcher(sku).matches()) {
            throw new InvalidFormatException(ShopConstants.SKU_HINT);
        }
        if (brand.isBlank()) {
            throw new InvalidDataException("Hardware brand is required.");
        }

        if (model.isBlank()) {
            throw new InvalidDataException("Hardware model is required.");
        }

        if (basePrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidDataException("Price cannot be zero and below.");
        }

        if (tdpWatts < ShopConstants.MIN_WATTAGE) {
            throw new InvalidDataException("Invalid wattage. Minimum: " + ShopConstants.MIN_WATTAGE + " watts");
        }

    }
}
