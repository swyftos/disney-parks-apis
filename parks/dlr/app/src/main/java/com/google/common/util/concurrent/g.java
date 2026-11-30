package com.google.common.util.concurrent;

import com.google.common.collect.k0;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class g<V> extends k0 implements Future<V> {
    protected g() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return j().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return j().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return j().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return j().isDone();
    }

    protected abstract Future<? extends V> j();

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return j().get(j, timeUnit);
    }
}
