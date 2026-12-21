package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C4 extends AbstractC2717j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ D5 f27076c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4(C2667c5 c2667c5, String str, D5 d10) {
        super("getValue");
        this.f27076c = d10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        C2672d2.h("getValue", 2, list);
        InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
        InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(1));
        String strL = this.f27076c.l(interfaceC2769qB.a());
        return strL != null ? new C2796u(strL) : interfaceC2769qB2;
    }
}
