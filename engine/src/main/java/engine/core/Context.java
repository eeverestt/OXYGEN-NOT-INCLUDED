package engine.core;

import engine.audio.Audio;
import engine.gfx.Renderer;
import engine.scene.Scene;
import engine.util.Disposer;

public final class Context {
    public final Window window;
    public final Scene scene;
    public final Renderer renderer;
    public final Audio audio;
    public final InputMap input;
    public final Disposer life;

    public float dt;
    public float time;

    Context(Window window, Scene scene, Renderer renderer, Audio audio, InputMap input, Disposer life) {
        this.window = window;
        this.scene = scene;
        this.renderer = renderer;
        this.audio = audio;
        this.input = input;
        this.life = life;
    }
}