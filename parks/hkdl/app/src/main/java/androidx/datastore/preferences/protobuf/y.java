package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class y extends c<Integer> implements z.d, RandomAccess, a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y f7900d = new y(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f7901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7902c;

    y() {
        this(new int[10], 0, true);
    }

    private void f(int i6, int i7) {
        int i8;
        a();
        if (i6 < 0 || i6 > (i8 = this.f7902c)) {
            throw new IndexOutOfBoundsException(j(i6));
        }
        int[] iArr = this.f7901b;
        if (i8 < iArr.length) {
            System.arraycopy(iArr, i6, iArr, i6 + 1, i8 - i6);
        } else {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            System.arraycopy(this.f7901b, i6, iArr2, i6 + 1, this.f7902c - i6);
            this.f7901b = iArr2;
        }
        this.f7901b[i6] = i7;
        this.f7902c++;
        ((AbstractList) this).modCount++;
    }

    private void g(int i6) {
        if (i6 < 0 || i6 >= this.f7902c) {
            throw new IndexOutOfBoundsException(j(i6));
        }
    }

    private String j(int i6) {
        return "Index:" + i6 + ", Size:" + this.f7902c;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        a();
        z.a(collection);
        if (!(collection instanceof y)) {
            return super.addAll(collection);
        }
        y yVar = (y) collection;
        int i6 = yVar.f7902c;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f7902c;
        if (Integer.MAX_VALUE - i7 < i6) {
            throw new OutOfMemoryError();
        }
        int i8 = i7 + i6;
        int[] iArr = this.f7901b;
        if (i8 > iArr.length) {
            this.f7901b = Arrays.copyOf(iArr, i8);
        }
        System.arraycopy(yVar.f7901b, 0, this.f7901b, this.f7902c, yVar.f7902c);
        this.f7902c = i8;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i6, Integer num) {
        f(i6, num.intValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        e(num.intValue());
        return true;
    }

    public void e(int i6) {
        a();
        int i7 = this.f7902c;
        int[] iArr = this.f7901b;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[((i7 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            this.f7901b = iArr2;
        }
        int[] iArr3 = this.f7901b;
        int i8 = this.f7902c;
        this.f7902c = i8 + 1;
        iArr3[i8] = i6;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return super.equals(obj);
        }
        y yVar = (y) obj;
        if (this.f7902c != yVar.f7902c) {
            return false;
        }
        int[] iArr = yVar.f7901b;
        for (int i6 = 0; i6 < this.f7902c; i6++) {
            if (this.f7901b[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Integer get(int i6) {
        return Integer.valueOf(i(i6));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f7902c; i7++) {
            i6 = (i6 * 31) + this.f7901b[i7];
        }
        return i6;
    }

    public int i(int i6) {
        g(i6);
        return this.f7901b[i6];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.f7901b[i6] == iIntValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.z.f
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public z.d b(int i6) {
        if (i6 >= this.f7902c) {
            return new y(Arrays.copyOf(this.f7901b, i6), this.f7902c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i6) {
        a();
        g(i6);
        int[] iArr = this.f7901b;
        int i7 = iArr[i6];
        int i8 = this.f7902c;
        if (i6 < i8 - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (i8 - i6) - 1);
        }
        this.f7902c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer set(int i6, Integer num) {
        return Integer.valueOf(p(i6, num.intValue()));
    }

    public int p(int i6, int i7) {
        a();
        g(i6);
        int[] iArr = this.f7901b;
        int i8 = iArr[i6];
        iArr[i6] = i7;
        return i8;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i6, int i7) {
        a();
        if (i7 < i6) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f7901b;
        System.arraycopy(iArr, i7, iArr, i6, this.f7902c - i7);
        this.f7902c -= i7 - i6;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f7902c;
    }

    private y(int[] iArr, int i6, boolean z6) {
        super(z6);
        this.f7901b = iArr;
        this.f7902c = i6;
    }
}
