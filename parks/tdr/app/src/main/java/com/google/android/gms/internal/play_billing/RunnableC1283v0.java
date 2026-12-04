package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1283v0 implements Runnable {
    C1298y0 a;

    RunnableC1283v0(C1298y0 c1298y0) {
        this.a = c1298y0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC1268s0 interfaceFutureC1268s0;
        C1298y0 c1298y0 = this.a;
        if (c1298y0 == null || (interfaceFutureC1268s0 = c1298y0.h) == null) {
            return;
        }
        this.a = null;
        if (interfaceFutureC1268s0.isDone()) {
            c1298y0.s(interfaceFutureC1268s0);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = c1298y0.i;
            c1298y0.i = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    c1298y0.r(new C1288w0(str, null));
                    throw th;
                }
            }
            c1298y0.r(new C1288w0(str + ": " + interfaceFutureC1268s0.toString(), null));
            interfaceFutureC1268s0.cancel(true);
        } catch (Throwable th2) {
            interfaceFutureC1268s0.cancel(true);
            throw th2;
        }
    }
}
