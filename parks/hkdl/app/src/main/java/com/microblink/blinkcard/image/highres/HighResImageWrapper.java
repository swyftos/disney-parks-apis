package com.microblink.blinkcard.image.highres;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import java.nio.ByteBuffer;
import xg0.h6;
import xg0.m2;
import xg0.r1;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface HighResImageWrapper extends Parcelable {

    public static final class a {
        @SuppressLint({"NewApi"})
        public static HighResImageWrapper a(h6 h6Var, gg0.a aVar) {
            if (aVar == null || aVar == gg0.a.ORIENTATION_UNKNOWN) {
                throw new IllegalArgumentException("Image orientation cannot be null nor unknown");
            }
            if (h6Var instanceof r1) {
                r1 r1Var = (r1) h6Var;
                int format = r1Var.a.getFormat();
                if (format == 35) {
                    return new YuvHighResImageWrapper(r1Var, aVar);
                }
                if (format == 256) {
                    ByteBuffer buffer = r1Var.a.getPlanes()[0].getBuffer();
                    byte[] bArr = new byte[buffer.capacity()];
                    buffer.get(bArr);
                    return new JpegHighResImageWrapper(bArr, aVar);
                }
            } else if (h6Var instanceof m2) {
                return new JpegHighResImageWrapper(((m2) h6Var).a, aVar);
            }
            throw new IllegalArgumentException("Camera image must be in YUV_420_888 or JPEG format. Other formats are not supported!");
        }
    }
}
