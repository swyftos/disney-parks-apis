package com.snap.camerakit.internal;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wy0 implements w23 {
    public final w23 c(String str, Charset charset) {
        return d(str.toString().getBytes(charset));
    }

    public w23 d(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }
}
