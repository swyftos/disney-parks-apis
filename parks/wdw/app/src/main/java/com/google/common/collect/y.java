package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes34.dex */
class y<K, V> extends v<K, V> {
    transient long[] k;
    private transient int l;
    private transient int m;
    private final boolean n;

    y(int i) {
        this(i, false);
    }

    public static <K, V> y<K, V> d0(int i) {
        return new y<>(i);
    }

    private int e0(int i) {
        return ((int) (f0(i) >>> 32)) - 1;
    }

    private long f0(int i) {
        return g0()[i];
    }

    private long[] g0() {
        long[] jArr = this.k;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    private void h0(int i, long j) {
        g0()[i] = j;
    }

    private void i0(int i, int i2) {
        h0(i, (f0(i) & 4294967295L) | (((long) (i2 + 1)) << 32));
    }

    private void j0(int i, int i2) {
        if (i == -2) {
            this.l = i2;
        } else {
            k0(i, i2);
        }
        if (i2 == -2) {
            this.m = i;
        } else {
            i0(i2, i);
        }
    }

    private void k0(int i, int i2) {
        h0(i, (f0(i) & (-4294967296L)) | (((long) (i2 + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.v
    int D() {
        return this.l;
    }

    @Override // com.google.common.collect.v
    int E(int i) {
        return ((int) f0(i)) - 1;
    }

    @Override // com.google.common.collect.v
    void I(int i) {
        super.I(i);
        this.l = -2;
        this.m = -2;
    }

    @Override // com.google.common.collect.v
    void J(int i, K k, V v, int i2, int i3) {
        super.J(i, k, v, i2, i3);
        j0(this.m, i);
        j0(i, -2);
    }

    @Override // com.google.common.collect.v
    void N(int i, int i2) {
        int size = size() - 1;
        super.N(i, i2);
        j0(e0(i), E(i));
        if (i < size) {
            j0(e0(size), i);
            j0(i, E(size));
        }
        h0(size, 0L);
    }

    @Override // com.google.common.collect.v
    void U(int i) {
        super.U(i);
        this.k = Arrays.copyOf(g0(), i);
    }

    @Override // com.google.common.collect.v, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (O()) {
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

    @Override // com.google.common.collect.v
    void q(int i) {
        if (this.n) {
            j0(e0(i), E(i));
            j0(this.m, i);
            j0(i, -2);
            G();
        }
    }

    @Override // com.google.common.collect.v
    int r(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.v
    int s() {
        int iS = super.s();
        this.k = new long[iS];
        return iS;
    }

    @Override // com.google.common.collect.v
    Map<K, V> t() {
        Map<K, V> mapT = super.t();
        this.k = null;
        return mapT;
    }

    @Override // com.google.common.collect.v
    Map<K, V> w(int i) {
        return new LinkedHashMap(i, 1.0f, this.n);
    }

    y(int i, boolean z) {
        super(i);
        this.n = z;
    }
}
