package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tb0 extends kw0 {
    public final String a;

    public tb0(String str) {
        vc0.j(str, "value");
        this.a = str;
        if (rn.l(str)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tb0) && vc0.f(this.a, ((tb0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
