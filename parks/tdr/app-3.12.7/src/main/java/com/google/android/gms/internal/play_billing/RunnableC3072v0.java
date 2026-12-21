package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3072v0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    C3087y0 f29205a;

    RunnableC3072v0(C3087y0 c3087y0) {
        this.f29205a = c3087y0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC3057s0 interfaceFutureC3057s0;
        C3087y0 c3087y0 = this.f29205a;
        if (c3087y0 == null || (interfaceFutureC3057s0 = c3087y0.f29278h) == null) {
            return;
        }
        this.f29205a = null;
        if (interfaceFutureC3057s0.isDone()) {
            c3087y0.s(interfaceFutureC3057s0);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = c3087y0.f29279i;
            c3087y0.f29279i = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    c3087y0.r(new C3077w0(str, null));
                    throw th;
                }
            }
            c3087y0.r(new C3077w0(str + ": " + interfaceFutureC3057s0.toString(), null));
            interfaceFutureC3057s0.cancel(true);
        } catch (Throwable th2) {
            interfaceFutureC3057s0.cancel(true);
            throw th2;
        }
    }
}
