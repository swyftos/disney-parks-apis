package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rz5 extends xv0 {
    public final kw0 a;

    public rz5(kw0 kw0Var) {
        this.a = kw0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rz5) && vc0.f(this.a, ((rz5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SelectMedia(mediaId=" + this.a + ')';
    }
}
