package org.picocontainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface LifecycleStrategy {
    void dispose(Object obj);

    boolean hasLifecycle(Class<?> cls);

    boolean isLazy(ComponentAdapter<?> componentAdapter);

    void start(Object obj);

    void stop(Object obj);
}
