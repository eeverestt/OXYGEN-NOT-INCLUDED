package engine.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class InputMap {
    private final Map<String, List<Control>> bindings = new HashMap<>();

    /** Adds controls to an action (creating it if needed). */
    public InputMap bind(String action, Control... controls) {
        List<Control> list = bindings.computeIfAbsent(action, a -> new ArrayList<>());
        for (Control c : controls) if (!list.contains(c)) list.add(c);
        return this;
    }

    /** Replaces everything bound to an action. */
    public InputMap rebind(String action, Control... controls) {
        bindings.put(action, new ArrayList<>(List.of(controls)));
        return this;
    }

    /** Held down right now. */
    public boolean down(String action) {
        for (Control c : controlsFor(action)) if (c.down()) return true;
        return false;
    }

    /** Went down this frame. */
    public boolean pressed(String action) {
        for (Control c : controlsFor(action)) if (c.pressed()) return true;
        return false;
    }

    /** Went up this frame. */
    public boolean released(String action) {
        for (Control c : controlsFor(action)) if (c.released()) return true;
        return false;
    }

    /** -1, 0 or +1 from two actions, e.g. axis("left", "right"). Holding both cancels out. */
    public float axis(String negative, String positive) {
        return (down(positive) ? 1f : 0f) - (down(negative) ? 1f : 0f);
    }

    // ---- mouse ----

    public float mouseX() { return Input.mouseX(); }
    public float mouseY() { return Input.mouseY(); }
    /** Mouse movement since last frame, in pixels. */
    public float mouseDX() { return Input.mouseDX(); }
    public float mouseDY() { return Input.mouseDY(); }
    public float scroll() { return Input.scrollDelta(); }

    /** Hide and lock the cursor for first-person look. */
    public void captureMouse(boolean capture) { Input.captureMouse(capture); }

    private List<Control> controlsFor(String action) {
        List<Control> list = bindings.get(action);
        if (list == null)
            throw new IllegalArgumentException("No input action named '" + action + "'. Did you forget to bind it?");
        return list;
    }
}