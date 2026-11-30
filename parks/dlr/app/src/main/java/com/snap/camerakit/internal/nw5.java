package com.snap.camerakit.internal;

import java.sql.Date;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nw5 extends ds2 {
    public nw5() {
        super(Date.class);
    }

    @Override // com.snap.camerakit.internal.ds2
    public final java.util.Date a(java.util.Date date) {
        return new Date(date.getTime());
    }
}
