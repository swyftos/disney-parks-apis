package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0814k extends AbstractC0806c<Double> implements C0827y.b, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0814k f8826d = new C0814k(new double[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f8827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8828c;

    C0814k() {
        this(new double[10], 0, true);
    }

    private void i(int i5, double d5) {
        int i6;
        a();
        if (i5 < 0 || i5 > (i6 = this.f8828c)) {
            throw new IndexOutOfBoundsException(r(i5));
        }
        double[] dArr = this.f8827b;
        if (i6 < dArr.length) {
            System.arraycopy(dArr, i5, dArr, i5 + 1, i6 - i5);
        } else {
            double[] dArr2 = new double[((i6 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i5);
            System.arraycopy(this.f8827b, i5, dArr2, i5 + 1, this.f8828c - i5);
            this.f8827b = dArr2;
        }
        this.f8827b[i5] = d5;
        this.f8828c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i5) {
        if (i5 < 0 || i5 >= this.f8828c) {
            throw new IndexOutOfBoundsException(r(i5));
        }
    }

    private String r(int i5) {
        return "Index:" + i5 + ", Size:" + this.f8828c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        a();
        C0827y.a(collection);
        if (!(collection instanceof C0814k)) {
            return super.addAll(collection);
        }
        C0814k c0814k = (C0814k) collection;
        int i5 = c0814k.f8828c;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8828c;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        double[] dArr = this.f8827b;
        if (i7 > dArr.length) {
            this.f8827b = Arrays.copyOf(dArr, i7);
        }
        System.arraycopy(c0814k.f8827b, 0, this.f8827b, this.f8828c, c0814k.f8828c);
        this.f8828c = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i5, Double d5) {
        i(i5, d5.doubleValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0814k)) {
            return super.equals(obj);
        }
        C0814k c0814k = (C0814k) obj;
        if (this.f8828c != c0814k.f8828c) {
            return false;
        }
        double[] dArr = c0814k.f8827b;
        for (int i5 = 0; i5 < this.f8828c; i5++) {
            if (Double.doubleToLongBits(this.f8827b[i5]) != Double.doubleToLongBits(dArr[i5])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d5) {
        h(d5.doubleValue());
        return true;
    }

    public void h(double d5) {
        a();
        int i5 = this.f8828c;
        double[] dArr = this.f8827b;
        if (i5 == dArr.length) {
            double[] dArr2 = new double[((i5 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i5);
            this.f8827b = dArr2;
        }
        double[] dArr3 = this.f8827b;
        int i6 = this.f8828c;
        this.f8828c = i6 + 1;
        dArr3[i6] = d5;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i5 = 0; i5 < this.f8828c; i5++) {
            iF = (iF * 31) + C0827y.f(Double.doubleToLongBits(this.f8827b[i5]));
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
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f8827b[i5] == dDoubleValue) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Double get(int i5) {
        return Double.valueOf(n(i5));
    }

    public double n(int i5) {
        j(i5);
        return this.f8827b[i5];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f8827b;
        System.arraycopy(dArr, i6, dArr, i5, this.f8828c - i6);
        this.f8828c -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C0827y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0827y.b H(int i5) {
        if (i5 >= this.f8828c) {
            return new C0814k(Arrays.copyOf(this.f8827b, i5), this.f8828c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8828c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Double remove(int i5) {
        a();
        j(i5);
        double[] dArr = this.f8827b;
        double d5 = dArr[i5];
        int i6 = this.f8828c;
        if (i5 < i6 - 1) {
            System.arraycopy(dArr, i5 + 1, dArr, i5, (i6 - i5) - 1);
        }
        this.f8828c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d5);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Double set(int i5, Double d5) {
        return Double.valueOf(v(i5, d5.doubleValue()));
    }

    public double v(int i5, double d5) {
        a();
        j(i5);
        double[] dArr = this.f8827b;
        double d6 = dArr[i5];
        dArr[i5] = d5;
        return d6;
    }

    private C0814k(double[] dArr, int i5, boolean z4) {
        super(z4);
        this.f8827b = dArr;
        this.f8828c = i5;
    }
}
