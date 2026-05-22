package app.entities;

public class Order {

    private int orderId;
    private int userId;
    private int materialId;

    public Order(int orderId, int userId, int materialId) {
        this.orderId = orderId;
        this.userId = userId;
        this.materialId = materialId;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", userId=" + userId +
                ", materialId=" + materialId +
                '}';
    }

    public int getOrderId() {
        return orderId;
    }

    public int getUserId() {
        return userId;
    }

    public int getMaterialId() {
        return materialId;
    }
}
