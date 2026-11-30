package com.google.common.primitives;

import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class l {
    public static int a(long j) {
        s.i((j >> 32) == 0, "out of range: %s", j);
        return (int) j;
    }
}
