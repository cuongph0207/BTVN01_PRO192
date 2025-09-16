public class Product {
    public String name, id;
    public int price, discount;

    public Product(String name, String id, int price, int discount) {
        this.name = name;
        this.id = id;
        this.price = price;
        this.discount = discount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }
    
    public int getFinalPrice(){
        int finalPrice;
        return finalPrice = price - (price * discount / 100);
    }
    
    public void storeInfo(){
        System.out.println("Cửa hàng FunnyCode – FPT University");
    }
}
