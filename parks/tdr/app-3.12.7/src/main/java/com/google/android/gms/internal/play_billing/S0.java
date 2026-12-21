package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S0 extends O0 implements RandomAccess, I1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean[] f28875d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f28876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28877c;

    static {
        boolean[] zArr = new boolean[0];
        f28875d = zArr;
        new S0(zArr, 0, false);
    }

    S0() {
        this(f28875d, 0, true);
    }

    private static int h(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f28877c;
    }

    private final void j(int i10) {
        if (i10 < 0 || i10 >= this.f28877c) {
            throw new IndexOutOfBoundsException(i(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f28877c)) {
            throw new IndexOutOfBoundsException(i(i10));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f28876b;
        int length = zArr.length;
        if (i11 < length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[h(length)];
            System.arraycopy(this.f28876b, 0, zArr2, 0, i10);
            System.arraycopy(this.f28876b, i10, zArr2, i12, this.f28877c - i10);
            this.f28876b = zArr2;
        }
        this.f28876b[i10] = zBooleanValue;
        this.f28877c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = J1.f28800b;
        collection.getClass();
        if (!(collection instanceof S0)) {
            return super.addAll(collection);
        }
        S0 s10 = (S0) collection;
        int i10 = s10.f28877c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f28877c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f28876b;
        if (i12 > zArr.length) {
            this.f28876b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(s10.f28876b, 0, this.f28876b, this.f28877c, s10.f28877c);
        this.f28877c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(boolean z10) {
        a();
        int i10 = this.f28877c;
        int length = this.f28876b.length;
        if (i10 == length) {
            boolean[] zArr = new boolean[h(length)];
            System.arraycopy(this.f28876b, 0, zArr, 0, this.f28877c);
            this.f28876b = zArr;
        }
        boolean[] zArr2 = this.f28876b;
        int i11 = this.f28877c;
        this.f28877c = i11 + 1;
        zArr2[i11] = z10;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S0)) {
            return super.equals(obj);
        }
        S0 s10 = (S0) obj;
        if (this.f28877c != s10.f28877c) {
            return false;
        }
        boolean[] zArr = s10.f28876b;
        for (int i10 = 0; i10 < this.f28877c; i10++) {
            if (this.f28876b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.I1
    public final /* bridge */ /* synthetic */ I1 f(int i10) {
        if (i10 >= this.f28877c) {
            return new S0(i10 == 0 ? f28875d : Arrays.copyOf(this.f28876b, i10), this.f28877c, true);
        }
        throw new IllegalArgumentException();
    }

    public final boolean g(int i10) {
        j(i10);
        return this.f28876b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        j(i10);
        return Boolean.valueOf(this.f28876b[i10]);
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i10 = 0; i10 < this.f28877c; i10++) {
            iA = (iA * 31) + J1.a(this.f28876b[i10]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f28877c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f28876b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        j(i10);
        boolean[] zArr = this.f28876b;
        boolean z10 = zArr[i10];
        int i11 = this.f28877c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f28877c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f28876b;
        System.arraycopy(zArr, i11, zArr, i10, this.f28877c - i11);
        this.f28877c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        j(i10);
        boolean[] zArr = this.f28876b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28877c;
    }

    private S0(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f28876b = zArr;
        this.f28877c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Boolean) obj).booleanValue());
        return true;
    }
}
