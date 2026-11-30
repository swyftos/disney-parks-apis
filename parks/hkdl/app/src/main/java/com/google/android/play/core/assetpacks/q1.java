package com.google.android.play.core.assetpacks;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class q1 {
    private final Map a = new HashMap();

    q1() {
    }

    final synchronized double a(String str) {
        Double d = (Double) this.a.get(str);
        if (d == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    final synchronized double b(String str, j2 j2Var) {
        double d;
        d = (((double) ((g1) j2Var).h) + 1.0d) / ((double) ((g1) j2Var).i);
        this.a.put(str, Double.valueOf(d));
        return d;
    }

    final synchronized void c(String str) {
        this.a.put(str, Double.valueOf(0.0d));
    }
}
