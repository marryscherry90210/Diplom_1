package praktikum;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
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
    public void moveIngredientFromFirstToLast() {
        List<Ingredient> layers = addThreeLayers();

        burger.moveIngredient(0, 2);

        assertEquals(List.of(layers.get(1), layers.get(2), layers.get(0)), burger.ingredients);
    }

    @Test
    public void moveIngredientFromLastToFirst() {
        List<Ingredient> layers = addThreeLayers();

        burger.moveIngredient(2, 0);

        assertEquals(List.of(layers.get(2), layers.get(0), layers.get(1)), burger.ingredients);
    }

    private List<Ingredient> addThreeLayers() {
        List<Ingredient> layers = List.of(mock(Ingredient.class), mock(Ingredient.class), mock(Ingredient.class));
        layers.forEach(burger::addIngredient);
        return layers;
    }

    @Test
    public void newBurgerHasNoIngredients() {
        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    public void receiptListsEveryLayerInTheCurrentOrder() {
        when(bun.getName()).thenReturn("sesame bun");
        when(bun.getPrice()).thenReturn(12f);
        burger.addIngredient(new Ingredient(IngredientType.SAUCE, "hot sauce", 2f));
        burger.addIngredient(new Ingredient(IngredientType.FILLING, "cutlet", 5f));
        burger.moveIngredient(1, 0);

        assertEquals(String.format("(==== sesame bun ====)%n= filling cutlet =%n"
                + "= sauce hot sauce =%n(==== sesame bun ====)%n%nPrice: %f%n", 31f),
                burger.getReceipt());
    }
}
