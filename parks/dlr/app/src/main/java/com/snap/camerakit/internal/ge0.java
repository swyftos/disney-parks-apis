package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ge0 extends so0 {
    public final st1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge0(st1 st1Var) {
        super(st1Var.a);
        vc0.j(st1Var, "request");
        this.b = st1Var;
    }

    @Override // com.snap.camerakit.internal.so0
    public final st1 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ge0) && vc0.f(this.b, ((ge0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Lens(request=" + this.b + ')';
    }
}
