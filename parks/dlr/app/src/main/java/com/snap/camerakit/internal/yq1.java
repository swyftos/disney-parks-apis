package com.snap.camerakit.internal;

import java.nio.charset.Charset;
import java.util.BitSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class yq1 {
    public static final Charset a = Charset.forName("US-ASCII");
    public static final p66 b = jg1.e;

    public static sw0 a(String str, wg1 wg1Var) {
        boolean z = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z = true;
        }
        BitSet bitSet = hm0.d;
        return new sw0(str, z, wg1Var);
    }
}
