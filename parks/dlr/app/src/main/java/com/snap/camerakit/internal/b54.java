package com.snap.camerakit.internal;

import android.media.MediaCodec;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b54 {
    public byte[] a;
    public byte[] b;
    public int c;
    public int[] d;
    public int[] e;
    public int f;
    public final MediaCodec.CryptoInfo g;
    public final yt3 h;

    public b54() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.g = cryptoInfo;
        this.h = up3.a >= 24 ? new yt3(cryptoInfo) : null;
    }

    public final void a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2) {
        this.f = i;
        this.d = iArr;
        this.e = iArr2;
        this.b = bArr;
        this.a = bArr2;
        this.c = 1;
        MediaCodec.CryptoInfo cryptoInfo = this.g;
        cryptoInfo.numSubSamples = i;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = 1;
        if (up3.a >= 24) {
            yt3 yt3Var = this.h;
            yt3Var.getClass();
            yt3.a(yt3Var);
        }
    }
}
