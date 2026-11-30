package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class if5 extends u43 {
    public static final if5 e = new if5(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public if5(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // com.snap.camerakit.internal.u43, com.snap.camerakit.internal.lq1
    public final int a(int i, Object[] objArr) {
        System.arraycopy(this.c, 0, objArr, i, this.d);
        return i + this.d;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final boolean e() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gt0.c(i, this.d);
        return this.c[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
