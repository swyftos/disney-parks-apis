package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gp5 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        yx4Var.Y();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (yx4Var.q() != u16.END_OBJECT) {
            String strA0 = yx4Var.A0();
            int iV0 = yx4Var.v0();
            if ("year".equals(strA0)) {
                i = iV0;
            } else if ("month".equals(strA0)) {
                i2 = iV0;
            } else if ("dayOfMonth".equals(strA0)) {
                i3 = iV0;
            } else if ("hourOfDay".equals(strA0)) {
                i4 = iV0;
            } else if ("minute".equals(strA0)) {
                i5 = iV0;
            } else if ("second".equals(strA0)) {
                i6 = iV0;
            }
        }
        yx4Var.j0();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Calendar calendar = (Calendar) obj;
        if (calendar == null) {
            jd0Var.W();
            return;
        }
        jd0Var.O();
        jd0Var.w("year");
        jd0Var.u(calendar.get(1));
        jd0Var.w("month");
        jd0Var.u(calendar.get(2));
        jd0Var.w("dayOfMonth");
        jd0Var.u(calendar.get(5));
        jd0Var.w("hourOfDay");
        jd0Var.u(calendar.get(11));
        jd0Var.w("minute");
        jd0Var.u(calendar.get(12));
        jd0Var.w("second");
        jd0Var.u(calendar.get(13));
        jd0Var.Q();
    }
}
