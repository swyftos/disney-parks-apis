package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M0 extends AbstractC2914p0 implements RandomAccess, InterfaceC2895l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f27813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27814c;

    static {
        new M0(new double[0], 0, false);
    }

    M0() {
        this(new double[10], 0, true);
    }

    private final String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27814c;
    }

    private final void i(int i10) {
        if (i10 < 0 || i10 >= this.f27814c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f27814c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f27813b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f27813b, i10, dArr2, i12, this.f27814c - i10);
            this.f27813b = dArr2;
        }
        this.f27813b[i10] = dDoubleValue;
        this.f27814c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = C2900m1.f28630b;
        collection.getClass();
        if (!(collection instanceof M0)) {
            return super.addAll(collection);
        }
        M0 m10 = (M0) collection;
        int i10 = m10.f27814c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f27814c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f27813b;
        if (i12 > dArr.length) {
            this.f27813b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(m10.f27813b, 0, this.f27813b, this.f27814c, m10.f27814c);
        this.f27814c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final double d(int i10) {
        i(i10);
        return this.f27813b[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return super.equals(obj);
        }
        M0 m10 = (M0) obj;
        if (this.f27814c != m10.f27814c) {
            return false;
        }
        double[] dArr = m10.f27813b;
        for (int i10 = 0; i10 < this.f27814c; i10++) {
            if (Double.doubleToLongBits(this.f27813b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1
    public final /* bridge */ /* synthetic */ InterfaceC2895l1 f(int i10) {
        if (i10 >= this.f27814c) {
            return new M0(Arrays.copyOf(this.f27813b, i10), this.f27814c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(double d10) {
        a();
        int i10 = this.f27814c;
        double[] dArr = this.f27813b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f27813b = dArr2;
        }
        double[] dArr3 = this.f27813b;
        int i11 = this.f27814c;
        this.f27814c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        i(i10);
        return Double.valueOf(this.f27813b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f27814c; i11++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f27813b[i11]);
            byte[] bArr = C2900m1.f28630b;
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
        int i10 = this.f27814c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f27813b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        i(i10);
        double[] dArr = this.f27813b;
        double d10 = dArr[i10];
        int i11 = this.f27814c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f27814c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f27813b;
        System.arraycopy(dArr, i11, dArr, i10, this.f27814c - i11);
        this.f27814c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        i(i10);
        double[] dArr = this.f27813b;
        double d10 = dArr[i10];
        dArr[i10] = dDoubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27814c;
    }

    private M0(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f27813b = dArr;
        this.f27814c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Double) obj).doubleValue());
        return true;
    }
}
