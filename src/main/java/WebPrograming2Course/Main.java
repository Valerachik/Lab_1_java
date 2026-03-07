package WebPrograming2Course;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Queue;

public class Main {
    public static void main(String[] args)
    {
        Storage();
        MenuCreator();
        Pizzeria PizzaOne = new Pizzeria("PizzaOne", Menu);
        Customer customer = new Customer("Valera", "Ditrikh", "+380975648790");
        Queue<Pizza> PizzaOrder = customer.OrderPizza(Menu);
        PizzaOne.GettingOrder(PizzaOrder);
    }
    public static void MenuCreator(){
        Peperoni();
        Veggie();
        MeatLovers();
        Capricciosa();
        QuattroFormaggi();
        Margherita();
        BBQChickenni();
        Menu.put(1, Peperoni);
        Menu.put(2, Veggie );
        Menu.put(3, MeatLovers);
        Menu.put(4, Capricciosa);
        Menu.put(5, QuattroFormaggi);
        Menu.put(6, Margherita);
        Menu.put(7, BBQChicken);
    }
    public static Hashtable<Integer, Pizza> Menu = new Hashtable<>();
    public static Hashtable<Integer, String> Ingredients = new Hashtable<>();
    public static Pizza Peperoni;
    public static Pizza Veggie;
    public static Pizza MeatLovers;
    public static Pizza Capricciosa;
    public static Pizza QuattroFormaggi;
    public static Pizza Margherita;
    public static Pizza BBQChicken;
    public static void Storage (){
        Ingredients.put(1,"Dough");
        Ingredients.put(2,"Tomato sauce");
        Ingredients.put(3,"Peperoni");
        Ingredients.put(4,"Mozzarella");
        Ingredients.put(5,"Bell peppers");
        Ingredients.put(6,"Onions");
        Ingredients.put(7,"Mushrooms");
        Ingredients.put(8,"Olives");
        Ingredients.put(9,"Tomatoes");
        Ingredients.put(10,"Sausage");
        Ingredients.put(11,"Ground beef");
        Ingredients.put(12,"Bacon");
        Ingredients.put(13,"Ham");
        Ingredients.put(14,"Artichokes");
        Ingredients.put(15,"Gorgonzola");
        Ingredients.put(16,"Parmesan");
        Ingredients.put(17,"Fontina");
        Ingredients.put(18,"Fresh basil");
        Ingredients.put(19,"Olive oil");
        Ingredients.put(20,"BQQ sauce");
        Ingredients.put(21,"Chicken");
        Ingredients.put(22,"Red onion");
    }
    public static void Peperoni(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(2));
        ingredients.add(Ingredients.get(3));
        ingredients.add(Ingredients.get(4));
        Peperoni = new Pizza("Peperoni",ingredients,2000);
    }
    public static void Veggie(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(2));
        ingredients.add(Ingredients.get(5));
        ingredients.add(Ingredients.get(6));
        ingredients.add(Ingredients.get(7));
        ingredients.add(Ingredients.get(8));
        ingredients.add(Ingredients.get(9));
        ingredients.add(Ingredients.get(4));
        Veggie = new Pizza("Veggie",ingredients,2000);
    }
    public static void MeatLovers(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(2));
        ingredients.add(Ingredients.get(10));
        ingredients.add(Ingredients.get(11));
        ingredients.add(Ingredients.get(12));
        ingredients.add(Ingredients.get(2));
        ingredients.add(Ingredients.get(4));
        MeatLovers = new Pizza("Meat Lovers",ingredients,2000);
    }
    public static void Capricciosa(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(2));
        ingredients.add(Ingredients.get(13));
        ingredients.add(Ingredients.get(7));
        ingredients.add(Ingredients.get(14));
        ingredients.add(Ingredients.get(8));
        ingredients.add(Ingredients.get(4));
        Capricciosa = new Pizza("Capricciosa",ingredients,2000);
    }
    public static void QuattroFormaggi(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(15));
        ingredients.add(Ingredients.get(16));
        ingredients.add(Ingredients.get(17));
        ingredients.add(Ingredients.get(4));
        QuattroFormaggi = new Pizza("Quattro Formaggi", ingredients,2000);
    }
    public static void Margherita(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(2));
        ingredients.add(Ingredients.get(18));
        ingredients.add(Ingredients.get(19));
        ingredients.add(Ingredients.get(4));
        Margherita = new Pizza("Margherita",ingredients ,2000);
    }
    public static void BBQChickenni(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(20));
        ingredients.add(Ingredients.get(21));
        ingredients.add(Ingredients.get(22));
        ingredients.add(Ingredients.get(4));
        BBQChicken = new Pizza("BBQ Chicken",ingredients ,2000);
    }
}