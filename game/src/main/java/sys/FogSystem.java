package sys;

import engine.core.Context;
import engine.core.GameSystem;
import post.FogEffect;

public final class FogSystem implements GameSystem {
    private final int color;
    public FogEffect fog;

    public FogSystem(int color) { this.color = color; }

    @Override
    public void init(Context ctx) {
        fog = ctx.life.own(new FogEffect().setColor(color));
        ctx.renderer.effects().add(fog.effect());
        ctx.scene.clearColor.set(fog.color);
    }
}
 