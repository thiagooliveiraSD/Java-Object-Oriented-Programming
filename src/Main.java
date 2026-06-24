
public class Main {
    public static void main (String[] args){

        Inventory inventory = new Inventory();

        Weapon Katana = new Weapon("Sword", 2, "Katana", 1000);
        Fruit Fuji = new Fruit("Apple",20, "Fuji");

        inventory.addItem(Katana);
        inventory.addItem(Fuji);

        inventory.displayInventory();
    }
}
