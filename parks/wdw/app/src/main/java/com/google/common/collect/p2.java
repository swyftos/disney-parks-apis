package com.google.common.collect;

/* JADX INFO: loaded from: classes34.dex */
final class p2<E> extends h1<E> {
    private static final Object[] h;
    static final p2<Object> i;
    final transient Object[] c;
    private final transient int d;
    final transient Object[] e;
    private final transient int f;
    private final transient int g;

    static {
        Object[] objArr = new Object[0];
        h = objArr;
        i = new p2<>(objArr, 0, objArr, 0, 0);
    }

    p2(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.c = objArr;
        this.d = i2;
        this.e = objArr2;
        this.f = i3;
        this.g = i4;
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iD = t0.d(obj);
        while (true) {
            int i2 = iD & this.f;
            Object obj2 = objArr[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iD = i2 + 1;
        }
    }

    @Override // com.google.common.collect.v0
    int d(Object[] objArr, int i2) {
        System.arraycopy(this.c, 0, objArr, i2, this.g);
        return i2 + this.g;
    }

    @Override // com.google.common.collect.v0
    Object[] e() {
        return this.c;
    }

    @Override // com.google.common.collect.v0
    int g() {
        return this.g;
    }

    @Override // com.google.common.collect.v0
    int h() {
        return 0;
    }

    @Override // com.google.common.collect.h1, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.d;
    }

    @Override // com.google.common.collect.v0
    boolean i() {
        return false;
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public i3<E> iterator() {
        return a().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.g;
    }

    @Override // com.google.common.collect.h1
    y0<E> w() {
        return y0.l(this.c, this.g);
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.h1
    boolean x() {
        return true;
    }
}
