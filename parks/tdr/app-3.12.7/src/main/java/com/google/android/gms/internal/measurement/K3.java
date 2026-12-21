package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class K3 extends T2 implements RandomAccess, N3, InterfaceC2801u4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final K3 f27144d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f27145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27146c;

    static {
        K3 k10 = new K3(new int[0], 0);
        f27144d = k10;
        k10.zzb();
    }

    K3() {
        this(new int[10], 0);
    }

    public static K3 g() {
        return f27144d;
    }

    private final String i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27146c;
    }

    private final void j(int i10) {
        if (i10 < 0 || i10 >= this.f27146c) {
            throw new IndexOutOfBoundsException(i(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f27146c)) {
            throw new IndexOutOfBoundsException(i(i10));
        }
        int[] iArr = this.f27145b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f27145b, i10, iArr2, i10 + 1, this.f27146c - i10);
            this.f27145b = iArr2;
        }
        this.f27145b[i10] = iIntValue;
        this.f27146c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Q3.e(collection);
        if (!(collection instanceof K3)) {
            return super.addAll(collection);
        }
        K3 k10 = (K3) collection;
        int i10 = k10.f27146c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f27146c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f27145b;
        if (i12 > iArr.length) {
            this.f27145b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(k10.f27145b, 0, this.f27145b, this.f27146c, k10.f27146c);
        this.f27146c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i10) {
        j(i10);
        return this.f27145b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K3)) {
            return super.equals(obj);
        }
        K3 k10 = (K3) obj;
        if (this.f27146c != k10.f27146c) {
            return false;
        }
        int[] iArr = k10.f27145b;
        for (int i10 = 0; i10 < this.f27146c; i10++) {
            if (this.f27145b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        j(i10);
        return Integer.valueOf(this.f27145b[i10]);
    }

    public final void h(int i10) {
        a();
        int i11 = this.f27146c;
        int[] iArr = this.f27145b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f27145b = iArr2;
        }
        int[] iArr3 = this.f27145b;
        int i12 = this.f27146c;
        this.f27146c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f27146c; i11++) {
            i10 = (i10 * 31) + this.f27145b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f27146c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f27145b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final N3 f(int i10) {
        if (i10 >= this.f27146c) {
            return new K3(Arrays.copyOf(this.f27145b, i10), this.f27146c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        j(i10);
        int[] iArr = this.f27145b;
        int i11 = iArr[i10];
        int i12 = this.f27146c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f27146c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f27145b;
        System.arraycopy(iArr, i11, iArr, i10, this.f27146c - i11);
        this.f27146c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        j(i10);
        int[] iArr = this.f27145b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27146c;
    }

    private K3(int[] iArr, int i10) {
        this.f27145b = iArr;
        this.f27146c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
