import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;
import static praktikum.IngredientType.FILLING;

@RunWith(MockitoJUnitRunner.class)
public class BurgerUnitTest {
    Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();

    }


    @Mock
    Bun bun;
    @Mock
    Ingredient firstIngredient;
    @Mock
    Ingredient secondIngredient;

    @Test
    public void setBunsTest() {
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    public void addIngredientTest() {
        burger.addIngredient(firstIngredient);
        int expected = 1;

        assertEquals(expected, burger.ingredients.size());
    }

    @Test
    public void removeIngredientTest() {
        burger.addIngredient(firstIngredient);
        burger.removeIngredient(0);

        int expected = 0;
        assertEquals(expected, burger.ingredients.size());
    }

    @Test
    public void moveIngredientTest() {
        burger.ingredients.addAll(Arrays.asList(firstIngredient, secondIngredient));
        List<Ingredient> actual = new ArrayList<>(Arrays.asList(secondIngredient, firstIngredient));

        burger.moveIngredient(0, 1);

        assertEquals(actual, burger.ingredients);
    }


    @Test
    public void getPriceBurgerTest() {
        burger.setBuns(bun);
        burger.addIngredient(firstIngredient);

        when(bun.getPrice()).thenReturn(20F);
        when(firstIngredient.getPrice()).thenReturn(10F);

        assertEquals(50, burger.getPrice(), 0);
    }

    @Test
    public void getReceiptTest() {
        burger.setBuns(bun);
        burger.ingredients.add(firstIngredient);
        Mockito.when(bun.getName()).thenReturn("Пшеничная булочка");
        Mockito.when(bun.getPrice()).thenReturn(10F);
        Mockito.when(firstIngredient.getType()).thenReturn(FILLING);
        Mockito.when(firstIngredient.getName()).thenReturn("Котлета");
        Mockito.when(firstIngredient.getPrice()).thenReturn(50F);
        String expected = String.format("(==== %s ====)%n", bun.getName()) +
                String.format("= %s %s =%n", firstIngredient.getType().toString().toLowerCase(),
                        firstIngredient.getName()) +
                String.format("(==== %s ====)%n", bun.getName()) +
                String.format("%nPrice: %f%n", burger.getPrice());

        assertEquals(expected, burger.getReceipt());
    }


}
