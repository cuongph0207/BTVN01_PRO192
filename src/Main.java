
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name");
        String name1 = sc.nextLine();
        System.out.println("Enter Id");
        String id1 = sc.nextLine();
        System.out.println("Enter price");
        int price1 = Integer.parseInt(sc.nextLine());
        System.out.println("Enter discount");
        int discount1 = Integer.parseInt(sc.nextLine());
        Product product1 = new Product(name1, id1, price1, discount1);
        System.out.println(product1.getFinalPrice());
        product1.storeInfo();
    }
    
}
