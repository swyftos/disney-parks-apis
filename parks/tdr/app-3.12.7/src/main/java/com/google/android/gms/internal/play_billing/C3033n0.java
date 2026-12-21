package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3033n0 extends C3043p0 {
    public static InterfaceFutureC3057s0 a(Object obj) {
        return new C3048q0(obj);
    }

    public static InterfaceFutureC3057s0 b(InterfaceFutureC3057s0 interfaceFutureC3057s0, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return interfaceFutureC3057s0.isDone() ? interfaceFutureC3057s0 : C3087y0.z(interfaceFutureC3057s0, 28500L, timeUnit, scheduledExecutorService);
    }

    public static void c(InterfaceFutureC3057s0 interfaceFutureC3057s0, InterfaceC3023l0 interfaceC3023l0, Executor executor) {
        interfaceFutureC3057s0.l(new RunnableC3028m0(interfaceFutureC3057s0, interfaceC3023l0), executor);
    }
}
