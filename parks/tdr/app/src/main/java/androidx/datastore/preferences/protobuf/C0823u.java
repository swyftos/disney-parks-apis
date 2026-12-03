package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0823u extends AbstractC0806c<Float> implements C0827y.f, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0823u f8983d = new C0823u(new float[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f8984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8985c;

    C0823u() {
        this(new float[10], 0, true);
    }

    private void i(int i5, float f5) {
        int i6;
        a();
        if (i5 < 0 || i5 > (i6 = this.f8985c)) {
            throw new IndexOutOfBoundsException(r(i5));
        }
        float[] fArr = this.f8984b;
        if (i6 < fArr.length) {
            System.arraycopy(fArr, i5, fArr, i5 + 1, i6 - i5);
        } else {
            float[] fArr2 = new float[((i6 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            System.arraycopy(this.f8984b, i5, fArr2, i5 + 1, this.f8985c - i5);
            this.f8984b = fArr2;
        }
        this.f8984b[i5] = f5;
        this.f8985c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i5) {
        if (i5 < 0 || i5 >= this.f8985c) {
            throw new IndexOutOfBoundsException(r(i5));
        }
    }

    private String r(int i5) {
        return "Index:" + i5 + ", Size:" + this.f8985c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        a();
        C0827y.a(collection);
        if (!(collection instanceof C0823u)) {
            return super.addAll(collection);
        }
        C0823u c0823u = (C0823u) collection;
        int i5 = c0823u.f8985c;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8985c;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        float[] fArr = this.f8984b;
        if (i7 > fArr.length) {
            this.f8984b = Arrays.copyOf(fArr, i7);
        }
        System.arraycopy(c0823u.f8984b, 0, this.f8984b, this.f8985c, c0823u.f8985c);
        this.f8985c = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i5, Float f5) {
        i(i5, f5.floatValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0823u)) {
            return super.equals(obj);
        }
        C0823u c0823u = (C0823u) obj;
        if (this.f8985c != c0823u.f8985c) {
            return false;
        }
        float[] fArr = c0823u.f8984b;
        for (int i5 = 0; i5 < this.f8985c; i5++) {
            if (Float.floatToIntBits(this.f8984b[i5]) != Float.floatToIntBits(fArr[i5])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f5) {
        h(f5.floatValue());
        return true;
    }

    public void h(float f5) {
        a();
        int i5 = this.f8985c;
        float[] fArr = this.f8984b;
        if (i5 == fArr.length) {
            float[] fArr2 = new float[((i5 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            this.f8984b = fArr2;
        }
        float[] fArr3 = this.f8984b;
        int i6 = this.f8985c;
        this.f8985c = i6 + 1;
        fArr3[i6] = f5;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i5 = 0; i5 < this.f8985c; i5++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f8984b[i5]);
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
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f8984b[i5] == fFloatValue) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Float get(int i5) {
        return Float.valueOf(n(i5));
    }

    public float n(int i5) {
        j(i5);
        return this.f8984b[i5];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f8984b;
        System.arraycopy(fArr, i6, fArr, i5, this.f8985c - i6);
        this.f8985c -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C0827y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0827y.f H(int i5) {
        if (i5 >= this.f8985c) {
            return new C0823u(Arrays.copyOf(this.f8984b, i5), this.f8985c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8985c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float remove(int i5) {
        a();
        j(i5);
        float[] fArr = this.f8984b;
        float f5 = fArr[i5];
        int i6 = this.f8985c;
        if (i5 < i6 - 1) {
            System.arraycopy(fArr, i5 + 1, fArr, i5, (i6 - i5) - 1);
        }
        this.f8985c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f5);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Float set(int i5, Float f5) {
        return Float.valueOf(v(i5, f5.floatValue()));
    }

    public float v(int i5, float f5) {
        a();
        j(i5);
        float[] fArr = this.f8984b;
        float f6 = fArr[i5];
        fArr[i5] = f5;
        return f6;
    }

    private C0823u(float[] fArr, int i5, boolean z4) {
        super(z4);
        this.f8984b = fArr;
        this.f8985c = i5;
    }
}
