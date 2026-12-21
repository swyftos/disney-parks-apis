package org.jivesoftware.smack.sm;

import java.math.BigInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SMUtils {
    private static long MASK_32_BIT;

    static {
        BigInteger bigInteger = BigInteger.ONE;
        MASK_32_BIT = bigInteger.shiftLeft(32).subtract(bigInteger).longValue();
    }

    public static long incrementHeight(long j) {
        return (j + 1) & MASK_32_BIT;
    }

    public static long calculateDelta(long j, long j2) {
        if (j2 > j) {
            throw new IllegalStateException("Illegal Stream Management State: Last known handled count (" + j2 + ") is greater than reported handled count (" + j + ')');
        }
        return (j - j2) & MASK_32_BIT;
    }
}
