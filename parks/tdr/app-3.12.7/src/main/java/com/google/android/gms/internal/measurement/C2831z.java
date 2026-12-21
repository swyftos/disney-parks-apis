package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2831z extends AbstractC2817x {
    public C2831z() {
        this.f27702a.add(N.EQUALS);
        this.f27702a.add(N.GREATER_THAN);
        this.f27702a.add(N.GREATER_THAN_EQUALS);
        this.f27702a.add(N.IDENTITY_EQUALS);
        this.f27702a.add(N.IDENTITY_NOT_EQUALS);
        this.f27702a.add(N.LESS_THAN);
        this.f27702a.add(N.LESS_THAN_EQUALS);
        this.f27702a.add(N.NOT_EQUALS);
    }

    private static boolean c(InterfaceC2769q interfaceC2769q, InterfaceC2769q interfaceC2769q2) {
        if (interfaceC2769q.getClass().equals(interfaceC2769q2.getClass())) {
            if ((interfaceC2769q instanceof C2803v) || (interfaceC2769q instanceof C2755o)) {
                return true;
            }
            if (interfaceC2769q instanceof C2709i) {
                return (Double.isNaN(interfaceC2769q.b().doubleValue()) || Double.isNaN(interfaceC2769q2.b().doubleValue()) || interfaceC2769q.b().doubleValue() != interfaceC2769q2.b().doubleValue()) ? false : true;
            }
            if (interfaceC2769q instanceof C2796u) {
                return interfaceC2769q.a().equals(interfaceC2769q2.a());
            }
            if (interfaceC2769q instanceof C2693g) {
                return interfaceC2769q.h().equals(interfaceC2769q2.h());
            }
            return interfaceC2769q == interfaceC2769q2;
        }
        if (((interfaceC2769q instanceof C2803v) || (interfaceC2769q instanceof C2755o)) && ((interfaceC2769q2 instanceof C2803v) || (interfaceC2769q2 instanceof C2755o))) {
            return true;
        }
        boolean z10 = interfaceC2769q instanceof C2709i;
        if (z10 && (interfaceC2769q2 instanceof C2796u)) {
            return c(interfaceC2769q, new C2709i(interfaceC2769q2.b()));
        }
        boolean z11 = interfaceC2769q instanceof C2796u;
        if (z11 && (interfaceC2769q2 instanceof C2709i)) {
            return c(new C2709i(interfaceC2769q.b()), interfaceC2769q2);
        }
        if (interfaceC2769q instanceof C2693g) {
            return c(new C2709i(interfaceC2769q.b()), interfaceC2769q2);
        }
        if (interfaceC2769q2 instanceof C2693g) {
            return c(interfaceC2769q, new C2709i(interfaceC2769q2.b()));
        }
        if ((z11 || z10) && (interfaceC2769q2 instanceof InterfaceC2741m)) {
            return c(interfaceC2769q, new C2796u(interfaceC2769q2.a()));
        }
        if ((interfaceC2769q instanceof InterfaceC2741m) && ((interfaceC2769q2 instanceof C2796u) || (interfaceC2769q2 instanceof C2709i))) {
            return c(new C2796u(interfaceC2769q.a()), interfaceC2769q2);
        }
        return false;
    }

    private static boolean d(InterfaceC2769q interfaceC2769q, InterfaceC2769q interfaceC2769q2) {
        if (interfaceC2769q instanceof InterfaceC2741m) {
            interfaceC2769q = new C2796u(interfaceC2769q.a());
        }
        if (interfaceC2769q2 instanceof InterfaceC2741m) {
            interfaceC2769q2 = new C2796u(interfaceC2769q2.a());
        }
        if ((interfaceC2769q instanceof C2796u) && (interfaceC2769q2 instanceof C2796u)) {
            return interfaceC2769q.a().compareTo(interfaceC2769q2.a()) < 0;
        }
        double dDoubleValue = interfaceC2769q.b().doubleValue();
        double dDoubleValue2 = interfaceC2769q2.b().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    private static boolean e(InterfaceC2769q interfaceC2769q, InterfaceC2769q interfaceC2769q2) {
        if (interfaceC2769q instanceof InterfaceC2741m) {
            interfaceC2769q = new C2796u(interfaceC2769q.a());
        }
        if (interfaceC2769q2 instanceof InterfaceC2741m) {
            interfaceC2769q2 = new C2796u(interfaceC2769q2.a());
        }
        return (((interfaceC2769q instanceof C2796u) && (interfaceC2769q2 instanceof C2796u)) || !(Double.isNaN(interfaceC2769q.b().doubleValue()) || Double.isNaN(interfaceC2769q2.b().doubleValue()))) && !d(interfaceC2769q2, interfaceC2769q);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2817x
    public final InterfaceC2769q a(String str, C1 c10, List list) {
        boolean zC;
        boolean zC2;
        C2672d2.h(C2672d2.e(str).name(), 2, list);
        InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
        InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(1));
        int iOrdinal = C2672d2.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zC2 = c(interfaceC2769qB, interfaceC2769qB2);
            } else if (iOrdinal == 42) {
                zC = d(interfaceC2769qB, interfaceC2769qB2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zC = d(interfaceC2769qB2, interfaceC2769qB);
                        break;
                    case 38:
                        zC = e(interfaceC2769qB2, interfaceC2769qB);
                        break;
                    case 39:
                        zC = C2672d2.l(interfaceC2769qB, interfaceC2769qB2);
                        break;
                    case 40:
                        zC2 = C2672d2.l(interfaceC2769qB, interfaceC2769qB2);
                        break;
                    default:
                        return super.b(str);
                }
            } else {
                zC = e(interfaceC2769qB, interfaceC2769qB2);
            }
            zC = !zC2;
        } else {
            zC = c(interfaceC2769qB, interfaceC2769qB2);
        }
        return zC ? InterfaceC2769q.f27562S : InterfaceC2769q.f27563T;
    }
}
