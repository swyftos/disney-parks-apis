package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iq1 extends ka2 {
    public final String a;

    public iq1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iq1) && vc0.f(this.a, ((iq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return vd5.a(new StringBuilder("FirstLens(tag="), this.a, ')');
    }
}
