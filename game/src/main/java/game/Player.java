package game;

import engine.core.InputMap;
import engine.scene.Camera;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Player {
    public final Vector3f position = new Vector3f();

    public float eyeHeight = 1.6f;
    public float walkSpeed = 4f;
    public float runSpeed = 7f;
    public float swimSpeed = 2f;
    public float jumpSpeed = 7f;
    public float gravity = 20f;
    public float swimDepth = 1.0f;

    public float groundSmoothing = 12f;
    public float airDecay = 10f;

    public boolean onGround;
    public boolean swimming;

    private float velocityY;
    private float renderY;
    private boolean renderInit;

    private final Matrix4f toRaft = new Matrix4f();
    private final Vector3f local = new Vector3f();
    private final Vector3f deckPoint = new Vector3f();

    public void update(float delta, Camera cam, InputMap input, Raft raft, float seaLevel, float time) {
        float prevY = position.y;

        Vector3f forward = cam.forward();
        Vector3f right = cam.right();
        float flat = (float) Math.sqrt(forward.x * forward.x + forward.z * forward.z);
        float fx = forward.x / flat, fz = forward.z / flat;

        float walk = input.axis("back", "forward");
        float strafe = input.axis("left", "right");
        float moveX = fx * walk + right.x * strafe;
        float moveZ = fz * walk + right.z * strafe;

        float length = (float) Math.sqrt(moveX * moveX + moveZ * moveZ);
        if (length > 0f) {
            float speed = swimming ? swimSpeed : input.down("run") ? runSpeed : walkSpeed;
            position.x += moveX / length * speed * delta;
            position.z += moveZ / length * speed * delta;
        }

        if (input.pressed("jump") && (onGround || swimming)) velocityY = jumpSpeed;

        velocityY -= gravity * delta;
        position.y += velocityY * delta;

        boolean wasOnGround = onGround;
        onGround = false;
        swimming = false;

        float deck = deckHeight(raft);
        float snap = wasOnGround ? 0.3f : 0f;
        if (!Float.isNaN(deck) && velocityY <= 0f && position.y <= deck + snap && position.y > deck - 0.6f) {
            position.y = deck;
            velocityY = 0f;
            onGround = true;
        }

        float water = seaLevel + Waves.height(position.x, position.z, time);
        if (!onGround && position.y < water - swimDepth) {
            position.y = water - swimDepth;
            if (velocityY < 0f) velocityY = 0f;
            swimming = true;
        }

        updateRenderY(delta, prevY);

        cam.position.set(position.x, renderY + eyeHeight, position.z);
    }

    private void updateRenderY(float delta, float prevY) {
        if (!renderInit) {
            renderY = position.y;
            renderInit = true;
            return;
        }

        if (onGround || swimming) {
            float t = 1f - (float) Math.exp(-groundSmoothing * delta);
            renderY += (position.y - renderY) * t;
        } else {
            float offset = renderY - prevY;
            offset *= (float) Math.exp(-airDecay * delta);
            renderY = position.y + offset;
        }
    }

    private float deckHeight(Raft raft) {
        raft.deck.transform.matrix().invert(toRaft);
        toRaft.transformPosition(local.set(position));
        if (Math.abs(local.x) > raft.width / 2f || Math.abs(local.z) > raft.length / 2f) return Float.NaN;

        raft.deck.transform.matrix().transformPosition(deckPoint.set(local.x, raft.thickness / 2f, local.z));
        return deckPoint.y;
    }
}