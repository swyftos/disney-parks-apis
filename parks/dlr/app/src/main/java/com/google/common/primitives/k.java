package com.google.common.primitives;

import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class k {
    public static byte a(long j) {
        s.i((j >> 8) == 0, "out of range: %s", j);
        return (byte) j;
    }

    public static int b(byte b) {
        return b & 255;
    }
}
