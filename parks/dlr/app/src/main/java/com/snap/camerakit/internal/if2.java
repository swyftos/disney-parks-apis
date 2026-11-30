package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class if2 extends xz3 {
    public final transient Object d;
    public transient int e;

    public if2(Object obj) {
        obj.getClass();
        this.d = obj;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final int a(int i, Object[] objArr) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override // com.snap.camerakit.internal.lq1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // com.snap.camerakit.internal.lq1
    public final boolean e() {
        return false;
    }

    @Override // com.snap.camerakit.internal.xz3, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.d.hashCode();
        this.e = iHashCode;
        return iHashCode;
    }

    @Override // com.snap.camerakit.internal.xz3
    public final u43 i() {
        return u43.h(this.d);
    }

    @Override // com.snap.camerakit.internal.xz3
    public final boolean j() {
        return this.e != 0;
    }

    @Override // com.snap.camerakit.internal.xz3
    /* JADX INFO: renamed from: k */
    public final ee3 iterator() {
        return new nx4(this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.d.toString() + ']';
    }

    public if2(int i, Object obj) {
        this.d = obj;
        this.e = i;
    }
}
