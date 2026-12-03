package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1239m0 implements Runnable {
    final Future a;
    final InterfaceC1234l0 b;

    RunnableC1239m0(Future future, InterfaceC1234l0 interfaceC1234l0) {
        this.a = future;
        this.b = interfaceC1234l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thA;
        Future future = this.a;
        if ((future instanceof AbstractC1303z0) && (thA = A0.a((AbstractC1303z0) future)) != null) {
            this.b.zza(thA);
            return;
        }
        try {
            if (!future.isDone()) {
                throw new IllegalStateException(C1253p.a("Future was expected to be done: %s", future));
            }
            boolean z = false;
            Future future2 = future;
            while (true) {
                try {
                    obj = future2.get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                    future2 = future2;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            this.b.a(obj);
        } catch (ExecutionException e) {
            this.b.zza(e.getCause());
        } catch (Throwable th2) {
            this.b.zza(th2);
        }
    }

    public final String toString() {
        C1218i c1218iA = C1228k.a(this);
        c1218iA.a(this.b);
        return c1218iA.toString();
    }
}
