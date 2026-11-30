package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes34.dex */
public final class j2<C extends Comparable> extends k2 implements com.google.common.base.t<C>, Serializable {
    private static final j2<Comparable> c = new j2<>(d0.d(), d0.a());
    private static final long serialVersionUID = 0;
    final d0<C> a;
    final d0<C> b;

    private j2(d0<C> d0Var, d0<C> d0Var2) {
        this.a = (d0) com.google.common.base.s.s(d0Var);
        this.b = (d0) com.google.common.base.s.s(d0Var2);
        if (d0Var.compareTo(d0Var2) > 0 || d0Var == d0.a() || d0Var2 == d0.d()) {
            throw new IllegalArgumentException("Invalid range: " + h(d0Var, d0Var2));
        }
    }

    public static <C extends Comparable<?>> j2<C> a() {
        return (j2<C>) c;
    }

    public static <C extends Comparable<?>> j2<C> c(C c2, C c3) {
        return f(d0.e(c2), d0.c(c3));
    }

    static int d(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    static <C extends Comparable<?>> j2<C> f(d0<C> d0Var, d0<C> d0Var2) {
        return new j2<>(d0Var, d0Var2);
    }

    private static String h(d0<?> d0Var, d0<?> d0Var2) {
        StringBuilder sb = new StringBuilder(16);
        d0Var.g(sb);
        sb.append("..");
        d0Var2.h(sb);
        return sb.toString();
    }

    @Override // com.google.common.base.t
    @Deprecated
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean apply(C c2) {
        return e(c2);
    }

    public boolean e(C c2) {
        com.google.common.base.s.s(c2);
        return this.a.j(c2) && !this.b.j(c2);
    }

    @Override // com.google.common.base.t
    public boolean equals(Object obj) {
        if (obj instanceof j2) {
            j2 j2Var = (j2) obj;
            if (this.a.equals(j2Var.a) && this.b.equals(j2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public C g() {
        return (C) this.a.i();
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    Object readResolve() {
        return equals(c) ? a() : this;
    }

    public String toString() {
        return h(this.a, this.b);
    }
}
