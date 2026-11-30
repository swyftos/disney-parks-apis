package org.apache.commons.lang3.concurrent;

import androidx.compose.animation.core.MutatorMutex$;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public abstract class AtomicInitializer<T> implements ConcurrentInitializer<T> {
    private final AtomicReference<T> reference = new AtomicReference<>();

    protected abstract T initialize() throws ConcurrentException;

    @Override // org.apache.commons.lang3.concurrent.ConcurrentInitializer
    public T get() throws ConcurrentException {
        T tInitialize = this.reference.get();
        if (tInitialize == null) {
            tInitialize = initialize();
            if (!MutatorMutex$.ExternalSyntheticBackportWithForwarding0.m(this.reference, (Object) null, tInitialize)) {
                return this.reference.get();
            }
        }
        return tInitialize;
    }
}
