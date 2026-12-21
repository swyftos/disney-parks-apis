package p267u5;

/* JADX INFO: compiled from: RegularImmutableSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class P<E> extends AbstractC5175v<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object[] f55123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final P<Object> f55124i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f55125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f55126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient Object[] f55127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f55128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f55129g;

    static {
        Object[] objArr = new Object[0];
        f55123h = objArr;
        f55124i = new P<>(objArr, 0, objArr, 0, 0);
    }

    P(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f55125c = objArr;
        this.f55126d = i10;
        this.f55127e = objArr2;
        this.f55128f = i11;
        this.f55129g = i12;
    }

    @Override // p267u5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f55127e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iC = C5171q.c(obj);
        while (true) {
            int i10 = iC & this.f55128f;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iC = i10 + 1;
        }
    }

    @Override // p267u5.r
    int d(Object[] objArr, int i10) {
        System.arraycopy(this.f55125c, 0, objArr, i10, this.f55129g);
        return i10 + this.f55129g;
    }

    @Override // p267u5.r
    Object[] g() {
        return this.f55125c;
    }

    @Override // p267u5.r
    int h() {
        return this.f55129g;
    }

    @Override // p267u5.AbstractC5175v, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f55126d;
    }

    @Override // p267u5.r
    int i() {
        return 0;
    }

    @Override // p267u5.r
    boolean j() {
        return false;
    }

    @Override // p267u5.AbstractC5175v, p267u5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k */
    public Y<E> iterator() {
        return a().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f55129g;
    }

    @Override // p267u5.AbstractC5175v
    AbstractC5173t<E> w() {
        return AbstractC5173t.r(this.f55125c, this.f55129g);
    }

    @Override // p267u5.AbstractC5175v
    boolean x() {
        return true;
    }
}
