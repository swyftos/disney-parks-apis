package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q8 extends f81 {
    public final yb6 a;

    public q8(yb6 yb6Var) {
        vc0.j(yb6Var, "mode");
        this.a = yb6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q8) && this.a == ((q8) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MediaPicker(mode=" + this.a + ')';
    }
}
