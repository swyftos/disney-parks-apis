package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class y extends c<Integer> implements z.d, RandomAccess, a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y f7818d = new y(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f7819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7820c;

    y() {
        this(new int[10], 0, true);
    }

    private void f(int i6, int i7) {
        int i8;
        a();
        if (i6 < 0 || i6 > (i8 = this.f7820c)) {
            throw new IndexOutOfBoundsException(i(i6));
        }
        int[] iArr = this.f7819b;
        if (i8 < iArr.length) {
            System.arraycopy(iArr, i6, iArr, i6 + 1, i8 - i6);
        } else {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            System.arraycopy(this.f7819b, i6, iArr2, i6 + 1, this.f7820c - i6);
            this.f7819b = iArr2;
        }
        this.f7819b[i6] = i7;
        this.f7820c++;
        ((AbstractList) this).modCount++;
    }

    private void g(int i6) {
        if (i6 < 0 || i6 >= this.f7820c) {
            throw new IndexOutOfBoundsException(i(i6));
        }
    }

    private String i(int i6) {
        return "Index:" + i6 + ", Size:" + this.f7820c;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        a();
        z.a(collection);
        if (!(collection instanceof y)) {
            return super.addAll(collection);
        }
        y yVar = (y) collection;
        int i6 = yVar.f7820c;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f7820c;
        if (Integer.MAX_VALUE - i7 < i6) {
            throw new OutOfMemoryError();
        }
        int i8 = i7 + i6;
        int[] iArr = this.f7819b;
        if (i8 > iArr.length) {
            this.f7819b = Arrays.copyOf(iArr, i8);
        }
        System.arraycopy(yVar.f7819b, 0, this.f7819b, this.f7820c, yVar.f7820c);
        this.f7820c = i8;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addInt(int i6) {
        a();
        int i7 = this.f7820c;
        int[] iArr = this.f7819b;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[((i7 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            this.f7819b = iArr2;
        }
        int[] iArr3 = this.f7819b;
        int i8 = this.f7820c;
        this.f7820c = i8 + 1;
        iArr3[i8] = i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i6, Integer num) {
        f(i6, num.intValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        addInt(num.intValue());
        return true;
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
        if (this.f7820c != yVar.f7820c) {
            return false;
        }
        int[] iArr = yVar.f7819b;
        for (int i6 = 0; i6 < this.f7820c; i6++) {
            if (this.f7819b[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public int getInt(int i6) {
        g(i6);
        return this.f7819b[i6];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Integer get(int i6) {
        return Integer.valueOf(getInt(i6));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f7820c; i7++) {
            i6 = (i6 * 31) + this.f7819b[i7];
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.f7819b[i6] == iIntValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.z.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public z.d b(int i6) {
        if (i6 >= this.f7820c) {
            return new y(Arrays.copyOf(this.f7819b, i6), this.f7820c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i6) {
        a();
        g(i6);
        int[] iArr = this.f7819b;
        int i7 = iArr[i6];
        int i8 = this.f7820c;
        if (i6 < i8 - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (i8 - i6) - 1);
        }
        this.f7820c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer set(int i6, Integer num) {
        return Integer.valueOf(setInt(i6, num.intValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i6, int i7) {
        a();
        if (i7 < i6) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f7819b;
        System.arraycopy(iArr, i7, iArr, i6, this.f7820c - i7);
        this.f7820c -= i7 - i6;
        ((AbstractList) this).modCount++;
    }

    public int setInt(int i6, int i7) {
        a();
        g(i6);
        int[] iArr = this.f7819b;
        int i8 = iArr[i6];
        iArr[i6] = i7;
        return i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f7820c;
    }

    private y(int[] iArr, int i6, boolean z5) {
        super(z5);
        this.f7819b = iArr;
        this.f7820c = i6;
    }
}
