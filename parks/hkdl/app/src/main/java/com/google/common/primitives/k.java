package com.google.common.primitives;

import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class k {
    public static byte a(long j) {
        p.i((j >> 8) == 0, "out of range: %s", j);
        return (byte) j;
    }

    public static int b(byte b) {
        return b & 255;
    }
}
