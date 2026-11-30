package com.snap.camerakit.internal;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class la0 {
    public static final h00 a = new h00(new byte[0], 0, 0);

    public static String a(d2 d2Var, Charset charset) {
        gt0.a(charset, "charset");
        int iH = d2Var.H();
        byte[] bArr = new byte[iH];
        d2Var.m(bArr, 0, iH);
        return new String(bArr, charset);
    }
}
