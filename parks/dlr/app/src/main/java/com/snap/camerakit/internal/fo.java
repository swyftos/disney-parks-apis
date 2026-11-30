package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fo extends ur0 {
    public final Object a;

    public fo(Object obj) {
        this.a = obj;
    }

    @Override // com.snap.camerakit.internal.ur0
    public final ur0 a(v2 v2Var) {
        return new fo(gt0.a(v2Var.a(this.a), "the Function passed to Optional.transform() must not return null."));
    }

    @Override // com.snap.camerakit.internal.ur0
    public final Object b() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.ur0
    public final Object c(Object obj) {
        gt0.a(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.a;
    }

    @Override // com.snap.camerakit.internal.ur0
    public final boolean d() {
        return true;
    }

    @Override // com.snap.camerakit.internal.ur0
    public final Object e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fo) {
            return this.a.equals(((fo) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.a + ")";
    }
}
