import engine.core.GameApp;
import engine.core.Key;
import sys.*;

public final class Game extends GameApp {
    @Override
    protected void init() {
        input.bind("forward", Key.W)
                .bind("back", Key.S)
                .bind("left", Key.A)
                .bind("right", Key.D)
                .bind("run", Key.LEFT_SHIFT)
                .bind("jump", Key.SPACE)
                .bind("up", Key.SPACE)
                .bind("down", Key.LEFT_CONTROL)
                .bind("toggle_fly", Key.F);
        input.captureMouse(true);

        add(new FogSystem(0x18151b));
        OceanSystem ocean = add(new OceanSystem());
        RaftSystem raft = add(new RaftSystem(ocean));
        add(new PlayerSystem(ocean, raft));
        add(new AmbienceSystem(raft));

        scene.camera.position.set(0, 2, 6);
    }

    public static void main(String[] args) {
        new Game().run("Abyssaline", 1280, 720);
    }
}
