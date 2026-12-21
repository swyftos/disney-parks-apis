package org.picocontainer.lifecycle;

import java.io.Serializable;
import org.picocontainer.ComponentAdapter;
import org.picocontainer.LifecycleStrategy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class NullLifecycleStrategy implements LifecycleStrategy, Serializable {
    @Override // org.picocontainer.LifecycleStrategy
    public void dispose(Object obj) {
    }

    @Override // org.picocontainer.LifecycleStrategy
    public boolean hasLifecycle(Class<?> cls) {
        return false;
    }

    @Override // org.picocontainer.LifecycleStrategy
    public boolean isLazy(ComponentAdapter<?> componentAdapter) {
        return false;
    }

    @Override // org.picocontainer.LifecycleStrategy
    public void start(Object obj) {
    }

    @Override // org.picocontainer.LifecycleStrategy
    public void stop(Object obj) {
    }
}
