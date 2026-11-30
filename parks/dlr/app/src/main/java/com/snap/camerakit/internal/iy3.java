package com.snap.camerakit.internal;

import android.media.MediaCodec;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iy3 extends Exception {
    public final String a;
    public final boolean b;
    public final do3 c;
    public final String d;

    public iy3(th4 th4Var, xo5 xo5Var, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + th4Var, xo5Var, th4Var.l, z, null, "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : Utils.Str.EMPTY_STRING) + Math.abs(i));
    }

    public iy3(th4 th4Var, Exception exc, boolean z, do3 do3Var) {
        this("Decoder init failed: " + do3Var.a + ", " + th4Var, exc, th4Var.l, z, do3Var, (up3.a < 21 || !(exc instanceof MediaCodec.CodecException)) ? null : ((MediaCodec.CodecException) exc).getDiagnosticInfo());
    }

    public iy3(String str, Throwable th, String str2, boolean z, do3 do3Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = do3Var;
        this.d = str3;
    }
}
