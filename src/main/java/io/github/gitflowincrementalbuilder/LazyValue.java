package io.github.gitflowincrementalbuilder;

import java.util.function.Supplier;

class LazyValue<T> implements Supplier<T> {

    private T value;

    private final Supplier<T> initializer;

    public LazyValue(Supplier<T> initializer) {
        this.initializer = initializer;
    }

    @Override
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
