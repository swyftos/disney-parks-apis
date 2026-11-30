package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ic5 {
    public final tb0 a;
    public final byte[] b;

    public ic5(tb0 tb0Var, byte[] bArr) {
        vc0.j(bArr, "serializedMetrics");
        this.a = tb0Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ic5.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.PerformanceMonitor.FilterStatistic");
        ic5 ic5Var = (ic5) obj;
        return vc0.f(this.a, ic5Var.a) && Arrays.equals(this.b, ic5Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "FilterStatistic(lensId=" + this.a + ", serializedMetrics=" + Arrays.toString(this.b) + ')';
    }
}
