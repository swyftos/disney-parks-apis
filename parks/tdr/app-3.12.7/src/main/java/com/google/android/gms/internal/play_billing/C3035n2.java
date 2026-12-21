package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3035n2 extends O0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f29167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C3035n2 f29168e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f29169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29170c;

    static {
        Object[] objArr = new Object[0];
        f29167d = objArr;
        f29168e = new C3035n2(objArr, 0, false);
    }

    C3035n2() {
        this(f29167d, 0, true);
    }

    public static C3035n2 d() {
        return f29168e;
    }

    private static int h(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f29170c;
    }

    private final void j(int i10) {
        if (i10 < 0 || i10 >= this.f29170c) {
            throw new IndexOutOfBoundsException(i(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f29170c)) {
            throw new IndexOutOfBoundsException(i(i10));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f29169b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[h(length)];
            System.arraycopy(this.f29169b, 0, objArr2, 0, i10);
            System.arraycopy(this.f29169b, i10, objArr2, i12, this.f29170c - i10);
            this.f29169b = objArr2;
        }
        this.f29169b[i10] = obj;
        this.f29170c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.I1
    public final /* bridge */ /* synthetic */ I1 f(int i10) {
        if (i10 >= this.f29170c) {
            return new C3035n2(i10 == 0 ? f29167d : Arrays.copyOf(this.f29169b, i10), this.f29170c, true);
        }
        throw new IllegalArgumentException();
    }

    final void g(int i10) {
        int length = this.f29169b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f29169b = new Object[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = h(length);
        }
        this.f29169b = Arrays.copyOf(this.f29169b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        j(i10);
        return this.f29169b[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        j(i10);
        Object[] objArr = this.f29169b;
        Object obj = objArr[i10];
        int i11 = this.f29170c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f29170c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        a();
        j(i10);
        Object[] objArr = this.f29169b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29170c;
    }

    private C3035n2(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f29169b = objArr;
        this.f29170c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i10 = this.f29170c;
        int length = this.f29169b.length;
        if (i10 == length) {
            this.f29169b = Arrays.copyOf(this.f29169b, h(length));
        }
        Object[] objArr = this.f29169b;
        int i11 = this.f29170c;
        this.f29170c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
