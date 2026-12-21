package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2808v4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2808v4 f27687c = new C2808v4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f27689b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2836z4 f27688a = new C2690f4();

    private C2808v4() {
    }

    public static C2808v4 a() {
        return f27687c;
    }

    public final InterfaceC2829y4 b(Class cls) {
        Q3.f(cls, "messageType");
        InterfaceC2829y4 interfaceC2829y4 = (InterfaceC2829y4) this.f27689b.get(cls);
        if (interfaceC2829y4 != null) {
            return interfaceC2829y4;
        }
        InterfaceC2829y4 interfaceC2829y4A = this.f27688a.a(cls);
        Q3.f(cls, "messageType");
        Q3.f(interfaceC2829y4A, "schema");
        InterfaceC2829y4 interfaceC2829y5 = (InterfaceC2829y4) this.f27689b.putIfAbsent(cls, interfaceC2829y4A);
        return interfaceC2829y5 == null ? interfaceC2829y4A : interfaceC2829y5;
    }
}
