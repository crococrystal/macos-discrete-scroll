package dev.scrollmouse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScrollMouseTest {
    @EnabledOnOs(OS.MAC)
    @ParameterizedTest
    @ValueSource(doubles = {Double.MIN_VALUE, 0.1, 0.99, 1, 120, Double.MAX_VALUE})
    void eachEventProducesOneStepInItsDirection(double delta) {
        assertEquals(1.0, ScrollMouse.wheelDelta(delta));
        assertEquals(-1.0, ScrollMouse.wheelDelta(-delta));
    }

    @EnabledOnOs(OS.MAC)
    @Test
    void zeroAndNonFiniteDeltasProduceNoMotion() {
        assertEquals(0.0, ScrollMouse.wheelDelta(0.0));
        assertEquals(0.0, ScrollMouse.wheelDelta(-0.0), 0.0);
        assertEquals(0.0, ScrollMouse.wheelDelta(Double.NaN));
        assertEquals(0.0, ScrollMouse.wheelDelta(Double.POSITIVE_INFINITY));
        assertEquals(0.0, ScrollMouse.wheelDelta(Double.NEGATIVE_INFINITY));
    }

    @DisabledOnOs(OS.MAC)
    @ParameterizedTest
    @ValueSource(doubles = {-120, -0.5, 0, 0.2, 3})
    void otherPlatformsKeepTheOriginalDelta(double delta) {
        assertEquals(delta, ScrollMouse.wheelDelta(delta));
    }
}
