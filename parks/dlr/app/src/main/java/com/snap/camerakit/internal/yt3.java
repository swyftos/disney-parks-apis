package com.snap.camerakit.internal;

import android.media.MediaCodec;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yt3 {
    public final MediaCodec.CryptoInfo a;
    public final MediaCodec.CryptoInfo.Pattern b = new MediaCodec.CryptoInfo.Pattern(0, 0);

    public yt3(MediaCodec.CryptoInfo cryptoInfo) {
        this.a = cryptoInfo;
    }

    public static void a(yt3 yt3Var) {
        yt3Var.b.set(0, 0);
        yt3Var.a.setPattern(yt3Var.b);
    }
}
