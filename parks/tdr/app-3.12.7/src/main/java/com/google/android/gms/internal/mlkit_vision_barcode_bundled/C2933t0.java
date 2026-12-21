package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2933t0 extends AbstractC2914p0 implements RandomAccess, InterfaceC2895l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f28715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28716c;

    static {
        new C2933t0(new boolean[0], 0, false);
    }

    C2933t0() {
        this(new boolean[10], 0, true);
    }

    private final String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f28716c;
    }

    private final void i(int i10) {
        if (i10 < 0 || i10 >= this.f28716c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f28716c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f28715b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f28715b, i10, zArr2, i12, this.f28716c - i10);
            this.f28715b = zArr2;
        }
        this.f28715b[i10] = zBooleanValue;
        this.f28716c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = C2900m1.f28630b;
        collection.getClass();
        if (!(collection instanceof C2933t0)) {
            return super.addAll(collection);
        }
        C2933t0 c2933t0 = (C2933t0) collection;
        int i10 = c2933t0.f28716c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f28716c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f28715b;
        if (i12 > zArr.length) {
            this.f28715b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c2933t0.f28715b, 0, this.f28715b, this.f28716c, c2933t0.f28716c);
        this.f28716c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(boolean z10) {
        a();
        int i10 = this.f28716c;
        boolean[] zArr = this.f28715b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f28715b = zArr2;
        }
        boolean[] zArr3 = this.f28715b;
        int i11 = this.f28716c;
        this.f28716c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2933t0)) {
            return super.equals(obj);
        }
        C2933t0 c2933t0 = (C2933t0) obj;
        if (this.f28716c != c2933t0.f28716c) {
            return false;
        }
        boolean[] zArr = c2933t0.f28715b;
        for (int i10 = 0; i10 < this.f28716c; i10++) {
            if (this.f28715b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1
    public final /* bridge */ /* synthetic */ InterfaceC2895l1 f(int i10) {
        if (i10 >= this.f28716c) {
            return new C2933t0(Arrays.copyOf(this.f28715b, i10), this.f28716c, true);
        }
        throw new IllegalArgumentException();
    }

    public final boolean g(int i10) {
        i(i10);
        return this.f28715b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        i(i10);
        return Boolean.valueOf(this.f28715b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i10 = 0; i10 < this.f28716c; i10++) {
            iA = (iA * 31) + C2900m1.a(this.f28715b[i10]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f28716c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f28715b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        i(i10);
        boolean[] zArr = this.f28715b;
        boolean z10 = zArr[i10];
        int i11 = this.f28716c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f28716c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f28715b;
        System.arraycopy(zArr, i11, zArr, i10, this.f28716c - i11);
        this.f28716c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        i(i10);
        boolean[] zArr = this.f28715b;
        boolean z10 = zArr[i10];
        zArr[i10] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28716c;
    }

    private C2933t0(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f28715b = zArr;
        this.f28716c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Boolean) obj).booleanValue());
        return true;
    }
}
