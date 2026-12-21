package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Q1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Q1 f27830c = new Q1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f27831d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f27833b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2851c2 f27832a = new A1();

    private Q1() {
    }

    public static Q1 a() {
        return f27830c;
    }

    public final InterfaceC2846b2 b(Class cls) {
        C2900m1.c(cls, "messageType");
        InterfaceC2846b2 interfaceC2846b2 = (InterfaceC2846b2) this.f27833b.get(cls);
        if (interfaceC2846b2 != null) {
            return interfaceC2846b2;
        }
        InterfaceC2846b2 interfaceC2846b2A = this.f27832a.a(cls);
        C2900m1.c(cls, "messageType");
        InterfaceC2846b2 interfaceC2846b3 = (InterfaceC2846b2) this.f27833b.putIfAbsent(cls, interfaceC2846b2A);
        return interfaceC2846b3 == null ? interfaceC2846b2A : interfaceC2846b3;
    }
}
