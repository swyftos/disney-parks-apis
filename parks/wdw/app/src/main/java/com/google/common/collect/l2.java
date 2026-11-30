package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
final class l2<K, V> extends u0<K, V> {
    static final l2<Object, Object> j = new l2<>();
    private final transient Object e;
    final transient Object[] f;
    private final transient int g;
    private final transient int h;
    private final transient l2<V, K> i;

    /* JADX WARN: Multi-variable type inference failed */
    private l2() {
        this.e = null;
        this.f = new Object[0];
        this.g = 0;
        this.h = 0;
        this.i = this;
    }

    @Override // com.google.common.collect.a1, java.util.Map
    public V get(Object obj) {
        V v = (V) n2.A(this.e, this.f, this.h, this.g, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // com.google.common.collect.a1
    h1<Map.Entry<K, V>> h() {
        return new n2.a(this, this.f, this.g, this.h);
    }

    @Override // com.google.common.collect.a1
    h1<K> i() {
        return new n2.b(this, new n2.c(this.f, this.g, this.h));
    }

    @Override // com.google.common.collect.a1
    boolean m() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.h;
    }

    @Override // com.google.common.collect.u0, com.google.common.collect.a1
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.u0, com.google.common.collect.r
    /* JADX INFO: renamed from: z */
    public u0<V, K> g() {
        return this.i;
    }

    l2(Object[] objArr, int i) {
        this.f = objArr;
        this.h = i;
        this.g = 0;
        int iQ = i >= 2 ? h1.q(i) : 0;
        this.e = n2.z(objArr, i, iQ, 0);
        this.i = new l2<>(n2.z(objArr, i, iQ, 1), objArr, i, this);
    }

    private l2(Object obj, Object[] objArr, int i, l2<V, K> l2Var) {
        this.e = obj;
        this.f = objArr;
        this.g = 1;
        this.h = i;
        this.i = l2Var;
    }
}
