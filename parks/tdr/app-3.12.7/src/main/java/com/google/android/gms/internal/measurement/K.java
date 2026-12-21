package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K extends AbstractC2817x {
    protected K() {
        this.f27702a.add(N.ADD);
        this.f27702a.add(N.DIVIDE);
        this.f27702a.add(N.MODULUS);
        this.f27702a.add(N.MULTIPLY);
        this.f27702a.add(N.NEGATE);
        this.f27702a.add(N.POST_DECREMENT);
        this.f27702a.add(N.POST_INCREMENT);
        this.f27702a.add(N.PRE_DECREMENT);
        this.f27702a.add(N.PRE_INCREMENT);
        this.f27702a.add(N.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2817x
    public final InterfaceC2769q a(String str, C1 c10, List list) {
        N n10 = N.ADD;
        int iOrdinal = C2672d2.e(str).ordinal();
        if (iOrdinal == 0) {
            C2672d2.h(N.ADD.name(), 2, list);
            InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
            InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(1));
            return ((interfaceC2769qB instanceof InterfaceC2741m) || (interfaceC2769qB instanceof C2796u) || (interfaceC2769qB2 instanceof InterfaceC2741m) || (interfaceC2769qB2 instanceof C2796u)) ? new C2796u(String.valueOf(interfaceC2769qB.a()).concat(String.valueOf(interfaceC2769qB2.a()))) : new C2709i(Double.valueOf(interfaceC2769qB.b().doubleValue() + interfaceC2769qB2.b().doubleValue()));
        }
        if (iOrdinal == 21) {
            C2672d2.h(N.DIVIDE.name(), 2, list);
            return new C2709i(Double.valueOf(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue() / c10.b((InterfaceC2769q) list.get(1)).b().doubleValue()));
        }
        if (iOrdinal == 59) {
            C2672d2.h(N.SUBTRACT.name(), 2, list);
            return new C2709i(Double.valueOf(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue() + new C2709i(Double.valueOf(-c10.b((InterfaceC2769q) list.get(1)).b().doubleValue())).b().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            C2672d2.h(str, 2, list);
            InterfaceC2769q interfaceC2769qB3 = c10.b((InterfaceC2769q) list.get(0));
            c10.b((InterfaceC2769q) list.get(1));
            return interfaceC2769qB3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            C2672d2.h(str, 1, list);
            return c10.b((InterfaceC2769q) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                C2672d2.h(N.MODULUS.name(), 2, list);
                return new C2709i(Double.valueOf(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue() % c10.b((InterfaceC2769q) list.get(1)).b().doubleValue()));
            case 45:
                C2672d2.h(N.MULTIPLY.name(), 2, list);
                return new C2709i(Double.valueOf(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue() * c10.b((InterfaceC2769q) list.get(1)).b().doubleValue()));
            case 46:
                C2672d2.h(N.NEGATE.name(), 1, list);
                return new C2709i(Double.valueOf(-c10.b((InterfaceC2769q) list.get(0)).b().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
