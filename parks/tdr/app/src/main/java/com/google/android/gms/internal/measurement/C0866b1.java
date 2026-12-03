package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0866b1 {
    final C1035y a;
    final C1 b;
    final C1 c;
    final C0900f3 d;

    public C0866b1() {
        C1035y c1035y = new C1035y();
        this.a = c1035y;
        C1 c1 = new C1(null, c1035y);
        this.c = c1;
        this.b = c1.a();
        C0900f3 c0900f3 = new C0900f3();
        this.d = c0900f3;
        c1.g("require", new I6(c0900f3));
        c0900f3.a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.A0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new K6();
            }
        });
        c1.g("runtime.counter", new C0920i(Double.valueOf(0.0d)));
    }

    public final InterfaceC0980q a(C1 c1, C0859a2... c0859a2Arr) {
        InterfaceC0980q interfaceC0980qA = InterfaceC0980q.N;
        for (C0859a2 c0859a2 : c0859a2Arr) {
            interfaceC0980qA = E2.a(c0859a2);
            C0883d2.c(this.c);
            if ((interfaceC0980qA instanceof r) || (interfaceC0980qA instanceof C0973p)) {
                interfaceC0980qA = this.a.a(c1, interfaceC0980qA);
            }
        }
        return interfaceC0980qA;
    }
}
