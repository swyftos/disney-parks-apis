package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2655b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C2824y f27362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C1 f27363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final C1 f27364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final C2689f3 f27365d;

    public C2655b1() {
        C2824y c2824y = new C2824y();
        this.f27362a = c2824y;
        C1 c10 = new C1(null, c2824y);
        this.f27364c = c10;
        this.f27363b = c10.a();
        C2689f3 c2689f3 = new C2689f3();
        this.f27365d = c2689f3;
        c10.g("require", new I6(c2689f3));
        c2689f3.a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.A0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new K6();
            }
        });
        c10.g("runtime.counter", new C2709i(Double.valueOf(0.0d)));
    }

    public final InterfaceC2769q a(C1 c10, C2648a2... c2648a2Arr) {
        InterfaceC2769q interfaceC2769qA = InterfaceC2769q.f27557N;
        for (C2648a2 c2648a2 : c2648a2Arr) {
            interfaceC2769qA = E2.a(c2648a2);
            C2672d2.c(this.f27364c);
            if ((interfaceC2769qA instanceof r) || (interfaceC2769qA instanceof C2762p)) {
                interfaceC2769qA = this.f27362a.a(c10, interfaceC2769qA);
            }
        }
        return interfaceC2769qA;
    }
}
