package y3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f23934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f23935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f23936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f23937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f23938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f23939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f23940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f23941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f23942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f23943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f23944k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f23946m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f23947n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f23945l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f23948o = false;

    private float c(float f6) {
        this.f23948o = false;
        float f7 = this.f23937d;
        if (f6 <= f7) {
            float f8 = this.f23934a;
            return (f8 * f6) + ((((this.f23935b - f8) * f6) * f6) / (f7 * 2.0f));
        }
        int i6 = this.f23943j;
        if (i6 == 1) {
            return this.f23940g;
        }
        float f9 = f6 - f7;
        float f10 = this.f23938e;
        if (f9 < f10) {
            float f11 = this.f23940g;
            float f12 = this.f23935b;
            return f11 + (f12 * f9) + ((((this.f23936c - f12) * f9) * f9) / (f10 * 2.0f));
        }
        if (i6 == 2) {
            return this.f23941h;
        }
        float f13 = f9 - f10;
        float f14 = this.f23939f;
        if (f13 > f14) {
            this.f23948o = true;
            return this.f23942i;
        }
        float f15 = this.f23941h;
        float f16 = this.f23936c;
        return (f15 + (f16 * f13)) - (((f16 * f13) * f13) / (f14 * 2.0f));
    }

    private void f(float f6, float f7, float f8, float f9, float f10) {
        this.f23948o = false;
        if (f6 == 0.0f) {
            f6 = 1.0E-4f;
        }
        this.f23934a = f6;
        float f11 = f6 / f8;
        float f12 = (f11 * f6) / 2.0f;
        if (f6 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f7 - ((((-f6) / f8) * f6) / 2.0f)) * f8);
            if (fSqrt < f9) {
                this.f23944k = "backward accelerate, decelerate";
                this.f23943j = 2;
                this.f23934a = f6;
                this.f23935b = fSqrt;
                this.f23936c = 0.0f;
                float f13 = (fSqrt - f6) / f8;
                this.f23937d = f13;
                this.f23938e = fSqrt / f8;
                this.f23940g = ((f6 + fSqrt) * f13) / 2.0f;
                this.f23941h = f7;
                this.f23942i = f7;
                return;
            }
            this.f23944k = "backward accelerate cruse decelerate";
            this.f23943j = 3;
            this.f23934a = f6;
            this.f23935b = f9;
            this.f23936c = f9;
            float f14 = (f9 - f6) / f8;
            this.f23937d = f14;
            float f15 = f9 / f8;
            this.f23939f = f15;
            float f16 = ((f6 + f9) * f14) / 2.0f;
            float f17 = (f15 * f9) / 2.0f;
            this.f23938e = ((f7 - f16) - f17) / f9;
            this.f23940g = f16;
            this.f23941h = f7 - f17;
            this.f23942i = f7;
            return;
        }
        if (f12 >= f7) {
            this.f23944k = "hard stop";
            this.f23943j = 1;
            this.f23934a = f6;
            this.f23935b = 0.0f;
            this.f23940g = f7;
            this.f23937d = (2.0f * f7) / f6;
            return;
        }
        float f18 = f7 - f12;
        float f19 = f18 / f6;
        if (f19 + f11 < f10) {
            this.f23944k = "cruse decelerate";
            this.f23943j = 2;
            this.f23934a = f6;
            this.f23935b = f6;
            this.f23936c = 0.0f;
            this.f23940g = f18;
            this.f23941h = f7;
            this.f23937d = f19;
            this.f23938e = f11;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f8 * f7) + ((f6 * f6) / 2.0f));
        float f20 = (fSqrt2 - f6) / f8;
        this.f23937d = f20;
        float f21 = fSqrt2 / f8;
        this.f23938e = f21;
        if (fSqrt2 < f9) {
            this.f23944k = "accelerate decelerate";
            this.f23943j = 2;
            this.f23934a = f6;
            this.f23935b = fSqrt2;
            this.f23936c = 0.0f;
            this.f23937d = f20;
            this.f23938e = f21;
            this.f23940g = ((f6 + fSqrt2) * f20) / 2.0f;
            this.f23941h = f7;
            return;
        }
        this.f23944k = "accelerate cruse decelerate";
        this.f23943j = 3;
        this.f23934a = f6;
        this.f23935b = f9;
        this.f23936c = f9;
        float f22 = (f9 - f6) / f8;
        this.f23937d = f22;
        float f23 = f9 / f8;
        this.f23939f = f23;
        float f24 = ((f6 + f9) * f22) / 2.0f;
        float f25 = (f23 * f9) / 2.0f;
        this.f23938e = ((f7 - f24) - f25) / f9;
        this.f23940g = f24;
        this.f23941h = f7 - f25;
        this.f23942i = f7;
    }

    @Override // y3.m
    public float a() {
        return this.f23945l ? -e(this.f23947n) : e(this.f23947n);
    }

    @Override // y3.m
    public boolean b() {
        return a() < 1.0E-5f && Math.abs(this.f23942i - this.f23947n) < 1.0E-5f;
    }

    public void d(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.f23948o = false;
        this.f23946m = f6;
        boolean z6 = f6 > f7;
        this.f23945l = z6;
        if (z6) {
            f(-f8, f6 - f7, f10, f11, f9);
        } else {
            f(f8, f7 - f6, f10, f11, f9);
        }
    }

    public float e(float f6) {
        float f7;
        float f8;
        float f9 = this.f23937d;
        if (f6 <= f9) {
            f7 = this.f23934a;
            f8 = this.f23935b;
        } else {
            int i6 = this.f23943j;
            if (i6 == 1) {
                return 0.0f;
            }
            f6 -= f9;
            f9 = this.f23938e;
            if (f6 >= f9) {
                if (i6 == 2) {
                    return this.f23941h;
                }
                float f10 = f6 - f9;
                float f11 = this.f23939f;
                if (f10 >= f11) {
                    return this.f23942i;
                }
                float f12 = this.f23936c;
                return f12 - ((f10 * f12) / f11);
            }
            f7 = this.f23935b;
            f8 = this.f23936c;
        }
        return f7 + (((f8 - f7) * f6) / f9);
    }

    @Override // y3.m
    public float getInterpolation(float f6) {
        float fC = c(f6);
        this.f23947n = f6;
        boolean z6 = this.f23945l;
        float f7 = this.f23946m;
        return z6 ? f7 - fC : f7 + fC;
    }
}
