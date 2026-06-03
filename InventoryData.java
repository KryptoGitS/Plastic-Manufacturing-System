import java.util.ArrayList;
import java.util.List;

public class InventoryData {

    public static class RawMaterial {
        public String name;
        public int quantity;

        public RawMaterial(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }
    }

    public static class FinishedProduct {
        public String size;
        public int quantity;

        public FinishedProduct(String size, int quantity) {
            this.size = size;
            this.quantity = quantity;
        }
    }

    private static List<RawMaterial> rawMaterials = new ArrayList<>();
    private static List<FinishedProduct> finishedProducts = new ArrayList<>();

    // Allowed raw material names
    private static final String PETROLEUM = "Petroleum Hydrocarbons";
    private static final String ADDITIVES = "Additives";

    // Raw Material methods
    public static List<RawMaterial> getRawMaterials() {
        return rawMaterials;
    }

    public static boolean isValidRawMaterialName(String name) {
        return PETROLEUM.equalsIgnoreCase(name) || ADDITIVES.equalsIgnoreCase(name);
    }

    public static boolean addRawMaterial(String name, int quantity) {
        if (!isValidRawMaterialName(name)) {
            // Invalid raw material name, reject
            return false;
        }

        for (RawMaterial rm : rawMaterials) {
            if (rm.name.equalsIgnoreCase(name)) {
                rm.quantity += quantity;
                return true;
            }
        }
        rawMaterials.add(new RawMaterial(name, quantity));
        return true;
    }

    public static void updateRawMaterial(String name, int quantity) {
        for (RawMaterial rm : rawMaterials) {
            if (rm.name.equalsIgnoreCase(name)) {
                rm.quantity = quantity;
                return;
            }
        }
    }

    public static void deleteRawMaterial(String name) {
        rawMaterials.removeIf(rm -> rm.name.equalsIgnoreCase(name));
    }

    // Finished Product methods
    public static List<FinishedProduct> getFinishedProducts() {
        return finishedProducts;
    }

    public static void addFinishedProduct(String size, int quantity) {
        for (FinishedProduct fp : finishedProducts) {
            if (fp.size.equalsIgnoreCase(size)) {
                fp.quantity += quantity;
                return;
            }
        }
        finishedProducts.add(new FinishedProduct(size, quantity));
    }

    public static void updateFinishedProduct(String size, int quantity) {
        for (FinishedProduct fp : finishedProducts) {
            if (fp.size.equalsIgnoreCase(size)) {
                fp.quantity = quantity;
                return;
            }
        }
        finishedProducts.add(new FinishedProduct(size, quantity));
    }

    public static void deleteFinishedProduct(String size) {
        finishedProducts.removeIf(fp -> fp.size.equalsIgnoreCase(size));
    }

    // Use raw materials (1 kg Petroleum + 1 kg Additives per bottle)
    public static boolean useRawMaterials(int quantity) {
        // Calculate required kg per raw material
        int requiredPetroleum = quantity;
        int requiredAdditives = quantity;

        RawMaterial petroleum = null;
        RawMaterial additives = null;

        for (RawMaterial rm : rawMaterials) {
            if (rm.name.equalsIgnoreCase(PETROLEUM)) {
                petroleum = rm;
            } else if (rm.name.equalsIgnoreCase(ADDITIVES)) {
                additives = rm;
            }
        }

        // Check if both materials are available with required quantity
        if (petroleum == null || additives == null) return false;
        if (petroleum.quantity < requiredPetroleum || additives.quantity < requiredAdditives) return false;

        // Deduct quantities
        petroleum.quantity -= requiredPetroleum;
        additives.quantity -= requiredAdditives;

        // Remove if quantity hits zero
        rawMaterials.removeIf(rm -> rm.quantity == 0);

        return true;
    }
}
