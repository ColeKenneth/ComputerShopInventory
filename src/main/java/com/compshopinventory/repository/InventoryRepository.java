package com.compshopinventory.repository;

import com.compshopinventory.exceptions.ItemAlreadyExistsException;
import com.compshopinventory.exceptions.ItemNotFoundException;
import com.compshopinventory.models.InventoryItem;

import java.util.*;

public class InventoryRepository {
    private final HashMap<String, InventoryItem> inventory = new HashMap<>();
    private int nextId = 1;

    public void save(InventoryItem item) {
        boolean exists = inventory.values().stream()
                .anyMatch(i -> i.product().sku().equals(item.product().sku()));

        if (exists) {
            throw new ItemAlreadyExistsException("Item already exists in the repository.");
        }

        String id = String.valueOf(nextId++);
        inventory.put(id, item);
    }

    public Optional<InventoryItem> findById(String id) {
        return Optional.ofNullable(inventory.get(id));
    }

    public Optional<InventoryItem> findBySKU(String sku) {
        return inventory.values().stream()
                .filter(i -> i.product().sku().equals(sku))
                .findFirst();
    }

    public List<InventoryItem> findByCategory(Class<?> categoryType) {
        return inventory.values().stream()
                .filter(i -> categoryType.isInstance(i.product().category()))
                .toList();
    }

    public List<InventoryItem> findAll() {
        return new ArrayList<>(inventory.values());
    }

    public void update(String id, InventoryItem newItem) {
        if (inventory.containsKey(id)) {
            inventory.put(id, newItem);
        } else {
            throw new ItemNotFoundException("Item not found: " + newItem);
        }
    }
    public void delete(String id) {
        if (!inventory.containsKey(id)) {
            throw new ItemNotFoundException("Item not found with an id of: " + id);
        }
        inventory.remove(id);
    }

    public boolean exists(String id) {
        return inventory.containsKey(id);
    }

    public int count() {
        return inventory.size();
    }
}
