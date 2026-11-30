package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes31.dex */
public final class gp5 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.N0();
            return null;
        }
        yx4Var.d0();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (yx4Var.q() != u16.END_OBJECT) {
            String strL0 = yx4Var.L0();
            int iH0 = yx4Var.H0();
            if ("year".equals(strL0)) {
                i = iH0;
            } else if ("month".equals(strL0)) {
                i2 = iH0;
            } else if ("dayOfMonth".equals(strL0)) {
                i3 = iH0;
            } else if ("hourOfDay".equals(strL0)) {
                i4 = iH0;
            } else if ("minute".equals(strL0)) {
                i5 = iH0;
            } else if ("second".equals(strL0)) {
                i6 = iH0;
            }
        }
        yx4Var.n0();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Calendar calendar = (Calendar) obj;
        if (calendar == null) {
            jd0Var.X();
            return;
        }
        jd0Var.M();
        jd0Var.E("year");
        jd0Var.q(calendar.get(1));
        jd0Var.E("month");
        jd0Var.q(calendar.get(2));
        jd0Var.E("dayOfMonth");
        jd0Var.q(calendar.get(5));
        jd0Var.E("hourOfDay");
        jd0Var.q(calendar.get(11));
        jd0Var.E("minute");
        jd0Var.q(calendar.get(12));
        jd0Var.E("second");
        jd0Var.q(calendar.get(13));
        jd0Var.U();
    }
}
