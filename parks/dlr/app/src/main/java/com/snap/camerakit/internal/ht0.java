package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ht0 {
    public static final String a(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - ((long) 500000000)) / ((long) 1000000000)) + " s ";
        } else if (j <= -999500) {
            str = ((j - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j <= 0) {
            str = ((j - ((long) n36.ARES_TRY_ON_CAPTURE_FIELD_NUMBER)) / ((long) 1000)) + " µs";
        } else if (j < 999500) {
            str = ((j + ((long) n36.ARES_TRY_ON_CAPTURE_FIELD_NUMBER)) / ((long) 1000)) + " µs";
        } else if (j < 999500000) {
            str = ((j + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j + ((long) 500000000)) / ((long) 1000000000)) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static final void b(wi0 wi0Var, dd1 dd1Var, String str) {
        m72.i.fine(dd1Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + wi0Var.a);
    }
}
