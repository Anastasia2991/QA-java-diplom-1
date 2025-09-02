import org.junit.Assert;
import org.junit.Test;
import praktikum.Ingredient;
import praktikum.IngredientType;

public class IngredientUnitTest {

    @Test
    public void getNameTest(){
        Ingredient ingredient = new Ingredient(IngredientType.FILLING,"Сыр", 100f);
        String actual =  ingredient.getName();
        String expected = "Сыр";

        Assert.assertEquals(expected,actual);

    }

    @Test
    public void getPriceTest(){

        Ingredient ingredient = new Ingredient(IngredientType.SAUCE,"Сырный", 20f);
        float expected = 20f;
        float actual = ingredient.getPrice();
        Assert.assertEquals(expected,actual,0);
    }


    @Test
    public void getTypeTest(){
        Ingredient ingredient = new Ingredient(IngredientType.FILLING,"Бекон", 199f);
        IngredientType expected = IngredientType.FILLING;
        IngredientType actual = ingredient.getType();
        Assert.assertEquals(expected,actual);
    }
}
