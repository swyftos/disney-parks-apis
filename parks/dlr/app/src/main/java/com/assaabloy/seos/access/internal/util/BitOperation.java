package com.assaabloy.seos.access.internal.util;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class BitOperation {
    private BitOperation() {
    }

    public static byte asByte(int i) {
        return (byte) i;
    }

    private static int booleanToBit(boolean z) {
        return z ? 1 : 0;
    }

    public static boolean isBitSet(byte b, int i) {
        return ((b >> i) & 1) != 0;
    }

    public static int setBit(int i, int i2, int i3) {
        return i3 == 0 ? i & (~(1 << i2)) : i | (1 << i2);
    }

    public static int setBit(int i, int i2, boolean z) {
        return setBit(i, i2, booleanToBit(z));
    }

    public static byte setBit(byte b, int i, boolean z) {
        return (byte) setBit(b, i, booleanToBit(z));
    }
}
