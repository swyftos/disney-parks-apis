package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class G extends AbstractC0806c<Long> implements C0827y.h, RandomAccess, Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final G f8688d = new G(new long[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f8689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8690c;

    G() {
        this(new long[10], 0, true);
    }

    private void h(int i5, long j5) {
        int i6;
        a();
        if (i5 < 0 || i5 > (i6 = this.f8690c)) {
            throw new IndexOutOfBoundsException(r(i5));
        }
        long[] jArr = this.f8689b;
        if (i6 < jArr.length) {
            System.arraycopy(jArr, i5, jArr, i5 + 1, i6 - i5);
        } else {
            long[] jArr2 = new long[((i6 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i5);
            System.arraycopy(this.f8689b, i5, jArr2, i5 + 1, this.f8690c - i5);
            this.f8689b = jArr2;
        }
        this.f8689b[i5] = j5;
        this.f8690c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i5) {
        if (i5 < 0 || i5 >= this.f8690c) {
            throw new IndexOutOfBoundsException(r(i5));
        }
    }

    private String r(int i5) {
        return "Index:" + i5 + ", Size:" + this.f8690c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        a();
        C0827y.a(collection);
        if (!(collection instanceof G)) {
            return super.addAll(collection);
        }
        G g5 = (G) collection;
        int i5 = g5.f8690c;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f8690c;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        long[] jArr = this.f8689b;
        if (i7 > jArr.length) {
            this.f8689b = Arrays.copyOf(jArr, i7);
        }
        System.arraycopy(g5.f8689b, 0, this.f8689b, this.f8690c, g5.f8690c);
        this.f8690c = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i5, Long l5) {
        h(i5, l5.longValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return super.equals(obj);
        }
        G g5 = (G) obj;
        if (this.f8690c != g5.f8690c) {
            return false;
        }
        long[] jArr = g5.f8689b;
        for (int i5 = 0; i5 < this.f8690c; i5++) {
            if (this.f8689b[i5] != jArr[i5]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l5) {
        i(l5.longValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i5 = 0; i5 < this.f8690c; i5++) {
            iF = (iF * 31) + C0827y.f(this.f8689b[i5]);
        }
        return iF;
    }

    public void i(long j5) {
        a();
        int i5 = this.f8690c;
        long[] jArr = this.f8689b;
        if (i5 == jArr.length) {
            long[] jArr2 = new long[((i5 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i5);
            this.f8689b = jArr2;
        }
        long[] jArr3 = this.f8689b;
        int i6 = this.f8690c;
        this.f8690c = i6 + 1;
        jArr3[i6] = j5;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f8689b[i5] == jLongValue) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Long get(int i5) {
        return Long.valueOf(n(i5));
    }

    public long n(int i5) {
        j(i5);
        return this.f8689b[i5];
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i5, int i6) {
        a();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f8689b;
        System.arraycopy(jArr, i6, jArr, i5, this.f8690c - i6);
        this.f8690c -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.C0827y.i
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0827y.h H(int i5) {
        if (i5 >= this.f8690c) {
            return new G(Arrays.copyOf(this.f8689b, i5), this.f8690c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8690c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Long remove(int i5) {
        a();
        j(i5);
        long[] jArr = this.f8689b;
        long j5 = jArr[i5];
        int i6 = this.f8690c;
        if (i5 < i6 - 1) {
            System.arraycopy(jArr, i5 + 1, jArr, i5, (i6 - i5) - 1);
        }
        this.f8690c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j5);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Long set(int i5, Long l5) {
        return Long.valueOf(v(i5, l5.longValue()));
    }

    public long v(int i5, long j5) {
        a();
        j(i5);
        long[] jArr = this.f8689b;
        long j6 = jArr[i5];
        jArr[i5] = j5;
        return j6;
    }

    private G(long[] jArr, int i5, boolean z4) {
        super(z4);
        this.f8689b = jArr;
        this.f8690c = i5;
    }
}
