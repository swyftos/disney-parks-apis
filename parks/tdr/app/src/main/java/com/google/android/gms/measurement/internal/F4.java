package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.I5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class F4 extends E4 {
    private final com.google.android.gms.internal.measurement.T0 g;
    final /* synthetic */ C1319b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    F4(C1319b c1319b, String str, int i, com.google.android.gms.internal.measurement.T0 t0) {
        super(str, i);
        this.h = c1319b;
        this.g = t0;
    }

    @Override // com.google.android.gms.measurement.internal.E4
    final int a() {
        return this.g.w();
    }

    @Override // com.google.android.gms.measurement.internal.E4
    final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.E4
    final boolean c() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final boolean k(Long l, Long l2, com.google.android.gms.internal.measurement.O1 o1, boolean z) {
        I5.b();
        boolean zB = this.h.a.z().B(this.a, C1366j1.W);
        boolean zC = this.g.C();
        boolean zD = this.g.D();
        boolean zE = this.g.E();
        Object[] objArr = zC || zD || zE;
        Boolean boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        if (z && objArr != true) {
            this.h.a.b().v().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), this.g.F() ? Integer.valueOf(this.g.w()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.M0 m0X = this.g.x();
        boolean zC2 = m0X.C();
        if (o1.M()) {
            if (m0X.E()) {
                boolJ = E4.j(E4.h(o1.x(), m0X.y()), zC2);
            } else {
                this.h.a.b().w().b("No number filter for long property. property", this.h.a.D().f(o1.B()));
            }
        } else if (o1.L()) {
            if (m0X.E()) {
                boolJ = E4.j(E4.g(o1.w(), m0X.y()), zC2);
            } else {
                this.h.a.b().w().b("No number filter for double property. property", this.h.a.D().f(o1.B()));
            }
        } else if (!o1.O()) {
            this.h.a.b().w().b("User property has no value, property", this.h.a.D().f(o1.B()));
        } else if (m0X.G()) {
            boolJ = E4.j(E4.f(o1.C(), m0X.z(), this.h.a.b()), zC2);
        } else if (!m0X.E()) {
            this.h.a.b().w().b("No string or number filter defined. property", this.h.a.D().f(o1.B()));
        } else if (o4.N(o1.C())) {
            boolJ = E4.j(E4.i(o1.C(), m0X.y()), zC2);
        } else {
            this.h.a.b().w().c("Invalid user property value for Numeric number filter. property, value", this.h.a.D().f(o1.B()), o1.C());
        }
        this.h.a.b().v().b("Property filter result", boolJ == null ? "null" : boolJ);
        if (boolJ == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (zE && !boolJ.booleanValue()) {
            return true;
        }
        if (!z || this.g.C()) {
            this.d = boolJ;
        }
        if (boolJ.booleanValue() && objArr != false && o1.N()) {
            long jY = o1.y();
            if (l != null) {
                jY = l.longValue();
            }
            if (zB && this.g.C() && !this.g.D() && l2 != null) {
                jY = l2.longValue();
            }
            if (this.g.D()) {
                this.f = Long.valueOf(jY);
            } else {
                this.e = Long.valueOf(jY);
            }
        }
        return true;
    }
}
