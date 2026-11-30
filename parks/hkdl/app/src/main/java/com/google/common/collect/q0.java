package com.google.common.collect;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class q0<E> extends p0<E> {

    class a extends j0<E> {
        a() {
        }

        @Override // com.google.common.collect.h0
        boolean g() {
            return q0.this.g();
        }

        @Override // java.util.List
        public E get(int i) {
            return (E) q0.this.get(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return q0.this.size();
        }

        @Override // com.google.common.collect.j0, com.google.common.collect.h0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    q0() {
    }

    @Override // com.google.common.collect.h0
    int c(Object[] objArr, int i) {
        return a().c(objArr, i);
    }

    abstract E get(int i);

    @Override // com.google.common.collect.p0, com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: h */
    public b2<E> iterator() {
        return a().iterator();
    }

    @Override // com.google.common.collect.p0
    j0<E> u() {
        return new a();
    }

    @Override // com.google.common.collect.p0, com.google.common.collect.h0
    Object writeReplace() {
        return super.writeReplace();
    }
}
