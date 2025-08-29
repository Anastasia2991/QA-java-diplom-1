import org.junit.Assert;
import org.junit.Test;
import praktikum.Bun;


public class ClassBunUnitTest {

    @Test
    public void getNameTest(){

        Bun bun = new Bun("Булочка с джемом",  100);

        String expected = "Булочка с джемом";
        String actual = bun.getName();

        Assert.assertEquals("Название булочки должно совпадать", expected,actual);
    }

    @Test
    public void getPriceBunTest(){
        Bun bun = new Bun("Булочка  с мясом",  12f);
        float expected = 12f;
        float actual = bun.getPrice();
        Assert.assertEquals(expected,actual,0);
    }
}
