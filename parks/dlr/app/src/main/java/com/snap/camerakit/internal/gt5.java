package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gt5 {
    public static final gt5 c = new gt5(new wl0("DefaultCameraUseCase"), new wl0("DefaultCameraUseCase"));
    public final f61 a;
    public final f61 b;

    public gt5(f61 f61Var, f61 f61Var2) {
        vc0.j(f61Var, "previous");
        vc0.j(f61Var2, "current");
        this.a = f61Var;
        this.b = f61Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gt5)) {
            return false;
        }
        gt5 gt5Var = (gt5) obj;
        return vc0.f(this.a, gt5Var.a) && vc0.f(this.b, gt5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Actions(previous=" + this.a + ", current=" + this.b + ')';
    }
}
