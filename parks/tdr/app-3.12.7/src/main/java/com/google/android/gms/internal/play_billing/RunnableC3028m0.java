package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3028m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Future f29158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC3023l0 f29159b;

    RunnableC3028m0(Future future, InterfaceC3023l0 interfaceC3023l0) {
        this.f29158a = future;
        this.f29159b = interfaceC3023l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thA;
        Future future = this.f29158a;
        if ((future instanceof AbstractC3092z0) && (thA = A0.a((AbstractC3092z0) future)) != null) {
            this.f29159b.zza(thA);
            return;
        }
        try {
            if (!future.isDone()) {
                throw new IllegalStateException(C3042p.a("Future was expected to be done: %s", future));
            }
            boolean z10 = false;
            Future future2 = future;
            while (true) {
                try {
                    obj = future2.get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                    future2 = future2;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            this.f29159b.a(obj);
        } catch (ExecutionException e10) {
            this.f29159b.zza(e10.getCause());
        } catch (Throwable th2) {
            this.f29159b.zza(th2);
        }
    }

    public final String toString() {
        C3007i c3007iA = C3017k.a(this);
        c3007iA.a(this.f29159b);
        return c3007iA.toString();
    }
}
