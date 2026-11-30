package com.snap.camerakit.internal;

import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hb3 {
    public static final hb3 d = new hb3(1.0f, 1.0f);
    public final float a;
    public final float b;
    public final int c;

    static {
        new jq();
    }

    public hb3(float f, float f2) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException();
        }
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException();
        }
        this.a = f;
        this.b = f2;
        this.c = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hb3.class == obj.getClass()) {
            hb3 hb3Var = (hb3) obj;
            if (this.a == hb3Var.a && this.b == hb3Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.b) + ((Float.floatToRawIntBits(this.a) + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.a), Float.valueOf(this.b)};
        int i = up3.a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
