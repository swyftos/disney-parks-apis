package com.h6ah4i.android.widget.advrecyclerview.expandable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class a {
    public static int a(long j) {
        return (int) (j >>> 32);
    }

    public static long b(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    public static long c(int i) {
        return (((long) i) & 4294967295L) | (-4294967296L);
    }

    public static int d(long j) {
        return (int) (j & 4294967295L);
    }
}
