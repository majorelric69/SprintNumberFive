import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class LionTest {

    @Mock
    private Feline feline;

    @ParameterizedTest
    @CsvSource({
            "Самец, true",
            "Самка, false"
    })
    public void shouldCreateLionWithCorrectMane(String sex, boolean expectedMane) throws Exception {
        Lion lion = new Lion(sex, feline);
        Assertions.assertEquals(expectedMane, lion.doesHaveMane());
    }

    @Test
    public void shouldThrowExceptionForInvalidSex() {
        Exception exception = Assertions.assertThrows(
                Exception.class,
                () -> new Lion("Неизвестно", feline)
        );
        Assertions.assertEquals(
                "Используйте допустимые значения пола животного - самец или самка",
                exception.getMessage()
        );
    }

    @Test
    public void getKittensShouldDelegateToFeline() throws Exception {
        Lion lion = new Lion("Самец", feline);
        Mockito.when(feline.getKittens()).thenReturn(1);
        int actualKittens = lion.getKittens();
        Assertions.assertEquals(1, actualKittens);
        Mockito.verify(feline, Mockito.times(1)).getKittens();
    }

    @Test
    public void getFoodShouldReturnFoodFromFeline() throws Exception {
        Lion lion = new Lion("Самка", feline);
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expectedFood);
        List<String> actualFood = lion.getFood();
        Assertions.assertEquals(expectedFood, actualFood);
    }

    @Test
    public void getFoodShouldCallFelineGetFoodWithPredator() throws Exception {
        Lion lion = new Lion("Самец", feline);
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of());
        lion.getFood();
        Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
    }
}