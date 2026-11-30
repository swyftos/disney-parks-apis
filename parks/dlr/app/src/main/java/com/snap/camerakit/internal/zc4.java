package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zc4 implements q82 {
    public final long a;
    public final byte[] b;

    public zc4(long j, byte[] bArr) {
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        this.a = j;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!zc4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.metrics.ExtensionBusinessMetric");
        zc4 zc4Var = (zc4) obj;
        return this.a == zc4Var.a && Arrays.equals(this.b, zc4Var.b);
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.a;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ExtensionBusinessMetric(timestamp=" + this.a + ", data=" + Arrays.toString(this.b) + ')';
    }
}
