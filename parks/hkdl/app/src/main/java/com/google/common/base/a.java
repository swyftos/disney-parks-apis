package com.google.common.base;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class a<T> extends m<T> {
    static final a<Object> a = new a<>();
    private static final long serialVersionUID = 0;

    private a() {
    }

    static <T> m<T> h() {
        return a;
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.base.m
    public T c() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.m
    public boolean d() {
        return false;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.m
    public T f(T t) {
        return (T) p.t(t, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // com.google.common.base.m
    public T g() {
        return null;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
