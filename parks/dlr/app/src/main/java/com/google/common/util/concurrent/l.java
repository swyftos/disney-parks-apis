package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
class l<V> implements p<V> {
    static final p<?> b = new l(null);
    private static final o c = new o(l.class);
    private final V a;

    static final class a<V> extends com.google.common.util.concurrent.a.j<V> {
        static final a<Object> h;

        static {
            h = com.google.common.util.concurrent.a.d ? null : new a<>();
        }

        a() {
            cancel(false);
        }
    }

    static final class b<V> extends com.google.common.util.concurrent.a.j<V> {
        b(Throwable th) {
            C(th);
        }
    }

    l(V v) {
        this.a = v;
    }

    @Override // com.google.common.util.concurrent.p
    public void addListener(Runnable runnable, Executor executor) {
        com.google.common.base.s.t(runnable, "Runnable was null.");
        com.google.common.base.s.t(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.a + "]]";
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException {
        com.google.common.base.s.s(timeUnit);
        return get();
    }
}
