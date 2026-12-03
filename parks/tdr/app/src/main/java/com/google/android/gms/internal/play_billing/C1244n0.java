package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1244n0 extends C1254p0 {
    public static InterfaceFutureC1268s0 a(Object obj) {
        return new C1259q0(obj);
    }

    public static InterfaceFutureC1268s0 b(InterfaceFutureC1268s0 interfaceFutureC1268s0, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return interfaceFutureC1268s0.isDone() ? interfaceFutureC1268s0 : C1298y0.z(interfaceFutureC1268s0, 28500L, timeUnit, scheduledExecutorService);
    }

    public static void c(InterfaceFutureC1268s0 interfaceFutureC1268s0, InterfaceC1234l0 interfaceC1234l0, Executor executor) {
        interfaceFutureC1268s0.l(new RunnableC1239m0(interfaceFutureC1268s0, interfaceC1234l0), executor);
    }
}
