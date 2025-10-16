package pattern;

class ProductPrototype implements Cloneable {
    private String name;

    public ProductPrototype(String name) { this.name = name; }

    public ProductPrototype clone() {
        try {
            return (ProductPrototype) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public void save() {
        SingletonDB.getInstance().save("Cloned Product: " + name);
    }
}

public class PrototypePatternDemo {
    public static void main(String[] args) {
        ProductPrototype base = new ProductPrototype("Sample Product");
        long start = System.nanoTime();

        for (int i = 0; i < 1000; i++) {
            ProductPrototype clone = base.clone();
            clone.save();
        }

        long end = System.nanoTime();
        System.out.println("Execution Time (Prototype Pattern): " + (end - start) / 1_000_000 + " ms");
    }
}
