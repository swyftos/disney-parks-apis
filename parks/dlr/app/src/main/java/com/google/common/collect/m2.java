package com.google.common.collect;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class m2<E> extends e1<E> {
    private static final Object[] h;
    static final m2<Object> i;
    final transient Object[] c;
    private final transient int d;
    final transient Object[] e;
    private final transient int f;
    private final transient int g;

    static {
        Object[] objArr = new Object[0];
        h = objArr;
        i = new m2<>(objArr, 0, objArr, 0, 0);
    }

    m2(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.c = objArr;
        this.d = i2;
        this.e = objArr2;
        this.f = i3;
        this.g = i4;
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iD = q0.d(obj);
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

    @Override // com.google.common.collect.s0
    int d(Object[] objArr, int i2) {
        System.arraycopy(this.c, 0, objArr, i2, this.g);
        return i2 + this.g;
    }

    @Override // com.google.common.collect.s0
    Object[] e() {
        return this.c;
    }

    @Override // com.google.common.collect.s0
    int g() {
        return this.g;
    }

    @Override // com.google.common.collect.s0
    int h() {
        return 0;
    }

    @Override // com.google.common.collect.e1, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.d;
    }

    @Override // com.google.common.collect.s0
    boolean i() {
        return false;
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public d3<E> iterator() {
        return a().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.g;
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.e1
    v0<E> x() {
        return v0.l(this.c, this.g);
    }

    @Override // com.google.common.collect.e1
    boolean y() {
        return true;
    }
}
