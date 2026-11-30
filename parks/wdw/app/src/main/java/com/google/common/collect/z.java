package com.google.common.collect;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
class z<E> extends w<E> {
    private transient int[] f;
    private transient int[] g;
    private transient int h;
    private transient int i;

    z(int i) {
        super(i);
    }

    public static <E> z<E> G(int i) {
        return new z<>(i);
    }

    private int H(int i) {
        return I()[i] - 1;
    }

    private int[] I() {
        int[] iArr = this.f;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private int[] J() {
        int[] iArr = this.g;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private void K(int i, int i2) {
        I()[i] = i2 + 1;
    }

    private void L(int i, int i2) {
        if (i == -2) {
            this.h = i2;
        } else {
            N(i, i2);
        }
        if (i2 == -2) {
            this.i = i;
        } else {
            K(i2, i);
        }
    }

    private void N(int i, int i2) {
        J()[i] = i2 + 1;
    }

    @Override // com.google.common.collect.w
    void A(int i) {
        super.A(i);
        this.f = Arrays.copyOf(I(), i);
        this.g = Arrays.copyOf(J(), i);
    }

    @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (w()) {
            return;
        }
        this.h = -2;
        this.i = -2;
        int[] iArr = this.f;
        if (iArr != null && this.g != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.g, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.w
    int e(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.w
    int g() {
        int iG = super.g();
        this.f = new int[iG];
        this.g = new int[iG];
        return iG;
    }

    @Override // com.google.common.collect.w
    Set<E> h() {
        Set<E> setH = super.h();
        this.f = null;
        this.g = null;
        return setH;
    }

    @Override // com.google.common.collect.w
    int p() {
        return this.h;
    }

    @Override // com.google.common.collect.w
    int q(int i) {
        return J()[i] - 1;
    }

    @Override // com.google.common.collect.w
    void t(int i) {
        super.t(i);
        this.h = -2;
        this.i = -2;
    }

    @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return e2.f(this);
    }

    @Override // com.google.common.collect.w
    void u(int i, E e, int i2, int i3) {
        super.u(i, e, i2, i3);
        L(this.i, i);
        L(i, -2);
    }

    @Override // com.google.common.collect.w
    void v(int i, int i2) {
        int size = size() - 1;
        super.v(i, i2);
        L(H(i), q(i));
        if (i < size) {
            L(H(size), i);
            L(i, q(size));
        }
        I()[size] = 0;
        J()[size] = 0;
    }

    @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) e2.g(this, tArr);
    }
}
