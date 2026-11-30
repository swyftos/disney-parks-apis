package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nt0 extends jd1 {
    public final gr a;
    public final br3 b;

    public nt0(gr grVar, br3 br3Var) {
        vc0.j(br3Var, "rotation");
        this.a = grVar;
        this.b = br3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nt0)) {
            return false;
        }
        nt0 nt0Var = (nt0) obj;
        return this.a.equals(nt0Var.a) && Float.compare(0.0f, 0.0f) == 0 && Float.compare(1.0f, 1.0f) == 0 && Float.compare(1.0f, 1.0f) == 0 && this.b == nt0Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + bx1.a(bx1.a(bx1.a(this.a.hashCode() * 31, 0.0f, 31), 1.0f, 31), 1.0f, 31);
    }

    public final String toString() {
        return "ExternalVideo(uri=" + this.a + ", startPosition=0.0, endPosition=1.0, volume=1.0, rotation=" + this.b + ')';
    }
}
