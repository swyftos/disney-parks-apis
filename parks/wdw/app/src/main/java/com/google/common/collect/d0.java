package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes34.dex */
abstract class d0<C extends Comparable> implements Comparable<d0<C>>, Serializable {
    private static final long serialVersionUID = 0;
    final C a;

    private static final class a extends d0<Comparable<?>> {
        private static final a b = new a();
        private static final long serialVersionUID = 0;

        private a() {
            super("");
        }

        private Object readResolve() {
            return b;
        }

        @Override // com.google.common.collect.d0, java.lang.Comparable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int compareTo(d0<Comparable<?>> d0Var) {
            return d0Var == this ? 0 : 1;
        }

        @Override // com.google.common.collect.d0
        void g(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.d0
        void h(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // com.google.common.collect.d0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.d0
        Comparable<?> i() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.d0
        boolean j(Comparable<?> comparable) {
            return false;
        }

        public String toString() {
            return "+∞";
        }
    }

    private static final class b<C extends Comparable> extends d0<C> {
        private static final long serialVersionUID = 0;

        b(C c) {
            super((Comparable) com.google.common.base.s.s(c));
        }

        @Override // com.google.common.collect.d0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((d0) obj);
        }

        @Override // com.google.common.collect.d0
        void g(StringBuilder sb) {
            sb.append('(');
            sb.append(this.a);
        }

        @Override // com.google.common.collect.d0
        void h(StringBuilder sb) {
            sb.append(this.a);
            sb.append(']');
        }

        @Override // com.google.common.collect.d0
        public int hashCode() {
            return ~this.a.hashCode();
        }

        @Override // com.google.common.collect.d0
        boolean j(C c) {
            return j2.d(this.a, c) < 0;
        }

        public String toString() {
            return "/" + this.a + "\\";
        }
    }

    private static final class c extends d0<Comparable<?>> {
        private static final c b = new c();
        private static final long serialVersionUID = 0;

        private c() {
            super("");
        }

        private Object readResolve() {
            return b;
        }

        @Override // com.google.common.collect.d0, java.lang.Comparable
        /* JADX INFO: renamed from: f */
        public int compareTo(d0<Comparable<?>> d0Var) {
            return d0Var == this ? 0 : -1;
        }

        @Override // com.google.common.collect.d0
        void g(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // com.google.common.collect.d0
        void h(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.d0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.d0
        Comparable<?> i() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.d0
        boolean j(Comparable<?> comparable) {
            return true;
        }

        public String toString() {
            return "-∞";
        }
    }

    private static final class d<C extends Comparable> extends d0<C> {
        private static final long serialVersionUID = 0;

        d(C c) {
            super((Comparable) com.google.common.base.s.s(c));
        }

        @Override // com.google.common.collect.d0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((d0) obj);
        }

        @Override // com.google.common.collect.d0
        void g(StringBuilder sb) {
            sb.append('[');
            sb.append(this.a);
        }

        @Override // com.google.common.collect.d0
        void h(StringBuilder sb) {
            sb.append(this.a);
            sb.append(')');
        }

        @Override // com.google.common.collect.d0
        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // com.google.common.collect.d0
        boolean j(C c) {
            return j2.d(this.a, c) <= 0;
        }

        public String toString() {
            return "\\" + this.a + "/";
        }
    }

    d0(C c2) {
        this.a = c2;
    }

    static <C extends Comparable> d0<C> a() {
        return a.b;
    }

    static <C extends Comparable> d0<C> c(C c2) {
        return new b(c2);
    }

    static <C extends Comparable> d0<C> d() {
        return c.b;
    }

    static <C extends Comparable> d0<C> e(C c2) {
        return new d(c2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d0) {
            try {
                if (compareTo((d0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f */
    public int compareTo(d0<C> d0Var) {
        if (d0Var == d()) {
            return 1;
        }
        if (d0Var == a()) {
            return -1;
        }
        int iD = j2.d(this.a, d0Var.a);
        return iD != 0 ? iD : Boolean.compare(this instanceof b, d0Var instanceof b);
    }

    abstract void g(StringBuilder sb);

    abstract void h(StringBuilder sb);

    public abstract int hashCode();

    C i() {
        return this.a;
    }

    abstract boolean j(C c2);
}
