package p063v5;

/* JADX INFO: compiled from: RegularImmutableSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class P<E> extends AbstractC1927v<E> {
    private static final Object[] h;
    static final P<Object> i;
    final transient Object[] c;
    private final transient int d;
    final transient Object[] e;
    private final transient int f;
    private final transient int g;

    static {
        Object[] objArr = new Object[0];
        h = objArr;
        i = new P<>(objArr, 0, objArr, 0, 0);
    }

    P(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.c = objArr;
        this.d = i2;
        this.e = objArr2;
        this.f = i3;
        this.g = i4;
    }

    @Override // p063v5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iC = C1923q.c(obj);
        while (true) {
            int i2 = iC & this.f;
            Object obj2 = objArr[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iC = i2 + 1;
        }
    }

    @Override // p063v5.r
    int d(Object[] objArr, int i2) {
        System.arraycopy(this.c, 0, objArr, i2, this.g);
        return i2 + this.g;
    }

    @Override // p063v5.r
    Object[] g() {
        return this.c;
    }

    @Override // p063v5.r
    int h() {
        return this.g;
    }

    @Override // p063v5.AbstractC1927v, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.d;
    }

    @Override // p063v5.r
    int i() {
        return 0;
    }

    @Override // p063v5.r
    boolean j() {
        return false;
    }

    @Override // p063v5.AbstractC1927v, p063v5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k */
    public Y<E> iterator() {
        return a().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.g;
    }

    @Override // p063v5.AbstractC1927v
    AbstractC1925t<E> w() {
        return AbstractC1925t.r(this.c, this.g);
    }

    @Override // p063v5.AbstractC1927v
    boolean x() {
        return true;
    }
}
