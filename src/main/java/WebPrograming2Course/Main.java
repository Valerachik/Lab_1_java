package WebPrograming2Course;
import javax.xml.crypto.Data;
import java.util.*;

public class Main {
    public static Pizzeria PizzaOne = new Pizzeria("PizzaOne", Pizza.Menu);
    public static ArrayList<Customer> Customers = new ArrayList<>();
    public static int pizzaIndex = 8;
    public static Customer customer = new Customer("Valera", "Ditrikh", "+380975648790");
    public static Customer customer2 = new Customer("Evelin", "Ryabokon", "+380975646432");
    public static Customer customer3 = new Customer("Sofia", "Podkaura", "+380975124790");

    public static void main(String[] args) {
        Pizza.Storage();
        MenuCreator();
        Customers.add(customer);
        Customers.add(customer2);
        Customers.add(customer3);
        Menu();
    }

    public static void Menu(){
        Scanner scanner = new Scanner(System.in);
        int choose;
        while(true){
            System.out.println("Hello! Choose your option and lower write the number to choose it");
            System.out.println("1. Order pizza");
            System.out.println("2. Pizza Menu");
            System.out.println("3. Customers");
            System.out.println("4. Pizzeria info");
            System.out.println("5. Storage");
            System.out.println("6. Exit");
            try {
                choose = scanner.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.println("That's not a number!");
                scanner.nextLine();
                continue;
            }
            switch (choose){
                case 1:
                    OrderPizza();
                    break;
                case 2:
                    PizzaMenu();
                    break;
                case 3:
                    Customers();
                    break;
                case 4:
                    System.out.println(PizzaOne.PizzeriaInfo());
                    break;
                case 5:
                    System.out.println("Choose action with storage");
                    System.out.println("1. See storage info");
                    System.out.println("2. Restock storage");
                    int cho;
                    try {
                        cho = scanner.nextInt();
                    }
                    catch (InputMismatchException e) {
                        System.out.println("That's not a number!");
                        scanner.nextLine();
                        continue;
                    }
                    scanner.nextLine();
                    switch (cho){
                        case 1:
                            Pizza.StorageInfo();
                            break;
                        case 2:
                            Pizza.RestockStorage();
                            break;
                        default:
                            System.out.println("Try again");
                            break;
                    }
                    break;
                case 6:
                    DataManager.exportCustomers(Customers);
                    DataManager.exportMenu();
                    DataManager.exportPizzeria(PizzaOne);
                    DataManager.exportStorage();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Try again");
            }
        }
    }
    public static void OrderPizza(){
        Scanner scanner = new Scanner(System.in);
        RandomEvent();
        int pizza = 0;
        int amount;
        Queue<Pizza> OrderPizza = new LinkedList<> ();
        System.out.println("Good afternoon! How much pizza do you what to order?");
        try {
            amount = scanner.nextInt();
        }
         catch (InputMismatchException e) {
            System.out.println("That's not a number!");
            scanner.nextLine();
            return;
        }
        if(amount <= 40 && amount >0) {
            for (int i = 0; i < amount; i++) {
                System.out.println("What pizza do you what to order?");
                Pizza.PrintMenu();
                try {
                    pizza = scanner.nextInt();
                }
                catch (InputMismatchException e) {
                    System.out.println("That's not a number!");
                    scanner.nextLine();
                    return;
                }
                scanner.nextLine();
                if(Pizza.Menu.get(pizza)!=null) {
                    OrderPizza.add(PizzaOne.getMenu().get(pizza));
                }
                else{
                    System.out.println("There is no such pizza!");
                    return;
                }
            }
            PizzaOne.GettingOrder(OrderPizza);
            OrderPizza.clear();
        }else{
            System.out.println("Too many pizza! Pizzeria can`t made so much");
        }
    }

