package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class e<E> extends h<E> implements Serializable {
    private static final long serialVersionUID = 0;
    transient c2<E> c;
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

    class b extends e<E>.c<v1.a<E>> {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v1.a<E> b(int i) {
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
            r.d(this.b != -1);
            e eVar = e.this;
            eVar.d -= (long) eVar.c.x(this.b);
            this.a = e.this.c.t(this.a, this.b);
            this.b = -1;
            this.c = e.this.c.d;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iE = q2.e(objectInputStream);
        this.c = j(3);
        q2.d(this, objectInputStream, iE);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        q2.h(this, objectOutputStream);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.v1
    public final int N0(E e, int i) {
        r.b(i, "count");
        c2<E> c2Var = this.c;
        int iV = i == 0 ? c2Var.v(e) : c2Var.u(e, i);
        this.d += (long) (i - iV);
        return iV;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.v1
    public final int O(E e, int i) {
        if (i == 0) {
            return count(e);
        }
        com.google.common.base.s.g(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.c.m(e);
        if (iM == -1) {
            this.c.u(e, i);
            this.d += (long) i;
            return 0;
        }
        int iK = this.c.k(iM);
        long j = i;
        long j2 = ((long) iK) + j;
        com.google.common.base.s.i(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.c.B(iM, (int) j2);
        this.d += j;
        return iK;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.v1
    public final boolean W(E e, int i, int i2) {
        r.b(i, "oldCount");
        r.b(i2, "newCount");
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

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.c.a();
        this.d = 0L;
    }

    @Override // com.google.common.collect.v1
    public final int count(Object obj) {
        return this.c.f(obj);
    }

    @Override // com.google.common.collect.h
    final int e() {
        return this.c.C();
    }

    @Override // com.google.common.collect.h
    final Iterator<E> g() {
        return new a();
    }

    @Override // com.google.common.collect.h
    final Iterator<v1.a<E>> h() {
        return new b();
    }

    void i(v1<? super E> v1Var) {
        com.google.common.base.s.s(v1Var);
        int iE = this.c.e();
        while (iE >= 0) {
            v1Var.O(this.c.i(iE), this.c.k(iE));
            iE = this.c.s(iE);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return w1.h(this);
    }

    abstract c2<E> j(int i);

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v1
    public final int size() {
        return com.google.common.primitives.g.o(this.d);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.v1
    public final int y1(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        com.google.common.base.s.g(i > 0, "occurrences cannot be negative: %s", i);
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
