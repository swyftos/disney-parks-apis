package com.twilio.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: Fibonacci.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a\u000e\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"kFi", "", "kSqrt5", "fibonacci", "n", "", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class FibonacciKt {
    private static final double kFi;
    private static final double kSqrt5;

    static {
        double dSqrt = Math.sqrt(5.0d);
        kSqrt5 = dSqrt;
        kFi = (((double) 1) + dSqrt) / ((double) 2);
    }

    public static final double fibonacci(int i) {
        return Math.rint(Math.pow(kFi, i) / kSqrt5);
    }
}
