package androidx.appcompat.widget;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1749a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1750b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1751c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1752d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1753e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1754f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1755g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1756h = false;

    a0() {
    }

    public int a() {
        return this.f1755g ? this.f1749a : this.f1750b;
    }

    public int b() {
        return this.f1749a;
    }

    public int c() {
        return this.f1750b;
    }

    public int d() {
        return this.f1755g ? this.f1750b : this.f1749a;
    }

    public void e(int i6, int i7) {
        this.f1756h = false;
        if (i6 != Integer.MIN_VALUE) {
            this.f1753e = i6;
            this.f1749a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1754f = i7;
            this.f1750b = i7;
        }
    }

    public void f(boolean z6) {
        if (z6 == this.f1755g) {
            return;
        }
        this.f1755g = z6;
        if (!this.f1756h) {
            this.f1749a = this.f1753e;
            this.f1750b = this.f1754f;
            return;
        }
        if (z6) {
            int i6 = this.f1752d;
            if (i6 == Integer.MIN_VALUE) {
                i6 = this.f1753e;
            }
            this.f1749a = i6;
            int i7 = this.f1751c;
            if (i7 == Integer.MIN_VALUE) {
                i7 = this.f1754f;
            }
            this.f1750b = i7;
            return;
        }
        int i8 = this.f1751c;
        if (i8 == Integer.MIN_VALUE) {
            i8 = this.f1753e;
        }
        this.f1749a = i8;
        int i9 = this.f1752d;
        if (i9 == Integer.MIN_VALUE) {
            i9 = this.f1754f;
        }
        this.f1750b = i9;
    }

    public void g(int i6, int i7) {
        this.f1751c = i6;
        this.f1752d = i7;
        this.f1756h = true;
        if (this.f1755g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f1749a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f1750b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f1749a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1750b = i7;
        }
    }
}
