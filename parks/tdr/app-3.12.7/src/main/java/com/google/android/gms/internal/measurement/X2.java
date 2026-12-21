package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class X2 extends T2 implements RandomAccess, P3, InterfaceC2801u4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final X2 f27316d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f27317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27318c;

    static {
        X2 x10 = new X2(new boolean[0], 0);
        f27316d = x10;
        x10.zzb();
    }

    X2() {
        this(new boolean[10], 0);
    }

    private final String g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27318c;
    }

    private final void h(int i10) {
        if (i10 < 0 || i10 >= this.f27318c) {
            throw new IndexOutOfBoundsException(g(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f27318c)) {
            throw new IndexOutOfBoundsException(g(i10));
        }
        boolean[] zArr = this.f27317b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f27317b, i10, zArr2, i10 + 1, this.f27318c - i10);
            this.f27317b = zArr2;
        }
        this.f27317b[i10] = zBooleanValue;
        this.f27318c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Q3.e(collection);
        if (!(collection instanceof X2)) {
            return super.addAll(collection);
        }
        X2 x10 = (X2) collection;
        int i10 = x10.f27318c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f27318c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f27317b;
        if (i12 > zArr.length) {
            this.f27317b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(x10.f27317b, 0, this.f27317b, this.f27318c, x10.f27318c);
        this.f27318c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(boolean z10) {
        a();
        int i10 = this.f27318c;
        boolean[] zArr = this.f27317b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f27317b = zArr2;
        }
        boolean[] zArr3 = this.f27317b;
        int i11 = this.f27318c;
        this.f27318c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X2)) {
            return super.equals(obj);
        }
        X2 x10 = (X2) obj;
        if (this.f27318c != x10.f27318c) {
            return false;
        }
        boolean[] zArr = x10.f27317b;
        for (int i10 = 0; i10 < this.f27318c; i10++) {
            if (this.f27317b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final /* bridge */ /* synthetic */ P3 f(int i10) {
        if (i10 >= this.f27318c) {
            return new X2(Arrays.copyOf(this.f27317b, i10), this.f27318c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        h(i10);
        return Boolean.valueOf(this.f27317b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i10 = 0; i10 < this.f27318c; i10++) {
            iA = (iA * 31) + Q3.a(this.f27317b[i10]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f27318c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f27317b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        h(i10);
        boolean[] zArr = this.f27317b;
        boolean z10 = zArr[i10];
        int i11 = this.f27318c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f27318c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f27317b;
        System.arraycopy(zArr, i11, zArr, i10, this.f27318c - i11);
        this.f27318c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        h(i10);
        boolean[] zArr = this.f27317b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27318c;
    }

    private X2(boolean[] zArr, int i10) {
        this.f27317b = zArr;
        this.f27318c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Boolean) obj).booleanValue());
        return true;
    }
}
