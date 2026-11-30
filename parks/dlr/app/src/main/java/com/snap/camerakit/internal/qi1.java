package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qi1 extends ur0 {
    public static final qi1 a = new qi1();

    @Override // com.snap.camerakit.internal.ur0
    public final ur0 a(v2 v2Var) {
        v2Var.getClass();
        return a;
    }

    @Override // com.snap.camerakit.internal.ur0
    public final Object b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.snap.camerakit.internal.ur0
    public final Object c(Object obj) {
        return gt0.a(obj, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // com.snap.camerakit.internal.ur0
    public final boolean d() {
        return false;
    }

    @Override // com.snap.camerakit.internal.ur0
    public final Object e() {
        return null;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
