package game;

import engine.core.InputMap;
import engine.scene.Camera;

public final class FlyCam {
    public boolean active;
    public float speed = 5f;
    public float fastSpeed = 12f;

    public void update(float dt, Camera cam, InputMap input) {
        float s = (input.down("run") ? fastSpeed : speed) * dt;

        cam.moveForward(input.axis("back", "forward") * s);
        cam.moveRight(input.axis("left", "right") * s);
        cam.moveUp(input.axis("down", "up") * s);
    }
}