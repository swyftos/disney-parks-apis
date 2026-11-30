package com.snap.camerakit.internal;

import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lp3 extends OutputStream {
    public final /* synthetic */ ja4 a;

    public lp3(ja4 ja4Var) {
        this.a = ja4Var;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.a.d(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        this.a.d(bArr, i, i2);
    }
}
