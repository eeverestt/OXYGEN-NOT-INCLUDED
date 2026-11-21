package engine.core;

import static org.lwjgl.glfw.GLFW.*;

final class Input {
    private static final boolean[] down = new boolean[GLFW_KEY_LAST + 1];
    private static final boolean[] pressed = new boolean[GLFW_KEY_LAST + 1];
    private static final boolean[] released = new boolean[GLFW_KEY_LAST + 1];
    private static final boolean[] mDown = new boolean[GLFW_MOUSE_BUTTON_LAST + 1];
    private static final boolean[] mPressed = new boolean[GLFW_MOUSE_BUTTON_LAST + 1];
    private static final boolean[] mReleased = new boolean[GLFW_MOUSE_BUTTON_LAST + 1];

    private static double mouseX, mouseY, dx, dy, scroll;
    private static boolean firstMouse = true;
    private static long window;

    private Input() {}

    static void init(long win) {
        window = win;
        glfwSetKeyCallback(win, (w, key, sc, action, mods) -> {
            if (key < 0 || key > GLFW_KEY_LAST) return;
            if (action == GLFW_PRESS) { down[key] = true; pressed[key] = true; }
            else if (action == GLFW_RELEASE) { down[key] = false; released[key] = true; }
        });
        glfwSetMouseButtonCallback(win, (w, b, action, mods) -> {
            if (b < 0 || b > GLFW_MOUSE_BUTTON_LAST) return;
            if (action == GLFW_PRESS) { mDown[b] = true; mPressed[b] = true; }
            else if (action == GLFW_RELEASE) { mDown[b] = false; mReleased[b] = true; }
        });
        glfwSetCursorPosCallback(win, (w, x, y) -> {
            if (firstMouse) { mouseX = x; mouseY = y; firstMouse = false; }
            dx += x - mouseX;
            dy += y - mouseY;
            mouseX = x; mouseY = y;
        });
        glfwSetScrollCallback(win, (w, sx, sy) -> scroll += sy);
    }

    static void beginFrame() {
        java.util.Arrays.fill(pressed, false);
        java.util.Arrays.fill(released, false);
        java.util.Arrays.fill(mPressed, false);
        java.util.Arrays.fill(mReleased, false);
        dx = dy = scroll = 0;
    }

    static boolean isDown(Key k) { return down[k.code()]; }
    static boolean wasPressed(Key k) { return pressed[k.code()]; }
    static boolean wasReleased(Key k) { return released[k.code()]; }

    static boolean isDown(MouseButton b) {
        return mDown[b.code()];
    }

    static boolean wasPressed(MouseButton b) {
        return mPressed[b.code()];
    }

    static boolean wasReleased(MouseButton b) {
        return mReleased[b.code()];
    }

    static float mouseX() {
        return (float) mouseX;
    }

    static float mouseY() {
        return (float) mouseY;
    }

    static float mouseDX() {
        return (float) dx;
    }

    static float mouseDY() {
        return (float) dy;
    }

    static float scrollDelta() {
        return (float) scroll;
    }

    static void captureMouse(boolean capture) {
        glfwSetInputMode(window, GLFW_CURSOR, capture ? GLFW_CURSOR_DISABLED : GLFW_CURSOR_NORMAL);
        firstMouse = true;
    }
}