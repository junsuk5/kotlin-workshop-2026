import com.survivalcoding.Calculator
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class CalculatorTest {
    val calculator = Calculator()

    @Test
    fun `숫자 2개를 넣으면 합계는 리턴해야 된다`() {
        assertEquals(5, calculator.add(2, 3))   // 5
    }

    @Test
    fun subtract() {
        assertEquals(-1, calculator.subtract(2, 3))
    }

}