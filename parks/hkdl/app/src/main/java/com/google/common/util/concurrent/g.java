package com.google.common.util.concurrent;

import com.google.common.collect.b0;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class g<V> extends b0 implements Future<V> {
    protected g() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return i().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return i().get();
    }

    protected abstract Future<? extends V> i();

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return i().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return i().isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return i().get(j, timeUnit);
    }
}
