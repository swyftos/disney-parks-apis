package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E extends AbstractC2817x {
    protected E() {
        this.f27702a.add(N.AND);
        this.f27702a.add(N.NOT);
        this.f27702a.add(N.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2817x
    public final InterfaceC2769q a(String str, C1 c10, List list) {
        N n10 = N.ADD;
        int iOrdinal = C2672d2.e(str).ordinal();
        if (iOrdinal == 1) {
            C2672d2.h(N.AND.name(), 2, list);
            InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
            return !interfaceC2769qB.h().booleanValue() ? interfaceC2769qB : c10.b((InterfaceC2769q) list.get(1));
        }
        if (iOrdinal == 47) {
            C2672d2.h(N.NOT.name(), 1, list);
            return new C2693g(Boolean.valueOf(!c10.b((InterfaceC2769q) list.get(0)).h().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.b(str);
        }
        C2672d2.h(N.OR.name(), 2, list);
        InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(0));
        return interfaceC2769qB2.h().booleanValue() ? interfaceC2769qB2 : c10.b((InterfaceC2769q) list.get(1));
    }
}
