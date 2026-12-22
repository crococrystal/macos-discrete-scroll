package dev.scrollmouse.mixin;

import dev.scrollmouse.ScrollMouse;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Cleanroom exposes LWJGLXX under org.lwjgl at runtime.
@Mixin(targets = "org.lwjgl.input.Mouse", remap = false)
public abstract class MouseScrollMixin {
    // At the first read, Cleanroom has already applied wheel inversion and speed.
    @ModifyVariable(
            method = "addWheelEvent(D)V",
            argsOnly = true,
            index = 0,
            at = @At(
                    value = "FIELD",
                    target = "Lorg/lwjgl/input/Mouse;fractionalWheelPosition:D",
                    opcode = Opcodes.GETSTATIC,
                    ordinal = 0
            )
    )
    private static double scrollmouse$normalizeWheelDelta(double delta) {
        return ScrollMouse.wheelDelta(delta);
    }
}
