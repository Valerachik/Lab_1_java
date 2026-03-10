import WebPrograming2Course.Main;
import WebPrograming2Course.Pizza;
import WebPrograming2Course.Pizzeria;
import org.junit.jupiter.api.Test;
import java.util.LinkedList;
import java.util.Queue;
import static org.junit.jupiter.api.Assertions.*;

public class PizzeriaTest {
    Pizzeria pizzeria = new Pizzeria("Pizzeria", Pizza.Menu);

    @Test
    public void UpdateStorageTestFalse(){
        Pizza.Storage();
        Main.MenuCreator();
        Queue<Pizza> Order = new LinkedList<>();
        for(int i = 0; i < Pizza.IngredientsAmount[1]+2; i++) {
            Order.add(Pizza.Veggie);
        }
        boolean result = pizzeria.UpdateStorage(Order);
        assertFalse(result);
    }

    @Test
    public void UpdateStorageTestTrue(){
        Pizza.Storage();
        Main.MenuCreator();
        Queue<Pizza> Order = new LinkedList<>();
        for(int i = 0; i < Pizza.IngredientsAmount[1]-2; i++) {
            Order.add(Pizza.Veggie);
        }
        boolean result = pizzeria.UpdateStorage(Order);
        assertTrue(result);
    }

    @Test
    public void UpdateStorageTestEmpty(){
        Pizza.Storage();
        Main.MenuCreator();
        Queue<Pizza> Order = new LinkedList<>();
        boolean result = pizzeria.UpdateStorage(Order);
        assertFalse(result);
    }

    @Test
    public void UpdateStorageTestNull(){
        Pizza.Storage();
        Main.MenuCreator();
        Queue<Pizza> Order = null;
        boolean result = pizzeria.UpdateStorage(Order);
        assertFalse(result);
    }

    @Test
    public void PizzaCountTest(){
        Pizza.Storage();
        Main.MenuCreator();
        Queue <Pizza> pizza = new LinkedList<>();
        pizza.add(pizzeria.getMenu().get(1));
        pizza.add(pizzeria.getMenu().get(1));

        pizzeria.GettingOrder(pizza);
        String info = pizzeria.PizzeriaInfo();
        assertTrue(info.contains("Amount of pizza was made: 2"));
    }
}