    public static void  PizzaMenu(){
        Scanner scanner = new Scanner(System.in);
        int choose;
        System.out.println("Choose action you want to do with a customer");
        System.out.println("1. See active Menu");
        System.out.println("2. Add new pizza");
        System.out.println("3. Delete pizza");
        System.out.println("4. Update pizza");
        System.out.println("5. Exit");
        try {
            choose = scanner.nextInt();
        }
         catch (InputMismatchException e) {
            System.out.println("That's not a number!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();
        switch (choose){
            case 1:
                for (Integer id : Pizza.Menu.keySet()) {
                    System.out.println(id + ". " + Pizza.Menu.get(id));
                }
                break;
            case 2:
                ArrayList<String> ingredients = new ArrayList<>();
                System.out.println("Write pizza name: ");
                String pizzzname = scanner.nextLine();
                System.out.println("How many ingredients will be in your pizza?");
                int num;
                try{
                num = scanner.nextInt();
                }
                     catch (InputMismatchException e) {
                System.out.println("That's not a number!");
                scanner.nextLine();
                return;
                }
                scanner.nextLine();
                for (int i = 0; i < num; i++){
                    System.out.println("Choose "+(i+1)+" ingredient");
                    for(int j = 1; j < Pizza.Ingredients.size()+1; j++){
                        System.out.println(j+" "+Pizza.Ingredients.get(j));
                    }
                    int ing;
                    try{
                    ing = scanner.nextInt();
                    }
                     catch (InputMismatchException e) {
                        System.out.println("That's not a number!");
                        scanner.nextLine();
                        return;
                    }
                    scanner.nextLine();
                    if(Pizza.Ingredients.get(ing)!=null) {
                        ingredients.add(Pizza.Ingredients.get(ing));
                    }else{
                        System.out.println("There is no such ingredient!");
                        return;
                    }
                }
                Pizza newPizza = new Pizza(pizzzname,ingredients);
                Pizza.Menu.put(pizzaIndex,newPizza);
                pizzaIndex++;
                System.out.println("Your Pizza was added!");
                break;
            case 3:
                System.out.println("Choose pizza to be deleted: ");
                for (Integer id : Pizza.Menu.keySet()) {
                    System.out.println(id + ". " + Pizza.Menu.get(id));
                }
                int piz;
                try {
                    piz = scanner.nextInt();
                }
                catch (InputMismatchException e) {
                System.out.println("That's not a number!");
                scanner.nextLine();
                return;
                }
                scanner.nextLine();
                if( Pizza.Menu.get(piz)!=null) {
                    Pizza.Menu.remove(piz);
                    System.out.println("Pizza was removed from Menu");
                }else{
                    System.out.println("There is no such pizza!");
                    return;
                }
                break;
            case 4:
                System.out.println("Choose pizza to be updated: ");
                for (Integer id : Pizza.Menu.keySet()) {
                    System.out.println(id + ". " + Pizza.Menu.get(id));
                }
                int pizz;
                try {
                    pizz = scanner.nextInt();
                }
                catch (InputMismatchException e) {
                System.out.println("That's not a number!");
                scanner.nextLine();
                return;
                }
                if(Pizza.Menu.get(pizz)!=null) {
                    scanner.nextLine();
                    System.out.println("Choose what you want to update: ");
                    System.out.println("1. Name");
                    System.out.println("2. Ingredients");
                    int ch;
                    try {
                        ch = scanner.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("That's not a number!");
                        scanner.nextLine();
                        return;
                    }
                    scanner.nextLine();
                    switch (ch) {
                        case 1:
                            System.out.println("Write new name");
                            String nam = scanner.nextLine();
                            Pizza.Menu.get(pizz).setName(nam);
                            break;
                        case 2:
                            System.out.println("How many ingredients you want to change?");
                            int chg;
                            try {
                                chg = scanner.nextInt();
                            } catch (InputMismatchException e) {
                                System.out.println("That's not a number!");
                                scanner.nextLine();
                                return;
                            }
                            scanner.nextLine();
                            for (int j = 0; j < chg; j++) {
                                System.out.println("Which ingredient you want to change? ");
                                for (int i = 0; i < Pizza.Menu.get(pizz).getIngredients().size(); i++) {
                                    System.out.println((i + 1) + ". " + Pizza.Menu.get(pizz).getIngredients().get(i));
                                }
                                int in;
                                try {
                                    in = scanner.nextInt() - 1;
                                } catch (InputMismatchException e) {
                                    System.out.println("That's not a number!");
                                    scanner.nextLine();
                                    return;
                                }
                                scanner.nextLine();
                                if (in >= 0 && in < Pizza.Menu.get(pizz).getIngredients().size()) {
                                    System.out.println("To what ingredient you what to change it?");
                                    for (int i = 1; i < Pizza.Ingredients.size() + 1; i++) {
                                        System.out.println(i + " " + Pizza.Ingredients.get(i));
                                    }
                                    int newin;
                                    try {
                                        newin = scanner.nextInt();
                                    } catch (InputMismatchException e) {
                                        System.out.println("That's not a number!");
                                        scanner.nextLine();
                                        return;
                                    }
                                    scanner.nextLine();
                                    Pizza.Menu.get(pizz).getIngredients().set(in, Pizza.Ingredients.get(newin));
                                    System.out.println("Ingredient was changed!");
                                }
                            }
                            break;
                    }
                }
                else {
                    System.out.println("There is no such pizza!");
                    return;
                }
                break;
            default:
                break;
        }
    }
    public static void  Customers(){
        Scanner scanner = new Scanner(System.in);
        int choose;
        System.out.println("Choose action you want to do with a customer");
        System.out.println("1. See active customers");
        System.out.println("2. Add customer");
        System.out.println("3. Delete Customer");
        System.out.println("4. Update customer");
        System.out.println("5. Exit");
        try {
            choose = scanner.nextInt();
        }
        catch (InputMismatchException e) {
            System.out.println("That's not a number!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();
        switch (choose){
            case 1:
                for(Customer cus: Customers){
                    System.out.println(cus);
                }
                break;
            case 2:
                System.out.println("Write name: ");
                String name = scanner.nextLine();
                System.out.println("Write surname: ");
                String surname = scanner.nextLine();
                System.out.println("Write phone: ");
                String phone = scanner.nextLine();
                Customer customer4 = new Customer(name, surname, phone);
                Customers.add(customer4);
                System.out.println("Customers added!");
                break;
            case 3:
                System.out.println("Choose customer to be deleted");
                int i = 1;
                for(Customer cus: Customers){
                    System.out.println(i+" "+cus);
                    i++;
                }
                int customer;
                try {
                    customer = scanner.nextInt();
                }
                catch (InputMismatchException e) {
                    System.out.println("That's not a number!");
                    scanner.nextLine();
                    return;
                }
                scanner.nextLine();
                if(customer>=1&&customer<=Customers.size()) {
                    Customers.remove(customer - 1);
                    System.out.println("Customer was deleted!");
                }else{
                    System.out.println("There is no such customer!");
                    return;
                }
                break;
            case 4:
                System.out.println("Choose customer to be updated");
                int j = 1;
                for(Customer cus: Customers){
                    System.out.println(j+" "+cus);
                    j++;
                }
                int customer_;
                try {
                    customer_ = scanner.nextInt();
                }
                catch (InputMismatchException e) {
                    System.out.println("That's not a number!");
                    scanner.nextLine();
                    return;
                }
                scanner.nextLine();
                if(customer_>=1&&customer_<Customers.size()) {
                    System.out.println("What do you what to update?");
                    System.out.println("1. Name");
                    System.out.println("2. Surname");
                    System.out.println("3. Phone number");
                    int up;
                    try {
                        up = scanner.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("That's not a number!");
                        scanner.nextLine();
                        return;
                    }
                    scanner.nextLine();
                    switch (up) {
                        case 1:
                            System.out.println("Write name: ");
                            String name1 = scanner.nextLine();
                            Customers.get(customer_ - 1).setName(name1);
                            System.out.println("Name was changed");
                            break;
                        case 2:
                            System.out.println("Write surname: ");
                            String surname1 = scanner.nextLine();
                            Customers.get(customer_ - 1).setSurname(surname1);
                            System.out.println("Surname was changed");
                            break;
                        case 3:
                            System.out.println("Write phone number: ");
                            String phonenum = scanner.nextLine();
                            Customers.get(customer_ - 1).setPhone(phonenum);
                            System.out.println("Phone number was changed");
                            break;
                        default:
                            System.out.println("Try again!");
                            break;
                    }
                }else{
                    System.out.println("There is no such customer!");
                    return;
                }
                break;
            default:
                System.out.println("Try again!");
                break;
        }
    }

    public static void RandomEvent(){
        Random random = new Random();
        int RandomEvent = random.nextInt(0,2);
        if(RandomEvent == 1){
            System.out.println("Random Customer came!!");
            int RandomCustomer = random.nextInt(0,Customers.size());
            int RandomOrder = random.nextInt(1,3);
            switch(RandomOrder){
                case 1:
                    PizzaOne.GettingOrder(Customers.get(RandomCustomer).OrderPizza(Pizza.Menu));
                    break;
                case 2:
                    PizzaOne.GettingOrder(Customers.get(RandomCustomer).OrderCustomPizza());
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