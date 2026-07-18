import java.util.Scanner;
class FoodItem{
    int itemid;
    String itemName;
    double itemprice;
    static String cafname = "ucampus";
    static double charge = 10.0;
    static int totalitems = 0;
    void addFoodItem(int id, String name, double price){
        itemid = id;
        itemName = name;
        itemprice =  price;
        totalitems++;
    }
    double calculateFinalPrice(){
        return itemprice + (itemprice *  charge/ 100);
    }
    void displayItemDetails(){
        System.out.println(itemid);
        System.out.println(itemName);
        System.out.println(itemprice);
        System.out.println(calculateFinalPrice());
    }
    static void changeCharge(double newCharge){
        charge = newCharge;
    }
    static void detail(){
        System.out.println(cafname);
        System.out.println(charge);
        System.out.println(totalitems);
    }

}
public class ucam {
    public static void main(String[] args) {
        
    
    FoodItem item1 = new FoodItem();
    item1.addFoodItem(101, "Veg Sandwich", 80);
    FoodItem.detail();
    item1.displayItemDetails();
    FoodItem.changeCharge(15);
    System.out.println("After Updating Service Charge"); 
    item1.displayItemDetails();
    }
}
