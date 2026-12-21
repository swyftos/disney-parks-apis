package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class b4 implements InterfaceFutureC3057s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WeakReference f29079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final W3 f29080b = new a4(this);

    b4(X3 x10) {
        this.f29079a = new WeakReference(x10);
    }

    final boolean a(Object obj) {
        return this.f29080b.c(obj);
    }

    final boolean b(Throwable th) {
        T1 t10 = new T1(th);
        AbstractC3062t0 abstractC3062t0 = W3.f28905f;
        W3 w10 = this.f29080b;
        if (!abstractC3062t0.d(w10, null, t10)) {
            return false;
        }
        W3.b(w10);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        X3 x10 = (X3) this.f29079a.get();
        boolean zCancel = this.f29080b.cancel(z10);
        if (!zCancel || x10 == null) {
            return zCancel;
        }
        x10.a();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f29080b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f29080b.f28907a instanceof U0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f29080b.isDone();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC3057s0
    public final void l(Runnable runnable, Executor executor) {
        this.f29080b.l(runnable, executor);
    }

    public final String toString() {
        return this.f29080b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f29080b.get(j10, timeUnit);
    }
}
