package newpharmapro;  
    // Class Medicine
class Medicine {
    private String name;
    private String manufacturer;
    private double price;
    private int stock;
           
    public Medicine(String name, String manufacturer, double price, int stock) {
        this.name = name;  
        this.manufacturer = manufacturer;
        this.price = price;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }
  public void setName(String name) {
        this.name = name;
    }
    public String getManufacturer() {
        return manufacturer;
    }
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
    public double getPrice() {
        return price;
    }   
    public void setPrice(double price) {
        this.price = price;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    @Override
    public String toString() {
        return "Medicine: " + name + ", Manufacturer: " + manufacturer + ", Price: $" + price + ", Stock: " + stock;
    }
}

