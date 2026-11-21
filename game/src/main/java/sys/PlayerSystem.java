package sys;

import engine.core.Context;
import engine.core.GameSystem;
import engine.scene.Camera;
import game.FlyCam;
import game.Player;
import sys.OceanSystem;
import sys.RaftSystem;

public final class PlayerSystem implements GameSystem {
    private final OceanSystem ocean;
    private final RaftSystem raft;
    private final Player player = new Player();
    private final FlyCam flyCam = new FlyCam();

    public PlayerSystem(OceanSystem ocean, RaftSystem raft) {
        this.ocean = ocean;
        this.raft = raft;
    }

    @Override
    public void init(Context ctx) {
        player.position.set(raft.raft().deck.transform.position).add(0f, 0.5f, 0f);
    }

    @Override
    public void update(Context ctx) {
        Camera cam = ctx.scene.camera;

        if (ctx.input.pressed("toggle_fly")) {
            flyCam.active = !flyCam.active;
            if (!flyCam.active) player.position.set(cam.position).sub(0f, player.eyeHeight, 0f);
        }

        cam.look(ctx.input.mouseDX(), ctx.input.mouseDY());

        if (flyCam.active) flyCam.update(ctx.dt, cam, ctx.input);
        else player.update(ctx.dt, cam, ctx.input, raft.raft(), ocean.seaLevel(), ctx.time);
    }
}