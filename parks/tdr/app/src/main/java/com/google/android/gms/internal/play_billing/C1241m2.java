package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1241m2 {
    private static final C1241m2 c = new C1241m2();
    public static final /* synthetic */ int d = 0;
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final InterfaceC1261q2 a = new X1();

    private C1241m2() {
    }

    public static C1241m2 a() {
        return c;
    }

    public final InterfaceC1256p2 b(Class cls) {
        J1.c(cls, "messageType");
        ConcurrentMap concurrentMap = this.b;
        InterfaceC1256p2 interfaceC1256p2 = (InterfaceC1256p2) concurrentMap.get(cls);
        if (interfaceC1256p2 != null) {
            return interfaceC1256p2;
        }
        InterfaceC1256p2 interfaceC1256p2A = this.a.a(cls);
        J1.c(cls, "messageType");
        InterfaceC1256p2 interfaceC1256p3 = (InterfaceC1256p2) concurrentMap.putIfAbsent(cls, interfaceC1256p2A);
        return interfaceC1256p3 != null ? interfaceC1256p3 : interfaceC1256p2A;
    }
}
