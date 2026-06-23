import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.List;

public class FelineTest {

    private final Feline feline = new Feline();

    @Test
    public void eatMeatShouldReturnPredatorFoodList() throws Exception {
        List<String> expectedFoodList = List.of("Животные", "Птицы", "Рыба");
        List<String> actualFoodList = feline.eatMeat();
        Assertions.assertEquals(expectedFoodList, actualFoodList);
    }

    @Test
    public void getFamilyShouldReturnFelineFamily() {
        String expectedFamily = "Кошачьи";
        String actualFamily = feline.getFamily();
        Assertions.assertEquals(expectedFamily, actualFamily);
    }

    @Test
    public void getKittensWithoutParametersShouldReturnOne() {
        int expectedKittensCount = 1;
        int actualKittensCount = feline.getKittens();
        Assertions.assertEquals(expectedKittensCount, actualKittensCount);
    }

    @Test
    public void getKittensWithParameterShouldReturnThatValue() {
        int expectedKittensCount = 5;
        int actualKittensCount = feline.getKittens(expectedKittensCount);
        Assertions.assertEquals(expectedKittensCount, actualKittensCount);
    }

    @Test
    public void felineShouldBeInstanceOfAnimal() {
        Assertions.assertTrue(feline instanceof Animal);
    }

    @Test
    public void felineShouldBeInstanceOfPredator() {
        Assertions.assertTrue(feline instanceof Predator);
    }
}