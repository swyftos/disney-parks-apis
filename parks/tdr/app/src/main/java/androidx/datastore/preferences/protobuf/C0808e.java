package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0808e extends AbstractC0806c<Boolean> implements C0827y.a, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0808e f8755d = new C0808e(new boolean[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f8756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8757c;

    C0808e() {
        this(new boolean[10], 0, true);
    }

    private void h(int i5, boolean z4) {
        int i6;
        a();
        if (i5 < 0 || i5 > (i6 = this.f8757c)) {
            throw new IndexOutOfBoundsException(r(i5));
        }
        boolean[] zArr = this.f8756b;
        if (i6 < zArr.length) {
            System.arraycopy(zArr, i5, zArr, i5 + 1, i6 - i5);
        } else {
            boolean[] zArr2 = new boolean[((i6 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i5);
            System.arraycopy(this.f8756b, i5, zArr2, i5 + 1, this.f8757c - i5);
            this.f8756b = zArr2;
        }
        this.f8756b[i5] = z4;
        this.f8757c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i5) {
        if (i5 < 0 || i5 >= this.f8757c) {
            throw new IndexOutOfBoundsException(r(i5));
        }
    }

    private String r(int i5) {
        return "Index:" + i5 + ", Size:" + this.f8757c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        a();
        C0827y.a(collection);
        if (!(collection instanceof C0808e)) {
            return super.addAll(collection);
        }
        C0808e c0808e = (C0808e) collection;
        int i5 = c0808e.f8757c;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8757c;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        boolean[] zArr = this.f8756b;
        if (i7 > zArr.length) {
            this.f8756b = Arrays.copyOf(zArr, i7);
        }
        System.arraycopy(c0808e.f8756b, 0, this.f8756b, this.f8757c, c0808e.f8757c);
        this.f8757c = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i5, Boolean bool) {
        h(i5, bool.booleanValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0808e)) {
            return super.equals(obj);
        }
        C0808e c0808e = (C0808e) obj;
        if (this.f8757c != c0808e.f8757c) {
            return false;
        }
        boolean[] zArr = c0808e.f8756b;
        for (int i5 = 0; i5 < this.f8757c; i5++) {
            if (this.f8756b[i5] != zArr[i5]) {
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

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iC = 1;
        for (int i5 = 0; i5 < this.f8757c; i5++) {
            iC = (iC * 31) + C0827y.c(this.f8756b[i5]);
        }
        return iC;
    }

    public void i(boolean z4) {
        a();
        int i5 = this.f8757c;
        boolean[] zArr = this.f8756b;
        if (i5 == zArr.length) {
            boolean[] zArr2 = new boolean[((i5 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i5);
            this.f8756b = zArr2;
        }
        boolean[] zArr3 = this.f8756b;
        int i6 = this.f8757c;
        this.f8757c = i6 + 1;
        zArr3[i6] = z4;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f8756b[i5] == zBooleanValue) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i5) {
        return Boolean.valueOf(n(i5));
    }

    public boolean n(int i5) {
        j(i5);
        return this.f8756b[i5];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f8756b;
        System.arraycopy(zArr, i6, zArr, i5, this.f8757c - i6);
        this.f8757c -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C0827y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0827y.a H(int i5) {
        if (i5 >= this.f8757c) {
            return new C0808e(Arrays.copyOf(this.f8756b, i5), this.f8757c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8757c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i5) {
        a();
        j(i5);
        boolean[] zArr = this.f8756b;
        boolean z4 = zArr[i5];
        int i6 = this.f8757c;
        if (i5 < i6 - 1) {
            System.arraycopy(zArr, i5 + 1, zArr, i5, (i6 - i5) - 1);
        }
        this.f8757c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z4);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i5, Boolean bool) {
        return Boolean.valueOf(v(i5, bool.booleanValue()));
    }

    public boolean v(int i5, boolean z4) {
        a();
        j(i5);
        boolean[] zArr = this.f8756b;
        boolean z5 = zArr[i5];
        zArr[i5] = z4;
        return z5;
    }

    private C0808e(boolean[] zArr, int i5, boolean z4) {
        super(z4);
        this.f8756b = zArr;
        this.f8757c = i5;
    }
}
