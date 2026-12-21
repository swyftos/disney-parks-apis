package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2954x1 extends AbstractC2914p0 implements RandomAccess, InterfaceC2895l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f28740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28741c;

    static {
        new C2954x1(new long[0], 0, false);
    }

    C2954x1() {
        this(new long[10], 0, true);
    }

    private final String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f28741c;
    }

    private final void i(int i10) {
        if (i10 < 0 || i10 >= this.f28741c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f28741c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f28740b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f28740b, i10, jArr2, i12, this.f28741c - i10);
            this.f28740b = jArr2;
        }
        this.f28740b[i10] = jLongValue;
        this.f28741c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = C2900m1.f28630b;
        collection.getClass();
        if (!(collection instanceof C2954x1)) {
            return super.addAll(collection);
        }
        C2954x1 c2954x1 = (C2954x1) collection;
        int i10 = c2954x1.f28741c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f28741c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f28740b;
        if (i12 > jArr.length) {
            this.f28740b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c2954x1.f28740b, 0, this.f28740b, this.f28741c, c2954x1.f28741c);
        this.f28741c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final long d(int i10) {
        i(i10);
        return this.f28740b[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2954x1)) {
            return super.equals(obj);
        }
        C2954x1 c2954x1 = (C2954x1) obj;
        if (this.f28741c != c2954x1.f28741c) {
            return false;
        }
        long[] jArr = c2954x1.f28740b;
        for (int i10 = 0; i10 < this.f28741c; i10++) {
            if (this.f28740b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1
    public final /* bridge */ /* synthetic */ InterfaceC2895l1 f(int i10) {
        if (i10 >= this.f28741c) {
            return new C2954x1(Arrays.copyOf(this.f28740b, i10), this.f28741c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(long j10) {
        a();
        int i10 = this.f28741c;
        long[] jArr = this.f28740b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f28740b = jArr2;
        }
        long[] jArr3 = this.f28740b;
        int i11 = this.f28741c;
        this.f28741c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        i(i10);
        return Long.valueOf(this.f28740b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f28741c; i11++) {
            long j10 = this.f28740b[i11];
            byte[] bArr = C2900m1.f28630b;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f28741c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f28740b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        i(i10);
        long[] jArr = this.f28740b;
        long j10 = jArr[i10];
        int i11 = this.f28741c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f28741c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f28740b;
        System.arraycopy(jArr, i11, jArr, i10, this.f28741c - i11);
        this.f28741c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        i(i10);
        long[] jArr = this.f28740b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28741c;
    }

    private C2954x1(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f28740b = jArr;
        this.f28741c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Long) obj).longValue());
        return true;
    }
}
