package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class g2<C extends Comparable> extends h2 implements com.google.common.base.t<C>, Serializable {
    private static final g2<Comparable> c = new g2<>(b0.d(), b0.a());
    private static final long serialVersionUID = 0;
    final b0<C> a;
    final b0<C> b;

    private g2(b0<C> b0Var, b0<C> b0Var2) {
        this.a = (b0) com.google.common.base.s.s(b0Var);
        this.b = (b0) com.google.common.base.s.s(b0Var2);
        if (b0Var.compareTo(b0Var2) > 0 || b0Var == b0.a() || b0Var2 == b0.d()) {
            throw new IllegalArgumentException("Invalid range: " + h(b0Var, b0Var2));
        }
    }

    public static <C extends Comparable<?>> g2<C> a() {
        return (g2<C>) c;
    }

    public static <C extends Comparable<?>> g2<C> c(C c2, C c3) {
        return f(b0.e(c2), b0.c(c3));
    }

    static int d(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    static <C extends Comparable<?>> g2<C> f(b0<C> b0Var, b0<C> b0Var2) {
        return new g2<>(b0Var, b0Var2);
    }

    private static String h(b0<?> b0Var, b0<?> b0Var2) {
        StringBuilder sb = new StringBuilder(16);
        b0Var.g(sb);
        sb.append("..");
        b0Var2.h(sb);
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
        if (obj instanceof g2) {
            g2 g2Var = (g2) obj;
            if (this.a.equals(g2Var.a) && this.b.equals(g2Var.b)) {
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
