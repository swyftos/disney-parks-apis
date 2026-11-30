package androidx.appcompat.widget;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1691a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1692b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1693c = androidx.customview.widget.a.INVALID_ID;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1694d = androidx.customview.widget.a.INVALID_ID;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1695e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1696f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1697g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1698h = false;

    a0() {
    }

    public int a() {
        return this.f1697g ? this.f1691a : this.f1692b;
    }

    public int b() {
        return this.f1691a;
    }

    public int c() {
        return this.f1692b;
    }

    public int d() {
        return this.f1697g ? this.f1692b : this.f1691a;
    }

    public void e(int i6, int i7) {
        this.f1698h = false;
        if (i6 != Integer.MIN_VALUE) {
            this.f1695e = i6;
            this.f1691a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1696f = i7;
            this.f1692b = i7;
        }
    }

    public void f(boolean z5) {
        if (z5 == this.f1697g) {
            return;
        }
        this.f1697g = z5;
        if (!this.f1698h) {
            this.f1691a = this.f1695e;
            this.f1692b = this.f1696f;
            return;
        }
        if (z5) {
            int i6 = this.f1694d;
            if (i6 == Integer.MIN_VALUE) {
                i6 = this.f1695e;
            }
            this.f1691a = i6;
            int i7 = this.f1693c;
            if (i7 == Integer.MIN_VALUE) {
                i7 = this.f1696f;
            }
            this.f1692b = i7;
            return;
        }
        int i8 = this.f1693c;
        if (i8 == Integer.MIN_VALUE) {
            i8 = this.f1695e;
        }
        this.f1691a = i8;
        int i9 = this.f1694d;
        if (i9 == Integer.MIN_VALUE) {
            i9 = this.f1696f;
        }
        this.f1692b = i9;
    }

    public void g(int i6, int i7) {
        this.f1693c = i6;
        this.f1694d = i7;
        this.f1698h = true;
        if (this.f1697g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f1691a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f1692b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f1691a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1692b = i7;
        }
    }
}
