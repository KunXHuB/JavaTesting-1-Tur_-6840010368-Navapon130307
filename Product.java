public class Product {
    public String name;
    public double price;
    public int list;

    public Product(int list, String name, double price) {
        this.list = list;
        this.name = name;
        this.price = price;
    }

    public void displayinfo() {
        System.out.println("Menu "+list+": ");
        System.out.println(name + " (" + (int)price + " บาท)");
    }

    public void setDetails(double price, String name) {
        this.price = price;
        this.name = name;
    }
}