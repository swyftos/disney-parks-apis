package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
class j2<E> extends v0<E> {
    static final v0<Object> e = new j2(new Object[0], 0);
    final transient Object[] c;
    private final transient int d;

    j2(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // com.google.common.collect.v0, com.google.common.collect.s0
    int d(Object[] objArr, int i) {
        System.arraycopy(this.c, 0, objArr, i, this.d);
        return i + this.d;
    }

    @Override // com.google.common.collect.s0
    Object[] e() {
        return this.c;
    }

    @Override // com.google.common.collect.s0
    int g() {
        return this.d;
    }

    @Override // java.util.List
    public E get(int i) {
        com.google.common.base.s.q(i, this.d);
        E e2 = (E) this.c[i];
        Objects.requireNonNull(e2);
        return e2;
    }

    @Override // com.google.common.collect.s0
    int h() {
        return 0;
    }

    @Override // com.google.common.collect.s0
    boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }

    @Override // com.google.common.collect.v0, com.google.common.collect.s0
    Object writeReplace() {
        return super.writeReplace();
    }
}
