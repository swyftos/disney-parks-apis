package com.google.common.base;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class v<T> extends p<T> {
    private static final long serialVersionUID = 0;
    private final T a;

    v(T t) {
        this.a = t;
    }

    @Override // com.google.common.base.p
    public T c() {
        return this.a;
    }

    @Override // com.google.common.base.p
    public boolean d() {
        return true;
    }

    @Override // com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.a.equals(((v) obj).a);
        }
        return false;
    }

    @Override // com.google.common.base.p
    public p<T> f(p<? extends T> pVar) {
        s.s(pVar);
        return this;
    }

    @Override // com.google.common.base.p
    public T g(T t) {
        s.t(t, "use Optional.orNull() instead of Optional.or(null)");
        return this.a;
    }

    @Override // com.google.common.base.p
    public T h() {
        return this.a;
    }

    @Override // com.google.common.base.p
    public int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.a + ")";
    }
}
