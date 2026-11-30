package com.google.common.collect;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class p1<E> extends p0<E> {
    private static final Object[] h;
    static final p1<Object> i;
    final transient Object[] c;
    private final transient int d;
    final transient Object[] e;
    private final transient int f;
    private final transient int g;

    static {
        Object[] objArr = new Object[0];
        h = objArr;
        i = new p1<>(objArr, 0, objArr, 0, 0);
    }

    p1(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.c = objArr;
        this.d = i2;
        this.e = objArr2;
        this.f = i3;
        this.g = i4;
    }

    @Override // com.google.common.collect.h0
    int c(Object[] objArr, int i2) {
        System.arraycopy(this.c, 0, objArr, i2, this.g);
        return i2 + this.g;
    }

    @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iC = f0.c(obj);
        while (true) {
            int i2 = iC & this.f;
            Object obj2 = objArr[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iC = i2 + 1;
        }
    }

    @Override // com.google.common.collect.h0
    Object[] d() {
        return this.c;
    }

    @Override // com.google.common.collect.h0
    int e() {
        return this.g;
    }

    @Override // com.google.common.collect.h0
    int f() {
        return 0;
    }

    @Override // com.google.common.collect.h0
    boolean g() {
        return false;
    }

    @Override // com.google.common.collect.p0, com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: h */
    public b2<E> iterator() {
        return a().iterator();
    }

    @Override // com.google.common.collect.p0, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.g;
    }

    @Override // com.google.common.collect.p0
    j0<E> u() {
        return j0.j(this.c, this.g);
    }

    @Override // com.google.common.collect.p0
    boolean v() {
        return true;
    }

    @Override // com.google.common.collect.p0, com.google.common.collect.h0
    Object writeReplace() {
        return super.writeReplace();
    }
}
