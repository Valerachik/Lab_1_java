package WebPrograming2Course;
import java.util.ArrayList;

public class Pizza {
    public String name;
    public ArrayList<String> ingredients;
    public int CookingTime;
    public Pizza(String name, ArrayList<String>  ingredients, int CookingTime){
        this.name = name;
        this.ingredients = ingredients;
        this.CookingTime = CookingTime;
    }
    @Override
    public String toString() {
        return name;
    }
}
