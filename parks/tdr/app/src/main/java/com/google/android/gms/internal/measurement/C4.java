package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C4 extends AbstractC0928j {
    final /* synthetic */ D5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4(C0878c5 c0878c5, String str, D5 d9) {
        super("getValue");
        this.c = d9;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        C0883d2.h("getValue", 2, list);
        InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
        InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(1));
        String strL = this.c.l(interfaceC0980qB.a());
        return strL != null ? new C1007u(strL) : interfaceC0980qB2;
    }
}
