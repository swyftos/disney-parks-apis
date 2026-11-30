package com.snap.camerakit.internal;

import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m25 extends va0 {
    public static final js4 b = new js4();
    public final SimpleDateFormat a = new SimpleDateFormat("hh:mm:ss a");

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        synchronized (this) {
            if (yx4Var.q() == u16.NULL) {
                yx4Var.J0();
                return null;
            }
            try {
                return new Time(this.a.parse(yx4Var.b()).getTime());
            } catch (ParseException e) {
                throw new sr5(e);
            }
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) {
        Time time = (Time) obj;
        synchronized (this) {
            jd0Var.H(time == null ? null : this.a.format((Date) time));
        }
    }
}
