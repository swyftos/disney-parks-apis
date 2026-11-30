package com.snap.camerakit.internal;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sy0 extends fv0 {
    public final /* synthetic */ boolean o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy0(Context context, Handler handler, ya4 ya4Var, boolean z, sj3 sj3Var, gl4 gl4Var) {
        super(context, sj3Var, gl4Var, handler, ya4Var);
        this.o1 = z;
    }

    @Override // com.snap.camerakit.internal.fv0
    public final MediaFormat h0(th4 th4Var, String str, ra0 ra0Var, float f, boolean z, int i) {
        int integer;
        Pair pairE;
        vc0.j(th4Var, "format");
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", th4Var.q);
        mediaFormat.setInteger("height", th4Var.r);
        List list = th4Var.n;
        for (int i2 = 0; i2 < list.size(); i2++) {
            mediaFormat.setByteBuffer(ue5.a(i2, "csd-"), ByteBuffer.wrap((byte[]) list.get(i2)));
        }
        float f2 = th4Var.s;
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        z41.a(mediaFormat, "rotation-degrees", th4Var.t);
        ke0 ke0Var = th4Var.x;
        if (ke0Var != null) {
            z41.a(mediaFormat, "color-transfer", ke0Var.c);
            z41.a(mediaFormat, "color-standard", ke0Var.a);
            z41.a(mediaFormat, "color-range", ke0Var.b);
            byte[] bArr = ke0Var.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(th4Var.l) && (pairE = cq.e(th4Var)) != null) {
            z41.a(mediaFormat, "profile", ((Integer) pairE.first).intValue());
        }
        mediaFormat.setInteger("max-width", ra0Var.a);
        mediaFormat.setInteger("max-height", ra0Var.b);
        z41.a(mediaFormat, "max-input-size", ra0Var.c);
        if (up3.a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i);
        }
        if (this.o1 && Build.VERSION.SDK_INT >= 31 && ((integer = mediaFormat.getInteger("color-transfer", 0)) == 6 || integer == 7)) {
            mediaFormat.setInteger("color-transfer-request", 3);
        }
        return mediaFormat;
    }
}
