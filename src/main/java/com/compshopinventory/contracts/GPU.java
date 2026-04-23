package com.compshopinventory.contracts;

import com.compshopinventory.constants.ShopConstants;
import com.compshopinventory.exceptions.InvalidDataException;

import java.util.Objects;

public record GPU(int vramGB, String pcieGen, int lengthMm, int powerPins) implements Category {
    public GPU {
        Objects.requireNonNull(pcieGen, "PCIe Generation cannot be null.");
        pcieGen = pcieGen.trim().toUpperCase();

        if (vramGB <= 0) {
            throw new InvalidDataException("The GB of your VRAM cannot be zero and below.");
        }

        if (vramGB % 2 != 0) {
            throw new InvalidDataException("VRAM GB must only be even numbers (2, 4, 6, 8, etc).");
        }

        if (pcieGen.isBlank()) {
            throw new InvalidDataException("Your PCIe Generation is required.");
        }

        if (!ShopConstants.VALID_PCIE_GENS.contains(pcieGen)) {
            throw new InvalidDataException("Invalid PCIe generation provided. Valid: " + ShopConstants.VALID_PCIE_GENS);
        }

        if (lengthMm <= 0 || lengthMm > ShopConstants.MAX_GPU_LENGTH_MM) {
            throw new InvalidDataException("Length is only between 1mm and " + ShopConstants.MAX_GPU_LENGTH_MM + "mm.");
        }

        if (!ShopConstants.VALID_POWER_PINS.contains(powerPins)) {
            throw new InvalidDataException("Invalid power PIN provided. Valid: " + ShopConstants.VALID_POWER_PINS);
        }
    }
}
