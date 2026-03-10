import WebPrograming2Course.Pizza;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PizzaTest {

    @Test
    public void RestockStorageTest(){
        Pizza.Storage();
        int IngredientAmount = Pizza.IngredientsAmount[0];
        Pizza.RestockStorage();
        assertEquals(IngredientAmount+5,Pizza.IngredientsAmount[0]);
    }

}
