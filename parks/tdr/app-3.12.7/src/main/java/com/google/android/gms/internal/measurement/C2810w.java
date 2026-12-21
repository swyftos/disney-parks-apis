package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2810w extends AbstractC2817x {
    public C2810w() {
        this.f27702a.add(N.BITWISE_AND);
        this.f27702a.add(N.BITWISE_LEFT_SHIFT);
        this.f27702a.add(N.BITWISE_NOT);
        this.f27702a.add(N.BITWISE_OR);
        this.f27702a.add(N.BITWISE_RIGHT_SHIFT);
        this.f27702a.add(N.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f27702a.add(N.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2817x
    public final InterfaceC2769q a(String str, C1 c10, List list) {
        N n10 = N.ADD;
        switch (C2672d2.e(str).ordinal()) {
            case 4:
                C2672d2.h(N.BITWISE_AND.name(), 2, list);
                return new C2709i(Double.valueOf(C2672d2.b(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue()) & C2672d2.b(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue())));
            case 5:
                C2672d2.h(N.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new C2709i(Double.valueOf(C2672d2.b(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue()) << ((int) (C2672d2.d(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue()) & 31))));
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                C2672d2.h(N.BITWISE_NOT.name(), 1, list);
                return new C2709i(Double.valueOf(~C2672d2.b(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue())));
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                C2672d2.h(N.BITWISE_OR.name(), 2, list);
                return new C2709i(Double.valueOf(C2672d2.b(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue()) | C2672d2.b(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue())));
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                C2672d2.h(N.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new C2709i(Double.valueOf(C2672d2.b(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue()) >> ((int) (C2672d2.d(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue()) & 31))));
            case 9:
                C2672d2.h(N.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new C2709i(Double.valueOf(C2672d2.d(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue()) >>> ((int) (C2672d2.d(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue()) & 31))));
            case 10:
                C2672d2.h(N.BITWISE_XOR.name(), 2, list);
                return new C2709i(Double.valueOf(C2672d2.b(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue()) ^ C2672d2.b(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
