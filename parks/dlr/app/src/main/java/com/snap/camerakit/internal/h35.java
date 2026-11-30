package com.snap.camerakit.internal;

import android.media.MediaCodec;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h35 implements wy1 {
    public static MediaCodec b(yo1 yo1Var) throws IOException {
        yo1Var.a.getClass();
        String str = yo1Var.a.a;
        to1.b("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        to1.a();
        return mediaCodecCreateByCodecName;
    }

    public final wi2 a(yo1 yo1Var) {
        MediaCodec mediaCodecB = null;
        try {
            mediaCodecB = b(yo1Var);
            to1.b("configureCodec");
            mediaCodecB.configure(yo1Var.b, yo1Var.d, yo1Var.e, 0);
            to1.a();
            to1.b("startCodec");
            mediaCodecB.start();
            to1.a();
            return new fd5(mediaCodecB);
        } catch (IOException | RuntimeException e) {
            if (mediaCodecB != null) {
                mediaCodecB.release();
            }
            throw e;
        }
    }
}
