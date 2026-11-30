package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class m1<E> extends j0<E> {
    static final j0<Object> e = new m1(new Object[0], 0);
    final transient Object[] c;
    private final transient int d;

    m1(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // com.google.common.collect.j0, com.google.common.collect.h0
    int c(Object[] objArr, int i) {
        System.arraycopy(this.c, 0, objArr, i, this.d);
        return i + this.d;
    }

    @Override // com.google.common.collect.h0
    Object[] d() {
        return this.c;
    }

    @Override // com.google.common.collect.h0
    int e() {
        return this.d;
    }

    @Override // com.google.common.collect.h0
    int f() {
        return 0;
    }

    @Override // com.google.common.collect.h0
    boolean g() {
        return false;
    }

    @Override // java.util.List
    public E get(int i) {
        com.google.common.base.p.q(i, this.d);
        E e2 = (E) this.c[i];
        Objects.requireNonNull(e2);
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }

    @Override // com.google.common.collect.j0, com.google.common.collect.h0
    Object writeReplace() {
        return super.writeReplace();
    }
}
