package engine.core;

public interface GameSystem extends AutoCloseable {
    default void init(Context ctx) {}
 
    default void update(Context ctx) {}
 
    @Override
    default void close() {}
}
 