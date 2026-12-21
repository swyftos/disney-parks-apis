package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R1 extends AbstractC2914p0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final R1 f27834d = new R1(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f27835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27836c;

    private R1(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f27835b = objArr;
        this.f27836c = i10;
    }

    public static R1 d() {
        return f27834d;
    }

    private final String g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27836c;
    }

    private final void h(int i10) {
        if (i10 < 0 || i10 >= this.f27836c) {
            throw new IndexOutOfBoundsException(g(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f27836c)) {
            throw new IndexOutOfBoundsException(g(i10));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f27835b;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[((i11 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.f27835b, i10, objArr2, i12, this.f27836c - i10);
            this.f27835b = objArr2;
        }
        this.f27835b[i10] = obj;
        this.f27836c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1
    public final /* bridge */ /* synthetic */ InterfaceC2895l1 f(int i10) {
        if (i10 >= this.f27836c) {
            return new R1(Arrays.copyOf(this.f27835b, i10), this.f27836c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        h(i10);
        return this.f27835b[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        h(i10);
        Object[] objArr = this.f27835b;
        Object obj = objArr[i10];
        int i11 = this.f27836c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f27836c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        a();
        h(i10);
        Object[] objArr = this.f27835b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27836c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i10 = this.f27836c;
        Object[] objArr = this.f27835b;
        if (i10 == objArr.length) {
            this.f27835b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f27835b;
        int i11 = this.f27836c;
        this.f27836c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
