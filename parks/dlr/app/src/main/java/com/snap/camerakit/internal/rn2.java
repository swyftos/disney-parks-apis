package com.snap.camerakit.internal;

import java.io.PrintWriter;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rn2 extends v32 {
    public final PrintWriter a;

    public rn2(PrintWriter printWriter) {
        this.a = printWriter;
    }

    @Override // com.snap.camerakit.internal.v32
    public final v32 a(Serializable serializable) {
        this.a.print(serializable);
        return this;
    }
}
