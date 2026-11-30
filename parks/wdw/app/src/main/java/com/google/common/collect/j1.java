package com.google.common.collect;

/* JADX INFO: loaded from: classes34.dex */
abstract class j1<E> extends h1<E> {

    class a extends y0<E> {
        a() {
        }

        @Override // java.util.List
        public E get(int i) {
            return (E) j1.this.get(i);
        }

        @Override // com.google.common.collect.v0
        boolean i() {
            return j1.this.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return j1.this.size();
        }

        @Override // com.google.common.collect.y0, com.google.common.collect.v0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    j1() {
    }

    @Override // com.google.common.collect.v0
    int d(Object[] objArr, int i) {
        return a().d(objArr, i);
    }

    abstract E get(int i);

    @Override // com.google.common.collect.h1, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public i3<E> iterator() {
        return a().iterator();
    }

    @Override // com.google.common.collect.h1
    y0<E> w() {
        return new a();
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0
    Object writeReplace() {
        return super.writeReplace();
    }
}
