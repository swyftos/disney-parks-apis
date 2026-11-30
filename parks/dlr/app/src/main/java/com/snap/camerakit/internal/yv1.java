package com.snap.camerakit.internal;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yv1 {
    public static final yv1 f = new yv1(0, 0, 1, 1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public AudioAttributes e;

    static {
        new jq();
    }

    public yv1(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final AudioAttributes a() {
        if (this.e == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.a).setFlags(this.b).setUsage(this.c);
            if (up3.a >= 29) {
                usage.setAllowedCapturePolicy(this.d);
            }
            this.e = usage.build();
        }
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yv1.class == obj.getClass()) {
            yv1 yv1Var = (yv1) obj;
            if (this.a == yv1Var.a && this.b == yv1Var.b && this.c == yv1Var.c && this.d == yv1Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }
}
