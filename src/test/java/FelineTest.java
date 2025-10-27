import org.junit.Before;
import org.junit.Test;
import practicum.Feline;
import java.util.List;
import static org.junit.Assert.assertEquals;

public class FelineTest {

    private Feline feline;


    @Before

    public void getFelineObj() {
        feline = new Feline();
    }

    @Test

    public void getFamilyTest() {

        String actualFamily = feline.getFamily();
        String expectedFamily = "Кошачьи";

        assertEquals(expectedFamily, actualFamily);
    }

    @Test

    public void testEatMeat() throws Exception {

        List<String> actualFood = feline.eatMeat();
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");

        assertEquals(expectedFood, actualFood);
    }

    @Test

    public void testGetKittens() {

        int kittensCount = feline.getKittens();
        assertEquals(1, kittensCount);
    }
}