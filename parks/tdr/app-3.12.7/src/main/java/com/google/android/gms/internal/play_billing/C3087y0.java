package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3087y0 extends C3013j0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceFutureC3057s0 f29278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduledFuture f29279i;

    private C3087y0(InterfaceFutureC3057s0 interfaceFutureC3057s0) {
        this.f29278h = interfaceFutureC3057s0;
    }

    static InterfaceFutureC3057s0 z(InterfaceFutureC3057s0 interfaceFutureC3057s0, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        C3087y0 c3087y0 = new C3087y0(interfaceFutureC3057s0);
        RunnableC3072v0 runnableC3072v0 = new RunnableC3072v0(c3087y0);
        c3087y0.f29279i = scheduledExecutorService.schedule(runnableC3072v0, 28500L, timeUnit);
        interfaceFutureC3057s0.l(runnableC3072v0, EnumC3008i0.INSTANCE);
        return c3087y0;
    }

    @Override // com.google.android.gms.internal.play_billing.W
    protected final String n() {
        InterfaceFutureC3057s0 interfaceFutureC3057s0 = this.f29278h;
        ScheduledFuture scheduledFuture = this.f29279i;
        if (interfaceFutureC3057s0 == null) {
            return null;
        }
        String str = "inputFuture=[" + interfaceFutureC3057s0.toString() + "]";
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return str + ", remaining delay=[" + delay + " ms]";
            }
        }
        return str;
    }

    @Override // com.google.android.gms.internal.play_billing.W
    protected final void p() {
        InterfaceFutureC3057s0 interfaceFutureC3057s0 = this.f29278h;
        if ((this.f29085a instanceof Q) & (interfaceFutureC3057s0 != null)) {
            Object obj = this.f29085a;
            interfaceFutureC3057s0.cancel((obj instanceof Q) && ((Q) obj).f28864a);
        }
        ScheduledFuture scheduledFuture = this.f29279i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f29278h = null;
        this.f29279i = null;
    }
}
