package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class b0<C extends Comparable> implements Comparable<b0<C>>, Serializable {
    private static final long serialVersionUID = 0;
    final C a;

    private static final class a extends b0<Comparable<?>> {
        private static final a b = new a();
        private static final long serialVersionUID = 0;

        private a() {
            super("");
        }

        private Object readResolve() {
            return b;
        }

        @Override // com.google.common.collect.b0, java.lang.Comparable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int compareTo(b0<Comparable<?>> b0Var) {
            return b0Var == this ? 0 : 1;
        }

        @Override // com.google.common.collect.b0
        void g(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.b0
        void h(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // com.google.common.collect.b0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.b0
        Comparable<?> i() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.b0
        boolean j(Comparable<?> comparable) {
            return false;
        }

        public String toString() {
            return "+∞";
        }
    }

    private static final class b<C extends Comparable> extends b0<C> {
        private static final long serialVersionUID = 0;

        b(C c) {
            super((Comparable) com.google.common.base.s.s(c));
        }

        @Override // com.google.common.collect.b0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((b0) obj);
        }

        @Override // com.google.common.collect.b0
        void g(StringBuilder sb) {
            sb.append('(');
            sb.append(this.a);
        }

        @Override // com.google.common.collect.b0
        void h(StringBuilder sb) {
            sb.append(this.a);
            sb.append(']');
        }

        @Override // com.google.common.collect.b0
        public int hashCode() {
            return ~this.a.hashCode();
        }

        @Override // com.google.common.collect.b0
        boolean j(C c) {
            return g2.d(this.a, c) < 0;
        }

        public String toString() {
            return "/" + this.a + "\\";
        }
    }

    private static final class c extends b0<Comparable<?>> {
        private static final c b = new c();
        private static final long serialVersionUID = 0;

        private c() {
            super("");
        }

        private Object readResolve() {
            return b;
        }

        @Override // com.google.common.collect.b0, java.lang.Comparable
        /* JADX INFO: renamed from: f */
        public int compareTo(b0<Comparable<?>> b0Var) {
            return b0Var == this ? 0 : -1;
        }

        @Override // com.google.common.collect.b0
        void g(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // com.google.common.collect.b0
        void h(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.b0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.b0
        Comparable<?> i() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.b0
        boolean j(Comparable<?> comparable) {
            return true;
        }

        public String toString() {
            return "-∞";
        }
    }

    private static final class d<C extends Comparable> extends b0<C> {
        private static final long serialVersionUID = 0;

        d(C c) {
            super((Comparable) com.google.common.base.s.s(c));
        }

        @Override // com.google.common.collect.b0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((b0) obj);
        }

        @Override // com.google.common.collect.b0
        void g(StringBuilder sb) {
            sb.append('[');
            sb.append(this.a);
        }

        @Override // com.google.common.collect.b0
        void h(StringBuilder sb) {
            sb.append(this.a);
            sb.append(')');
        }

        @Override // com.google.common.collect.b0
        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // com.google.common.collect.b0
        boolean j(C c) {
            return g2.d(this.a, c) <= 0;
        }

        public String toString() {
            return "\\" + this.a + "/";
        }
    }

    b0(C c2) {
        this.a = c2;
    }

    static <C extends Comparable> b0<C> a() {
        return a.b;
    }

    static <C extends Comparable> b0<C> c(C c2) {
        return new b(c2);
    }

    static <C extends Comparable> b0<C> d() {
        return c.b;
    }

    static <C extends Comparable> b0<C> e(C c2) {
        return new d(c2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof b0) {
            try {
                if (compareTo((b0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f */
    public int compareTo(b0<C> b0Var) {
        if (b0Var == d()) {
            return 1;
        }
        if (b0Var == a()) {
            return -1;
        }
        int iD = g2.d(this.a, b0Var.a);
        return iD != 0 ? iD : Boolean.compare(this instanceof b, b0Var instanceof b);
    }

    abstract void g(StringBuilder sb);

    abstract void h(StringBuilder sb);

    public abstract int hashCode();

    C i() {
        return this.a;
    }

    abstract boolean j(C c2);
}
