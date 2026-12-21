package org.picocontainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public interface LifecycleStrategy {
    void dispose(Object obj);

    boolean hasLifecycle(Class<?> cls);

    boolean isLazy(ComponentAdapter<?> componentAdapter);

    void start(Object obj);

    void stop(Object obj);
}
