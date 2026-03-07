package WebPrograming2Course;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

public class Pizzeria {
    public String name;
    public Hashtable <Integer, Pizza> Menu;
    public Queue<Pizza> Order = new LinkedList<>();;
    public Queue<Pizza> OrderDelivering = new LinkedList<>();;
    public int PizzaCount = 0;
    //public long DeliverTime = 5000;
    public int OrderNumber = 0;
    public Pizzeria(String name, Hashtable <Integer, Pizza> Menu){
        this.name = name;
        this.Menu = Menu;
    }
    public void GettingOrder(Queue<Pizza> PizzaOrder){
        Order.addAll(PizzaOrder);
        PizzaCount += PizzaOrder.size();
        OrderNumber++;
        System.out.println("Order №"+OrderNumber+" contains");
        for (Pizza pizza: Order){
            System.out.print(pizza+" ");
        }
        System.out.println("Is been added to queue");
        CookingOrder();
    }
    private void CookingOrder(){
        System.out.println("Order №" + OrderNumber + " cooking...");
        OrderDelivering.addAll(Order);
        System.out.println("Order №" + OrderNumber + " is ready to be delivered!");
        DeliverOrder();
    }
    private void DeliverOrder(){
        System.out.println("Order№"+OrderNumber+" is delivering...");
        System.out.println("Order№"+OrderNumber+" is delivered! Have a nice day");
    }
}
