package engine.core;

import engine.audio.Audio;
import engine.gfx.Renderer;
import engine.scene.Scene;
import engine.util.Disposer;

import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.glfw.GLFW.glfwGetTime;
import static org.lwjgl.opengl.GL33C.*;

public abstract class GameApp {
    protected Window window;
    protected final Scene scene = new Scene();
    protected final Renderer renderer = new Renderer();
    protected final InputMap input = new InputMap();
    protected Audio audio;
    protected final Disposer life = new Disposer();

    protected Key quitKey = Key.ESCAPE;

    private final List<GameSystem> systems = new ArrayList<>();
    private Context ctx;

    protected abstract void init();

    protected void update(float dt) {}

    protected void render() {}

    protected final <T extends GameSystem> T add(T system) {
        life.own(system);
        system.init(ctx);
        systems.add(system);
        return system;
    }

    public final void run(String title, int width, int height) {
        window = new Window(title, width, height, true);
        try {
            glEnable(GL_DEPTH_TEST);
            glEnable(GL_CULL_FACE);
            glCullFace(GL_BACK);
            glFrontFace(GL_CCW);

            audio = life.own(new Audio());
            life.own(renderer);
            ctx = new Context(window, scene, renderer, audio, input, life);

            init();

            double last = glfwGetTime();
            while (!window.shouldClose()) {
                double now = glfwGetTime();
                float dt = (float) Math.min(now - last, 0.1);
                last = now;
                ctx.dt = dt;
                ctx.time = (float) now;

                window.poll();
                if (quitKey != null && quitKey.pressed()) window.requestClose();

                update(dt);
                for (GameSystem s : systems) s.update(ctx);

                audio.listenTo(scene.camera);

                renderer.render(scene, window.width(), window.height(), ctx.time);
                render();
                window.swap();
            }
        } finally {
            life.close();
            window.close();
        }
    }
}