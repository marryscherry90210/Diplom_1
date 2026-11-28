package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerPriceTest {
    @Parameterized.Parameters(name = "{0}")
    public static Object[][] prices() {
        return new Object[][]{
                {"Без ингредиентов", 100f, new float[]{}, 200f},
                {"Один ингредиент", 100f, new float[]{50f}, 250f},
                {"Несколько слоёв", 988f, new float[]{90f, 1337f, 424f}, 3827f},
                {"Нулевые цены", 0f, new float[]{0f}, 0f},
                {"Дробные цены", 0.5f, new float[]{0.25f}, 1.25f},
                {"Два слоя одинаковой цены", 10.5f, new float[]{1.25f, 3.5f, 1.25f}, 27f}
        };
    }

    private final float bunPrice;
    private final float[] layerPrices;
    private final float total;

    public BurgerPriceTest(String scenario, float bunPrice, float[] layerPrices, float total) {
        this.bunPrice = bunPrice;
        this.layerPrices = layerPrices;
        this.total = total;
    }

    @Test
    public void countsBothBunHalvesAndEveryLayer() {
        Burger burger = new Burger();
        Bun bun = mock(Bun.class);
        when(bun.getPrice()).thenReturn(bunPrice);
        burger.setBuns(bun);
        for (float price : layerPrices) {
            Ingredient layer = mock(Ingredient.class);
            when(layer.getPrice()).thenReturn(price);
            burger.addIngredient(layer);
        }
        assertEquals(total, burger.getPrice(), 0.001f);
    }
}
