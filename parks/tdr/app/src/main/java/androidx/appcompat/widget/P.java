package androidx.appcompat.widget;

/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6744a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6745b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6746c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6747d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6748e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6749f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6750g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6751h = false;

    P() {
    }

    public int a() {
        return this.f6750g ? this.f6744a : this.f6745b;
    }

    public int b() {
        return this.f6744a;
    }

    public int c() {
        return this.f6745b;
    }

    public int d() {
        return this.f6750g ? this.f6745b : this.f6744a;
    }

    public void e(int i5, int i6) {
        this.f6751h = false;
        if (i5 != Integer.MIN_VALUE) {
            this.f6748e = i5;
            this.f6744a = i5;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f6749f = i6;
            this.f6745b = i6;
        }
    }

    public void f(boolean z4) {
        if (z4 == this.f6750g) {
            return;
        }
        this.f6750g = z4;
        if (!this.f6751h) {
            this.f6744a = this.f6748e;
            this.f6745b = this.f6749f;
            return;
        }
        if (z4) {
            int i5 = this.f6747d;
            if (i5 == Integer.MIN_VALUE) {
                i5 = this.f6748e;
            }
            this.f6744a = i5;
            int i6 = this.f6746c;
            if (i6 == Integer.MIN_VALUE) {
                i6 = this.f6749f;
            }
            this.f6745b = i6;
            return;
        }
        int i7 = this.f6746c;
        if (i7 == Integer.MIN_VALUE) {
            i7 = this.f6748e;
        }
        this.f6744a = i7;
        int i8 = this.f6747d;
        if (i8 == Integer.MIN_VALUE) {
            i8 = this.f6749f;
        }
        this.f6745b = i8;
    }

    public void g(int i5, int i6) {
        this.f6746c = i5;
        this.f6747d = i6;
        this.f6751h = true;
        if (this.f6750g) {
            if (i6 != Integer.MIN_VALUE) {
                this.f6744a = i6;
            }
            if (i5 != Integer.MIN_VALUE) {
                this.f6745b = i5;
                return;
            }
            return;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f6744a = i5;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f6745b = i6;
        }
    }
}
