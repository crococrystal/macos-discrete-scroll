# Discrete Scroll for macOS

> [!IMPORTANT]
> **Cleanroom 0.7.21-alpha users should remove this mod.** In our macOS test,
> [Cleanroom's built-in scrolling](https://github.com/CleanroomMC/Cleanroom/blob/0.7.21-alpha/module/cleanroom/src/main/java/com/cleanroommc/client/sdl/Window.java#L990-L1022)
> resolved the hotbar issue. The new input layer no longer has the method
> this mod targets. This repository is archived for users of 0.6.12-alpha.

A client mod for **Minecraft 1.12.2 with Cleanroom 0.6.12-alpha**. Each nonzero vertical
scroll event becomes one step in its original direction. Small movements can
switch hotbar slots immediately, and large deltas count as a single step.

A trackpad gesture can still send multiple events, including momentum after
you lift your fingers. The same rule applies in menus and mods that read
the game's wheel input.

## Install on Cleanroom 0.6.12-alpha

1. [Build the JAR](#build-and-verify) with JDK 25 or download it from the [final build](https://github.com/crococrystal/macos-discrete-scroll/actions/workflows/build.yml?query=branch%3Amain) while the artifact is available.
2. Remove any previous copy, including `ScrollMouse.jar`. All versions use the mod ID `scrollmouse`.
3. Put the JAR in the macOS client's `mods` folder and restart Minecraft.

No server installation or configuration is required. Remove the JAR to
restore the original behavior. Windows and Linux clients can skip this mod.

## Compatibility

Targets Cleanroom 0.6.12-alpha, LWJGLXX 1.1.22 and Java 25.
Classic Forge with LWJGL 2 is unsupported.

Cleanroom 0.6.12-alpha accumulates fractional wheel deltas. Starting at zero, the events
`+0.2`, `+0.2`, `-0.1` produce no steps at default speed. On macOS this mod
turns the same events into `+1`, `+1`, `-1`. Other systems keep the original
deltas.

The client mixin runs in `Mouse.addWheelEvent` after inversion and speed
scaling, before the first read of `fractionalWheelPosition`. Inversion still
works. A speed of zero disables scrolling. Positive speed multipliers have
no effect on the size of a step.

## Build and verify

Run `./gradlew build` with JDK 25. The JAR is written to `build/libs/`.
The unit tests cover both input paths on every host. They do not launch
Minecraft or simulate physical trackpad gestures.

To check the mixin on 0.6.12-alpha, look for `Mixing MouseScrollMixin`
in `logs/debug.log`. Cleanroom exposes `org.lwjglx.input.Mouse` as
`org.lwjgl.input.Mouse` at runtime, so CleanMix can warn about a missing
target during early discovery. For a bytecode check, launch once with
`-Dmixin.debug.export=true` and `-Dmixin.debug.export.filter=org.lwjgl.input.Mouse`.
In the exported `addWheelEvent`, the call to `scrollmouse$normalizeWheelDelta`
should precede the accumulator read.
