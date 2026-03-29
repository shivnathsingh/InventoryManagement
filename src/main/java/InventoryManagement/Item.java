package InventoryManagement;



public class Item {

    int id;
    String name;
    int price;
    int quantity;
    public Item(int id, String name,int price, int quantity)
    {
        this.id=id;
        this.name=name;
        this.price=price;
        this.quantity =quantity;
    }
    public int compareTo(Item storeIteams)
    {
        return this.name.compareTo(storeIteams.name);
    }

    public String toString()
    {
        return id+" "+name+" "+price+" "+ quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
