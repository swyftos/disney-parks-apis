package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IntArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0826x extends AbstractC0806c<Integer> implements C0827y.g, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0826x f9004d = new C0826x(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f9005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9006c;

    C0826x() {
        this(new int[10], 0, true);
    }

    private void i(int i5, int i6) {
        int i7;
        a();
        if (i5 < 0 || i5 > (i7 = this.f9006c)) {
            throw new IndexOutOfBoundsException(r(i5));
        }
        int[] iArr = this.f9005b;
        if (i7 < iArr.length) {
            System.arraycopy(iArr, i5, iArr, i5 + 1, i7 - i5);
        } else {
            int[] iArr2 = new int[((i7 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i5);
            System.arraycopy(this.f9005b, i5, iArr2, i5 + 1, this.f9006c - i5);
            this.f9005b = iArr2;
        }
        this.f9005b[i5] = i6;
        this.f9006c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i5) {
        if (i5 < 0 || i5 >= this.f9006c) {
            throw new IndexOutOfBoundsException(r(i5));
        }
    }

    private String r(int i5) {
        return "Index:" + i5 + ", Size:" + this.f9006c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        a();
        C0827y.a(collection);
        if (!(collection instanceof C0826x)) {
            return super.addAll(collection);
        }
        C0826x c0826x = (C0826x) collection;
        int i5 = c0826x.f9006c;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f9006c;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        int[] iArr = this.f9005b;
        if (i7 > iArr.length) {
            this.f9005b = Arrays.copyOf(iArr, i7);
        }
        System.arraycopy(c0826x.f9005b, 0, this.f9005b, this.f9006c, c0826x.f9006c);
        this.f9006c = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i5, Integer num) {
        i(i5, num.intValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0826x)) {
            return super.equals(obj);
        }
        C0826x c0826x = (C0826x) obj;
        if (this.f9006c != c0826x.f9006c) {
            return false;
        }
        int[] iArr = c0826x.f9005b;
        for (int i5 = 0; i5 < this.f9006c; i5++) {
            if (this.f9005b[i5] != iArr[i5]) {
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

    public void h(int i5) {
        a();
        int i6 = this.f9006c;
        int[] iArr = this.f9005b;
        if (i6 == iArr.length) {
            int[] iArr2 = new int[((i6 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            this.f9005b = iArr2;
        }
        int[] iArr3 = this.f9005b;
        int i7 = this.f9006c;
        this.f9006c = i7 + 1;
        iArr3[i7] = i5;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f9006c; i6++) {
            i5 = (i5 * 31) + this.f9005b[i6];
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f9005b[i5] == iIntValue) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer get(int i5) {
        return Integer.valueOf(n(i5));
    }

    public int n(int i5) {
        j(i5);
        return this.f9005b[i5];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f9005b;
        System.arraycopy(iArr, i6, iArr, i5, this.f9006c - i6);
        this.f9006c -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C0827y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0827y.g H(int i5) {
        if (i5 >= this.f9006c) {
            return new C0826x(Arrays.copyOf(this.f9005b, i5), this.f9006c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f9006c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i5) {
        a();
        j(i5);
        int[] iArr = this.f9005b;
        int i6 = iArr[i5];
        int i7 = this.f9006c;
        if (i5 < i7 - 1) {
            System.arraycopy(iArr, i5 + 1, iArr, i5, (i7 - i5) - 1);
        }
        this.f9006c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Integer set(int i5, Integer num) {
        return Integer.valueOf(v(i5, num.intValue()));
    }

    public int v(int i5, int i6) {
        a();
        j(i5);
        int[] iArr = this.f9005b;
        int i7 = iArr[i5];
        iArr[i5] = i6;
        return i7;
    }

    private C0826x(int[] iArr, int i5, boolean z4) {
        super(z4);
        this.f9005b = iArr;
        this.f9006c = i5;
    }
}
