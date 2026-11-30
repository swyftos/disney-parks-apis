package com.snap.camerakit.internal;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class by5 {
    public static final yd5 b = new yd5();
    public final wn5 a;

    public by5() {
        lw4 lw4Var;
        try {
            lw4Var = (lw4) Class.forName("com.google.protobuf.o").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            lw4Var = b;
        }
        wn5 wn5Var = new wn5(fi0.a, lw4Var);
        Charset charset = bh5.a;
        this.a = wn5Var;
    }
}
