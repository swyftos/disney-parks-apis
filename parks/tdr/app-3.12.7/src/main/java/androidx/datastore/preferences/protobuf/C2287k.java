package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2287k extends AbstractC2279c<Double> implements C2300y.b, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2287k f18178d = new C2287k(new double[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f18179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18180c;

    C2287k() {
        this(new double[10], 0, true);
    }

    private void i(int i10, double d10) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f18180c)) {
            throw new IndexOutOfBoundsException(r(i10));
        }
        double[] dArr = this.f18179b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f18179b, i10, dArr2, i10 + 1, this.f18180c - i10);
            this.f18179b = dArr2;
        }
        this.f18179b[i10] = d10;
        this.f18180c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f18180c) {
            throw new IndexOutOfBoundsException(r(i10));
        }
    }

    private String r(int i10) {
        return "Index:" + i10 + ", Size:" + this.f18180c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        a();
        C2300y.a(collection);
        if (!(collection instanceof C2287k)) {
            return super.addAll(collection);
        }
        C2287k c2287k = (C2287k) collection;
        int i10 = c2287k.f18180c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f18180c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f18179b;
        if (i12 > dArr.length) {
            this.f18179b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c2287k.f18179b, 0, this.f18179b, this.f18180c, c2287k.f18180c);
        this.f18180c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Double d10) {
        i(i10, d10.doubleValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2287k)) {
            return super.equals(obj);
        }
        C2287k c2287k = (C2287k) obj;
        if (this.f18180c != c2287k.f18180c) {
            return false;
        }
        double[] dArr = c2287k.f18179b;
        for (int i10 = 0; i10 < this.f18180c; i10++) {
            if (Double.doubleToLongBits(this.f18179b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d10) {
        h(d10.doubleValue());
        return true;
    }

    public void h(double d10) {
        a();
        int i10 = this.f18180c;
        double[] dArr = this.f18179b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f18179b = dArr2;
        }
        double[] dArr3 = this.f18179b;
        int i11 = this.f18180c;
        this.f18180c = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i10 = 0; i10 < this.f18180c; i10++) {
            iF = (iF * 31) + C2300y.f(Double.doubleToLongBits(this.f18179b[i10]));
        }
        return iF;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f18179b[i10] == dDoubleValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Double get(int i10) {
        return Double.valueOf(n(i10));
    }

    public double n(int i10) {
        j(i10);
        return this.f18179b[i10];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f18179b;
        System.arraycopy(dArr, i11, dArr, i10, this.f18180c - i11);
        this.f18180c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C2300y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C2300y.b F(int i10) {
        if (i10 >= this.f18180c) {
            return new C2287k(Arrays.copyOf(this.f18179b, i10), this.f18180c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18180c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Double remove(int i10) {
        a();
        j(i10);
        double[] dArr = this.f18179b;
        double d10 = dArr[i10];
        int i11 = this.f18180c;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f18180c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Double set(int i10, Double d10) {
        return Double.valueOf(v(i10, d10.doubleValue()));
    }

    public double v(int i10, double d10) {
        a();
        j(i10);
        double[] dArr = this.f18179b;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    private C2287k(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f18179b = dArr;
        this.f18180c = i10;
    }
}
