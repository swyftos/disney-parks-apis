package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class el4 extends c55 {
    public final tb0 a;

    public el4(tb0 tb0Var) {
        this.a = tb0Var;
    }

    @Override // com.snap.camerakit.internal.c55
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof el4) && vc0.f(this.a, ((el4) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "HideHint(filterId=" + this.a + ')';
    }
}
