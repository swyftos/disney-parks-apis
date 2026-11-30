package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lq extends xz3 {
    public static final lq i = new lq(new Object[0], 0, null, 0, 0);
    public final transient Object[] d;
    public final transient Object[] e;
    public final transient int f;
    public final transient int g;
    public final transient int h;

    public lq(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.d = objArr;
        this.e = objArr2;
        this.f = i3;
        this.g = i2;
        this.h = i4;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final int a(int i2, Object[] objArr) {
        System.arraycopy(this.d, 0, objArr, i2, this.h);
        return i2 + this.h;
    }

    @Override // com.snap.camerakit.internal.lq1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object[] objArr = this.e;
        if (obj == null || objArr == null) {
            return false;
        }
        int iA = yx3.a(obj.hashCode());
        while (true) {
            int i2 = iA & this.f;
            Object obj2 = objArr[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iA = i2 + 1;
        }
    }

    @Override // com.snap.camerakit.internal.lq1
    public final boolean e() {
        return false;
    }

    @Override // com.snap.camerakit.internal.xz3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.xz3
    public final u43 i() {
        return u43.i(this.h, this.d);
    }

    @Override // com.snap.camerakit.internal.xz3
    /* JADX INFO: renamed from: k */
    public final ee3 iterator() {
        return d().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
