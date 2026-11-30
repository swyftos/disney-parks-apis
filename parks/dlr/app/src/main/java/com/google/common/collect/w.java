package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
class w<K, V> extends t<K, V> {
    transient long[] k;
    private transient int l;
    private transient int m;
    private final boolean n;

    w(int i) {
        this(i, false);
    }

    public static <K, V> w<K, V> i0(int i) {
        return new w<>(i);
    }

    private int j0(int i) {
        return ((int) (k0(i) >>> 32)) - 1;
    }

    private long k0(int i) {
        return l0()[i];
    }

    private long[] l0() {
        long[] jArr = this.k;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    private void m0(int i, long j) {
        l0()[i] = j;
    }

    private void n0(int i, int i2) {
        m0(i, (k0(i) & 4294967295L) | (((long) (i2 + 1)) << 32));
    }

    private void o0(int i, int i2) {
        if (i == -2) {
            this.l = i2;
        } else {
            p0(i, i2);
        }
        if (i2 == -2) {
            this.m = i;
        } else {
            n0(i2, i);
        }
    }

    private void p0(int i, int i2) {
        m0(i, (k0(i) & (-4294967296L)) | (((long) (i2 + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.t
    int E() {
        return this.l;
    }

    @Override // com.google.common.collect.t
    int F(int i) {
        return ((int) k0(i)) - 1;
    }

    @Override // com.google.common.collect.t
    void J(int i) {
        super.J(i);
        this.l = -2;
        this.m = -2;
    }

    @Override // com.google.common.collect.t
    void L(int i, K k, V v, int i2, int i3) {
        super.L(i, k, v, i2, i3);
        o0(this.m, i);
        o0(i, -2);
    }

    @Override // com.google.common.collect.t
    void O(int i, int i2) {
        int size = size() - 1;
        super.O(i, i2);
        o0(j0(i), F(i));
        if (i < size) {
            o0(j0(size), i);
            o0(i, F(size));
        }
        m0(size, 0L);
    }

    @Override // com.google.common.collect.t
    void X(int i) {
        super.X(i);
        this.k = Arrays.copyOf(l0(), i);
    }

    @Override // com.google.common.collect.t, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (R()) {
            return;
        }
        this.l = -2;
        this.m = -2;
        long[] jArr = this.k;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.t
    void q(int i) {
        if (this.n) {
            o0(j0(i), F(i));
            o0(this.m, i);
            o0(i, -2);
            H();
        }
    }

    @Override // com.google.common.collect.t
    int r(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.t
    int s() {
        int iS = super.s();
        this.k = new long[iS];
        return iS;
    }

    @Override // com.google.common.collect.t
    Map<K, V> t() {
        Map<K, V> mapT = super.t();
        this.k = null;
        return mapT;
    }

    @Override // com.google.common.collect.t
    Map<K, V> x(int i) {
        return new LinkedHashMap(i, 1.0f, this.n);
    }

    w(int i, boolean z) {
        super(i);
        this.n = z;
    }
}
