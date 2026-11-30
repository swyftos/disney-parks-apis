package c4;

/* JADX INFO: loaded from: classes.dex */
public class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f10413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f10414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f10416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f10417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f10419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f10423k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f10425m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f10426n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10424l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f10427o = false;

    private float c(float f6) {
        this.f10427o = false;
        float f7 = this.f10416d;
        if (f6 <= f7) {
            float f8 = this.f10413a;
            return (f8 * f6) + ((((this.f10414b - f8) * f6) * f6) / (f7 * 2.0f));
        }
        int i6 = this.f10422j;
        if (i6 == 1) {
            return this.f10419g;
        }
        float f9 = f6 - f7;
        float f10 = this.f10417e;
        if (f9 < f10) {
            float f11 = this.f10419g;
            float f12 = this.f10414b;
            return f11 + (f12 * f9) + ((((this.f10415c - f12) * f9) * f9) / (f10 * 2.0f));
        }
        if (i6 == 2) {
            return this.f10420h;
        }
        float f13 = f9 - f10;
        float f14 = this.f10418f;
        if (f13 > f14) {
            this.f10427o = true;
            return this.f10421i;
        }
        float f15 = this.f10420h;
        float f16 = this.f10415c;
        return (f15 + (f16 * f13)) - (((f16 * f13) * f13) / (f14 * 2.0f));
    }

    private void f(float f6, float f7, float f8, float f9, float f10) {
        this.f10427o = false;
        if (f6 == 0.0f) {
            f6 = 1.0E-4f;
        }
        this.f10413a = f6;
        float f11 = f6 / f8;
        float f12 = (f11 * f6) / 2.0f;
        if (f6 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f7 - ((((-f6) / f8) * f6) / 2.0f)) * f8);
            if (fSqrt < f9) {
                this.f10423k = "backward accelerate, decelerate";
                this.f10422j = 2;
                this.f10413a = f6;
                this.f10414b = fSqrt;
                this.f10415c = 0.0f;
                float f13 = (fSqrt - f6) / f8;
                this.f10416d = f13;
                this.f10417e = fSqrt / f8;
                this.f10419g = ((f6 + fSqrt) * f13) / 2.0f;
                this.f10420h = f7;
                this.f10421i = f7;
                return;
            }
            this.f10423k = "backward accelerate cruse decelerate";
            this.f10422j = 3;
            this.f10413a = f6;
            this.f10414b = f9;
            this.f10415c = f9;
            float f14 = (f9 - f6) / f8;
            this.f10416d = f14;
            float f15 = f9 / f8;
            this.f10418f = f15;
            float f16 = ((f6 + f9) * f14) / 2.0f;
            float f17 = (f15 * f9) / 2.0f;
            this.f10417e = ((f7 - f16) - f17) / f9;
            this.f10419g = f16;
            this.f10420h = f7 - f17;
            this.f10421i = f7;
            return;
        }
        if (f12 >= f7) {
            this.f10423k = "hard stop";
            this.f10422j = 1;
            this.f10413a = f6;
            this.f10414b = 0.0f;
            this.f10419g = f7;
            this.f10416d = (2.0f * f7) / f6;
            return;
        }
        float f18 = f7 - f12;
        float f19 = f18 / f6;
        if (f19 + f11 < f10) {
            this.f10423k = "cruse decelerate";
            this.f10422j = 2;
            this.f10413a = f6;
            this.f10414b = f6;
            this.f10415c = 0.0f;
            this.f10419g = f18;
            this.f10420h = f7;
            this.f10416d = f19;
            this.f10417e = f11;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f8 * f7) + ((f6 * f6) / 2.0f));
        float f20 = (fSqrt2 - f6) / f8;
        this.f10416d = f20;
        float f21 = fSqrt2 / f8;
        this.f10417e = f21;
        if (fSqrt2 < f9) {
            this.f10423k = "accelerate decelerate";
            this.f10422j = 2;
            this.f10413a = f6;
            this.f10414b = fSqrt2;
            this.f10415c = 0.0f;
            this.f10416d = f20;
            this.f10417e = f21;
            this.f10419g = ((f6 + fSqrt2) * f20) / 2.0f;
            this.f10420h = f7;
            return;
        }
        this.f10423k = "accelerate cruse decelerate";
        this.f10422j = 3;
        this.f10413a = f6;
        this.f10414b = f9;
        this.f10415c = f9;
        float f22 = (f9 - f6) / f8;
        this.f10416d = f22;
        float f23 = f9 / f8;
        this.f10418f = f23;
        float f24 = ((f6 + f9) * f22) / 2.0f;
        float f25 = (f23 * f9) / 2.0f;
        this.f10417e = ((f7 - f24) - f25) / f9;
        this.f10419g = f24;
        this.f10420h = f7 - f25;
        this.f10421i = f7;
    }

    @Override // c4.m
    public float a() {
        return this.f10424l ? -e(this.f10426n) : e(this.f10426n);
    }

    @Override // c4.m
    public boolean b() {
        return a() < 1.0E-5f && Math.abs(this.f10421i - this.f10426n) < 1.0E-5f;
    }

    public void d(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.f10427o = false;
        this.f10425m = f6;
        boolean z5 = f6 > f7;
        this.f10424l = z5;
        if (z5) {
            f(-f8, f6 - f7, f10, f11, f9);
        } else {
            f(f8, f7 - f6, f10, f11, f9);
        }
    }

    public float e(float f6) {
        float f7;
        float f8;
        float f9 = this.f10416d;
        if (f6 <= f9) {
            f7 = this.f10413a;
            f8 = this.f10414b;
        } else {
            int i6 = this.f10422j;
            if (i6 == 1) {
                return 0.0f;
            }
            f6 -= f9;
            f9 = this.f10417e;
            if (f6 >= f9) {
                if (i6 == 2) {
                    return this.f10420h;
                }
                float f10 = f6 - f9;
                float f11 = this.f10418f;
                if (f10 >= f11) {
                    return this.f10421i;
                }
                float f12 = this.f10415c;
                return f12 - ((f10 * f12) / f11);
            }
            f7 = this.f10414b;
            f8 = this.f10415c;
        }
        return f7 + (((f8 - f7) * f6) / f9);
    }

    @Override // c4.m
    public float getInterpolation(float f6) {
        float fC = c(f6);
        this.f10426n = f6;
        boolean z5 = this.f10424l;
        float f7 = this.f10425m;
        return z5 ? f7 - fC : f7 + fC;
    }
}
