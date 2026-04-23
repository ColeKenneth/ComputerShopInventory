package com.compshopinventory.engine;

import com.compshopinventory.contracts.*;
import com.compshopinventory.exceptions.InvalidArgumentException;
import com.compshopinventory.models.HardwareProduct;

public class PolicyEngine {
    public int calculateWarranty(Category category) {
        return switch(category) {
            case null -> throw new InvalidArgumentException("Category cannot be null.");
            case CPU c -> c.isUnlocked() ? 12 : 36;
            case GPU g -> g.vramGB() > 12  ? 48 : 24;
            case RAM r -> 120;
            case Storage s -> s.isNVMe() ? 60 : 36;
        };
    }

    public boolean requireSpecialHandling(HardwareProduct product) {
        return product.tdpWatts() > 125 || switch (product.category()) {
            case null -> throw new InvalidArgumentException("Category cannot be null.");
            case GPU g -> g.lengthMm() > 300;
            case CPU _, RAM _, Storage _ -> false;
        };
    }
}
