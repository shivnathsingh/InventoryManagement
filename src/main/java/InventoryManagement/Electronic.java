package InventoryManagement;

public class Electronic extends Item{

    int warranty;
    String comapany;

    public Electronic(int id, String name, int price, int quantity, int warranty, String comapany) {
        super(id, name, price, quantity);
        this.warranty = warranty;
        this.comapany = comapany;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    public String getComapany() {
        return comapany;
    }

    public void setComapany(String comapany) {
        this.comapany = comapany;
    }
}
