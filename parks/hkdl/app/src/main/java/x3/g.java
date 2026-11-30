package x3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class g<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f22844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22845b;

    g(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f22844a = new Object[i6];
    }

    @Override // x3.f
    public T a() {
        int i6 = this.f22845b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object[] objArr = this.f22844a;
        T t6 = (T) objArr[i7];
        objArr[i7] = null;
        this.f22845b = i6 - 1;
        return t6;
    }

    @Override // x3.f
    public boolean b(T t6) {
        int i6 = this.f22845b;
        Object[] objArr = this.f22844a;
        if (i6 >= objArr.length) {
            return false;
        }
        objArr[i6] = t6;
        this.f22845b = i6 + 1;
        return true;
    }

    @Override // x3.f
    public void c(T[] tArr, int i6) {
        if (i6 > tArr.length) {
            i6 = tArr.length;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            T t6 = tArr[i7];
            int i8 = this.f22845b;
            Object[] objArr = this.f22844a;
            if (i8 < objArr.length) {
                objArr[i8] = t6;
                this.f22845b = i8 + 1;
            }
        }
    }
}
