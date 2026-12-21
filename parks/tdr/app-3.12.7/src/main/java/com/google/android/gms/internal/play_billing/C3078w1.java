package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3078w1 extends O0 implements RandomAccess, I1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float[] f29270d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f29271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29272c;

    static {
        float[] fArr = new float[0];
        f29270d = fArr;
        new C3078w1(fArr, 0, false);
    }

    C3078w1() {
        this(f29270d, 0, true);
    }

    private static int i(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String j(int i10) {
        return "Index:" + i10 + ", Size:" + this.f29272c;
    }

    private final void k(int i10) {
        if (i10 < 0 || i10 >= this.f29272c) {
            throw new IndexOutOfBoundsException(j(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f29272c)) {
            throw new IndexOutOfBoundsException(j(i10));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f29271b;
        int length = fArr.length;
        if (i11 < length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[i(length)];
            System.arraycopy(this.f29271b, 0, fArr2, 0, i10);
            System.arraycopy(this.f29271b, i10, fArr2, i12, this.f29272c - i10);
            this.f29271b = fArr2;
        }
        this.f29271b[i10] = fFloatValue;
        this.f29272c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = J1.f28800b;
        collection.getClass();
        if (!(collection instanceof C3078w1)) {
            return super.addAll(collection);
        }
        C3078w1 c3078w1 = (C3078w1) collection;
        int i10 = c3078w1.f29272c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f29272c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f29271b;
        if (i12 > fArr.length) {
            this.f29271b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c3078w1.f29271b, 0, this.f29271b, this.f29272c, c3078w1.f29272c);
        this.f29272c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final float d(int i10) {
        k(i10);
        return this.f29271b[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3078w1)) {
            return super.equals(obj);
        }
        C3078w1 c3078w1 = (C3078w1) obj;
        if (this.f29272c != c3078w1.f29272c) {
            return false;
        }
        float[] fArr = c3078w1.f29271b;
        for (int i10 = 0; i10 < this.f29272c; i10++) {
            if (Float.floatToIntBits(this.f29271b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.I1
    public final /* bridge */ /* synthetic */ I1 f(int i10) {
        if (i10 >= this.f29272c) {
            return new C3078w1(i10 == 0 ? f29270d : Arrays.copyOf(this.f29271b, i10), this.f29272c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(float f10) {
        a();
        int i10 = this.f29272c;
        int length = this.f29271b.length;
        if (i10 == length) {
            float[] fArr = new float[i(length)];
            System.arraycopy(this.f29271b, 0, fArr, 0, this.f29272c);
            this.f29271b = fArr;
        }
        float[] fArr2 = this.f29271b;
        int i11 = this.f29272c;
        this.f29272c = i11 + 1;
        fArr2[i11] = f10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        k(i10);
        return Float.valueOf(this.f29271b[i10]);
    }

    final void h(int i10) {
        int length = this.f29271b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f29271b = new float[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = i(length);
        }
        this.f29271b = Arrays.copyOf(this.f29271b, length);
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f29272c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f29271b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i10 = this.f29272c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f29271b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.O0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        k(i10);
        float[] fArr = this.f29271b;
        float f10 = fArr[i10];
        int i11 = this.f29272c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f29272c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f29271b;
        System.arraycopy(fArr, i11, fArr, i10, this.f29272c - i11);
        this.f29272c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        k(i10);
        float[] fArr = this.f29271b;
        float f10 = fArr[i10];
        fArr[i10] = fFloatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29272c;
    }

    private C3078w1(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f29271b = fArr;
        this.f29272c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Float) obj).floatValue());
        return true;
    }
}
