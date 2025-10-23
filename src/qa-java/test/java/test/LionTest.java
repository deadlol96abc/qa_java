package test;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import practicum.Feline;
import practicum.Lion;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(MockitoJUnitRunner.class)

public class LionTest {


    @Mock

    private Feline feline;

    @Test

    public void getKittensLionTest() throws Exception {

        Lion lion = new Lion("Самец", feline);
        Mockito.when(feline.getKittens()).thenReturn(1);
        int actualKittens = lion.getKittens();
        int expectedKittens = 1;
        assertEquals(expectedKittens, actualKittens);

    }
    @Test

    public void doesHaveManeTest() throws Exception {

        Lion lion = new Lion("Самец", feline);
        boolean actualHaveMane = lion.doesHaveMane();
        assertTrue(actualHaveMane);

    }

    @Test

    public void getFoodTest() throws Exception {

        Lion lion = new Lion("Самец", feline);
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        List<String> actualFood = lion.getFood();
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");

        assertEquals(expectedFood, actualFood);

    }
}