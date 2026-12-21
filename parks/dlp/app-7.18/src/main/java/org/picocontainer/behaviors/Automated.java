package org.picocontainer.behaviors;

import java.io.Serializable;
import org.picocontainer.ComponentAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class Automated<T> extends AbstractBehavior<T> implements org.picocontainer.Behavior<T>, Serializable {
    @Override // org.picocontainer.behaviors.AbstractBehavior, org.picocontainer.LifecycleStrategy
    public boolean hasLifecycle(Class<?> cls) {
        return true;
    }

    public Automated(ComponentAdapter<T> componentAdapter) {
        super(componentAdapter);
    }

    @Override // org.picocontainer.ComponentAdapter
    public String getDescriptor() {
        return "Automated";
    }
}
