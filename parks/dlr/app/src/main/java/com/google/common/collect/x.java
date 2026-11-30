package com.google.common.collect;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
class x<E> extends u<E> {
    private transient int[] f;
    private transient int[] g;
    private transient int h;
    private transient int i;

    x(int i) {
        super(i);
    }

    public static <E> x<E> H(int i) {
        return new x<>(i);
    }

    private int I(int i) {
        return J()[i] - 1;
    }

    private int[] J() {
        int[] iArr = this.f;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private int[] L() {
        int[] iArr = this.g;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private void M(int i, int i2) {
        J()[i] = i2 + 1;
    }

    private void N(int i, int i2) {
        if (i == -2) {
            this.h = i2;
        } else {
            R(i, i2);
        }
        if (i2 == -2) {
            this.i = i;
        } else {
            M(i2, i);
        }
    }

    private void R(int i, int i2) {
        L()[i] = i2 + 1;
    }

    @Override // com.google.common.collect.u
    void B(int i) {
        super.B(i);
        this.f = Arrays.copyOf(J(), i);
        this.g = Arrays.copyOf(L(), i);
    }

    @Override // com.google.common.collect.u, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (x()) {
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

    @Override // com.google.common.collect.u
    int e(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.u
    int g() {
        int iG = super.g();
        this.f = new int[iG];
        this.g = new int[iG];
        return iG;
    }

    @Override // com.google.common.collect.u
    Set<E> h() {
        Set<E> setH = super.h();
        this.f = null;
        this.g = null;
        return setH;
    }

    @Override // com.google.common.collect.u
    int o() {
        return this.h;
    }

    @Override // com.google.common.collect.u
    int p(int i) {
        return L()[i] - 1;
    }

    @Override // com.google.common.collect.u
    void s(int i) {
        super.s(i);
        this.h = -2;
        this.i = -2;
    }

    @Override // com.google.common.collect.u
    void t(int i, E e, int i2, int i3) {
        super.t(i, e, i2, i3);
        N(this.i, i);
        N(i, -2);
    }

    @Override // com.google.common.collect.u, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return b2.f(this);
    }

    @Override // com.google.common.collect.u
    void v(int i, int i2) {
        int size = size() - 1;
        super.v(i, i2);
        N(I(i), p(i));
        if (i < size) {
            N(I(size), i);
            N(i, p(size));
        }
        J()[size] = 0;
        L()[size] = 0;
    }

    @Override // com.google.common.collect.u, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) b2.g(this, tArr);
    }
}
