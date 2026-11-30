package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class i0 extends c<Long> implements z.e, RandomAccess, a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final i0 f7752d = new i0(new long[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f7753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7754c;

    i0() {
        this(new long[10], 0, true);
    }

    private void e(int i6, long j6) {
        int i7;
        a();
        if (i6 < 0 || i6 > (i7 = this.f7754c)) {
            throw new IndexOutOfBoundsException(j(i6));
        }
        long[] jArr = this.f7753b;
        if (i7 < jArr.length) {
            System.arraycopy(jArr, i6, jArr, i6 + 1, i7 - i6);
        } else {
            long[] jArr2 = new long[((i7 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i6);
            System.arraycopy(this.f7753b, i6, jArr2, i6 + 1, this.f7754c - i6);
            this.f7753b = jArr2;
        }
        this.f7753b[i6] = j6;
        this.f7754c++;
        ((AbstractList) this).modCount++;
    }

    private void g(int i6) {
        if (i6 < 0 || i6 >= this.f7754c) {
            throw new IndexOutOfBoundsException(j(i6));
        }
    }

    private String j(int i6) {
        return "Index:" + i6 + ", Size:" + this.f7754c;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        a();
        z.a(collection);
        if (!(collection instanceof i0)) {
            return super.addAll(collection);
        }
        i0 i0Var = (i0) collection;
        int i6 = i0Var.f7754c;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f7754c;
        if (Integer.MAX_VALUE - i7 < i6) {
            throw new OutOfMemoryError();
        }
        int i8 = i7 + i6;
        long[] jArr = this.f7753b;
        if (i8 > jArr.length) {
            this.f7753b = Arrays.copyOf(jArr, i8);
        }
        System.arraycopy(i0Var.f7753b, 0, this.f7753b, this.f7754c, i0Var.f7754c);
        this.f7754c = i8;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i6, Long l6) {
        e(i6, l6.longValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l6) {
        f(l6.longValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return super.equals(obj);
        }
        i0 i0Var = (i0) obj;
        if (this.f7754c != i0Var.f7754c) {
            return false;
        }
        long[] jArr = i0Var.f7753b;
        for (int i6 = 0; i6 < this.f7754c; i6++) {
            if (this.f7753b[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public void f(long j6) {
        a();
        int i6 = this.f7754c;
        long[] jArr = this.f7753b;
        if (i6 == jArr.length) {
            long[] jArr2 = new long[((i6 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i6);
            this.f7753b = jArr2;
        }
        long[] jArr3 = this.f7753b;
        int i7 = this.f7754c;
        this.f7754c = i7 + 1;
        jArr3[i7] = j6;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Long get(int i6) {
        return Long.valueOf(i(i6));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i6 = 0; i6 < this.f7754c; i6++) {
            iF = (iF * 31) + z.f(this.f7753b[i6]);
        }
        return iF;
    }

    public long i(int i6) {
        g(i6);
        return this.f7753b[i6];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.f7753b[i6] == jLongValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.z.f
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public z.e b(int i6) {
        if (i6 >= this.f7754c) {
            return new i0(Arrays.copyOf(this.f7753b, i6), this.f7754c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long remove(int i6) {
        a();
        g(i6);
        long[] jArr = this.f7753b;
        long j6 = jArr[i6];
        int i7 = this.f7754c;
        if (i6 < i7 - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (i7 - i6) - 1);
        }
        this.f7754c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j6);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long set(int i6, Long l6) {
        return Long.valueOf(p(i6, l6.longValue()));
    }

    public long p(int i6, long j6) {
        a();
        g(i6);
        long[] jArr = this.f7753b;
        long j7 = jArr[i6];
        jArr[i6] = j6;
        return j7;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i6, int i7) {
        a();
        if (i7 < i6) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f7753b;
        System.arraycopy(jArr, i7, jArr, i6, this.f7754c - i7);
        this.f7754c -= i7 - i6;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f7754c;
    }

    private i0(long[] jArr, int i6, boolean z6) {
        super(z6);
        this.f7753b = jArr;
        this.f7754c = i6;
    }
}
