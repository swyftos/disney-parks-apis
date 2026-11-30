package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wc extends cn {
    public final tb0 a;
    public final byte[] b;

    public wc(tb0 tb0Var, byte[] bArr) {
        this.a = tb0Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!wc.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.PersistenceProcessor.Request.Save");
        wc wcVar = (wc) obj;
        return vc0.f(this.a, wcVar.a) && Arrays.equals(this.b, wcVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Save(id=" + this.a + ", data=" + Arrays.toString(this.b) + ')';
    }
}
