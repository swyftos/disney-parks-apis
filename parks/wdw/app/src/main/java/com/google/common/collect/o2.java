package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes34.dex */
class o2<E> extends f1<E> {
    static final o2<Object> g = new o2<>(f2.b());
    final transient f2<E> d;
    private final transient int e;
    private transient h1<E> f;

    private final class b extends j1<E> {
        private b() {
        }

        @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return o2.this.contains(obj);
        }

        @Override // com.google.common.collect.j1
        E get(int i) {
            return o2.this.d.i(i);
        }

        @Override // com.google.common.collect.v0
        boolean i() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o2.this.d.C();
        }

        @Override // com.google.common.collect.j1, com.google.common.collect.h1, com.google.common.collect.v0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private static class c implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] a;
        final int[] b;

        c(y1<? extends Object> y1Var) {
            int size = y1Var.entrySet().size();
            this.a = new Object[size];
            this.b = new int[size];
            int i = 0;
            for (y1.a<? extends Object> aVar : y1Var.entrySet()) {
                this.a[i] = aVar.getElement();
                this.b[i] = aVar.getCount();
                i++;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object readResolve() {
            f1.b bVar = new f1.b(this.a.length);
            int i = 0;
            while (true) {
                Object[] objArr = this.a;
                if (i >= objArr.length) {
                    return bVar.h();
                }
                bVar.g(objArr[i], this.b[i]);
                i++;
            }
        }
    }

    o2(f2<E> f2Var) {
        this.d = f2Var;
        long jK = 0;
        for (int i = 0; i < f2Var.C(); i++) {
            jK += (long) f2Var.k(i);
        }
        this.e = com.google.common.primitives.g.o(jK);
    }

    @Override // com.google.common.collect.y1
    public int count(Object obj) {
        return this.d.f(obj);
    }

    @Override // com.google.common.collect.v0
    boolean i() {
        return false;
    }

    @Override // com.google.common.collect.f1, com.google.common.collect.y1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public h1<E> elementSet() {
        h1<E> h1Var = this.f;
        if (h1Var != null) {
            return h1Var;
        }
        b bVar = new b();
        this.f = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.f1
    y1.a<E> q(int i) {
        return this.d.g(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y1
    public int size() {
        return this.e;
    }

    @Override // com.google.common.collect.f1, com.google.common.collect.v0
    Object writeReplace() {
        return new c(this);
    }
}
