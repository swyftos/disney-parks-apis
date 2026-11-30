package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public abstract class f1<E> extends g1<E> implements y1<E> {
    private static final long serialVersionUID = 912559;
    private transient y0<E> b;
    private transient h1<y1.a<E>> c;

    class a extends i3<E> {
        int a;
        E b;
        final /* synthetic */ Iterator c;
        final /* synthetic */ f1 d;

        a(f1 f1Var, Iterator it) {
            this.c = it;
            this.d = f1Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0 || this.c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.a <= 0) {
                y1.a aVar = (y1.a) this.c.next();
                this.b = (E) aVar.getElement();
                this.a = aVar.getCount();
            }
            this.a--;
            E e = this.b;
            Objects.requireNonNull(e);
            return e;
        }
    }

    public static class b<E> extends v0.b<E> {
        f2<E> a;
        boolean b = false;
        boolean c = false;

        b(int i) {
            this.a = f2.c(i);
        }

        static <T> f2<T> i(Iterable<T> iterable) {
            if (iterable instanceof o2) {
                return ((o2) iterable).d;
            }
            if (iterable instanceof e) {
                return ((e) iterable).c;
            }
            return null;
        }

        @Override // com.google.common.collect.v0.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b<E> a(E e) {
            return g(e, 1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b<E> f(Iterable<? extends E> iterable) {
            Objects.requireNonNull(this.a);
            if (!(iterable instanceof y1)) {
                super.b(iterable);
                return this;
            }
            y1 y1VarD = z1.d(iterable);
            f2 f2VarI = i(y1VarD);
            if (f2VarI != null) {
                f2<E> f2Var = this.a;
                f2Var.d(Math.max(f2Var.C(), f2VarI.C()));
                for (int iE = f2VarI.e(); iE >= 0; iE = f2VarI.s(iE)) {
                    g(f2VarI.i(iE), f2VarI.k(iE));
                }
            } else {
                Set<y1.a<E>> setEntrySet = y1VarD.entrySet();
                f2<E> f2Var2 = this.a;
                f2Var2.d(Math.max(f2Var2.C(), setEntrySet.size()));
                for (y1.a<E> aVar : y1VarD.entrySet()) {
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
                this.a = new f2<>(this.a);
                this.c = false;
            }
            this.b = false;
            com.google.common.base.s.s(e);
            f2<E> f2Var = this.a;
            f2Var.u(e, i + f2Var.f(e));
            return this;
        }

        public f1<E> h() {
            Objects.requireNonNull(this.a);
            if (this.a.C() == 0) {
                return f1.r();
            }
            if (this.c) {
                this.a = new f2<>(this.a);
                this.c = false;
            }
            this.b = true;
            return new o2(this.a);
        }
    }

    private final class c extends j1<y1.a<E>> {
        private static final long serialVersionUID = 0;

        private c() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.j1
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public y1.a<E> get(int i) {
            return f1.this.q(i);
        }

        @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof y1.a) {
                y1.a aVar = (y1.a) obj;
                if (aVar.getCount() > 0 && f1.this.count(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.h1, java.util.Collection, java.util.Set
        public int hashCode() {
            return f1.this.hashCode();
        }

        @Override // com.google.common.collect.v0
        boolean i() {
            return f1.this.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f1.this.elementSet().size();
        }

        @Override // com.google.common.collect.j1, com.google.common.collect.h1, com.google.common.collect.v0
        Object writeReplace() {
            return new d(f1.this);
        }

        /* synthetic */ c(f1 f1Var, a aVar) {
            this();
        }
    }

    static class d<E> implements Serializable {
        final f1<E> a;

        d(f1<E> f1Var) {
            this.a = f1Var;
        }

        Object readResolve() {
            return this.a.entrySet();
        }
    }

    f1() {
    }

    public static <E> f1<E> k(Iterable<? extends E> iterable) {
        if (iterable instanceof f1) {
            f1<E> f1Var = (f1) iterable;
            if (!f1Var.i()) {
                return f1Var;
            }
        }
        b bVar = new b(z1.g(iterable));
        bVar.f(iterable);
        return bVar.h();
    }

    private h1<y1.a<E>> l() {
        return isEmpty() ? h1.y() : new c(this, null);
    }

    public static <E> f1<E> r() {
        return o2.g;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.y1
    @Deprecated
    public final int L0(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.y1
    @Deprecated
    public final int Q(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.y1
    @Deprecated
    public final boolean V(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.v0
    public y0<E> a() {
        y0<E> y0Var = this.b;
        if (y0Var != null) {
            return y0Var;
        }
        y0<E> y0VarA = super.a();
        this.b = y0VarA;
        return y0VarA;
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.v0
    int d(Object[] objArr, int i) {
        i3<y1.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            y1.a<E> next = it.next();
            Arrays.fill(objArr, i, next.getCount() + i, next.getElement());
            i += next.getCount();
        }
        return i;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return z1.e(this, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return w2.d(entrySet());
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public i3<E> iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.y1
    /* JADX INFO: renamed from: o */
    public abstract h1<E> elementSet();

    @Override // com.google.common.collect.y1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public h1<y1.a<E>> entrySet() {
        h1<y1.a<E>> h1Var = this.c;
        if (h1Var != null) {
            return h1Var;
        }
        h1<y1.a<E>> h1VarL = l();
        this.c = h1VarL;
        return h1VarL;
    }

    abstract y1.a<E> q(int i);

    @Override // com.google.common.collect.y1
    @Deprecated
    public final int s1(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.v0
    abstract Object writeReplace();
}
