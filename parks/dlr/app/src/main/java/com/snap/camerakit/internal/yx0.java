package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yx0 implements ek0.b.a.b {
    public final String a;

    public final boolean equals(Object obj) {
        return (obj instanceof yx0) && vc0.f(this.a, ((yx0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "JustProperty(id=" + this.a + ')';
    }
}
