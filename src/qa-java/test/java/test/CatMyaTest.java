package test;


import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import practicum.Cat;
import practicum.Feline;

import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
    public class CatMyaTest {


    @Mock

    private Feline feline;

    @Test
    public void catGetSound() {
        Cat cat = new Cat(feline);
        String actualСatSound = cat.getSound();
        String expectedCatSound = "Мяу";
        assertEquals(expectedCatSound, actualСatSound);

    }

    @Test
    public void catGetFood() throws Exception {

        Cat cat = new Cat(feline);
        Mockito.when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        List<String> actualСatFood = cat.getFood();
        List<String> expectedCatFood = List.of("Животные", "Птицы", "Рыба");

        assertEquals(expectedCatFood, actualСatFood);




    }
}
