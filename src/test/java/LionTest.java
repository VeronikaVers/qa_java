import com.example.Feline;
import com.example.Lion;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.fail;
import static org.mockito.Mockito.times;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    Feline feline;

    @Test
    public void lionGetFoodCallsFelineGetFoodTest() throws Exception {
        List<String> expected = Arrays.asList("Животные", "Птицы", "Рыба");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expected);
        Lion lion = new Lion("Самец", feline);
        List<String> actual = lion.getFood();
        Mockito.verify(feline, times(1)).getFood("Хищник");
    }

    @Test
    public void lionGetFoodReturnsCorrectFoodTest() throws Exception {
        List<String> expected = Arrays.asList("Животные", "Птицы", "Рыба");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expected);
        Lion lion = new Lion("Самец", feline);
        List<String> actual = lion.getFood();
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void lionGetKittensTest() throws Exception {
        Lion lion = new Lion("Самец", feline);
        Mockito.when(feline.getKittens()).thenReturn(5);
        int actual = lion.getKittens();
        Assert.assertEquals(5,actual);
    }

    @Test
    public void lionDoesHaveManeExceptionShowsCorrectMessageParameterizedTest() throws Exception {
        // проверка допустимого ввода
        try {
            new Lion("lion", null);
        } catch (Exception e) {
            Assert.assertEquals("Используйте допустимые значения пола животного - самец или самка", e.getMessage());
        }
    }
}
