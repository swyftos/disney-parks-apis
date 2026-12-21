package U;

/* JADX INFO: compiled from: Pools.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class g<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f11502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11503b;

    g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f11502a = new Object[i10];
    }

    @Override // U.f
    public boolean a(T t10) {
        int i10 = this.f11503b;
        Object[] objArr = this.f11502a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = t10;
        this.f11503b = i10 + 1;
        return true;
    }

    @Override // U.f
    public T b() {
        int i10 = this.f11503b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f11502a;
        T t10 = (T) objArr[i11];
        objArr[i11] = null;
        this.f11503b = i10 - 1;
        return t10;
    }

    @Override // U.f
    public void c(T[] tArr, int i10) {
        if (i10 > tArr.length) {
            i10 = tArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = tArr[i11];
            int i12 = this.f11503b;
            Object[] objArr = this.f11502a;
            if (i12 < objArr.length) {
                objArr[i12] = t10;
                this.f11503b = i12 + 1;
            }
        }
    }
}
