package com.google.common.base;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class a<T> extends p<T> {
    static final a<Object> a = new a<>();
    private static final long serialVersionUID = 0;

    private a() {
    }

    static <T> p<T> i() {
        return a;
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.base.p
    public T c() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.p
    public boolean d() {
        return false;
    }

    @Override // com.google.common.base.p
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.p
    public p<T> f(p<? extends T> pVar) {
        return (p) s.s(pVar);
    }

    @Override // com.google.common.base.p
    public T g(T t) {
        return (T) s.t(t, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // com.google.common.base.p
    public T h() {
        return null;
    }

    @Override // com.google.common.base.p
    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
