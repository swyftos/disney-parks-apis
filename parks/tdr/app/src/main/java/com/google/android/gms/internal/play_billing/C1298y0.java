package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1298y0 extends C1224j0 {
    private InterfaceFutureC1268s0 h;
    private ScheduledFuture i;

    private C1298y0(InterfaceFutureC1268s0 interfaceFutureC1268s0) {
        this.h = interfaceFutureC1268s0;
    }

    static InterfaceFutureC1268s0 z(InterfaceFutureC1268s0 interfaceFutureC1268s0, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        C1298y0 c1298y0 = new C1298y0(interfaceFutureC1268s0);
        RunnableC1283v0 runnableC1283v0 = new RunnableC1283v0(c1298y0);
        c1298y0.i = scheduledExecutorService.schedule(runnableC1283v0, 28500L, timeUnit);
        interfaceFutureC1268s0.l(runnableC1283v0, EnumC1219i0.INSTANCE);
        return c1298y0;
    }

    @Override // com.google.android.gms.internal.play_billing.W
    protected final String n() {
        InterfaceFutureC1268s0 interfaceFutureC1268s0 = this.h;
        ScheduledFuture scheduledFuture = this.i;
        if (interfaceFutureC1268s0 == null) {
            return null;
        }
        String str = "inputFuture=[" + interfaceFutureC1268s0.toString() + "]";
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
        InterfaceFutureC1268s0 interfaceFutureC1268s0 = this.h;
        if ((this.a instanceof Q) & (interfaceFutureC1268s0 != null)) {
            Object obj = this.a;
            interfaceFutureC1268s0.cancel((obj instanceof Q) && ((Q) obj).a);
        }
        ScheduledFuture scheduledFuture = this.i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.h = null;
        this.i = null;
    }
}
