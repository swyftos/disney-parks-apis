package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2815w4 extends T2 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2815w4 f27697d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f27698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27699c;

    static {
        C2815w4 c2815w4 = new C2815w4(new Object[0], 0);
        f27697d = c2815w4;
        c2815w4.zzb();
    }

    private C2815w4(Object[] objArr, int i10) {
        this.f27698b = objArr;
        this.f27699c = i10;
    }

    public static C2815w4 d() {
        return f27697d;
    }

    private final String g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27699c;
    }

    private final void h(int i10) {
        if (i10 < 0 || i10 >= this.f27699c) {
            throw new IndexOutOfBoundsException(g(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f27699c)) {
            throw new IndexOutOfBoundsException(g(i10));
        }
        Object[] objArr = this.f27698b;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
        } else {
            Object[] objArr2 = new Object[((i11 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.f27698b, i10, objArr2, i10 + 1, this.f27699c - i10);
            this.f27698b = objArr2;
        }
        this.f27698b[i10] = obj;
        this.f27699c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final /* bridge */ /* synthetic */ P3 f(int i10) {
        if (i10 >= this.f27699c) {
            return new C2815w4(Arrays.copyOf(this.f27698b, i10), this.f27699c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        h(i10);
        return this.f27698b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        h(i10);
        Object[] objArr = this.f27698b;
        Object obj = objArr[i10];
        int i11 = this.f27699c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f27699c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        a();
        h(i10);
        Object[] objArr = this.f27698b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27699c;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i10 = this.f27699c;
        Object[] objArr = this.f27698b;
        if (i10 == objArr.length) {
            this.f27698b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f27698b;
        int i11 = this.f27699c;
        this.f27699c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
