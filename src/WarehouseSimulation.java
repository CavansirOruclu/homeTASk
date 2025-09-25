public class WarehouseSimulation {
    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse(500);
        SupplierTask supplierTask = new SupplierTask(warehouse, 1000);
        OrderProcessingTask orderTask = new OrderProcessingTask(warehouse, 1000);

        Thread supplierThread = new Thread(supplierTask);
        Thread orderThread = new Thread(orderTask);

        supplierThread.start();
        orderThread.start();

        try {
            supplierThread.join();
            orderThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(warehouse.getProductCount());
    }
}

