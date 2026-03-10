package WebPrograming2Course;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Objects;

public class Pizza {
    private String name;
    private ArrayList<String> ingredients;
    public static Hashtable<Integer, Pizza> Menu = new Hashtable<>();
    public static Hashtable<Integer, String> Ingredients = new Hashtable<>();
    public static int[] IngredientsAmount = new int[22];
    public static Pizza Peperoni;
    public static Pizza Veggie;
    public static Pizza MeatLovers;
    public static Pizza Capricciosa;
    public static Pizza QuattroFormaggi;
    public static Pizza Margherita;
    public static Pizza BBQChicken;

    public void setName(String name){
        this.name = name;
    }
    public void setIngredients(ArrayList<String> ingredients){
        this.ingredients = ingredients;
    }
    public String getName(){
        return name;
    }
    public ArrayList<String>  getIngredients(){
        return ingredients;
    }

    public Pizza(String name, ArrayList<String>  ingredients){
        this.name = name;
        this.ingredients = ingredients;
    }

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
        Arrays.fill(IngredientsAmount, 7);
    }
    public static void StorageInfo(){
        for(int i =0; i < IngredientsAmount.length; i++){
            System.out.println((i+1)+". "+Ingredients.get(i+1)+": "+IngredientsAmount[i]);
        }
    }
    public static void RestockStorage(){
        for(int i =0; i < IngredientsAmount.length; i++){
            IngredientsAmount[i] +=5;
        }
        System.out.println("Storage was restock!");
    }
    public static void Peperoni(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(2));
        ingredients.add(Ingredients.get(3));
        ingredients.add(Ingredients.get(4));
        Peperoni = new Pizza("Peperoni",ingredients);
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
        Veggie = new Pizza("Veggie",ingredients);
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
        MeatLovers = new Pizza("Meat Lovers",ingredients);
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
        Capricciosa = new Pizza("Capricciosa",ingredients);
    }
    public static void QuattroFormaggi(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(15));
        ingredients.add(Ingredients.get(16));
        ingredients.add(Ingredients.get(17));
        ingredients.add(Ingredients.get(4));
        QuattroFormaggi = new Pizza("Quattro Formaggi", ingredients);
    }
    public static void Margherita(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(2));
        ingredients.add(Ingredients.get(18));
        ingredients.add(Ingredients.get(19));
        ingredients.add(Ingredients.get(4));
        Margherita = new Pizza("Margherita",ingredients);
    }
    public static void BBQChickenni(){
        ArrayList<String> ingredients = new ArrayList<>();
        ingredients.add(Ingredients.get(1));
        ingredients.add(Ingredients.get(20));
        ingredients.add(Ingredients.get(21));
        ingredients.add(Ingredients.get(22));
        ingredients.add(Ingredients.get(4));
        BBQChicken = new Pizza("BBQ Chicken",ingredients);
    }
    public static void PrintMenu(){
        for (Integer id : Pizza.Menu.keySet()) {
            System.out.println(id + ". " + Pizza.Menu.get(id));
        }
    }

    @Override
    public String toString() {
        return name + ingredients.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pizza pizza = (Pizza) o;
        return Objects.equals(name, pizza.name) && Objects.equals(ingredients, pizza.ingredients);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, ingredients);
    }
}
