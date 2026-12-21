package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IntArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2299x extends AbstractC2279c<Integer> implements C2300y.g, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2299x f18356d = new C2299x(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f18357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18358c;

    C2299x() {
        this(new int[10], 0, true);
    }

    private void i(int i10, int i11) {
        int i12;
        a();
        if (i10 < 0 || i10 > (i12 = this.f18358c)) {
            throw new IndexOutOfBoundsException(r(i10));
        }
        int[] iArr = this.f18357b;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f18357b, i10, iArr2, i10 + 1, this.f18358c - i10);
            this.f18357b = iArr2;
        }
        this.f18357b[i10] = i11;
        this.f18358c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f18358c) {
            throw new IndexOutOfBoundsException(r(i10));
        }
    }

    private String r(int i10) {
        return "Index:" + i10 + ", Size:" + this.f18358c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        a();
        C2300y.a(collection);
        if (!(collection instanceof C2299x)) {
            return super.addAll(collection);
        }
        C2299x c2299x = (C2299x) collection;
        int i10 = c2299x.f18358c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f18358c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f18357b;
        if (i12 > iArr.length) {
            this.f18357b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2299x.f18357b, 0, this.f18357b, this.f18358c, c2299x.f18358c);
        this.f18358c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Integer num) {
        i(i10, num.intValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2299x)) {
            return super.equals(obj);
        }
        C2299x c2299x = (C2299x) obj;
        if (this.f18358c != c2299x.f18358c) {
            return false;
        }
        int[] iArr = c2299x.f18357b;
        for (int i10 = 0; i10 < this.f18358c; i10++) {
            if (this.f18357b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        h(num.intValue());
        return true;
    }

    public void h(int i10) {
        a();
        int i11 = this.f18358c;
        int[] iArr = this.f18357b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f18357b = iArr2;
        }
        int[] iArr3 = this.f18357b;
        int i12 = this.f18358c;
        this.f18358c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f18358c; i11++) {
            i10 = (i10 * 31) + this.f18357b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f18357b[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer get(int i10) {
        return Integer.valueOf(n(i10));
    }

    public int n(int i10) {
        j(i10);
        return this.f18357b[i10];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f18357b;
        System.arraycopy(iArr, i11, iArr, i10, this.f18358c - i11);
        this.f18358c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C2300y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C2300y.g F(int i10) {
        if (i10 >= this.f18358c) {
            return new C2299x(Arrays.copyOf(this.f18357b, i10), this.f18358c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18358c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i10) {
        a();
        j(i10);
        int[] iArr = this.f18357b;
        int i11 = iArr[i10];
        int i12 = this.f18358c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f18358c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(v(i10, num.intValue()));
    }

    public int v(int i10, int i11) {
        a();
        j(i10);
        int[] iArr = this.f18357b;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    private C2299x(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f18357b = iArr;
        this.f18358c = i10;
    }
}
