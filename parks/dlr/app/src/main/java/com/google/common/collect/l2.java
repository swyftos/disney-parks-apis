package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
class l2<E> extends c1<E> {
    static final l2<Object> g = new l2<>(c2.b());
    final transient c2<E> d;
    private final transient int e;
    private transient e1<E> f;

    private final class b extends g1<E> {
        private b() {
        }

        @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return l2.this.contains(obj);
        }

        @Override // com.google.common.collect.g1
        E get(int i) {
            return l2.this.d.i(i);
        }

        @Override // com.google.common.collect.s0
        boolean i() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return l2.this.d.C();
        }

        @Override // com.google.common.collect.g1, com.google.common.collect.e1, com.google.common.collect.s0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private static class c implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] a;
        final int[] b;

        c(v1<? extends Object> v1Var) {
            int size = v1Var.entrySet().size();
            this.a = new Object[size];
            this.b = new int[size];
            int i = 0;
            for (v1.a<? extends Object> aVar : v1Var.entrySet()) {
                this.a[i] = aVar.getElement();
                this.b[i] = aVar.getCount();
                i++;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object readResolve() {
            c1.b bVar = new c1.b(this.a.length);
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

    l2(c2<E> c2Var) {
        this.d = c2Var;
        long jK = 0;
        for (int i = 0; i < c2Var.C(); i++) {
            jK += (long) c2Var.k(i);
        }
        this.e = com.google.common.primitives.g.o(jK);
    }

    @Override // com.google.common.collect.v1
    public int count(Object obj) {
        return this.d.f(obj);
    }

    @Override // com.google.common.collect.s0
    boolean i() {
        return false;
    }

    @Override // com.google.common.collect.c1, com.google.common.collect.v1
    /* JADX INFO: renamed from: m */
    public e1<E> elementSet() {
        e1<E> e1Var = this.f;
        if (e1Var != null) {
            return e1Var;
        }
        b bVar = new b();
        this.f = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.c1
    v1.a<E> p(int i) {
        return this.d.g(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v1
    public int size() {
        return this.e;
    }

    @Override // com.google.common.collect.c1, com.google.common.collect.s0
    Object writeReplace() {
        return new c(this);
    }
}
