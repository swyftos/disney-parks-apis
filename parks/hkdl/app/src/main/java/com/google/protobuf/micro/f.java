package com.google.protobuf.micro;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class f {
    static final int a = c(1, 3);
    static final int b = c(1, 4);
    static final int c = c(2, 0);
    static final int d = c(3, 2);

    public static int a(int i) {
        return i >>> 3;
    }

    static int b(int i) {
        return i & 7;
    }

    static int c(int i, int i2) {
        return (i << 3) | i2;
    }
}
