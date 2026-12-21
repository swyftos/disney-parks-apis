package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2666c4 extends T2 implements RandomAccess, O3, InterfaceC2801u4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2666c4 f27388d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f27389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27390c;

    static {
        C2666c4 c2666c4 = new C2666c4(new long[0], 0);
        f27388d = c2666c4;
        c2666c4.zzb();
    }

    C2666c4() {
        this(new long[10], 0);
    }

    public static C2666c4 d() {
        return f27388d;
    }

    private final String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27390c;
    }

    private final void i(int i10) {
        if (i10 < 0 || i10 >= this.f27390c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f27390c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        long[] jArr = this.f27389b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f27389b, i10, jArr2, i10 + 1, this.f27390c - i10);
            this.f27389b = jArr2;
        }
        this.f27389b[i10] = jLongValue;
        this.f27390c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Q3.e(collection);
        if (!(collection instanceof C2666c4)) {
            return super.addAll(collection);
        }
        C2666c4 c2666c4 = (C2666c4) collection;
        int i10 = c2666c4.f27390c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f27390c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f27389b;
        if (i12 > jArr.length) {
            this.f27389b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c2666c4.f27389b, 0, this.f27389b, this.f27390c, c2666c4.f27390c);
        this.f27390c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2666c4)) {
            return super.equals(obj);
        }
        C2666c4 c2666c4 = (C2666c4) obj;
        if (this.f27390c != c2666c4.f27390c) {
            return false;
        }
        long[] jArr = c2666c4.f27389b;
        for (int i10 = 0; i10 < this.f27390c; i10++) {
            if (this.f27389b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void g(long j10) {
        a();
        int i10 = this.f27390c;
        long[] jArr = this.f27389b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f27389b = jArr2;
        }
        long[] jArr3 = this.f27389b;
        int i11 = this.f27390c;
        this.f27390c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        i(i10);
        return Long.valueOf(this.f27389b[i10]);
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iC = 1;
        for (int i10 = 0; i10 < this.f27390c; i10++) {
            iC = (iC * 31) + Q3.c(this.f27389b[i10]);
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f27390c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f27389b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.O3
    public final long l(int i10) {
        i(i10);
        return this.f27389b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.P3
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final O3 f(int i10) {
        if (i10 >= this.f27390c) {
            return new C2666c4(Arrays.copyOf(this.f27389b, i10), this.f27390c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        i(i10);
        long[] jArr = this.f27389b;
        long j10 = jArr[i10];
        int i11 = this.f27390c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f27390c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f27389b;
        System.arraycopy(jArr, i11, jArr, i10, this.f27390c - i11);
        this.f27390c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        i(i10);
        long[] jArr = this.f27389b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27390c;
    }

    private C2666c4(long[] jArr, int i10) {
        this.f27389b = jArr;
        this.f27390c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Long) obj).longValue());
        return true;
    }
}
