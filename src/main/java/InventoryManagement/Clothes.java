package InventoryManagement;

public class Clothes extends Item{

    char size;
    String color;

    public Clothes(int id, String name, int price, int quantity, char size, String color) {
        super(id, name, price, quantity);
        this.size = size;
        this.color = color;
    }

    public char getSize() {
        return size;
    }

    public void setSize(char size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
