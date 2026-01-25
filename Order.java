public class Order {
    public String name;
    double tempTotal = 0;

    public void title(String t) {
        System.out.println(">>" + t);
    }

    public void TotalNoVAT(int Quantity, double price) {
        double total = Quantity * price;
        tempTotal = total;
        System.out.println(" ราคาอาหาร: " + total);
    }

    public double TotalVAT() {
        double vat = (tempTotal * 7) / 100;
        double net = tempTotal + vat;
        System.out.println(" ราคาสุทธิ (รวมภาษี7%): " + net);
        return net;
    }

    public double order2_discount(int Quantity, double price, double discount) {
        double total = Quantity * price;
        double tax = (total * 7) / 100;
        double price_with_tax = total + tax;
        double final_price = price_with_tax - discount;
        System.out.println(" ราคาสุทธิ (รวมภาษี 7% - ส่วนลด " + (int) discount + "): " + final_price);
        return final_price;
    }

    public void order1(int n, String t) {}
    public void order2(int n, String t) {}

    public static void main(String[] args) {
        System.out.println("=== ร้านอาหารของคนอีสาน ===");

        Product f1 = new Product(1, "กะเพราหมูกรอบเพิ่มไข่ดาว", 70);
        Product f2 = new Product(2, "น้ำบิ๊กโคล่า", 20);

        System.out.println("---เมนูอาหาร---");
        f1.displayinfo();
        f2.displayinfo();
        System.out.println("--------------------");

        Order myOrder = new Order();
        DailyReport today = new DailyReport();

        System.out.println("--- บริการ ---");

        myOrder.title("โต๊ะ1: ออเดอร์ที่ 3 กะเพรา");
        myOrder.TotalNoVAT(3, f1.price);
        double bill1 = myOrder.TotalVAT();
        today.Sales = today.Sales + bill1;

        System.out.println();

        myOrder.title("โต๊ะ2: ออเดอร์ที่ 8 น้ำบิ๊กโคล่า");
        double bill2 = myOrder.order2_discount(8, f2.price,20);
        today.Sales = today.Sales + bill2;

        System.out.println("--- ปิดร้านแล้วงับเตง ---");
        today.TotalSales();
        }
}