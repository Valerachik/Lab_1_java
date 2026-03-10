import WebPrograming2Course.Customer;
import WebPrograming2Course.Main;
import WebPrograming2Course.Pizza;
import org.junit.jupiter.api.Test;
import java.util.Hashtable;
import java.util.Queue;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    public void OrderPizzaTestNull(){
        Hashtable<Integer, Pizza> MenuTest = null;
        Customer customer = new Customer("Valera", "Ditrikh", "+380976547865");
        Queue<Pizza> result = customer.OrderPizza(MenuTest);
        assertNull(result);
    }

    @Test
    public void OrderPizzaTest(){
        Pizza.Storage();
        Main.MenuCreator();
        Customer customer = new Customer("Valera", "Ditrikh", "+380976547865");
        Queue<Pizza> result = customer.OrderPizza(Pizza.Menu);
        assertFalse(result.isEmpty());
    }

    @Test
    public void OrderCustomPizzaTest(){
        Pizza.Storage();
        Customer customer = new Customer("Valera", "Ditrikh", "+380976547865");
        Queue<Pizza> result = customer.OrderCustomPizza();
        assertFalse(result.isEmpty());
    }
}
