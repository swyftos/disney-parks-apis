package com.snap.camerakit.internal;

import android.media.MediaCodec;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class fd3 extends x70 {
    public fd3(IllegalStateException illegalStateException, do3 do3Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(do3Var == null ? null : do3Var.a);
        super(sb.toString(), illegalStateException);
        if (up3.a < 21 || !(illegalStateException instanceof MediaCodec.CodecException)) {
            return;
        }
        ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
    }
}
