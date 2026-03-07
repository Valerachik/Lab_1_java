package WebPrograming2Course;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class Customer {
    public String name;
    public String surname;
    public String phone;
    public Queue <Pizza> pizza;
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
    public void Info(){
        System.out.println("Name: "+name+"Surname: "+surname+"Phone number: "+phone);
    }
    public void Delete(){
        this.name = null;
        this.surname = null;
        this.phone = null;
    }
}
