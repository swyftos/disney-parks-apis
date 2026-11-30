package com.google.common.base;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class s<T> extends m<T> {
    private static final long serialVersionUID = 0;
    private final T a;

    s(T t) {
        this.a = t;
    }

    @Override // com.google.common.base.m
    public T c() {
        return this.a;
    }

    @Override // com.google.common.base.m
    public boolean d() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.a.equals(((s) obj).a);
        }
        return false;
    }

    @Override // com.google.common.base.m
    public T f(T t) {
        p.t(t, "use Optional.orNull() instead of Optional.or(null)");
        return this.a;
    }

    @Override // com.google.common.base.m
    public T g() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.a + ")";
    }
}
