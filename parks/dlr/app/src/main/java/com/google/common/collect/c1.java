package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class c1<E> extends d1<E> implements v1<E> {
    private static final long serialVersionUID = 912559;
    private transient v0<E> b;
    private transient e1<v1.a<E>> c;

    class a extends d3<E> {
        int a;
        E b;
        final /* synthetic */ Iterator c;
        final /* synthetic */ c1 d;

        a(c1 c1Var, Iterator it) {
            this.c = it;
            this.d = c1Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0 || this.c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.a <= 0) {
                v1.a aVar = (v1.a) this.c.next();
                this.b = (E) aVar.getElement();
                this.a = aVar.getCount();
            }
            this.a--;
            E e = this.b;
            Objects.requireNonNull(e);
            return e;
        }
    }

    public static class b<E> extends s0.b<E> {
        c2<E> a;
        boolean b = false;
        boolean c = false;

        b(int i) {
            this.a = c2.c(i);
        }

        static <T> c2<T> i(Iterable<T> iterable) {
            if (iterable instanceof l2) {
                return ((l2) iterable).d;
            }
            if (iterable instanceof e) {
                return ((e) iterable).c;
            }
            return null;
        }

        @Override // com.google.common.collect.s0.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b<E> a(E e) {
            return g(e, 1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b<E> f(Iterable<? extends E> iterable) {
            Objects.requireNonNull(this.a);
            if (!(iterable instanceof v1)) {
                super.b(iterable);
                return this;
            }
            v1 v1VarD = w1.d(iterable);
            c2 c2VarI = i(v1VarD);
            if (c2VarI != null) {
                c2<E> c2Var = this.a;
                c2Var.d(Math.max(c2Var.C(), c2VarI.C()));
                for (int iE = c2VarI.e(); iE >= 0; iE = c2VarI.s(iE)) {
                    g(c2VarI.i(iE), c2VarI.k(iE));
                }
            } else {
                Set<v1.a<E>> setEntrySet = v1VarD.entrySet();
                c2<E> c2Var2 = this.a;
                c2Var2.d(Math.max(c2Var2.C(), setEntrySet.size()));
                for (v1.a<E> aVar : v1VarD.entrySet()) {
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
                this.a = new c2<>(this.a);
                this.c = false;
            }
            this.b = false;
            com.google.common.base.s.s(e);
            c2<E> c2Var = this.a;
            c2Var.u(e, i + c2Var.f(e));
            return this;
        }

        public c1<E> h() {
            Objects.requireNonNull(this.a);
            if (this.a.C() == 0) {
                return c1.q();
            }
            if (this.c) {
                this.a = new c2<>(this.a);
                this.c = false;
            }
            this.b = true;
            return new l2(this.a);
        }
    }

    private final class c extends g1<v1.a<E>> {
        private static final long serialVersionUID = 0;

        private c() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.g1
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public v1.a<E> get(int i) {
            return c1.this.p(i);
        }

        @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof v1.a) {
                v1.a aVar = (v1.a) obj;
                if (aVar.getCount() > 0 && c1.this.count(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.e1, java.util.Collection, java.util.Set
        public int hashCode() {
            return c1.this.hashCode();
        }

        @Override // com.google.common.collect.s0
        boolean i() {
            return c1.this.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c1.this.elementSet().size();
        }

        @Override // com.google.common.collect.g1, com.google.common.collect.e1, com.google.common.collect.s0
        Object writeReplace() {
            return new d(c1.this);
        }

        /* synthetic */ c(c1 c1Var, a aVar) {
            this();
        }
    }

    static class d<E> implements Serializable {
        final c1<E> a;

        d(c1<E> c1Var) {
            this.a = c1Var;
        }

        Object readResolve() {
            return this.a.entrySet();
        }
    }

    c1() {
    }

    public static <E> c1<E> k(Iterable<? extends E> iterable) {
        if (iterable instanceof c1) {
            c1<E> c1Var = (c1) iterable;
            if (!c1Var.i()) {
                return c1Var;
            }
        }
        b bVar = new b(w1.g(iterable));
        bVar.f(iterable);
        return bVar.h();
    }

    private e1<v1.a<E>> l() {
        return isEmpty() ? e1.z() : new c(this, null);
    }

    public static <E> c1<E> q() {
        return l2.g;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.v1
    @Deprecated
    public final int N0(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.v1
    @Deprecated
    public final int O(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.v1
    @Deprecated
    public final boolean W(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.s0
    public v0<E> a() {
        v0<E> v0Var = this.b;
        if (v0Var != null) {
            return v0Var;
        }
        v0<E> v0VarA = super.a();
        this.b = v0VarA;
        return v0VarA;
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.s0
    int d(Object[] objArr, int i) {
        d3<v1.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            v1.a<E> next = it.next();
            Arrays.fill(objArr, i, next.getCount() + i, next.getElement());
            i += next.getCount();
        }
        return i;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return w1.e(this, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return t2.d(entrySet());
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public d3<E> iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.v1
    /* JADX INFO: renamed from: m */
    public abstract e1<E> elementSet();

    @Override // com.google.common.collect.v1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e1<v1.a<E>> entrySet() {
        e1<v1.a<E>> e1Var = this.c;
        if (e1Var != null) {
            return e1Var;
        }
        e1<v1.a<E>> e1VarL = l();
        this.c = e1VarL;
        return e1VarL;
    }

    abstract v1.a<E> p(int i);

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.s0
    abstract Object writeReplace();

    @Override // com.google.common.collect.v1
    @Deprecated
    public final int y1(Object obj, int i) {
        throw new UnsupportedOperationException();
    }
}
