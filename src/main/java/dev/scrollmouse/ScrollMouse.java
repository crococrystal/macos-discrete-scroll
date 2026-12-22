package dev.scrollmouse;

import net.minecraftforge.fml.common.Mod;

import java.util.function.DoubleUnaryOperator;

@Mod(
        modid = "scrollmouse",
        name = "Discrete Scroll for macOS",
        useMetadata = true,
        acceptedMinecraftVersions = "[1.12.2]",
        clientSideOnly = true,
        acceptableRemoteVersions = "*"
)
public final class ScrollMouse {
    private static final DoubleUnaryOperator WHEEL_HANDLER = wheelHandlerFor(System.getProperty("os.name", ""));

    public static double wheelDelta(double delta) {
        return WHEEL_HANDLER.applyAsDouble(delta);
    }

    static DoubleUnaryOperator wheelHandlerFor(String osName) {
        if (!osName.startsWith("Mac")) {
            return DoubleUnaryOperator.identity();
        }
        return delta -> Double.isFinite(delta) ? Math.signum(delta) : 0.0;
    }
}
