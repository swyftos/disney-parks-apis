package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u5 extends u43 {
    public final transient Object[] c;
    public final transient int d;
    public final transient int e;

    public u5(int i, int i2, Object[] objArr) {
        this.c = objArr;
        this.d = i;
        this.e = i2;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final boolean e() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gt0.c(i, this.e);
        return this.c[(i * 2) + this.d];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
