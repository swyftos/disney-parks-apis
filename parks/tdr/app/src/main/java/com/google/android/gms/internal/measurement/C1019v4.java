package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1019v4 {
    private static final C1019v4 c = new C1019v4();
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final InterfaceC1047z4 a = new C0901f4();

    private C1019v4() {
    }

    public static C1019v4 a() {
        return c;
    }

    public final InterfaceC1040y4 b(Class cls) {
        Q3.f(cls, "messageType");
        InterfaceC1040y4 interfaceC1040y4 = (InterfaceC1040y4) this.b.get(cls);
        if (interfaceC1040y4 != null) {
            return interfaceC1040y4;
        }
        InterfaceC1040y4 interfaceC1040y4A = this.a.a(cls);
        Q3.f(cls, "messageType");
        Q3.f(interfaceC1040y4A, "schema");
        InterfaceC1040y4 interfaceC1040y5 = (InterfaceC1040y4) this.b.putIfAbsent(cls, interfaceC1040y4A);
        return interfaceC1040y5 == null ? interfaceC1040y4A : interfaceC1040y5;
    }
}
