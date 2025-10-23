package test;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import practicum.Feline;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FelineParametrizedTest {
    private int kittensCount;
    private int expectedKittensCount;

    public FelineParametrizedTest(int kittensCount, int expected) {
        this.kittensCount = kittensCount;
        this.expectedKittensCount = expected;
    }

    @Parameterized.Parameters(name = "{index} : getKittens({0}) = {1}")
    public static Object[][] getKittensByCountData() {
        return new Object[][] {
                {1, 1},
                {2, 2},
                {3, 3}
        };
    }

    @Test
    public void getKittensByCount() {
        Feline feline = new Feline();
        int actualKittensCount = feline.getKittens(kittensCount);

        assertEquals(expectedKittensCount, actualKittensCount);
    }
}