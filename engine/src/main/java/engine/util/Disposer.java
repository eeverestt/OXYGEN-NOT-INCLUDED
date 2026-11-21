package engine.util;

import java.util.ArrayDeque;
import java.util.Deque;

public final class Disposer implements AutoCloseable {
    private final Deque<AutoCloseable> items = new ArrayDeque<>();

    public <T extends AutoCloseable> T own(T item) {
        if (item != null) items.push(item);
        return item;
    }

    @Override
    public void close() {
        while (!items.isEmpty()) {
            try {
                items.pop().close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
