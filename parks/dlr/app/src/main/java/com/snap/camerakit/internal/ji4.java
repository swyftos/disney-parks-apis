package com.snap.camerakit.internal;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ji4 extends va0 {
    public static final j64 b = new j64();
    public final SimpleDateFormat a = new SimpleDateFormat("MMM d, yyyy");

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        synchronized (this) {
            if (yx4Var.q() == u16.NULL) {
                yx4Var.J0();
                return null;
            }
            try {
                return new Date(this.a.parse(yx4Var.b()).getTime());
            } catch (ParseException e) {
                throw new sr5(e);
            }
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) {
        Date date = (Date) obj;
        synchronized (this) {
            jd0Var.H(date == null ? null : this.a.format((java.util.Date) date));
        }
    }
}
