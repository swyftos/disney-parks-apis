package com.snap.camerakit.internal;

import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h66 extends ds2 {
    public h66() {
        super(Timestamp.class);
    }

    @Override // com.snap.camerakit.internal.ds2
    public final Date a(Date date) {
        return new Timestamp(date.getTime());
    }
}
