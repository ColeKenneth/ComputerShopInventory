package com.compshopinventory.service;

import com.compshopinventory.constants.ShopConstants;
import com.compshopinventory.engine.PolicyEngine;
import com.compshopinventory.models.HardwareProduct;
import com.compshopinventory.models.InventoryItem;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public class InventoryService {
    private final PolicyEngine policyEngine = new PolicyEngine();

    public List<InventoryItem> getHighMaintenanceItems(List<InventoryItem> items) {
        return items.stream()
                .filter(item -> policyEngine.requireSpecialHandling(item.product()))
                .toList();
    }

    public void printWarrantyReport(InventoryItem item) {
        int years = policyEngine.calculateWarranty(item.product().category());
        System.out.printf("Product: %s | Warranty: %d months%n", item.product().brand(), years);
    }

    public BigDecimal calculateTotalAssetValue(List<InventoryItem> items) {
        return items.stream()
                .map(item -> item.product().basePrice().multiply(BigDecimal.valueOf(item.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<InventoryItem> getCriticalStockAlert(List<InventoryItem> items, int minThreshold) {
        return items.stream()
                .filter(item -> item.quantity() < minThreshold)
                .sorted(Comparator.comparing(InventoryItem::lastRestocked))
                .toList();
    }

    public Map<String, List<InventoryItem>> groupByBrand(List<InventoryItem> items) {
        return items.stream()
                .collect(Collectors.groupingBy(item -> item.product().brand()));
    }

    public Optional<InventoryItem> getItemWithHighestValue(List<InventoryItem> items) {
        return items.stream()
                .max(Comparator.comparing(item -> item.product().basePrice().multiply(BigDecimal.valueOf(item.quantity()))));
    }

    public BigDecimal calculatePriceWithVAT(HardwareProduct product) {
        return product.basePrice()
                .multiply(BigDecimal.ONE.add(ShopConstants.VAT))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
