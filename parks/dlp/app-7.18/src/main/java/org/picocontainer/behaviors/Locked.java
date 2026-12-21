package org.picocontainer.behaviors;

import java.lang.reflect.Type;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.picocontainer.ComponentAdapter;
import org.picocontainer.PicoCompositionException;
import org.picocontainer.PicoContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class Locked<T> extends AbstractBehavior<T> {
    private Lock lock;

    public Locked(ComponentAdapter<T> componentAdapter) {
        super(componentAdapter);
        this.lock = new ReentrantLock();
    }

    @Override // org.picocontainer.behaviors.AbstractBehavior, org.picocontainer.ComponentAdapter
    public T getComponentInstance(PicoContainer picoContainer, Type type) throws PicoCompositionException {
        this.lock.lock();
        try {
            return (T) super.getComponentInstance(picoContainer, type);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // org.picocontainer.ComponentAdapter
    public String getDescriptor() {
        return "Locked";
    }
}
