package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class W0 extends AbstractC2914p0 implements RandomAccess, InterfaceC2885j1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final W0 f27906d = new W0(new float[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f27907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27908c;

    W0() {
        this(new float[10], 0, true);
    }

    public static W0 g() {
        return f27906d;
    }

    private final String h(int i10) {
        return "Index:" + i10 + ", Size:" + this.f27908c;
    }

    private final void i(int i10) {
        if (i10 < 0 || i10 >= this.f27908c) {
            throw new IndexOutOfBoundsException(h(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f27908c)) {
            throw new IndexOutOfBoundsException(h(i10));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f27907b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f27907b, i10, fArr2, i12, this.f27908c - i10);
            this.f27907b = fArr2;
        }
        this.f27907b[i10] = fFloatValue;
        this.f27908c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = C2900m1.f28630b;
        collection.getClass();
        if (!(collection instanceof W0)) {
            return super.addAll(collection);
        }
        W0 w10 = (W0) collection;
        int i10 = w10.f27908c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f27908c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f27907b;
        if (i12 > fArr.length) {
            this.f27907b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(w10.f27907b, 0, this.f27907b, this.f27908c, w10.f27908c);
        this.f27908c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final float d(int i10) {
        i(i10);
        return this.f27907b[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W0)) {
            return super.equals(obj);
        }
        W0 w10 = (W0) obj;
        if (this.f27908c != w10.f27908c) {
            return false;
        }
        float[] fArr = w10.f27907b;
        for (int i10 = 0; i10 < this.f27908c; i10++) {
            if (Float.floatToIntBits(this.f27907b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        i(i10);
        return Float.valueOf(this.f27907b[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f27908c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f27907b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f27908c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f27907b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2885j1 f(int i10) {
        if (i10 >= this.f27908c) {
            return new W0(Arrays.copyOf(this.f27907b, i10), this.f27908c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2914p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        i(i10);
        float[] fArr = this.f27907b;
        float f10 = fArr[i10];
        int i11 = this.f27908c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f27908c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f27907b;
        System.arraycopy(fArr, i11, fArr, i10, this.f27908c - i11);
        this.f27908c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        i(i10);
        float[] fArr = this.f27907b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27908c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2885j1
    public final void z(float f10) {
        a();
        int i10 = this.f27908c;
        float[] fArr = this.f27907b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f27907b = fArr2;
        }
        float[] fArr3 = this.f27907b;
        int i11 = this.f27908c;
        this.f27908c = i11 + 1;
        fArr3[i11] = f10;
    }

    private W0(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f27907b = fArr;
        this.f27908c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        z(((Float) obj).floatValue());
        return true;
    }
}
