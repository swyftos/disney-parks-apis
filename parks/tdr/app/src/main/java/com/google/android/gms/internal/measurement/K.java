package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K extends AbstractC1028x {
    protected K() {
        this.a.add(N.ADD);
        this.a.add(N.DIVIDE);
        this.a.add(N.MODULUS);
        this.a.add(N.MULTIPLY);
        this.a.add(N.NEGATE);
        this.a.add(N.POST_DECREMENT);
        this.a.add(N.POST_INCREMENT);
        this.a.add(N.PRE_DECREMENT);
        this.a.add(N.PRE_INCREMENT);
        this.a.add(N.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1028x
    public final InterfaceC0980q a(String str, C1 c1, List list) {
        N n = N.ADD;
        int iOrdinal = C0883d2.e(str).ordinal();
        if (iOrdinal == 0) {
            C0883d2.h(N.ADD.name(), 2, list);
            InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
            InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(1));
            return ((interfaceC0980qB instanceof InterfaceC0952m) || (interfaceC0980qB instanceof C1007u) || (interfaceC0980qB2 instanceof InterfaceC0952m) || (interfaceC0980qB2 instanceof C1007u)) ? new C1007u(String.valueOf(interfaceC0980qB.a()).concat(String.valueOf(interfaceC0980qB2.a()))) : new C0920i(Double.valueOf(interfaceC0980qB.b().doubleValue() + interfaceC0980qB2.b().doubleValue()));
        }
        if (iOrdinal == 21) {
            C0883d2.h(N.DIVIDE.name(), 2, list);
            return new C0920i(Double.valueOf(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue() / c1.b((InterfaceC0980q) list.get(1)).b().doubleValue()));
        }
        if (iOrdinal == 59) {
            C0883d2.h(N.SUBTRACT.name(), 2, list);
            return new C0920i(Double.valueOf(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue() + new C0920i(Double.valueOf(-c1.b((InterfaceC0980q) list.get(1)).b().doubleValue())).b().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            C0883d2.h(str, 2, list);
            InterfaceC0980q interfaceC0980qB3 = c1.b((InterfaceC0980q) list.get(0));
            c1.b((InterfaceC0980q) list.get(1));
            return interfaceC0980qB3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            C0883d2.h(str, 1, list);
            return c1.b((InterfaceC0980q) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                C0883d2.h(N.MODULUS.name(), 2, list);
                return new C0920i(Double.valueOf(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue() % c1.b((InterfaceC0980q) list.get(1)).b().doubleValue()));
            case 45:
                C0883d2.h(N.MULTIPLY.name(), 2, list);
                return new C0920i(Double.valueOf(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue() * c1.b((InterfaceC0980q) list.get(1)).b().doubleValue()));
            case 46:
                C0883d2.h(N.NEGATE.name(), 1, list);
                return new C0920i(Double.valueOf(-c1.b((InterfaceC0980q) list.get(0)).b().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
