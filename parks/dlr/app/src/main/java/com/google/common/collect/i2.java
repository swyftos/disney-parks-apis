package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class i2<K, V> extends r0<K, V> {
    static final i2<Object, Object> j = new i2<>();
    private final transient Object e;
    final transient Object[] f;
    private final transient int g;
    private final transient int h;
    private final transient i2<V, K> i;

    /* JADX WARN: Multi-variable type inference failed */
    private i2() {
        this.e = null;
        this.f = new Object[0];
        this.g = 0;
        this.h = 0;
        this.i = this;
    }

    @Override // com.google.common.collect.r0, com.google.common.collect.p
    /* JADX INFO: renamed from: A */
    public r0<V, K> g() {
        return this.i;
    }

    @Override // com.google.common.collect.x0, java.util.Map
    public V get(Object obj) {
        V v = (V) k2.B(this.e, this.f, this.h, this.g, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // com.google.common.collect.x0
    e1<Map.Entry<K, V>> h() {
        return new k2.a(this, this.f, this.g, this.h);
    }

    @Override // com.google.common.collect.x0
    e1<K> i() {
        return new k2.b(this, new k2.c(this.f, this.g, this.h));
    }

    @Override // com.google.common.collect.x0
    boolean m() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.h;
    }

    @Override // com.google.common.collect.r0, com.google.common.collect.x0
    Object writeReplace() {
        return super.writeReplace();
    }

    i2(Object[] objArr, int i) {
        this.f = objArr;
        this.h = i;
        this.g = 0;
        int iP = i >= 2 ? e1.p(i) : 0;
        this.e = k2.A(objArr, i, iP, 0);
        this.i = new i2<>(k2.A(objArr, i, iP, 1), objArr, i, this);
    }

    private i2(Object obj, Object[] objArr, int i, i2<V, K> i2Var) {
        this.e = obj;
        this.f = objArr;
        this.g = 1;
        this.h = i;
        this.i = i2Var;
    }
}
