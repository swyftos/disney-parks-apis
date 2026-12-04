package U;

/* JADX INFO: compiled from: Pools.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f4397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4398b;

    g(int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f4397a = new Object[i5];
    }

    @Override // U.f
    public boolean a(T t5) {
        int i5 = this.f4398b;
        Object[] objArr = this.f4397a;
        if (i5 >= objArr.length) {
            return false;
        }
        objArr[i5] = t5;
        this.f4398b = i5 + 1;
        return true;
    }

    @Override // U.f
    public T b() {
        int i5 = this.f4398b;
        if (i5 <= 0) {
            return null;
        }
        int i6 = i5 - 1;
        Object[] objArr = this.f4397a;
        T t5 = (T) objArr[i6];
        objArr[i6] = null;
        this.f4398b = i5 - 1;
        return t5;
    }

    @Override // U.f
    public void c(T[] tArr, int i5) {
        if (i5 > tArr.length) {
            i5 = tArr.length;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            T t5 = tArr[i6];
            int i7 = this.f4398b;
            Object[] objArr = this.f4397a;
            if (i7 < objArr.length) {
                objArr[i7] = t5;
                this.f4398b = i7 + 1;
            }
        }
    }
}
