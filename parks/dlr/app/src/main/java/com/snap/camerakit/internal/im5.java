package com.snap.camerakit.internal;

import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class im5 extends va0 {
    public static final jc5 b = new jc5();
    public final va0 a;

    public im5(va0 va0Var) {
        this.a = va0Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        Date date = (Date) this.a.a(yx4Var);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) {
        this.a.b(jd0Var, (Timestamp) obj);
    }
}
