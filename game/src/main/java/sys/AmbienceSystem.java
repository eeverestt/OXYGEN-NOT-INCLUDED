package sys;

import engine.core.Context;
import engine.core.GameSystem;
import game.OceanAmbience;

public final class AmbienceSystem implements GameSystem {
    private final RaftSystem raft;
    private OceanAmbience ambience;

    public AmbienceSystem(RaftSystem raft) { this.raft = raft; }

    @Override
    public void init(Context ctx) {
        ambience = ctx.life.own(new OceanAmbience());
    }

    @Override
    public void update(Context ctx) {
        ambience.update(raft.raft());
    }
}