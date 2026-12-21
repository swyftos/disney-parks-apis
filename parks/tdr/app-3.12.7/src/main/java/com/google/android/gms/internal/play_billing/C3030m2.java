package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3030m2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C3030m2 f29160c = new C3030m2();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f29161d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f29163b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3050q2 f29162a = new X1();

    private C3030m2() {
    }

    public static C3030m2 a() {
        return f29160c;
    }

    public final InterfaceC3045p2 b(Class cls) {
        J1.c(cls, "messageType");
        ConcurrentMap concurrentMap = this.f29163b;
        InterfaceC3045p2 interfaceC3045p2 = (InterfaceC3045p2) concurrentMap.get(cls);
        if (interfaceC3045p2 != null) {
            return interfaceC3045p2;
        }
        InterfaceC3045p2 interfaceC3045p2A = this.f29162a.a(cls);
        J1.c(cls, "messageType");
        InterfaceC3045p2 interfaceC3045p3 = (InterfaceC3045p2) concurrentMap.putIfAbsent(cls, interfaceC3045p2A);
        return interfaceC3045p3 != null ? interfaceC3045p3 : interfaceC3045p2A;
    }
}
