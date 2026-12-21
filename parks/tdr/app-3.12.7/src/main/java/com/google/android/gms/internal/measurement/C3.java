package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3 extends T2 implements RandomAccess, P3, InterfaceC2801u4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C3 f27073d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f27074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27075c;

    static {
        C3 c10 = new C3(new float[0], 0);
        f27073d = c10;
        c10.zzb();
    }

    C3() {
        this(new float[10], 0);
    }

    private final String g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27075c;
    }

    private final void h(int i10) {
        if (i10 < 0 || i10 >= this.f27075c) {
            throw new IndexOutOfBoundsException(g(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f27075c)) {
            throw new IndexOutOfBoundsException(g(i10));
        }
        float[] fArr = this.f27074b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f27074b, i10, fArr2, i10 + 1, this.f27075c - i10);
            this.f27074b = fArr2;
        }
        this.f27074b[i10] = fFloatValue;
        this.f27075c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Q3.e(collection);
        if (!(collection instanceof C3)) {
            return super.addAll(collection);
        }
        C3 c10 = (C3) collection;
        int i10 = c10.f27075c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f27075c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f27074b;
        if (i12 > fArr.length) {
            this.f27074b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c10.f27074b, 0, this.f27074b, this.f27075c, c10.f27075c);
        this.f27075c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(float f10) {
        a();
        int i10 = this.f27075c;
        float[] fArr = this.f27074b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f27074b = fArr2;
        }
        float[] fArr3 = this.f27074b;
        int i11 = this.f27075c;
        this.f27075c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3)) {
            return super.equals(obj);
        }
        C3 c10 = (C3) obj;
        if (this.f27075c != c10.f27075c) {
            return false;
        }
        float[] fArr = c10.f27074b;
        for (int i10 = 0; i10 < this.f27075c; i10++) {
            if (Float.floatToIntBits(this.f27074b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final /* bridge */ /* synthetic */ P3 f(int i10) {
        if (i10 >= this.f27075c) {
            return new C3(Arrays.copyOf(this.f27074b, i10), this.f27075c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        h(i10);
        return Float.valueOf(this.f27074b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f27075c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f27074b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f27075c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f27074b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        h(i10);
        float[] fArr = this.f27074b;
        float f10 = fArr[i10];
        int i11 = this.f27075c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f27075c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f27074b;
        System.arraycopy(fArr, i11, fArr, i10, this.f27075c - i11);
        this.f27075c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        h(i10);
        float[] fArr = this.f27074b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27075c;
    }

    private C3(float[] fArr, int i10) {
        this.f27074b = fArr;
        this.f27075c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Float) obj).floatValue());
        return true;
    }
}
