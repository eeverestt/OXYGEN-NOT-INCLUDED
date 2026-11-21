package sys;

import engine.core.Context;
import engine.core.GameSystem;
import engine.gfx.Shader;
import engine.gfx.Texture;
import game.Raft;

public final class RaftSystem implements GameSystem {
    private final OceanSystem ocean;
    private Raft raft;

    public RaftSystem(OceanSystem ocean) { this.ocean = ocean; }

    public Raft raft() { return raft; }

    @Override
    public void init(Context ctx) {
        Shader basic = ctx.life.own(Shader.load("shaders/basic.vert", "shaders/basic.frag"));
        Texture top = ctx.life.own(Texture.load("textures/raft_topandbottom.png", true));
        Texture side = ctx.life.own(Texture.load("textures/raft_side.png", true));

        raft = ctx.life.own(new Raft(ctx.scene, basic, top, side, 0f, -12f));
        raft.update(0f, ocean.seaLevel());
    }

    @Override
    public void update(Context ctx) {
        raft.update(ctx.time, ocean.seaLevel());
    }
}
