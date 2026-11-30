package com.snap.camerakit.internal;

import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tw0 implements mo2 {
    public final /* synthetic */ l61 a;

    public tw0(l61 l61Var) {
        this.a = l61Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Calendar calendar;
        o5 o5Var = (o5) obj;
        vc0.j(o5Var, "<name for destructuring parameter 0>");
        eo2 eo2Var = (eo2) o5Var.a;
        long jLongValue = ((Number) o5Var.b).longValue();
        Calendar calendar2 = (Calendar) o5Var.c;
        String str = eo2Var.a.a;
        long j = this.a.h.getLong(str, -1L);
        l61 l61Var = this.a;
        if (j == -1) {
            calendar = null;
        } else {
            calendar = (Calendar) l61Var.k.a();
            calendar.setTimeInMillis(j);
        }
        this.a.h.edit().putLong(str, jLongValue).apply();
        boolean z = false;
        boolean z2 = calendar != null && calendar2.get(1) == calendar.get(1) && calendar2.get(2) == calendar.get(2);
        if (z2 && calendar != null && calendar2.get(5) == calendar.get(5)) {
            z = true;
        }
        cs1 cs1Var = this.a.e;
        String str2 = eo2Var.b;
        ks0 ks0Var = eo2Var.f;
        boolean z3 = z;
        double d = ks0Var.c;
        double d2 = ks0Var.d;
        double d3 = eo2Var.g;
        long j2 = eo2Var.d;
        long j3 = eo2Var.e;
        cs1Var.a(new uc3(str, str2, d, d2, d3, (j2 - j3) / 1000.0d, j3 / 1000.0d, eo2Var.c / 1000.0d, !z3, !z2, jLongValue));
    }
}
