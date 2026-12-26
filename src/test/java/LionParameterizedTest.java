import com.example.Lion;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.fail;

@RunWith(Parameterized.class)

public class LionParameterizedTest {
    private String sex;
    private Boolean expectedMane;
    private boolean exception;

    public LionParameterizedTest(String sex, Boolean expectedMane, boolean exception) {
        this.sex = sex;
        this.expectedMane = expectedMane;
        this.exception = exception;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0}, {1}, {2}")
    public static Object[][] getLionData() {
        return new Object[][]{
                {"Самец", true, false},
                {"Самка", false, false},
                {"Кто", null, true}
        };
    }

    @Test
    public void lionDoesHaveManeAddressCorrectSexParameterizedTest() throws Exception {
        if (exception) {
            return;
        }
        Lion lion = new Lion(sex, null);
        boolean actualMane = lion.doesHaveMane();
        Assert.assertEquals(expectedMane, actualMane);
    }

    @Test
    public void lionDoesHaveManeExceptionShowsCorrectMessageParameterizedTest() throws Exception {
        if (!exception) {
            return;
        }
        try {
            new Lion(sex, null);
            fail();
        } catch (Exception e) {
            Assert.assertEquals("Используйте допустимые значения пола животного - самец или самка", e.getMessage());
        }
    }
}