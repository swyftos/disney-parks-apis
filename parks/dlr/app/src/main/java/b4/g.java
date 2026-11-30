package b4;

/* JADX INFO: loaded from: classes.dex */
class g<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f8510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8511b;

    g(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f8510a = new Object[i6];
    }

    @Override // b4.f
    public boolean a(T t5) {
        int i6 = this.f8511b;
        Object[] objArr = this.f8510a;
        if (i6 >= objArr.length) {
            return false;
        }
        objArr[i6] = t5;
        this.f8511b = i6 + 1;
        return true;
    }

    @Override // b4.f
    public T acquire() {
        int i6 = this.f8511b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object[] objArr = this.f8510a;
        T t5 = (T) objArr[i7];
        objArr[i7] = null;
        this.f8511b = i6 - 1;
        return t5;
    }

    @Override // b4.f
    public void b(T[] tArr, int i6) {
        if (i6 > tArr.length) {
            i6 = tArr.length;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            T t5 = tArr[i7];
            int i8 = this.f8511b;
            Object[] objArr = this.f8510a;
            if (i8 < objArr.length) {
                objArr[i8] = t5;
                this.f8511b = i8 + 1;
            }
        }
    }
}
