package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Q1 {
    private static final Q1 c = new Q1();
    public static final /* synthetic */ int d = 0;
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final InterfaceC1062c2 a = new A1();

    private Q1() {
    }

    public static Q1 a() {
        return c;
    }

    public final InterfaceC1057b2 b(Class cls) {
        C1111m1.c(cls, "messageType");
        InterfaceC1057b2 interfaceC1057b2 = (InterfaceC1057b2) this.b.get(cls);
        if (interfaceC1057b2 != null) {
            return interfaceC1057b2;
        }
        InterfaceC1057b2 interfaceC1057b2A = this.a.a(cls);
        C1111m1.c(cls, "messageType");
        InterfaceC1057b2 interfaceC1057b3 = (InterfaceC1057b2) this.b.putIfAbsent(cls, interfaceC1057b2A);
        return interfaceC1057b3 == null ? interfaceC1057b2A : interfaceC1057b3;
    }
}
