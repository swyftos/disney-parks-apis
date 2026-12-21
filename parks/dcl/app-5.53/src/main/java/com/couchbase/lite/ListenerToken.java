package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class ListenerToken implements AutoCloseable {
    private final AtomicBoolean active = new AtomicBoolean(true);
    private final Executor executor;
    private final Fn.Consumer<ListenerToken> onRemove;

    protected ListenerToken(Executor executor, Fn.Consumer<ListenerToken> consumer) {
        this.executor = executor;
        this.onRemove = (Fn.Consumer) Preconditions.assertNotNull(consumer, "onRemove task");
    }

    public String toString() {
        return " on " + this.executor + " then " + this.onRemove;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        remove();
    }

    public void remove() {
        if (this.active.getAndSet(false)) {
            this.onRemove.accept(this);
        }
    }

    protected void send(Runnable runnable) {
        getExecutor().execute(runnable);
    }

    boolean isActive() {
        return this.active.get();
    }

    Executor getExecutor() {
        Executor executor = this.executor;
        return executor != null ? executor : CouchbaseLiteInternal.getExecutionService().getDefaultExecutor();
    }
}
