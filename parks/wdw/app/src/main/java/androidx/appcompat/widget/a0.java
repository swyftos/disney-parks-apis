package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1688a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1689b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1690c = androidx.customview.widget.a.INVALID_ID;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1691d = androidx.customview.widget.a.INVALID_ID;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1692e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1693f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1694g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1695h = false;

    a0() {
    }

    public int a() {
        return this.f1694g ? this.f1688a : this.f1689b;
    }

    public int b() {
        return this.f1688a;
    }

    public int c() {
        return this.f1689b;
    }

    public int d() {
        return this.f1694g ? this.f1689b : this.f1688a;
    }

    public void e(int i6, int i7) {
        this.f1695h = false;
        if (i6 != Integer.MIN_VALUE) {
            this.f1692e = i6;
            this.f1688a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1693f = i7;
            this.f1689b = i7;
        }
    }

    public void f(boolean z5) {
        if (z5 == this.f1694g) {
            return;
        }
        this.f1694g = z5;
        if (!this.f1695h) {
            this.f1688a = this.f1692e;
            this.f1689b = this.f1693f;
            return;
        }
        if (z5) {
            int i6 = this.f1691d;
            if (i6 == Integer.MIN_VALUE) {
                i6 = this.f1692e;
            }
            this.f1688a = i6;
            int i7 = this.f1690c;
            if (i7 == Integer.MIN_VALUE) {
                i7 = this.f1693f;
            }
            this.f1689b = i7;
            return;
        }
        int i8 = this.f1690c;
        if (i8 == Integer.MIN_VALUE) {
            i8 = this.f1692e;
        }
        this.f1688a = i8;
        int i9 = this.f1691d;
        if (i9 == Integer.MIN_VALUE) {
            i9 = this.f1693f;
        }
        this.f1689b = i9;
    }

    public void g(int i6, int i7) {
        this.f1690c = i6;
        this.f1691d = i7;
        this.f1695h = true;
        if (this.f1694g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f1688a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f1689b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f1688a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1689b = i7;
        }
    }
}
