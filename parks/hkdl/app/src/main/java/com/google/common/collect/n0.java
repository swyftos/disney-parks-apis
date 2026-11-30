package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class n0<E> extends o0<E> implements a1<E> {
    private static final long serialVersionUID = 912559;
    private transient j0<E> b;
    private transient p0<a1.a<E>> c;

    class a extends b2<E> {
        int a;
        E b;
        final /* synthetic */ Iterator c;
        final /* synthetic */ n0 d;

        a(n0 n0Var, Iterator it) {
            this.c = it;
            this.d = n0Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0 || this.c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.a <= 0) {
                a1.a aVar = (a1.a) this.c.next();
                this.b = (E) aVar.getElement();
                this.a = aVar.getCount();
            }
            this.a--;
            E e = this.b;
            Objects.requireNonNull(e);
            return e;
        }
    }

    public static class b<E> extends h0.b<E> {
        h1<E> a;
        boolean b = false;
        boolean c = false;

        b(int i) {
            this.a = h1.c(i);
        }

        static <T> h1<T> i(Iterable<T> iterable) {
            if (iterable instanceof o1) {
                return ((o1) iterable).d;
            }
            if (iterable instanceof e) {
                return ((e) iterable).c;
            }
            return null;
        }

        @Override // com.google.common.collect.h0.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b<E> a(E e) {
            return g(e, 1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b<E> f(Iterable<? extends E> iterable) {
            Objects.requireNonNull(this.a);
            if (!(iterable instanceof a1)) {
                super.b(iterable);
                return this;
            }
            a1 a1VarD = b1.d(iterable);
            h1 h1VarI = i(a1VarD);
            if (h1VarI != null) {
                h1<E> h1Var = this.a;
                h1Var.d(Math.max(h1Var.C(), h1VarI.C()));
                for (int iE = h1VarI.e(); iE >= 0; iE = h1VarI.s(iE)) {
                    g(h1VarI.i(iE), h1VarI.k(iE));
                }
            } else {
                Set<a1.a<E>> setEntrySet = a1VarD.entrySet();
                h1<E> h1Var2 = this.a;
                h1Var2.d(Math.max(h1Var2.C(), setEntrySet.size()));
                for (a1.a<E> aVar : a1VarD.entrySet()) {
                    g(aVar.getElement(), aVar.getCount());
                }
            }
            return this;
        }

        public b<E> g(E e, int i) {
            Objects.requireNonNull(this.a);
            if (i == 0) {
                return this;
            }
            if (this.b) {
                this.a = new h1<>(this.a);
                this.c = false;
            }
            this.b = false;
            com.google.common.base.p.s(e);
            h1<E> h1Var = this.a;
            h1Var.u(e, i + h1Var.f(e));
            return this;
        }

        public n0<E> h() {
            Objects.requireNonNull(this.a);
            if (this.a.C() == 0) {
                return n0.p();
            }
            if (this.c) {
                this.a = new h1<>(this.a);
                this.c = false;
            }
            this.b = true;
            return new o1(this.a);
        }
    }

    private final class c extends q0<a1.a<E>> {
        private static final long serialVersionUID = 0;

        private c() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.q0
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public a1.a<E> get(int i) {
            return n0.this.o(i);
        }

        @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof a1.a) {
                a1.a aVar = (a1.a) obj;
                if (aVar.getCount() > 0 && n0.this.U1(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.h0
        boolean g() {
            return n0.this.g();
        }

        @Override // com.google.common.collect.p0, java.util.Collection, java.util.Set
        public int hashCode() {
            return n0.this.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return n0.this.C1().size();
        }

        @Override // com.google.common.collect.q0, com.google.common.collect.p0, com.google.common.collect.h0
        Object writeReplace() {
            return new d(n0.this);
        }

        /* synthetic */ c(n0 n0Var, a aVar) {
            this();
        }
    }

    static class d<E> implements Serializable {
        final n0<E> a;

        d(n0<E> n0Var) {
            this.a = n0Var;
        }

        Object readResolve() {
            return this.a.entrySet();
        }
    }

    n0() {
    }

    public static <E> n0<E> i(Iterable<? extends E> iterable) {
        if (iterable instanceof n0) {
            n0<E> n0Var = (n0) iterable;
            if (!n0Var.g()) {
                return n0Var;
            }
        }
        b bVar = new b(b1.g(iterable));
        bVar.f(iterable);
        return bVar.h();
    }

    private p0<a1.a<E>> j() {
        return isEmpty() ? p0.w() : new c(this, null);
    }

    public static <E> n0<E> p() {
        return o1.g;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.a1
    @Deprecated
    public final int M(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.a1
    @Deprecated
    public final int M0(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.a1
    @Deprecated
    public final boolean T(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h0
    public j0<E> a() {
        j0<E> j0Var = this.b;
        if (j0Var != null) {
            return j0Var;
        }
        j0<E> j0VarA = super.a();
        this.b = j0VarA;
        return j0VarA;
    }

    @Override // com.google.common.collect.h0
    int c(Object[] objArr, int i) {
        b2<a1.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            a1.a<E> next = it.next();
            Arrays.fill(objArr, i, next.getCount() + i, next.getElement());
            i += next.getCount();
        }
        return i;
    }

    @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return U1(obj) > 0;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return b1.e(this, obj);
    }

    @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: h */
    public b2<E> iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // java.util.Collection
    public int hashCode() {
        return u1.d(entrySet());
    }

    @Override // com.google.common.collect.a1
    /* JADX INFO: renamed from: m */
    public abstract p0<E> C1();

    @Override // com.google.common.collect.a1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public p0<a1.a<E>> entrySet() {
        p0<a1.a<E>> p0Var = this.c;
        if (p0Var != null) {
            return p0Var;
        }
        p0<a1.a<E>> p0VarJ = j();
        this.c = p0VarJ;
        return p0VarJ;
    }

    abstract a1.a<E> o(int i);

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.h0
    abstract Object writeReplace();

    @Override // com.google.common.collect.a1
    @Deprecated
    public final int y1(Object obj, int i) {
        throw new UnsupportedOperationException();
    }
}
