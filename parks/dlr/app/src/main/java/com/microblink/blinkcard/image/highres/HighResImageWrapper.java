package com.microblink.blinkcard.image.highres;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import dg0.i6;
import dg0.n2;
import dg0.r1;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface HighResImageWrapper extends Parcelable {

    public static final class a {
        @SuppressLint({"NewApi"})
        public static HighResImageWrapper a(i6 i6Var, mf0.a aVar) {
            if (aVar == null || aVar == mf0.a.ORIENTATION_UNKNOWN) {
                throw new IllegalArgumentException("Image orientation cannot be null nor unknown");
            }
            if (i6Var instanceof r1) {
                r1 r1Var = (r1) i6Var;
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
            } else if (i6Var instanceof n2) {
                return new JpegHighResImageWrapper(((n2) i6Var).a, aVar);
            }
            throw new IllegalArgumentException("Camera image must be in YUV_420_888 or JPEG format. Other formats are not supported!");
        }
    }
}
