package WebPrograming2Course;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public class Pizzeria {
    private String name;
    private Hashtable <Integer, Pizza> Menu;
    private final Queue<Pizza> Order = new LinkedList<>();
    private final Queue<Pizza> OrderDelivering = new LinkedList<>();;
    private int PizzaCount = 0;
    private int OrderNumber = 0;

    public String getName() {
        return name;
    }
    public Hashtable<Integer, Pizza> getMenu() {
        return Menu;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setMenu(Hashtable <Integer, Pizza> Menu) {
        this.Menu = Menu;
    }

    public Pizzeria(String name, Hashtable <Integer, Pizza> Menu){
        this.name = name;
        this.Menu = Menu;
    }

    public void GettingOrder(Queue<Pizza> PizzaOrder){
        if(!PizzaOrder.isEmpty()) {
            if (UpdateStorage(PizzaOrder)) {
                Order.addAll(PizzaOrder);
                PizzaCount += PizzaOrder.size();
                OrderNumber++;
                System.out.println("Order №" + OrderNumber + " contains");
                for (Pizza pizza : Order) {
                    System.out.println(pizza + " ");
                }
                System.out.println("Is been added to queue");
                CookingOrder();
            }
        }
        else {
            System.out.println("There no pizza in you`re order");
        }
    }

    public boolean UpdateStorage(Queue<Pizza> PizzaOrder){
        if(PizzaOrder!=null && !PizzaOrder.isEmpty()) {
            int[] CheckIngredientsAmount = Pizza.IngredientsAmount.clone();
            for (Pizza pizza : PizzaOrder) {
                for (String ing : pizza.getIngredients()) {
                    for (int v = 1; v < Pizza.Ingredients.size() + 1; v++) {
                        if (Objects.equals(ing, Pizza.Ingredients.get(v))) {
                            if (CheckIngredientsAmount[v - 1] == 0) {
                                System.out.println("Not enough ingredients!");
                                return false;
                            } else {
                                CheckIngredientsAmount[v - 1] -= 1;
                            }
                        }
                    }
                }
            }
            Pizza.IngredientsAmount = CheckIngredientsAmount.clone();
            return true;
        }
        else {
            System.out.println("No pizza in order!");
            return false;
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

    public String PizzeriaInfo(){
        StringBuilder Menu = new StringBuilder();
        for (Integer id : Pizza.Menu.keySet()) {
            Menu.append(id).append(". ").append(Pizza.Menu.get(id)).append("\n");
        }
        return name + ": \n" + "Amount of pizza was made: " + PizzaCount +"\nMenu \n"+ Menu;
    }
}
