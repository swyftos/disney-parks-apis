package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class E1 extends O0 implements RandomAccess, H1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f28777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final E1 f28778e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f28779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28780c;

    static {
        int[] iArr = new int[0];
        f28777d = iArr;
        f28778e = new E1(iArr, 0, false);
    }

    E1() {
        this(f28777d, 0, true);
    }

    public static E1 g() {
        return f28778e;
    }

    private static int j(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String k(int i10) {
        return "Index:" + i10 + ", Size:" + this.f28780c;
    }

    private final void n(int i10) {
        if (i10 < 0 || i10 >= this.f28780c) {
            throw new IndexOutOfBoundsException(k(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f28780c)) {
            throw new IndexOutOfBoundsException(k(i10));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f28779b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[j(length)];
            System.arraycopy(this.f28779b, 0, iArr2, 0, i10);
            System.arraycopy(this.f28779b, i10, iArr2, i12, this.f28780c - i10);
            this.f28779b = iArr2;
        }
        this.f28779b[i10] = iIntValue;
        this.f28780c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = J1.f28800b;
        collection.getClass();
        if (!(collection instanceof E1)) {
            return super.addAll(collection);
        }
        E1 e10 = (E1) collection;
        int i10 = e10.f28780c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f28780c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f28779b;
        if (i12 > iArr.length) {
            this.f28779b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(e10.f28779b, 0, this.f28779b, this.f28780c, e10.f28780c);
        this.f28780c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i10) {
        n(i10);
        return this.f28779b[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E1)) {
            return super.equals(obj);
        }
        E1 e10 = (E1) obj;
        if (this.f28780c != e10.f28780c) {
            return false;
        }
        int[] iArr = e10.f28779b;
        for (int i10 = 0; i10 < this.f28780c; i10++) {
            if (this.f28779b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.I1
    public final /* bridge */ /* synthetic */ I1 f(int i10) {
        if (i10 >= this.f28780c) {
            return new E1(i10 == 0 ? f28777d : Arrays.copyOf(this.f28779b, i10), this.f28780c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        n(i10);
        return Integer.valueOf(this.f28779b[i10]);
    }

    public final void h(int i10) {
        a();
        int i11 = this.f28780c;
        int length = this.f28779b.length;
        if (i11 == length) {
            int[] iArr = new int[j(length)];
            System.arraycopy(this.f28779b, 0, iArr, 0, this.f28780c);
            this.f28779b = iArr;
        }
        int[] iArr2 = this.f28779b;
        int i12 = this.f28780c;
        this.f28780c = i12 + 1;
        iArr2[i12] = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f28780c; i11++) {
            i10 = (i10 * 31) + this.f28779b[i11];
        }
        return i10;
    }

    final void i(int i10) {
        int length = this.f28779b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f28779b = new int[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = j(length);
        }
        this.f28779b = Arrays.copyOf(this.f28779b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f28780c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f28779b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        n(i10);
        int[] iArr = this.f28779b;
        int i11 = iArr[i10];
        int i12 = this.f28780c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f28780c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f28779b;
        System.arraycopy(iArr, i11, iArr, i10, this.f28780c - i11);
        this.f28780c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        n(i10);
        int[] iArr = this.f28779b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28780c;
    }

    private E1(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f28779b = iArr;
        this.f28780c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
