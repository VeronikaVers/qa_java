import com.example.Feline;
import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

public class FelineTest {

    @Test
    public void felineGetFamilyReturnsFelineTest() {
        Feline feline = new Feline();
        String actual = feline.getFamily();
        String expected = "Кошачьи";
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void felineEatMeatNotEmptyTest() throws Exception {
        Feline feline = new Feline();
        List<String> food = feline.eatMeat();
        Assert.assertFalse(food.isEmpty());
    }

    @Test
    public void felineEatMeatReturnsCorrectFoodTest() throws Exception {
        Feline feline = new Feline();
        List<String> food = feline.eatMeat();
        Assert.assertEquals(Arrays.asList("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    public void felineGetKittensDefaultNumberTest() {
        Feline feline = new Feline();
        int actual = feline.getKittens();
        Assert.assertEquals(1, actual);
    }
}
