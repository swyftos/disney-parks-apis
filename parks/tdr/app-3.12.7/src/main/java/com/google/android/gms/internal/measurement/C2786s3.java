package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2786s3 extends T2 implements RandomAccess, P3, InterfaceC2801u4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2786s3 f27610d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f27611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27612c;

    static {
        C2786s3 c2786s3 = new C2786s3(new double[0], 0);
        f27610d = c2786s3;
        c2786s3.zzb();
    }

    C2786s3() {
        this(new double[10], 0);
    }

    private final String g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27612c;
    }

    private final void h(int i10) {
        if (i10 < 0 || i10 >= this.f27612c) {
            throw new IndexOutOfBoundsException(g(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f27612c)) {
            throw new IndexOutOfBoundsException(g(i10));
        }
        double[] dArr = this.f27611b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f27611b, i10, dArr2, i10 + 1, this.f27612c - i10);
            this.f27611b = dArr2;
        }
        this.f27611b[i10] = dDoubleValue;
        this.f27612c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Q3.e(collection);
        if (!(collection instanceof C2786s3)) {
            return super.addAll(collection);
        }
        C2786s3 c2786s3 = (C2786s3) collection;
        int i10 = c2786s3.f27612c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f27612c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f27611b;
        if (i12 > dArr.length) {
            this.f27611b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c2786s3.f27611b, 0, this.f27611b, this.f27612c, c2786s3.f27612c);
        this.f27612c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(double d10) {
        a();
        int i10 = this.f27612c;
        double[] dArr = this.f27611b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f27611b = dArr2;
        }
        double[] dArr3 = this.f27611b;
        int i11 = this.f27612c;
        this.f27612c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2786s3)) {
            return super.equals(obj);
        }
        C2786s3 c2786s3 = (C2786s3) obj;
        if (this.f27612c != c2786s3.f27612c) {
            return false;
        }
        double[] dArr = c2786s3.f27611b;
        for (int i10 = 0; i10 < this.f27612c; i10++) {
            if (Double.doubleToLongBits(this.f27611b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final /* bridge */ /* synthetic */ P3 f(int i10) {
        if (i10 >= this.f27612c) {
            return new C2786s3(Arrays.copyOf(this.f27611b, i10), this.f27612c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        h(i10);
        return Double.valueOf(this.f27611b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iC = 1;
        for (int i10 = 0; i10 < this.f27612c; i10++) {
            iC = (iC * 31) + Q3.c(Double.doubleToLongBits(this.f27611b[i10]));
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f27612c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f27611b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        h(i10);
        double[] dArr = this.f27611b;
        double d10 = dArr[i10];
        int i11 = this.f27612c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f27612c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f27611b;
        System.arraycopy(dArr, i11, dArr, i10, this.f27612c - i11);
        this.f27612c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        h(i10);
        double[] dArr = this.f27611b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27612c;
    }

    private C2786s3(double[] dArr, int i10) {
        this.f27611b = dArr;
        this.f27612c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Double) obj).doubleValue());
        return true;
    }
}
