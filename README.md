# Discrete Scroll for macOS

Discrete wheel and trackpad input for **Minecraft 1.12.2 on Cleanroom**.
A small scroll movement can switch hotbar slots immediately, even when macOS
reports a fraction of a step.

| Scroll events | Cleanroom at default speed¹ | With this mod |
| --- | --- | --- |
| `+0.2`, `+0.2`, `−0.1` | No steps | Forward, forward, back |
| `+3` | Three units | One unit |

¹ Starting with an empty scroll accumulator. Menus and mods decide how to use
the resulting input. A single trackpad gesture can still produce several events,
including momentum after you lift your fingers.

GLFW can report fractional input on [macOS](https://github.com/glfw/glfw/blob/3.4/src/cocoa_window.m#L562-L575),
[Windows](https://github.com/glfw/glfw/blob/3.4/src/win32_window.c#L903-L906)
and [Wayland](https://github.com/glfw/glfw/blob/3.4/src/wl_window.c#L1502-L1504).
The macOS-only scope is a design choice.

## Install

1. Download the JAR from a successful [build](https://github.com/crococrystal/macos-discrete-scroll/actions/workflows/build.yml). Unzip the artifact first.
2. Remove any older `ScrollMouse.jar`. Both use the mod ID `scrollmouse`.
3. Place the new JAR in the macOS client's `mods` folder and restart Minecraft.

The server needs no changes. Windows and Linux clients can skip installation.
To restore the original scrolling behavior, remove the JAR and restart.

## Compatibility

Tested with Cleanroom 0.6.12-alpha, LWJGLXX 1.1.22 and Java 25.
The mod targets Cleanroom's input layer. Classic Forge with LWJGL 2 is unsupported.

One client mixin normalizes the vertical delta in `Mouse.addWheelEvent` after
inversion and speed scaling, just before the first read of
`fractionalWheelPosition`. Inversion still works. A speed of zero disables
scrolling. Other positive multipliers give the same one-step result.
Outside macOS, the handler passes the delta through unchanged.

### Checking the mixin

Cleanroom exposes `org.lwjglx.input.Mouse` as `org.lwjgl.input.Mouse` at runtime.
CleanMix may warn about the target during early class discovery.
Check `logs/debug.log` for `Mixing MouseScrollMixin`. To verify the actual
injection, launch once with `-Dmixin.debug.export=true` and
`-Dmixin.debug.export.filter=org.lwjgl.input.Mouse`. Inspect the exported
`Mouse.addWheelEvent` method for a call to `scrollmouse$normalizeWheelDelta`
before the accumulator read. Remove the flags afterwards.

## Build

Run `./gradlew build` with JDK 25. The JAR is written to `build/libs/`.
The loader and Mixin APIs are compile-only dependencies.
