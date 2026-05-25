package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

// Основной класс без параметризации
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun bunMock;
    @Mock
    private Ingredient ingredientMock1;
    @Mock
    private Ingredient ingredientMock2;
    @Mock
    private Ingredient ingredientMock3;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        burger = new Burger();

        when(bunMock.getName()).thenReturn("Флюоресцентная булочка");
        when(bunMock.getPrice()).thenReturn(100f);

        when(ingredientMock1.getName()).thenReturn("Соус традиционный");
        when(ingredientMock1.getPrice()).thenReturn(30f);
        when(ingredientMock1.getType()).thenReturn(IngredientType.SAUCE);

        when(ingredientMock2.getName()).thenReturn("Говяжий бифштекс");
        when(ingredientMock2.getPrice()).thenReturn(80f);
        when(ingredientMock2.getType()).thenReturn(IngredientType.FILLING);

        when(ingredientMock3.getName()).thenReturn("Сырный соус");
        when(ingredientMock3.getPrice()).thenReturn(20f);
        when(ingredientMock3.getType()).thenReturn(IngredientType.SAUCE);
    }

    //Обычные тесты для управления ингредиентами
    @Test
    public void testSetBuns() {
        burger.setBuns(bunMock);
        assertSame(bunMock, burger.bun);
    }

    @Test
    public void testAddIngredient() {
        burger.addIngredient(ingredientMock1);
        assertEquals(1, burger.ingredients.size());
        assertSame(ingredientMock1, burger.ingredients.get(0));
    }

    @Test
    public void testRemoveIngredient() {
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
        assertSame(ingredientMock2, burger.ingredients.get(0));
    }

    @Test
    public void testMoveIngredient() {
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);
        burger.addIngredient(ingredientMock3);
        burger.moveIngredient(2, 0);
        assertSame(ingredientMock3, burger.ingredients.get(0));
        assertSame(ingredientMock1, burger.ingredients.get(1));
        assertSame(ingredientMock2, burger.ingredients.get(2));
    }

    //Параметризованный тест для getPrice
    @RunWith(Parameterized.class)
    public static class PriceParameterizedTest {
        private Burger burger;
        private final boolean hasBun;
        private final int ingredientsCount;
        private final float expectedPrice;

        @Mock
        private Bun bunMock;
        @Mock
        private Ingredient ingredientMock1;
        @Mock
        private Ingredient ingredientMock2;
        @Mock
        private Ingredient ingredientMock3;

        public PriceParameterizedTest(boolean hasBun, int ingredientsCount, float expectedPrice) {
            this.hasBun = hasBun;
            this.ingredientsCount = ingredientsCount;
            this.expectedPrice = expectedPrice;
        }

        @Parameterized.Parameters(name = "Булочка: {0}, ингредиентов: {1}, цена: {2}")
        public static Collection<Object[]> data() {
            return Arrays.asList(new Object[][]{
                    {true, 0, 200f},
                    {true, 1, 230f},
                    {true, 2, 310f},
                    {true, 3, 330f}
            });
        }

        @Before
        public void setUp() {
            MockitoAnnotations.initMocks(this);
            burger = new Burger();
            when(bunMock.getName()).thenReturn("Флюоресцентная булочка");
            when(bunMock.getPrice()).thenReturn(100f);
            when(ingredientMock1.getName()).thenReturn("Соус традиционный");
            when(ingredientMock1.getPrice()).thenReturn(30f);
            when(ingredientMock1.getType()).thenReturn(IngredientType.SAUCE);
            when(ingredientMock2.getName()).thenReturn("Говяжий бифштекс");
            when(ingredientMock2.getPrice()).thenReturn(80f);
            when(ingredientMock2.getType()).thenReturn(IngredientType.FILLING);
            when(ingredientMock3.getName()).thenReturn("Сырный соус");
            when(ingredientMock3.getPrice()).thenReturn(20f);
            when(ingredientMock3.getType()).thenReturn(IngredientType.SAUCE);

            if (hasBun) {
                burger.setBuns(bunMock);
            }
            if (ingredientsCount >= 1) burger.addIngredient(ingredientMock1);
            if (ingredientsCount >= 2) burger.addIngredient(ingredientMock2);
            if (ingredientsCount >= 3) burger.addIngredient(ingredientMock3);
        }

        @Test
        public void testGetPrice() {
            assertEquals(expectedPrice, burger.getPrice(), 0.01f);
        }
    }

    //Параметризованный тест для getReceipt
    @RunWith(Parameterized.class)
    public static class ReceiptParameterizedTest {
        private Burger burger;
        private final boolean hasBun;
        private final int ingredientsCount;
        private final String expectedReceipt;

        @Mock
        private Bun bunMock;
        @Mock
        private Ingredient ingredientMock1;
        @Mock
        private Ingredient ingredientMock2;
        @Mock
        private Ingredient ingredientMock3;

        public ReceiptParameterizedTest(boolean hasBun, int ingredientsCount, String expectedReceipt) {
            this.hasBun = hasBun;
            this.ingredientsCount = ingredientsCount;
            this.expectedReceipt = expectedReceipt;
        }

        @Parameterized.Parameters(name = "Сценарий {index}")
        public static Collection<Object[]> data() {
            return Arrays.asList(new Object[][]{
                    {true, 0, "(==== Флюоресцентная булочка ====)%n(==== Флюоресцентная булочка ====)%n%nPrice: 200,000000%n"},
                    {true, 1, "(==== Флюоресцентная булочка ====)%n= sauce соус традиционный =%n(==== Флюоресцентная булочка ====)%n%nPrice: 230,000000%n"},
                    {true, 2, "(==== Флюоресцентная булочка ====)%n= sauce соус традиционный =%n= filling говяжий бифштекс =%n(==== Флюоресцентная булочка ====)%n%nPrice: 310,000000%n"},
                    {true, 3, "(==== Флюоресцентная булочка ====)%n= sauce соус традиционный =%n= filling говяжий бифштекс =%n= sauce сырный соус =%n(==== Флюоресцентная булочка ====)%n%nPrice: 330,000000%n"},
            });
        }

        @Before
        public void setUp() {
            MockitoAnnotations.initMocks(this);
            burger = new Burger();
            when(bunMock.getName()).thenReturn("Флюоресцентная булочка");
            when(bunMock.getPrice()).thenReturn(100f);
            when(ingredientMock1.getName()).thenReturn("Соус традиционный");
            when(ingredientMock1.getPrice()).thenReturn(30f);
            when(ingredientMock1.getType()).thenReturn(IngredientType.SAUCE);
            when(ingredientMock2.getName()).thenReturn("Говяжий бифштекс");
            when(ingredientMock2.getPrice()).thenReturn(80f);
            when(ingredientMock2.getType()).thenReturn(IngredientType.FILLING);
            when(ingredientMock3.getName()).thenReturn("Сырный соус");
            when(ingredientMock3.getPrice()).thenReturn(20f);
            when(ingredientMock3.getType()).thenReturn(IngredientType.SAUCE);

            if (hasBun) {
                burger.setBuns(bunMock);
            }
            if (ingredientsCount >= 1) burger.addIngredient(ingredientMock1);
            if (ingredientsCount >= 2) burger.addIngredient(ingredientMock2);
            if (ingredientsCount >= 3) burger.addIngredient(ingredientMock3);
        }

        @Test
        public void testGetReceipt() {
            assertEquals(expectedReceipt, burger.getReceipt());
        }
    }
}