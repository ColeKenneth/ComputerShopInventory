package com.compshopinventory.contracts;

import com.compshopinventory.constants.ShopConstants;
import com.compshopinventory.exceptions.InvalidDataException;
import com.compshopinventory.exceptions.InvalidTypeException;

import java.util.Objects;

public record Storage(String storageType, String formFactor, int capacityGB, boolean isNVMe, int tbwrating) implements Category {
    public Storage {
        Objects.requireNonNull(formFactor, "Form factor cannot be null.");
        Objects.requireNonNull(storageType, "Storage type cannot be null.");
        storageType = storageType.trim().toUpperCase();
        formFactor = formFactor.trim().toUpperCase();

        if (storageType.isBlank()) {
            throw new InvalidDataException("Storage type is required.");
        }

        if (!ShopConstants.VALID_STORAGE_TYPES.contains(storageType)) {
            throw new InvalidDataException("Invalid storage type provided. Valid storage types: " + ShopConstants.VALID_STORAGE_TYPES);
        }

        if (storageType.equals("NVME SSD") && !isNVMe) {
            throw new InvalidTypeException("NVMe SSDs type must have isNVMe set to true.");
        }

        if (storageType.equals("HDD") && isNVMe) {
            throw new InvalidTypeException("HDDs CANNOT be SSDs.");
        }

        if (formFactor.isBlank()) {
            throw new InvalidDataException("Form factor is required.");
        }

        if (!ShopConstants.VALID_FORM_FACTORS.contains(formFactor)) {
            throw new InvalidDataException("Invalid form factor. Valid form factors: " + ShopConstants.VALID_FORM_FACTORS);
        }

        if (!ShopConstants.VALID_STORAGE_CAPACITIES.contains(capacityGB)) {
            throw new InvalidDataException("Invalid storage capacity. Valid storage capacities: " + ShopConstants.VALID_STORAGE_CAPACITIES);
        }

        if (tbwrating <= 0) {
            throw new InvalidDataException("Rating must only be positive.");
        }
    }
}
