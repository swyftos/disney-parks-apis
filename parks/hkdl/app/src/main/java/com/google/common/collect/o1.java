package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class o1<E> extends n0<E> {
    static final o1<Object> g = new o1<>(h1.b());
    final transient h1<E> d;
    private final transient int e;
    private transient p0<E> f;

    private final class b extends q0<E> {
        private b() {
        }

        @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return o1.this.contains(obj);
        }

        @Override // com.google.common.collect.h0
        boolean g() {
            return true;
        }

        @Override // com.google.common.collect.q0
        E get(int i) {
            return o1.this.d.i(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o1.this.d.C();
        }

        @Override // com.google.common.collect.q0, com.google.common.collect.p0, com.google.common.collect.h0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private static class c implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] a;
        final int[] b;

        c(a1<? extends Object> a1Var) {
            int size = a1Var.entrySet().size();
            this.a = new Object[size];
            this.b = new int[size];
            int i = 0;
            for (a1.a<? extends Object> aVar : a1Var.entrySet()) {
                this.a[i] = aVar.getElement();
                this.b[i] = aVar.getCount();
                i++;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object readResolve() {
            n0.b bVar = new n0.b(this.a.length);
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

    o1(h1<E> h1Var) {
        this.d = h1Var;
        long jK = 0;
        for (int i = 0; i < h1Var.C(); i++) {
            jK += (long) h1Var.k(i);
        }
        this.e = com.google.common.primitives.g.o(jK);
    }

    @Override // com.google.common.collect.a1
    public int U1(Object obj) {
        return this.d.f(obj);
    }

    @Override // com.google.common.collect.h0
    boolean g() {
        return false;
    }

    @Override // com.google.common.collect.n0, com.google.common.collect.a1
    /* JADX INFO: renamed from: m */
    public p0<E> C1() {
        p0<E> p0Var = this.f;
        if (p0Var != null) {
            return p0Var;
        }
        b bVar = new b();
        this.f = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.n0
    a1.a<E> o(int i) {
        return this.d.g(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.a1
    public int size() {
        return this.e;
    }

    @Override // com.google.common.collect.n0, com.google.common.collect.h0
    Object writeReplace() {
        return new c(this);
    }
}
