package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class b4 implements InterfaceFutureC1268s0 {
    final WeakReference a;
    private final W3 b = new a4(this);

    b4(X3 x3) {
        this.a = new WeakReference(x3);
    }

    final boolean a(Object obj) {
        return this.b.d(obj);
    }

    final boolean c(Throwable th) {
        T1 t1 = new T1(th);
        AbstractC1273t0 abstractC1273t0 = W3.f;
        W3 w3 = this.b;
        if (!abstractC1273t0.d(w3, null, t1)) {
            return false;
        }
        W3.c(w3);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        X3 x3 = (X3) this.a.get();
        boolean zCancel = this.b.cancel(z);
        if (!zCancel || x3 == null) {
            return zCancel;
        }
        x3.a();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.a instanceof U0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1268s0
    public final void l(Runnable runnable, Executor executor) {
        this.b.l(runnable, executor);
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.b.get(j, timeUnit);
    }
}
