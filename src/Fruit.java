public class Fruit extends Item {

    public Fruit(String name, int quantity, String type){
        super(name, quantity, type);
    }

    @Override
    public String toString(){
        return "Fruit: " + getName() + ", Quantity: " + getQuantity() + ", Type: " + getType();
    }

}
