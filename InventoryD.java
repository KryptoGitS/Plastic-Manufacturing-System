import java.util.ArrayList;
import java.util.List;

public class InventoryD {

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

    // Raw Material methods
    public static List<RawMaterial> getRawMaterials() {
        return rawMaterials;
    }

    public static void addRawMaterial(String name, int quantity) {
        for (RawMaterial rm : rawMaterials) {
            if (rm.name.equalsIgnoreCase(name)) {
                rm.quantity += quantity;
                return;
            }
        }
        rawMaterials.add(new RawMaterial(name, quantity));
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

    // Use raw materials (1 kg per bottle)
    public static boolean useRawMaterials(int quantity) {
        int requiredKg = quantity; // 1 bottle = 1 kg raw material

        int totalAvailable = 0;
        for (RawMaterial rm : rawMaterials) {
            totalAvailable += rm.quantity;
        }

        if (totalAvailable < requiredKg) {
            return false; // Not enough raw materials
        }

        int remaining = requiredKg;
        for (RawMaterial rm : rawMaterials) {
            if (rm.quantity >= remaining) {
                rm.quantity -= remaining;
                break;
            } else {
                remaining -= rm.quantity;
                rm.quantity = 0;
            }
        }

        // Remove raw materials with 0 quantity
        rawMaterials.removeIf(rm -> rm.quantity == 0);

        return true;
    }
}