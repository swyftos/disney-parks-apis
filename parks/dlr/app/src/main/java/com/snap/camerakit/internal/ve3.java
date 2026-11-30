package com.snap.camerakit.internal;

import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ve3 {
    public final String a;
    public final long[] b;
    public boolean c;
    public t43 d;
    public final /* synthetic */ wz3 e;

    public ve3(wz3 wz3Var, String str) {
        this.e = wz3Var;
        this.a = str;
        this.b = new long[wz3Var.g];
    }

    public final File a(int i) {
        return new File(this.e.a, this.a + "." + i);
    }

    public final File b(int i) {
        return new File(this.e.a, this.a + "." + i + ".tmp");
    }
}
