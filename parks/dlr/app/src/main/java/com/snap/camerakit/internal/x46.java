package com.snap.camerakit.internal;

import android.media.MediaCodec;
import android.os.HandlerThread;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x46 implements wy1 {
    public final zg2 b;
    public final zg2 c;
    public final boolean d;

    public x46(final int i) {
        zg2 zg2Var = new zg2() { // from class: com.snap.camerakit.internal.o46
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return x46.a(i);
            }
        };
        zg2 zg2Var2 = new zg2() { // from class: com.snap.camerakit.internal.p46
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return x46.c(i);
            }
        };
        this.b = zg2Var;
        this.c = zg2Var2;
        this.d = true;
    }

    public static HandlerThread a(int i) {
        StringBuilder sb = new StringBuilder("ExoPlayer:MediaCodecAsyncAdapter:");
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return new HandlerThread(sb.toString());
    }

    public static HandlerThread c(int i) {
        StringBuilder sb = new StringBuilder("ExoPlayer:MediaCodecQueueingThread:");
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return new HandlerThread(sb.toString());
    }

    public final q1 b(yo1 yo1Var) {
        MediaCodec mediaCodecCreateByCodecName;
        String str = yo1Var.a.a;
        q1 q1Var = null;
        try {
            to1.b("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                q1 q1Var2 = new q1(mediaCodecCreateByCodecName, (HandlerThread) this.b.get(), (HandlerThread) this.c.get(), this.d);
                try {
                    to1.a();
                    q1.k(q1Var2, yo1Var.b, yo1Var.d, yo1Var.e);
                    return q1Var2;
                } catch (Exception e) {
                    e = e;
                    q1Var = q1Var2;
                    if (q1Var != null) {
                        q1Var.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            mediaCodecCreateByCodecName = null;
        }
    }
}
