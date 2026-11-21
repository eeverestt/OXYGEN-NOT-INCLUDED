package sys;

import engine.core.Context;
import engine.core.GameSystem;
import engine.gfx.Material;
import engine.gfx.Mesh;
import engine.gfx.Shader;
import engine.scene.Entity;

public final class OceanSystem implements GameSystem {
    private static final float SEA_LEVEL = -1.0f;

    private Entity entity;

    @Override
    public void init(Context ctx) {
        Shader shader = ctx.life.own(Shader.load("shaders/game/ocean.vert", "shaders/game/ocean.frag"));
        Mesh mesh = ctx.life.own(Mesh.grid(256, 200.0f, 1.0f));

        entity = ctx.scene.add(new Entity(mesh, new Material(shader)).named("ocean"));
        entity.transform.position.set(0f, SEA_LEVEL, 0f);
    }

    public float seaLevel() {
        return entity.transform.position.y;
    }
}
