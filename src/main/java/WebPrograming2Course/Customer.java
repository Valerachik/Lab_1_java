package WebPrograming2Course;
import java.util.*;


public class Customer {
    private String name;
    private String surname;
    private String phone;
    private Queue <Pizza> pizza;

    public void setName(String name){
        this.name = name;
    }
    public void setSurname(String surname){
        this.surname = surname;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }

    public String getName(){
        return name;
    }
    public String getSurname(){
        return surname;
    }
    public String getPhone(){
        return phone;
    }

    public Customer(String name, String surname, String phone){
        this.name = name;
        this.surname = surname;
        this.phone = phone;
    }

    public Queue<Pizza> OrderPizza(Hashtable<Integer, Pizza> Menu){
        pizza = new LinkedList<>();
        if(Menu!=null) {
            Random random = new Random();
            int PizzaAmount = random.nextInt(1, 4);
            for (int i = 0; i < PizzaAmount; i++) {
                int order = random.nextInt(1, Menu.size() + 1);
                pizza.add(Menu.get(order));
                System.out.println("I`ll order " + Menu.get(order));
            }
            return pizza;
        }
        else{
            System.out.println("You have no pizza in Menu!");
            return pizza = null;
        }
    }

    public Queue<Pizza> OrderCustomPizza(){
        pizza = new LinkedList<>();
        Random random = new Random();
        int PizzaAmount = random.nextInt(1,4);
        for(int i = 0; i < PizzaAmount; i++) {
            ArrayList<String> ingredients = new ArrayList<>();
            int IngredientAmount = random.nextInt(1, 6);
            ingredients.add(Pizza.Ingredients.get(1));
            for (int j = 0; j < IngredientAmount; j++) {
                int ingredient = random.nextInt(2, 23);
                ingredients.add(Pizza.Ingredients.get(ingredient));
            }
            Pizza CustomPizza = new Pizza("Custom Pizza",new ArrayList<>(ingredients));
            pizza.add(CustomPizza);
            System.out.print("I`ll order " + CustomPizza.getName()+(i+1));
            System.out.println(" With: ");
            for(String ing: ingredients){
                System.out.println(ing);
            }
        }
        return pizza;
    }

    @Override
    public String toString(){
        return name + " "+surname+" " + phone;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(name, customer.name) && Objects.equals(surname, customer.surname) && Objects.equals(phone, customer.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, phone);
    }
}
