import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Ingredient;
import praktikum.IngredientType;

@RunWith(Parameterized.class)
public class IngredientUnitTest {


    @Parameterized.Parameters
    public static Object[][] ingredientData() {
        return new Object[][]{
                {IngredientType.FILLING,"Котлета", 100f},
                {IngredientType.SAUCE,"Сырный", 200f},
        };
    }


 private IngredientType type;
 private String name;
 private float price;


    public IngredientUnitTest(IngredientType type, String name, float price) {
        this.type = type;
        this.name = name;
        this.price = price;
    }

    @Test
    public void getPrice(){

        Ingredient ingredient = new Ingredient(type, name, price);
        Assert.assertEquals(price, ingredient.getPrice(), 0);
    }

    @Test
    public void getName(){
        Ingredient ingredient = new Ingredient(type,name, price);
        Assert.assertEquals(name, ingredient.getName());
    }

    @Test
    public void getType () {
        Ingredient ingredient = new Ingredient(type, name, price);
        Assert.assertEquals(type, ingredient.getType());
    }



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
