package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2281e extends AbstractC2279c<Boolean> implements C2300y.a, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2281e f18107d = new C2281e(new boolean[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f18108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18109c;

    C2281e() {
        this(new boolean[10], 0, true);
    }

    private void h(int i10, boolean z10) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f18109c)) {
            throw new IndexOutOfBoundsException(r(i10));
        }
        boolean[] zArr = this.f18108b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f18108b, i10, zArr2, i10 + 1, this.f18109c - i10);
            this.f18108b = zArr2;
        }
        this.f18108b[i10] = z10;
        this.f18109c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f18109c) {
            throw new IndexOutOfBoundsException(r(i10));
        }
    }

    private String r(int i10) {
        return "Index:" + i10 + ", Size:" + this.f18109c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        a();
        C2300y.a(collection);
        if (!(collection instanceof C2281e)) {
            return super.addAll(collection);
        }
        C2281e c2281e = (C2281e) collection;
        int i10 = c2281e.f18109c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f18109c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f18108b;
        if (i12 > zArr.length) {
            this.f18108b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c2281e.f18108b, 0, this.f18108b, this.f18109c, c2281e.f18109c);
        this.f18109c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Boolean bool) {
        h(i10, bool.booleanValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2281e)) {
            return super.equals(obj);
        }
        C2281e c2281e = (C2281e) obj;
        if (this.f18109c != c2281e.f18109c) {
            return false;
        }
        boolean[] zArr = c2281e.f18108b;
        for (int i10 = 0; i10 < this.f18109c; i10++) {
            if (this.f18108b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        i(bool.booleanValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iC = 1;
        for (int i10 = 0; i10 < this.f18109c; i10++) {
            iC = (iC * 31) + C2300y.c(this.f18108b[i10]);
        }
        return iC;
    }

    public void i(boolean z10) {
        a();
        int i10 = this.f18109c;
        boolean[] zArr = this.f18108b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f18108b = zArr2;
        }
        boolean[] zArr3 = this.f18108b;
        int i11 = this.f18109c;
        this.f18109c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f18108b[i10] == zBooleanValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i10) {
        return Boolean.valueOf(n(i10));
    }

    public boolean n(int i10) {
        j(i10);
        return this.f18108b[i10];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f18108b;
        System.arraycopy(zArr, i11, zArr, i10, this.f18109c - i11);
        this.f18109c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C2300y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C2300y.a F(int i10) {
        if (i10 >= this.f18109c) {
            return new C2281e(Arrays.copyOf(this.f18108b, i10), this.f18109c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18109c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i10) {
        a();
        j(i10);
        boolean[] zArr = this.f18108b;
        boolean z10 = zArr[i10];
        int i11 = this.f18109c;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f18109c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(v(i10, bool.booleanValue()));
    }

    public boolean v(int i10, boolean z10) {
        a();
        j(i10);
        boolean[] zArr = this.f18108b;
        boolean z11 = zArr[i10];
        zArr[i10] = z10;
        return z11;
    }

    private C2281e(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f18108b = zArr;
        this.f18109c = i10;
    }
}
