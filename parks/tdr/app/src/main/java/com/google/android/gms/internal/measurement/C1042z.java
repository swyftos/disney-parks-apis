package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1042z extends AbstractC1028x {
    public C1042z() {
        this.a.add(N.EQUALS);
        this.a.add(N.GREATER_THAN);
        this.a.add(N.GREATER_THAN_EQUALS);
        this.a.add(N.IDENTITY_EQUALS);
        this.a.add(N.IDENTITY_NOT_EQUALS);
        this.a.add(N.LESS_THAN);
        this.a.add(N.LESS_THAN_EQUALS);
        this.a.add(N.NOT_EQUALS);
    }

    private static boolean c(InterfaceC0980q interfaceC0980q, InterfaceC0980q interfaceC0980q2) {
        if (interfaceC0980q.getClass().equals(interfaceC0980q2.getClass())) {
            if ((interfaceC0980q instanceof C1014v) || (interfaceC0980q instanceof C0966o)) {
                return true;
            }
            if (interfaceC0980q instanceof C0920i) {
                return (Double.isNaN(interfaceC0980q.b().doubleValue()) || Double.isNaN(interfaceC0980q2.b().doubleValue()) || interfaceC0980q.b().doubleValue() != interfaceC0980q2.b().doubleValue()) ? false : true;
            }
            if (interfaceC0980q instanceof C1007u) {
                return interfaceC0980q.a().equals(interfaceC0980q2.a());
            }
            if (interfaceC0980q instanceof C0904g) {
                return interfaceC0980q.h().equals(interfaceC0980q2.h());
            }
            return interfaceC0980q == interfaceC0980q2;
        }
        if (((interfaceC0980q instanceof C1014v) || (interfaceC0980q instanceof C0966o)) && ((interfaceC0980q2 instanceof C1014v) || (interfaceC0980q2 instanceof C0966o))) {
            return true;
        }
        boolean z = interfaceC0980q instanceof C0920i;
        if (z && (interfaceC0980q2 instanceof C1007u)) {
            return c(interfaceC0980q, new C0920i(interfaceC0980q2.b()));
        }
        boolean z2 = interfaceC0980q instanceof C1007u;
        if (z2 && (interfaceC0980q2 instanceof C0920i)) {
            return c(new C0920i(interfaceC0980q.b()), interfaceC0980q2);
        }
        if (interfaceC0980q instanceof C0904g) {
            return c(new C0920i(interfaceC0980q.b()), interfaceC0980q2);
        }
        if (interfaceC0980q2 instanceof C0904g) {
            return c(interfaceC0980q, new C0920i(interfaceC0980q2.b()));
        }
        if ((z2 || z) && (interfaceC0980q2 instanceof InterfaceC0952m)) {
            return c(interfaceC0980q, new C1007u(interfaceC0980q2.a()));
        }
        if ((interfaceC0980q instanceof InterfaceC0952m) && ((interfaceC0980q2 instanceof C1007u) || (interfaceC0980q2 instanceof C0920i))) {
            return c(new C1007u(interfaceC0980q.a()), interfaceC0980q2);
        }
        return false;
    }

    private static boolean d(InterfaceC0980q interfaceC0980q, InterfaceC0980q interfaceC0980q2) {
        if (interfaceC0980q instanceof InterfaceC0952m) {
            interfaceC0980q = new C1007u(interfaceC0980q.a());
        }
        if (interfaceC0980q2 instanceof InterfaceC0952m) {
            interfaceC0980q2 = new C1007u(interfaceC0980q2.a());
        }
        if ((interfaceC0980q instanceof C1007u) && (interfaceC0980q2 instanceof C1007u)) {
            return interfaceC0980q.a().compareTo(interfaceC0980q2.a()) < 0;
        }
        double dDoubleValue = interfaceC0980q.b().doubleValue();
        double dDoubleValue2 = interfaceC0980q2.b().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    private static boolean e(InterfaceC0980q interfaceC0980q, InterfaceC0980q interfaceC0980q2) {
        if (interfaceC0980q instanceof InterfaceC0952m) {
            interfaceC0980q = new C1007u(interfaceC0980q.a());
        }
        if (interfaceC0980q2 instanceof InterfaceC0952m) {
            interfaceC0980q2 = new C1007u(interfaceC0980q2.a());
        }
        return (((interfaceC0980q instanceof C1007u) && (interfaceC0980q2 instanceof C1007u)) || !(Double.isNaN(interfaceC0980q.b().doubleValue()) || Double.isNaN(interfaceC0980q2.b().doubleValue()))) && !d(interfaceC0980q2, interfaceC0980q);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1028x
    public final InterfaceC0980q a(String str, C1 c1, List list) {
        boolean zC;
        boolean zC2;
        C0883d2.h(C0883d2.e(str).name(), 2, list);
        InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
        InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(1));
        int iOrdinal = C0883d2.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zC2 = c(interfaceC0980qB, interfaceC0980qB2);
            } else if (iOrdinal == 42) {
                zC = d(interfaceC0980qB, interfaceC0980qB2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zC = d(interfaceC0980qB2, interfaceC0980qB);
                        break;
                    case 38:
                        zC = e(interfaceC0980qB2, interfaceC0980qB);
                        break;
                    case 39:
                        zC = C0883d2.l(interfaceC0980qB, interfaceC0980qB2);
                        break;
                    case 40:
                        zC2 = C0883d2.l(interfaceC0980qB, interfaceC0980qB2);
                        break;
                    default:
                        return super.b(str);
                }
            } else {
                zC = e(interfaceC0980qB, interfaceC0980qB2);
            }
            zC = !zC2;
        } else {
            zC = c(interfaceC0980qB, interfaceC0980qB2);
        }
        return zC ? InterfaceC0980q.S : InterfaceC0980q.T;
    }
}
