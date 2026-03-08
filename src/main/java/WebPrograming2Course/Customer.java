package WebPrograming2Course;
import java.util.*;

public class Customer {
    private String name;
    private String surname;
    private String phone;
    private Queue <Pizza> pizza;

    public Customer(String name, String surname, String phone){
        this.name = name;
        this.surname = surname;
        this.phone = phone;
    }

    public Queue<Pizza> OrderPizza(Hashtable<Integer, Pizza> Menu){
        pizza = new LinkedList<>();
        Random random = new Random();
        int PizzaAmount = random.nextInt(1,4);
        for (int i = 0; i < PizzaAmount; i++) {
            int order = random.nextInt(1, Menu.size() + 1);
            pizza.add(Menu.get(order));
            System.out.println("I`ll order " + Menu.get(order));
        }
        return pizza;
    }

    public Queue<Pizza> OrderCustomPizza(){
        ArrayList<String> ingredients = new ArrayList<>();
        pizza = new LinkedList<>();
        Random random = new Random();
        int PizzaAmount = random.nextInt(1,4);
        for(int i = 0; i < PizzaAmount; i++) {
            int IngredientAmount = random.nextInt(1, 6);
            ingredients.add(Pizza.Ingredients.get(1));
            for (int j = 0; j < IngredientAmount; j++) {
                int ingredient = random.nextInt(2, 23);
                ingredients.add(Pizza.Ingredients.get(ingredient));
            }
            Pizza CustomPizza = new Pizza("Custom Pizza",new ArrayList<>(ingredients));
            pizza.add(CustomPizza);
            System.out.print("I`ll order " + CustomPizza.name+(i+1));
            System.out.println(" With: ");
            for(String ing: ingredients){
                System.out.println(ing);
            }
        }
        return pizza;
    }

    public void Info(){
        System.out.println("Name: "+name+"Surname: "+surname+"Phone number: "+phone);
    }

    public void Delete(){
        this.name = null;
        this.surname = null;
        this.phone = null;
    }
}
