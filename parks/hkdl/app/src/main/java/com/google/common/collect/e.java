package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class e<E> extends h<E> implements Serializable {
    private static final long serialVersionUID = 0;
    transient h1<E> c;
    transient long d;

    class a extends e<E>.c<E> {
        a() {
            super();
        }

        @Override // com.google.common.collect.e.c
        E b(int i) {
            return e.this.c.i(i);
        }
    }

    class b extends e<E>.c<a1.a<E>> {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a1.a<E> b(int i) {
            return e.this.c.g(i);
        }
    }

    abstract class c<T> implements Iterator<T> {
        int a;
        int b = -1;
        int c;

        c() {
            this.a = e.this.c.e();
            this.c = e.this.c.d;
        }

        private void a() {
            if (e.this.c.d != this.c) {
                throw new ConcurrentModificationException();
            }
        }

        abstract T b(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.a >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tB = b(this.a);
            int i = this.a;
            this.b = i;
            this.a = e.this.c.s(i);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            p.d(this.b != -1);
            e eVar = e.this;
            eVar.d -= (long) eVar.c.x(this.b);
            this.a = e.this.c.t(this.a, this.b);
            this.b = -1;
            this.c = e.this.c.d;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iE = s1.e(objectInputStream);
        this.c = h(3);
        s1.d(this, objectInputStream, iE);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        s1.h(this, objectOutputStream);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.a1
    public final int M(E e, int i) {
        if (i == 0) {
            return U1(e);
        }
        com.google.common.base.p.g(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.c.m(e);
        if (iM == -1) {
            this.c.u(e, i);
            this.d += (long) i;
            return 0;
        }
        int iK = this.c.k(iM);
        long j = i;
        long j2 = ((long) iK) + j;
        com.google.common.base.p.i(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.c.B(iM, (int) j2);
        this.d += j;
        return iK;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.a1
    public final int M0(E e, int i) {
        p.b(i, "count");
        h1<E> h1Var = this.c;
        int iV = i == 0 ? h1Var.v(e) : h1Var.u(e, i);
        this.d += (long) (i - iV);
        return iV;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.a1
    public final boolean T(E e, int i, int i2) {
        p.b(i, "oldCount");
        p.b(i2, "newCount");
        int iM = this.c.m(e);
        if (iM == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.c.u(e, i2);
                this.d += (long) i2;
            }
            return true;
        }
        if (this.c.k(iM) != i) {
            return false;
        }
        if (i2 == 0) {
            this.c.x(iM);
            this.d -= (long) i;
        } else {
            this.c.B(iM, i2);
            this.d += (long) (i2 - i);
        }
        return true;
    }

    @Override // com.google.common.collect.a1
    public final int U1(Object obj) {
        return this.c.f(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.c.a();
        this.d = 0L;
    }

    @Override // com.google.common.collect.h
    final int d() {
        return this.c.C();
    }

    @Override // com.google.common.collect.h
    final Iterator<E> e() {
        return new a();
    }

    @Override // com.google.common.collect.h
    final Iterator<a1.a<E>> f() {
        return new b();
    }

    void g(a1<? super E> a1Var) {
        com.google.common.base.p.s(a1Var);
        int iE = this.c.e();
        while (iE >= 0) {
            a1Var.M(this.c.i(iE), this.c.k(iE));
            iE = this.c.s(iE);
        }
    }

    abstract h1<E> h(int i);

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return b1.h(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.a1
    public final int size() {
        return com.google.common.primitives.g.o(this.d);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.a1
    public final int y1(Object obj, int i) {
        if (i == 0) {
            return U1(obj);
        }
        com.google.common.base.p.g(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.c.m(obj);
        if (iM == -1) {
            return 0;
        }
        int iK = this.c.k(iM);
        if (iK > i) {
            this.c.B(iM, iK - i);
        } else {
            this.c.x(iM);
            i = iK;
        }
        this.d -= (long) i;
        return iK;
    }
}
