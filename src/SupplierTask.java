public class SupplierTask implements Runnable {
    private Warehouse warehouse;
    private int productsToSupply;

    public SupplierTask(Warehouse warehouse, int productsToSupply) {
        this.warehouse = warehouse;
        this.productsToSupply = productsToSupply;
    }

    @Override
    public void run() {
        for (int i = 0; i < productsToSupply; i++) {
            warehouse.addProduct();
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
