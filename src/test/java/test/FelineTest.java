package test;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import practicum.Feline;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;



@RunWith(MockitoJUnitRunner.class)

public class FelineTest {

    @Mock


    private Feline feline;

    @Test

    public void getFamilyTest() {

        Mockito.when(feline.getFamily()).thenReturn("Кошачьи");
        String family = feline.getFamily();

        assertEquals("Кошачьи", family);

    }

    @Test
    public void testEatMeat() throws Exception {
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        Mockito.when(feline.eatMeat()).thenReturn(expectedFood);
        List<String> actualFood = feline.eatMeat();

        assertEquals(expectedFood, actualFood);


    }

    @Test
    public void testGetKittens() {

        Mockito.when(feline.getKittens()).thenReturn(1);
        int kittensCount = feline.getKittens();

        assertEquals(1, kittensCount);
    }

}
