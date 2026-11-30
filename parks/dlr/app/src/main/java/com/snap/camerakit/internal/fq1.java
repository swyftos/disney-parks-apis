package com.snap.camerakit.internal;

import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fq1 {
    public InputStream a;

    public fq1(InputStream inputStream) {
        this.a = inputStream;
    }

    public final InputStream a() {
        InputStream inputStream = this.a;
        this.a = null;
        return inputStream;
    }
}
