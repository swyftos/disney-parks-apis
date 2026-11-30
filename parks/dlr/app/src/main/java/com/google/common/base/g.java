package com.google.common.base;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class g<A, B> implements k<A, B> {
    private final boolean a;

    protected g() {
        this(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private B d(A a) {
        return (B) c(n.a(a));
    }

    public final B a(A a) {
        return b(a);
    }

    @Override // com.google.common.base.k
    @Deprecated
    public final B apply(A a) {
        return a(a);
    }

    B b(A a) {
        if (!this.a) {
            return d(a);
        }
        if (a == null) {
            return null;
        }
        return (B) s.s(c(a));
    }

    protected abstract B c(A a);

    g(boolean z) {
        this.a = z;
    }
}
