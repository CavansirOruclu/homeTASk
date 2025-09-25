public class OrderProcessingTask implements Runnable {
    private Warehouse warehouse;
    private int productsToProcess;

    public OrderProcessingTask(Warehouse warehouse, int productsToProcess) {
        this.warehouse = warehouse;
        this.productsToProcess = productsToProcess;
    }

    @Override
    public void run() {
        for (int i = 0; i < productsToProcess; i++) {
            warehouse.removeProduct();
            try {
                Thread.sleep(15);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

