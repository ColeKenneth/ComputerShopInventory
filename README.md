# Computer Shop Inventory System

A Java 21 console application for managing computer shop inventory,
demonstrating **Data-Oriented Programming (DOP)** concepts including
records, sealed interfaces, enums, Optional, Stream API, and a
policy engine for business rules.

---

## Features

- Add and manage hardware inventory (CPU, GPU, RAM, Storage)
- Find items by ID, SKU, or category
- Update and delete inventory items
- Policy engine for warranty calculation and handling rules
- Stream-based analytics (total asset value, critical stock alerts, grouping)
- VAT calculation per product
- Highest value item detection

---

## Java Concepts Applied

| Concept                     | Usage                                                     |
|-----------------------------|-----------------------------------------------------------|
| `record`                    | `HardwareProduct`, `InventoryItem`, category specs        |
| `sealed interface`          | `Category` — restricts to CPU, GPU, RAM, Storage          |
| Pattern matching (`switch`) | `PolicyEngine` — warranty + handling rules                |
| `Optional`                  | `findById()`, `findBySKU()`, `findByCategory()`           |
| Stream API                  | Analytics, filtering, grouping, reducing                  |
| `Collectors.groupingBy`     | Group inventory by brand                                  |
| `Set.of()`                  | Immutable validation constants                            |
| `BigDecimal`                | Precise price and VAT calculations                        |
| Custom Exceptions           | `ShopException` as base hierarchy + 7 specific exceptions |

---

## Architecture

```
com.compshopinventory

├── constants
│   └── ShopConstants.java       # Centralized constants + validation sets
├── contracts
│   ├── Category.java            # Sealed interface
│   ├── CPU.java                 # Record with socket + core validation
│   ├── GPU.java                 # Record with VRAM + PCIe validation
│   ├── RAM.java                 # Record with DDR + capacity validation
│   └── Storage.java             # Record with type + NVMe cross-validation
├── engine
│   └── PolicyEngine.java        # Warranty + special handling rules
├── exceptions
│   ├── ShopException.java           # Base exception
│   ├── InvalidDataException.java    # Blank/null/invalid values
│   ├── InvalidFormatException.java  # Format/regex violations
│   ├── InvalidTypeException.java    # Type mismatch (e.g. HDD as NVMe)
│   ├── InvalidAmountException.java  # Quantity/amount violations
│   ├── InvalidArgumentException.java # Invalid arguments
│   ├── ItemNotFoundException.java   # Item not found in repository
│   └── ItemAlreadyExistsException.java # Duplicate SKU
├── models
│   ├── HardwareProduct.java     # Record — SKU, brand, price, TDP
│   └── InventoryItem.java       # Record — product, quantity, location
├── repository
│   └── InventoryRepository.java # HashMap storage + Stream queries
├── service
│   ├── InventoryService.java    # Business logic + Stream analytics
│   └── InventoryMenu.java       # Console UI + user interaction
└── Main.java
```

---

## How to Run

```bash
# Clone the repository
git clone https://github.com/yourusername/computer-shop-inventory.git

# Open in IntelliJ IDEA or any Java IDE
# Run Main.java
# Requires Java 21+
```

---

## Sample Test Data

**CPU:**
```
SKU: CPU-INTEL-13900K | Brand: Intel | Socket: LGA1700
Cores: 24 | Base Clock: 3.0GHz | Unlocked: true
```

**GPU:**
```
SKU: GPU-NVIDIA-4090 | Brand: NVIDIA | VRAM: 24GB
PCIe: PCIE4 | Length: 336mm | Power Pins: 16
```

**RAM:**
```
SKU: RAM-CORSAIR-32DDR5 | Brand: Corsair
DDR5 | 5600MT/s | 2 modules | 32GB total
```

**Storage:**
```
SKU: SSD-SAMSUNG-980PRO | Brand: Samsung
NVMe SSD | M.2 | 1024GB | TBW: 600
```

---

## Analytics Features

```
Total Asset Value     →  ₱765,500.00 (test data)
VAT Calculation       →  12% applied via BigDecimal
Critical Stock Alert  →  filter by minimum threshold
Group by Brand        →  Collectors.groupingBy()
Highest Value Item    →  Stream max() + Comparator
Warranty Report       →  PolicyEngine pattern matching
```

---

## Learning Context

Third project in a self-study Java journey mastering
Data-Oriented Programming.

**Roadmap:**
```
✅ Java Fundamentals
✅ Object-Oriented Programming
✅ Defensive Programming (Exceptions)
✅ Data-Oriented Programming
   ✅ Smart Home Tracking System
   ✅ Banking System
   ✅ Computer Shop Inventory System
⬜ Functional Programming
⬜ Virtual Threads
⬜ Spring Boot
```

---

## Author

**Cole Kenneth B. Silva**  
BSIT Student, 3rd year | Self-taught Java Developer  
GitHub: [@ColeKenneth](https://github.com/ColeKenneth)