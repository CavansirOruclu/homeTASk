public class Warehouse {
    private int productCount;

    public Warehouse(int initialCount) {
        this.productCount = initialCount;
    }

    public void addProduct() {
        productCount++;
    }

    public void removeProduct() {
        productCount--;
    }

    public int getProductCount() {
        return productCount;
    }
}
