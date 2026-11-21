package engine.core;

import static org.lwjgl.glfw.GLFW.*;

/** Mouse buttons. */
public enum MouseButton implements Control {
    LEFT(GLFW_MOUSE_BUTTON_LEFT),
    RIGHT(GLFW_MOUSE_BUTTON_RIGHT),
    MIDDLE(GLFW_MOUSE_BUTTON_MIDDLE);

    private final int code;

    MouseButton(int code) { this.code = code; }

    int code() { return code; }

    @Override public boolean down() { return Input.isDown(this); }
    @Override public boolean pressed() { return Input.wasPressed(this); }
    @Override public boolean released() { return Input.wasReleased(this); }
}