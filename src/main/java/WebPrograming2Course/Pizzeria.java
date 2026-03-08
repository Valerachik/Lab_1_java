package WebPrograming2Course;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

public class Pizzeria {
    private final String name;
    private Hashtable <Integer, Pizza> Menu;
    private final Queue<Pizza> Order = new LinkedList<>();;
    private final Queue<Pizza> OrderDelivering = new LinkedList<>();;
    private int PizzaCount = 0;
    private int OrderNumber = 0;

    public Pizzeria(String name, Hashtable <Integer, Pizza> Menu){
        this.name = name;
        this.Menu = Menu;
    }

    public void GettingOrder(Queue<Pizza> PizzaOrder){
        if(!PizzaOrder.isEmpty()) {
            Order.addAll(PizzaOrder);
            PizzaCount += PizzaOrder.size();
            OrderNumber++;
            System.out.println("Order №" + OrderNumber + " contains");
            for (Pizza pizza : Order) {
                System.out.print(pizza + " ");
            }
            System.out.println("Is been added to queue");
            CookingOrder();
        }
        else{
            System.out.println("There no pizza in you`re order");
        }
    }

    private void CookingOrder(){
        System.out.println("Order №" + OrderNumber + " cooking...");
        OrderDelivering.addAll(Order);
        Order.clear();
        System.out.println("Order №" + OrderNumber + " is ready to be delivered!");
        DeliverOrder();
    }

    private void DeliverOrder(){
        System.out.println("Order№"+OrderNumber+" is delivering...");
        System.out.println("Order№"+OrderNumber+" is delivered! Have a nice day");
        OrderDelivering.clear();
    }

    public String getName() { //?????????????????????????????????????????????????????????????????????????????
        return name;
    }
}
