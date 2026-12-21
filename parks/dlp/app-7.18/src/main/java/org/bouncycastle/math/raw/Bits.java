package org.bouncycastle.math.raw;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public abstract class Bits {
    public static int bitPermuteStep(int i, int i2, int i3) {
        int i4 = i2 & ((i >>> i3) ^ i);
        return i ^ (i4 ^ (i4 << i3));
    }

    public static long bitPermuteStep(long j, long j2, int i) {
        long j3 = j2 & ((j >>> i) ^ j);
        return j ^ (j3 ^ (j3 << i));
    }

    public static int bitPermuteStepSimple(int i, int i2, int i3) {
        return ((i >>> i3) & i2) | ((i & i2) << i3);
    }

    public static long bitPermuteStepSimple(long j, long j2, int i) {
        return ((j >>> i) & j2) | ((j & j2) << i);
    }
}
