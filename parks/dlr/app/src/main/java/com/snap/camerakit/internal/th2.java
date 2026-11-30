package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class th2 {
    public static final int a(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }

    public static final int b(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                return i2 - a(a(i2, i3) - a(i, i3), i3);
            }
        } else {
            if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i > i2) {
                int i4 = -i3;
                return a(a(i, i4) - a(i2, i4), i4) + i2;
            }
        }
        return i2;
    }
}
