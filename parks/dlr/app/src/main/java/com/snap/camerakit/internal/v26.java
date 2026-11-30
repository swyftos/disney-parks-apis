package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v26 implements q82 {
    public final String a;
    public final byte[] b;
    public final Object c;

    public v26(String str, byte[] bArr) {
        vc0.j(str, "prefix");
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        this.a = str;
        this.b = bArr;
        this.c = w24.a(zy4.PUBLICATION, new us5(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!v26.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.metrics.ExtensionOperationalMetric");
        v26 v26Var = (v26) obj;
        return vc0.f(this.a, v26Var.a) && Arrays.equals(this.b, v26Var.b);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return ((Number) this.c.getValue()).longValue();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ExtensionOperationalMetric(prefix=" + this.a + ", data=" + Arrays.toString(this.b) + ')';
    }
}
