package app.entities;

public class Material {

    private int materialId;
    private String name;
    private int width;
    private int height;
    private int price;

    public Material(int materialId, String name, int width, int height, int price) {
        this.materialId = materialId;
        this.name = name;
        this.width = width;
        this.height = height;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Material{" +
                "materialId=" + materialId +
                ", name='" + name + '\'' +
                ", width=" + width +
                ", height=" + height +
                ", price=" + price +
                '}';
    }

    public int getMaterialId() {
        return materialId;
    }

    public String getName() {
        return name;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getPrice() {
        return price;
    }
}
