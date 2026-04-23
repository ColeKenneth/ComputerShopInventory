package com.compshopinventory.constants;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

public final class ShopConstants {
    public static final String CURRENCY_CODE = "PHP";
    public static final BigDecimal VAT = new BigDecimal("0.12");

    public static final int MIN_WATTAGE = 5;
    public static final int MAX_GPU_LENGTH_MM = 500;

    public static final Set<String> VALID_SOCKETS = Set.of("LGA1700", "LGA1200", "AM4", "AM5", "TR4");
    public static final Set<String> VALID_DDR_TYPES = Set.of("DDR3", "DDR4", "DDR5");
    public static final Set<Integer> VALID_MODULE_COUNTS = Set.of(1, 2, 4);
    public static final Set<Integer> VALID_RAM_CAPACITIES = Set.of(4, 8, 16, 32, 64, 128, 192, 256);
    public static final Set<String> VALID_PCIE_GENS = Set.of("PCIE3", "PCIE4", "PCIE5");
    public static final Set<String> VALID_STORAGE_TYPES = Set.of("SATA SSD", "NVME SSD", "HDD");
    public static final Set<Integer> VALID_POWER_PINS = Set.of(6, 8, 12, 16);
    public static final Set<String> VALID_FORM_FACTORS = Set.of("2.5", "3.5", "M.2", "U.2");
    public static final Set<Integer> VALID_STORAGE_CAPACITIES = Set.of(120, 240, 256, 480, 512, 960, 1024, 2048, 4096);

    public static final Pattern SKU_FORMAT = Pattern.compile("^[A-Z]{2,4}-[A-Z]{3,8}-[A-Z0-9-]{3,15}$");
    public static final String SKU_HINT = "SAMPLE FORMAT: CPU-INTEL-12900K";
    public static final NumberFormat CURRENCY_FORMAT = NumberFormat.getCurrencyInstance(Locale.of("en", "PH"));

    private ShopConstants(){}
}
