package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2865f1 extends AbstractC2914p0 implements RandomAccess, InterfaceC2890k1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2865f1 f28605d = new C2865f1(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f28606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28607c;

    C2865f1() {
        this(new int[10], 0, true);
    }

    public static C2865f1 g() {
        return f28605d;
    }

    private final String i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f28607c;
    }

    private final void j(int i10) {
        if (i10 < 0 || i10 >= this.f28607c) {
            throw new IndexOutOfBoundsException(i(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f28607c)) {
            throw new IndexOutOfBoundsException(i(i10));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f28606b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f28606b, i10, iArr2, i12, this.f28607c - i10);
            this.f28606b = iArr2;
        }
        this.f28606b[i10] = iIntValue;
        this.f28607c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = C2900m1.f28630b;
        collection.getClass();
        if (!(collection instanceof C2865f1)) {
            return super.addAll(collection);
        }
        C2865f1 c2865f1 = (C2865f1) collection;
        int i10 = c2865f1.f28607c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f28607c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f28606b;
        if (i12 > iArr.length) {
            this.f28606b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2865f1.f28606b, 0, this.f28606b, this.f28607c, c2865f1.f28607c);
        this.f28607c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i10) {
        j(i10);
        return this.f28606b[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2865f1)) {
            return super.equals(obj);
        }
        C2865f1 c2865f1 = (C2865f1) obj;
        if (this.f28607c != c2865f1.f28607c) {
            return false;
        }
        int[] iArr = c2865f1.f28606b;
        for (int i10 = 0; i10 < this.f28607c; i10++) {
            if (this.f28606b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1
    public final /* bridge */ /* synthetic */ InterfaceC2895l1 f(int i10) {
        if (i10 >= this.f28607c) {
            return new C2865f1(Arrays.copyOf(this.f28606b, i10), this.f28607c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        j(i10);
        return Integer.valueOf(this.f28606b[i10]);
    }

    public final void h(int i10) {
        a();
        int i11 = this.f28607c;
        int[] iArr = this.f28606b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f28606b = iArr2;
        }
        int[] iArr3 = this.f28606b;
        int i12 = this.f28607c;
        this.f28607c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f28607c; i11++) {
            i10 = (i10 * 31) + this.f28606b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f28607c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f28606b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        j(i10);
        int[] iArr = this.f28606b;
        int i11 = iArr[i10];
        int i12 = this.f28607c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f28607c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f28606b;
        System.arraycopy(iArr, i11, iArr, i10, this.f28607c - i11);
        this.f28607c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        j(i10);
        int[] iArr = this.f28606b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28607c;
    }

    private C2865f1(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f28606b = iArr;
        this.f28607c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
