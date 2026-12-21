package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class G extends AbstractC2279c<Long> implements C2300y.h, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final G f18040d = new G(new long[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f18041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18042c;

    G() {
        this(new long[10], 0, true);
    }

    private void h(int i10, long j10) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f18042c)) {
            throw new IndexOutOfBoundsException(r(i10));
        }
        long[] jArr = this.f18041b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f18041b, i10, jArr2, i10 + 1, this.f18042c - i10);
            this.f18041b = jArr2;
        }
        this.f18041b[i10] = j10;
        this.f18042c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f18042c) {
            throw new IndexOutOfBoundsException(r(i10));
        }
    }

    private String r(int i10) {
        return "Index:" + i10 + ", Size:" + this.f18042c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        a();
        C2300y.a(collection);
        if (!(collection instanceof G)) {
            return super.addAll(collection);
        }
        G g10 = (G) collection;
        int i10 = g10.f18042c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f18042c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f18041b;
        if (i12 > jArr.length) {
            this.f18041b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(g10.f18041b, 0, this.f18041b, this.f18042c, g10.f18042c);
        this.f18042c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Long l10) {
        h(i10, l10.longValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return super.equals(obj);
        }
        G g10 = (G) obj;
        if (this.f18042c != g10.f18042c) {
            return false;
        }
        long[] jArr = g10.f18041b;
        for (int i10 = 0; i10 < this.f18042c; i10++) {
            if (this.f18041b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l10) {
        i(l10.longValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i10 = 0; i10 < this.f18042c; i10++) {
            iF = (iF * 31) + C2300y.f(this.f18041b[i10]);
        }
        return iF;
    }

    public void i(long j10) {
        a();
        int i10 = this.f18042c;
        long[] jArr = this.f18041b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f18041b = jArr2;
        }
        long[] jArr3 = this.f18041b;
        int i11 = this.f18042c;
        this.f18042c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f18041b[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Long get(int i10) {
        return Long.valueOf(n(i10));
    }

    public long n(int i10) {
        j(i10);
        return this.f18041b[i10];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f18041b;
        System.arraycopy(jArr, i11, jArr, i10, this.f18042c - i11);
        this.f18042c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C2300y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C2300y.h F(int i10) {
        if (i10 >= this.f18042c) {
            return new G(Arrays.copyOf(this.f18041b, i10), this.f18042c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18042c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Long remove(int i10) {
        a();
        j(i10);
        long[] jArr = this.f18041b;
        long j10 = jArr[i10];
        int i11 = this.f18042c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f18042c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Long set(int i10, Long l10) {
        return Long.valueOf(v(i10, l10.longValue()));
    }

    public long v(int i10, long j10) {
        a();
        j(i10);
        long[] jArr = this.f18041b;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    private G(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f18041b = jArr;
        this.f18042c = i10;
    }
}
