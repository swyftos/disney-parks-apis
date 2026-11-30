package com.google.common.primitives;

import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class l {
    public static int a(long j) {
        p.i((j >> 32) == 0, "out of range: %s", j);
        return (int) j;
    }
}
