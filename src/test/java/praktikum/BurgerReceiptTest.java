package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerReceiptTest {
    @Parameterized.Parameters(name = "{0}")
    public static List<Object[]> receipts() {
        return List.of(
                new Object[]{"empty", null, "", 20f},
                new Object[]{"sauce", IngredientType.SAUCE, "= sauce test layer =", 23.5f},
                new Object[]{"filling", IngredientType.FILLING, "= filling test layer =", 23.5f}
        );
    }

    private final IngredientType type;
    private final String layer;
    private final String total;

    public BurgerReceiptTest(String scenario, IngredientType type, String layer, float price) {
        this.type = type;
        this.layer = layer;
        this.total = String.format("Price: %f", price);
    }

    @Test
    public void receiptFormatsBunLayersAndPrice() {
        Bun bun = mock(Bun.class);
        when(bun.getName()).thenReturn("white bun");
        when(bun.getPrice()).thenReturn(10f);
        Burger burger = new Burger();
        burger.setBuns(bun);
        String bunLine = "(==== white bun ====)";
        String newline = System.lineSeparator();
        String expected = bunLine + newline;
        if (type != null) {
            Ingredient ingredient = mock(Ingredient.class);
            when(ingredient.getType()).thenReturn(type);
            when(ingredient.getName()).thenReturn("test layer");
            when(ingredient.getPrice()).thenReturn(3.5f);
            burger.addIngredient(ingredient);
            expected += layer + newline;
        }
        expected += bunLine + newline + newline + total + newline;
        assertEquals(expected, burger.getReceipt());
    }
}
