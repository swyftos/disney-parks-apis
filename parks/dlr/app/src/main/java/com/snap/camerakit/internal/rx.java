package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rx {
    public final tb0 a;
    public final byte[] b;

    public rx(tb0 tb0Var, byte[] bArr) {
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        this.a = tb0Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!rx.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.PersistenceProcessor.Result");
        rx rxVar = (rx) obj;
        return vc0.f(this.a, rxVar.a) && Arrays.equals(this.b, rxVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Result(id=" + this.a + ", data=" + Arrays.toString(this.b) + ')';
    }
}
