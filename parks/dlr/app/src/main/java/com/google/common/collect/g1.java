package com.google.common.collect;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class g1<E> extends e1<E> {

    class a extends v0<E> {
        a() {
        }

        @Override // java.util.List
        public E get(int i) {
            return (E) g1.this.get(i);
        }

        @Override // com.google.common.collect.s0
        boolean i() {
            return g1.this.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return g1.this.size();
        }

        @Override // com.google.common.collect.v0, com.google.common.collect.s0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    g1() {
    }

    @Override // com.google.common.collect.s0
    int d(Object[] objArr, int i) {
        return a().d(objArr, i);
    }

    abstract E get(int i);

    @Override // com.google.common.collect.e1, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public d3<E> iterator() {
        return a().iterator();
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.e1
    v0<E> x() {
        return new a();
    }
}
