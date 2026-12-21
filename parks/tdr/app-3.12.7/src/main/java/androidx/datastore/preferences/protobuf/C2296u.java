package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2296u extends AbstractC2279c<Float> implements C2300y.f, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2296u f18335d = new C2296u(new float[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f18336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18337c;

    C2296u() {
        this(new float[10], 0, true);
    }

    private void i(int i10, float f10) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f18337c)) {
            throw new IndexOutOfBoundsException(r(i10));
        }
        float[] fArr = this.f18336b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f18336b, i10, fArr2, i10 + 1, this.f18337c - i10);
            this.f18336b = fArr2;
        }
        this.f18336b[i10] = f10;
        this.f18337c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f18337c) {
            throw new IndexOutOfBoundsException(r(i10));
        }
    }

    private String r(int i10) {
        return "Index:" + i10 + ", Size:" + this.f18337c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        a();
        C2300y.a(collection);
        if (!(collection instanceof C2296u)) {
            return super.addAll(collection);
        }
        C2296u c2296u = (C2296u) collection;
        int i10 = c2296u.f18337c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f18337c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f18336b;
        if (i12 > fArr.length) {
            this.f18336b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c2296u.f18336b, 0, this.f18336b, this.f18337c, c2296u.f18337c);
        this.f18337c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Float f10) {
        i(i10, f10.floatValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2296u)) {
            return super.equals(obj);
        }
        C2296u c2296u = (C2296u) obj;
        if (this.f18337c != c2296u.f18337c) {
            return false;
        }
        float[] fArr = c2296u.f18336b;
        for (int i10 = 0; i10 < this.f18337c; i10++) {
            if (Float.floatToIntBits(this.f18336b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f10) {
        h(f10.floatValue());
        return true;
    }

    public void h(float f10) {
        a();
        int i10 = this.f18337c;
        float[] fArr = this.f18336b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f18336b = fArr2;
        }
        float[] fArr3 = this.f18336b;
        int i11 = this.f18337c;
        this.f18337c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f18337c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f18336b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f18336b[i10] == fFloatValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Float get(int i10) {
        return Float.valueOf(n(i10));
    }

    public float n(int i10) {
        j(i10);
        return this.f18336b[i10];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f18336b;
        System.arraycopy(fArr, i11, fArr, i10, this.f18337c - i11);
        this.f18337c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C2300y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C2300y.f F(int i10) {
        if (i10 >= this.f18337c) {
            return new C2296u(Arrays.copyOf(this.f18336b, i10), this.f18337c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18337c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float remove(int i10) {
        a();
        j(i10);
        float[] fArr = this.f18336b;
        float f10 = fArr[i10];
        int i11 = this.f18337c;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f18337c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Float set(int i10, Float f10) {
        return Float.valueOf(v(i10, f10.floatValue()));
    }

    public float v(int i10, float f10) {
        a();
        j(i10);
        float[] fArr = this.f18336b;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    private C2296u(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f18336b = fArr;
        this.f18337c = i10;
    }
}
