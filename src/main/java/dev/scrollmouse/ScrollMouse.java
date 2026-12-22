package dev.scrollmouse;

import net.minecraftforge.fml.common.Mod;

@Mod(
        modid = "scrollmouse",
        name = "Discrete Scroll for macOS",
        useMetadata = true,
        acceptedMinecraftVersions = "[1.12.2]",
        clientSideOnly = true,
        acceptableRemoteVersions = "*"
)
public final class ScrollMouse {
    private static final boolean MACOS = System.getProperty("os.name", "").startsWith("Mac");

    /** Convert each macOS wheel event independently, including reversals. */
    public static double wheelDelta(double delta) {
        if (!MACOS) {
            return delta;
        }
        return Double.isFinite(delta) ? Math.signum(delta) : 0.0;
    }
}
