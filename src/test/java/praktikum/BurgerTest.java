package praktikum;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BurgerTest {
    private Burger burger;
    private Bun bun;

    @Before
    public void setUp() {
        burger = new Burger();
        bun = mock(Bun.class);
        burger.setBuns(bun);
    }

    @Test
    public void setBunsReplacesPreviousBun() {
        Bun replacement = mock(Bun.class);
        burger.setBuns(replacement);
        assertSame(replacement, burger.bun);
    }

    @Test
    public void addIngredientPreservesOrderAndDuplicates() {
        Ingredient sauce = mock(Ingredient.class);
        Ingredient filling = mock(Ingredient.class);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.addIngredient(sauce);
        assertEquals(List.of(sauce, filling, sauce), burger.ingredients);
    }

    @Test
    public void removeIngredientRemovesOnlyTheSelectedLayer() {
        Ingredient sauce = mock(Ingredient.class);
        Ingredient filling = mock(Ingredient.class);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.addIngredient(sauce);
        burger.removeIngredient(1);
        assertEquals(List.of(sauce, sauce), burger.ingredients);
    }

    @Test
    public void moveIngredientReordersLayers() {
        Ingredient sauce = mock(Ingredient.class);
        Ingredient filling = mock(Ingredient.class);
        Ingredient extra = mock(Ingredient.class);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.addIngredient(extra);
        burger.moveIngredient(0, 2);
        assertEquals(List.of(filling, extra, sauce), burger.ingredients);
        burger.moveIngredient(2, 0);
        assertEquals(List.of(sauce, filling, extra), burger.ingredients);
    }

    @Test
    public void getPriceCountsBothHalvesAndEveryLayer() {
        Ingredient sauce = mock(Ingredient.class);
        Ingredient filling = mock(Ingredient.class);
        when(bun.getPrice()).thenReturn(10.5f);
        when(sauce.getPrice()).thenReturn(1.25f);
        when(filling.getPrice()).thenReturn(3.5f);

        assertEquals(21f, burger.getPrice(), 0.001f);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.addIngredient(sauce);
        assertEquals(27f, burger.getPrice(), 0.001f);
    }

    @Test
    public void receiptListsEveryLayerInTheCurrentOrder() {
        when(bun.getName()).thenReturn("sesame bun");
        when(bun.getPrice()).thenReturn(12f);
        burger.addIngredient(new Ingredient(IngredientType.SAUCE, "hot sauce", 2f));
        burger.addIngredient(new Ingredient(IngredientType.FILLING, "cutlet", 5f));
        burger.moveIngredient(1, 0);

        assertEquals(String.format("(==== sesame bun ====)%1$n= filling cutlet =%1$n"
                + "= sauce hot sauce =%1$n(==== sesame bun ====)%1$n%1$nPrice: %2$f%1$n", System.lineSeparator(), 31f),
                burger.getReceipt());
    }
}
