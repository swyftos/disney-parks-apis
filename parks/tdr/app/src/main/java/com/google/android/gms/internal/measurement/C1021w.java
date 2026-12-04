package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1021w extends AbstractC1028x {
    public C1021w() {
        this.a.add(N.BITWISE_AND);
        this.a.add(N.BITWISE_LEFT_SHIFT);
        this.a.add(N.BITWISE_NOT);
        this.a.add(N.BITWISE_OR);
        this.a.add(N.BITWISE_RIGHT_SHIFT);
        this.a.add(N.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.a.add(N.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1028x
    public final InterfaceC0980q a(String str, C1 c1, List list) {
        N n = N.ADD;
        switch (C0883d2.e(str).ordinal()) {
            case 4:
                C0883d2.h(N.BITWISE_AND.name(), 2, list);
                return new C0920i(Double.valueOf(C0883d2.b(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue()) & C0883d2.b(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue())));
            case 5:
                C0883d2.h(N.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new C0920i(Double.valueOf(C0883d2.b(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue()) << ((int) (C0883d2.d(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue()) & 31))));
            case 6:
                C0883d2.h(N.BITWISE_NOT.name(), 1, list);
                return new C0920i(Double.valueOf(~C0883d2.b(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue())));
            case 7:
                C0883d2.h(N.BITWISE_OR.name(), 2, list);
                return new C0920i(Double.valueOf(C0883d2.b(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue()) | C0883d2.b(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue())));
            case 8:
                C0883d2.h(N.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new C0920i(Double.valueOf(C0883d2.b(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue()) >> ((int) (C0883d2.d(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue()) & 31))));
            case 9:
                C0883d2.h(N.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new C0920i(Double.valueOf(C0883d2.d(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue()) >>> ((int) (C0883d2.d(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue()) & 31))));
            case 10:
                C0883d2.h(N.BITWISE_XOR.name(), 2, list);
                return new C0920i(Double.valueOf(C0883d2.b(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue()) ^ C0883d2.b(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
