package com.compshopinventory.contracts;

import com.compshopinventory.constants.ShopConstants;
import com.compshopinventory.exceptions.InvalidArgumentException;
import com.compshopinventory.exceptions.InvalidDataException;
import com.compshopinventory.exceptions.InvalidTypeException;

import java.util.Objects;

public record RAM(String ddrType, int speedMTs, int modules, int totalGB) implements Category {
    public RAM {
        Objects.requireNonNull(ddrType, "DDR Type cannot be null.");
        ddrType = ddrType.trim().toUpperCase();

        if (ddrType.isBlank()) {
            throw new InvalidDataException("Your RAM's DDR Type is required.");
        }

        if (!ShopConstants.VALID_DDR_TYPES.contains(ddrType)) {
            throw new InvalidDataException("Invalid DDR Type: " + ddrType);
        }

        if (speedMTs <= 0) {
            throw new InvalidDataException("Invalid speed. Must be only positive.");
        }

        if (!ShopConstants.VALID_MODULE_COUNTS.contains(modules)) {
            throw new InvalidDataException("Invalid module provided. Valid modules: " + ShopConstants.VALID_MODULE_COUNTS);
        }

        if (!ShopConstants.VALID_RAM_CAPACITIES.contains(totalGB)) {
            throw new InvalidDataException("Invalid RAM capacity provided. Valid RAM Capacities: " + ShopConstants.VALID_RAM_CAPACITIES);
        }

    }
}
