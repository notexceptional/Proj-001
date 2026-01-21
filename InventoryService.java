package inventory;

import util.FileUtil;

public class InventoryService {

    public void addItem(String name, int quantity) {
        FileUtil.write("inventory.txt", name + "," + quantity);
        System.out.println("Item added");
    }

    public void viewInventory() {
        for (String line : FileUtil.read("inventory.txt")) {
            System.out.println(line);
        }
    }
}
