package dev.scrollmouse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.function.DoubleUnaryOperator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScrollMouseTest {
    private static final DoubleUnaryOperator MAC = ScrollMouse.wheelHandlerFor("Mac OS X");

    @Test
    void usesTheHostPlatformForLiveInput() {
        assertEquals(OS.current() == OS.MAC ? 1.0 : 0.25, ScrollMouse.wheelDelta(0.25));
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.MIN_VALUE, 0.1, 0.99, 1, 120, Double.MAX_VALUE})
    void macScrollsOneStepPerEvent(double delta) {
        assertEquals(1.0, MAC.applyAsDouble(delta));
        assertEquals(-1.0, MAC.applyAsDouble(-delta));
    }

    @Test
    void macDoesNotAccumulateFractionalSteps() {
        assertEquals(1.0, MAC.applyAsDouble(0.2));
        assertEquals(1.0, MAC.applyAsDouble(0.2));
        assertEquals(-1.0, MAC.applyAsDouble(-0.1));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -0.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void zeroAndNonFiniteDeltasProduceNoMotion(double delta) {
        assertEquals(0.0, MAC.applyAsDouble(delta), 0.0);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Windows 11", "Linux", ""})
    void otherPlatformsKeepTheOriginalDelta(String osName) {
        DoubleUnaryOperator wheel = ScrollMouse.wheelHandlerFor(osName);
        assertEquals(-0.5, wheel.applyAsDouble(-0.5));
        assertEquals(0.0, wheel.applyAsDouble(0.0));
        assertEquals(3.0, wheel.applyAsDouble(3.0));
    }
}
