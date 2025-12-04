package calculator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class CalculatorTest {
    Calculator calc;
@BeforeEach
void setUp() {
     calc = new Calculator();
}
    @Test
    void add_devrait_calculer_la_somme_de_deux_int() {
        int resultat = calc.add(2, 3);
        assertThat(resultat).isEqualTo(5);
    }
    void sub_devrait_calculer_la_difference_de_deux_int() {
        int resultat = calc.sub(2, 3);
        assertThat(resultat).isEqualTo(-1);
    }
    void should_return_4_when_divise_8_by_2(){
        int resultat = calc.div(8, 2);
        assertThat(resultat).isEqualTo(4);
    }
    @AfterEach
    void tearDown() {
        calc = null;
    }

}

