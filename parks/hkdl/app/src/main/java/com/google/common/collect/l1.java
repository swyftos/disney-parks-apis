package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class l1<K, V> extends g0<K, V> {
    static final l1<Object, Object> j = new l1<>();
    private final transient Object e;
    final transient Object[] f;
    private final transient int g;
    private final transient int h;
    private final transient l1<V, K> i;

    /* JADX WARN: Multi-variable type inference failed */
    private l1() {
        this.e = null;
        this.f = new Object[0];
        this.g = 0;
        this.h = 0;
        this.i = this;
    }

    @Override // com.google.common.collect.l0, java.util.Map
    public V get(Object obj) {
        V v = (V) n1.y(this.e, this.f, this.h, this.g, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // com.google.common.collect.l0
    p0<Map.Entry<K, V>> h() {
        return new n1.a(this, this.f, this.g, this.h);
    }

    @Override // com.google.common.collect.l0
    p0<K> i() {
        return new n1.b(this, new n1.c(this.f, this.g, this.h));
    }

    @Override // com.google.common.collect.l0
    boolean l() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.h;
    }

    @Override // com.google.common.collect.g0, com.google.common.collect.l0
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.g0, com.google.common.collect.n
    /* JADX INFO: renamed from: x */
    public g0<V, K> g() {
        return this.i;
    }

    l1(Object[] objArr, int i) {
        this.f = objArr;
        this.h = i;
        this.g = 0;
        int iN = i >= 2 ? p0.n(i) : 0;
        this.e = n1.x(objArr, i, iN, 0);
        this.i = new l1<>(n1.x(objArr, i, iN, 1), objArr, i, this);
    }

    private l1(Object obj, Object[] objArr, int i, l1<V, K> l1Var) {
        this.e = obj;
        this.f = objArr;
        this.g = 1;
        this.h = i;
        this.i = l1Var;
    }
}
