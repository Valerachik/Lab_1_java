package WebPrograming2Course;
import java.util.*;

public class Main {
    public static Pizzeria PizzaOne = new Pizzeria("PizzaOne", Pizza.Menu);
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Pizza.Storage();
        MenuCreator();
        String StartWord;
        String pizza;
        int amount;
        Queue<Pizza> OrderPizza = new LinkedList<> ();
        while(true) {
            RandomEvent();
            System.out.println("Do you want to start?");
            StartWord = scanner.nextLine();
            if(Objects.equals(StartWord.toLowerCase().replace(" ", ""), "yes")) {
                System.out.println("Good afternoon! How much pizza do you what to order?");
                amount = scanner.nextInt();
                scanner.nextLine();
                for (int i = 0; i < amount; i++) {
                    System.out.println("What pizza do you what to order?");
                    Pizza.PrintMenu();
                    pizza = scanner.nextLine();
                    switch (pizza.toLowerCase().replace(" ", "")) {
                        case "peperoni":
                            OrderPizza.add(Pizza.Menu.get(1));
                            break;
                        case "veggie":
                            OrderPizza.add(Pizza.Menu.get(2));
                            break;
                        case "meatlovers":
                            OrderPizza.add(Pizza.Menu.get(3));
                            break;
                        case "capricciosa":
                            OrderPizza.add(Pizza.Menu.get(4));
                            break;
                        case "quattroformaggi":
                            OrderPizza.add(Pizza.Menu.get(5));
                            break;
                        case "margherita":
                            OrderPizza.add(Pizza.Menu.get(6));
                            break;
                        case "bbqchickenni":
                            OrderPizza.add(Pizza.Menu.get(7));
                            break;
                    }
                }
                PizzaOne.GettingOrder(OrderPizza);
                OrderPizza.clear();
            }
            else{
                break;
            }
        }
    }
    public static void RandomEvent(){
        Customer customer = new Customer("Valera", "Ditrikh", "+380975648790");
        Customer customer2 = new Customer("Evelin", "Ryabokon", "+380975646432");
        Customer customer3 = new Customer("Sofia", "Podkaura", "+380975124790");
        Random random = new Random();
        int RandomEvent = random.nextInt(0,2);
        if(RandomEvent == 1){
                int RandomCustomer = random.nextInt(1,4);
                int RandomOrder = random.nextInt(1,3);
                switch(RandomOrder){
                    case 1:
                        switch(RandomCustomer){
                            case 1:
                                PizzaOne.GettingOrder(customer.OrderPizza(Pizza.Menu));
                                break;
                            case 2:
                                PizzaOne.GettingOrder(customer2.OrderPizza(Pizza.Menu));
                                break;
                            case 3:
                                PizzaOne.GettingOrder(customer3.OrderPizza(Pizza.Menu));
                                break;
                        }
                        break;
                    case 2:
                        switch(RandomCustomer){
                            case 1:
                                PizzaOne.GettingOrder(customer.OrderCustomPizza());
                                break;
                            case 2:
                                PizzaOne.GettingOrder(customer2.OrderCustomPizza());
                                break;
                            case 3:
                                PizzaOne.GettingOrder(customer3.OrderCustomPizza());
                                break;
                        }
                        break;
                }
        }
    }
    public static void MenuCreator(){
        Pizza.Peperoni();
        Pizza.Veggie();
        Pizza.MeatLovers();
        Pizza.Capricciosa();
        Pizza.QuattroFormaggi();
        Pizza.Margherita();
        Pizza.BBQChickenni();
        Pizza.Menu.put(1, Pizza.Peperoni);
        Pizza.Menu.put(2, Pizza.Veggie );
        Pizza.Menu.put(3, Pizza.MeatLovers);
        Pizza.Menu.put(4, Pizza.Capricciosa);
        Pizza.Menu.put(5, Pizza.QuattroFormaggi);
        Pizza.Menu.put(6, Pizza.Margherita);
        Pizza.Menu.put(7, Pizza.BBQChicken);
    }

}