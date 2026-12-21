package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3024l1 extends O0 implements RandomAccess, I1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final double[] f29154d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f29155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29156c;

    static {
        double[] dArr = new double[0];
        f29154d = dArr;
        new C3024l1(dArr, 0, false);
    }

    C3024l1() {
        this(f29154d, 0, true);
    }

    private static int i(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String j(int i10) {
        return "Index:" + i10 + ", Size:" + this.f29156c;
    }

    private final void k(int i10) {
        if (i10 < 0 || i10 >= this.f29156c) {
            throw new IndexOutOfBoundsException(j(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f29156c)) {
            throw new IndexOutOfBoundsException(j(i10));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f29155b;
        int length = dArr.length;
        if (i11 < length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[i(length)];
            System.arraycopy(this.f29155b, 0, dArr2, 0, i10);
            System.arraycopy(this.f29155b, i10, dArr2, i12, this.f29156c - i10);
            this.f29155b = dArr2;
        }
        this.f29155b[i10] = dDoubleValue;
        this.f29156c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = J1.f28800b;
        collection.getClass();
        if (!(collection instanceof C3024l1)) {
            return super.addAll(collection);
        }
        C3024l1 c3024l1 = (C3024l1) collection;
        int i10 = c3024l1.f29156c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f29156c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f29155b;
        if (i12 > dArr.length) {
            this.f29155b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c3024l1.f29155b, 0, this.f29155b, this.f29156c, c3024l1.f29156c);
        this.f29156c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final double d(int i10) {
        k(i10);
        return this.f29155b[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3024l1)) {
            return super.equals(obj);
        }
        C3024l1 c3024l1 = (C3024l1) obj;
        if (this.f29156c != c3024l1.f29156c) {
            return false;
        }
        double[] dArr = c3024l1.f29155b;
        for (int i10 = 0; i10 < this.f29156c; i10++) {
            if (Double.doubleToLongBits(this.f29155b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.I1
    public final /* bridge */ /* synthetic */ I1 f(int i10) {
        if (i10 >= this.f29156c) {
            return new C3024l1(i10 == 0 ? f29154d : Arrays.copyOf(this.f29155b, i10), this.f29156c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(double d10) {
        a();
        int i10 = this.f29156c;
        int length = this.f29155b.length;
        if (i10 == length) {
            double[] dArr = new double[i(length)];
            System.arraycopy(this.f29155b, 0, dArr, 0, this.f29156c);
            this.f29155b = dArr;
        }
        double[] dArr2 = this.f29155b;
        int i11 = this.f29156c;
        this.f29156c = i11 + 1;
        dArr2[i11] = d10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        k(i10);
        return Double.valueOf(this.f29155b[i10]);
    }

    final void h(int i10) {
        int length = this.f29155b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f29155b = new double[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = i(length);
        }
        this.f29155b = Arrays.copyOf(this.f29155b, length);
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f29156c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f29155b[i11]);
            byte[] bArr = J1.f28800b;
            i10 = (i10 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i10 = this.f29156c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f29155b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        k(i10);
        double[] dArr = this.f29155b;
        double d10 = dArr[i10];
        int i11 = this.f29156c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f29156c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f29155b;
        System.arraycopy(dArr, i11, dArr, i10, this.f29156c - i11);
        this.f29156c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        k(i10);
        double[] dArr = this.f29155b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29156c;
    }

    private C3024l1(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f29155b = dArr;
        this.f29156c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Double) obj).doubleValue());
        return true;
    }
}
