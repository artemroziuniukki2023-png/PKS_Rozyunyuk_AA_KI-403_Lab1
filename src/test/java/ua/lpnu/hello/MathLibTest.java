package ua.lpnu.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MathLibTest {
    @Test
    @DisplayName("BasicAddition")
    void basicAddition() {
        assertEquals(5, MathLib.add(2, 3));
        assertEquals(0, MathLib.add(-1, 1));
        assertEquals(0, MathLib.add(0, 0));
    }

    @Test
    @DisplayName("AdditionIsCommutative")
    void additionIsCommutative() {
        assertEquals(MathLib.add(7, 11), MathLib.add(11, 7));
    }

    @Test
    @DisplayName("NegativeNumbers")
    void negativeNumbers() {
        assertEquals(-9, MathLib.add(-4, -5));
    }
}
