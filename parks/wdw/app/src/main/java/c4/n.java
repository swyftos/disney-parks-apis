package c4;

/* JADX INFO: loaded from: classes.dex */
public class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f10182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f10183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f10185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f10186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f10188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f10192k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f10194m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f10195n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10193l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f10196o = false;

    private float c(float f6) {
        this.f10196o = false;
        float f7 = this.f10185d;
        if (f6 <= f7) {
            float f8 = this.f10182a;
            return (f8 * f6) + ((((this.f10183b - f8) * f6) * f6) / (f7 * 2.0f));
        }
        int i6 = this.f10191j;
        if (i6 == 1) {
            return this.f10188g;
        }
        float f9 = f6 - f7;
        float f10 = this.f10186e;
        if (f9 < f10) {
            float f11 = this.f10188g;
            float f12 = this.f10183b;
            return f11 + (f12 * f9) + ((((this.f10184c - f12) * f9) * f9) / (f10 * 2.0f));
        }
        if (i6 == 2) {
            return this.f10189h;
        }
        float f13 = f9 - f10;
        float f14 = this.f10187f;
        if (f13 > f14) {
            this.f10196o = true;
            return this.f10190i;
        }
        float f15 = this.f10189h;
        float f16 = this.f10184c;
        return (f15 + (f16 * f13)) - (((f16 * f13) * f13) / (f14 * 2.0f));
    }

    private void f(float f6, float f7, float f8, float f9, float f10) {
        this.f10196o = false;
        if (f6 == 0.0f) {
            f6 = 1.0E-4f;
        }
        this.f10182a = f6;
        float f11 = f6 / f8;
        float f12 = (f11 * f6) / 2.0f;
        if (f6 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f7 - ((((-f6) / f8) * f6) / 2.0f)) * f8);
            if (fSqrt < f9) {
                this.f10192k = "backward accelerate, decelerate";
                this.f10191j = 2;
                this.f10182a = f6;
                this.f10183b = fSqrt;
                this.f10184c = 0.0f;
                float f13 = (fSqrt - f6) / f8;
                this.f10185d = f13;
                this.f10186e = fSqrt / f8;
                this.f10188g = ((f6 + fSqrt) * f13) / 2.0f;
                this.f10189h = f7;
                this.f10190i = f7;
                return;
            }
            this.f10192k = "backward accelerate cruse decelerate";
            this.f10191j = 3;
            this.f10182a = f6;
            this.f10183b = f9;
            this.f10184c = f9;
            float f14 = (f9 - f6) / f8;
            this.f10185d = f14;
            float f15 = f9 / f8;
            this.f10187f = f15;
            float f16 = ((f6 + f9) * f14) / 2.0f;
            float f17 = (f15 * f9) / 2.0f;
            this.f10186e = ((f7 - f16) - f17) / f9;
            this.f10188g = f16;
            this.f10189h = f7 - f17;
            this.f10190i = f7;
            return;
        }
        if (f12 >= f7) {
            this.f10192k = "hard stop";
            this.f10191j = 1;
            this.f10182a = f6;
            this.f10183b = 0.0f;
            this.f10188g = f7;
            this.f10185d = (2.0f * f7) / f6;
            return;
        }
        float f18 = f7 - f12;
        float f19 = f18 / f6;
        if (f19 + f11 < f10) {
            this.f10192k = "cruse decelerate";
            this.f10191j = 2;
            this.f10182a = f6;
            this.f10183b = f6;
            this.f10184c = 0.0f;
            this.f10188g = f18;
            this.f10189h = f7;
            this.f10185d = f19;
            this.f10186e = f11;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f8 * f7) + ((f6 * f6) / 2.0f));
        float f20 = (fSqrt2 - f6) / f8;
        this.f10185d = f20;
        float f21 = fSqrt2 / f8;
        this.f10186e = f21;
        if (fSqrt2 < f9) {
            this.f10192k = "accelerate decelerate";
            this.f10191j = 2;
            this.f10182a = f6;
            this.f10183b = fSqrt2;
            this.f10184c = 0.0f;
            this.f10185d = f20;
            this.f10186e = f21;
            this.f10188g = ((f6 + fSqrt2) * f20) / 2.0f;
            this.f10189h = f7;
            return;
        }
        this.f10192k = "accelerate cruse decelerate";
        this.f10191j = 3;
        this.f10182a = f6;
        this.f10183b = f9;
        this.f10184c = f9;
        float f22 = (f9 - f6) / f8;
        this.f10185d = f22;
        float f23 = f9 / f8;
        this.f10187f = f23;
        float f24 = ((f6 + f9) * f22) / 2.0f;
        float f25 = (f23 * f9) / 2.0f;
        this.f10186e = ((f7 - f24) - f25) / f9;
        this.f10188g = f24;
        this.f10189h = f7 - f25;
        this.f10190i = f7;
    }

    @Override // c4.m
    public float a() {
        return this.f10193l ? -e(this.f10195n) : e(this.f10195n);
    }

    @Override // c4.m
    public boolean b() {
        return a() < 1.0E-5f && Math.abs(this.f10190i - this.f10195n) < 1.0E-5f;
    }

    public void d(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.f10196o = false;
        this.f10194m = f6;
        boolean z5 = f6 > f7;
        this.f10193l = z5;
        if (z5) {
            f(-f8, f6 - f7, f10, f11, f9);
        } else {
            f(f8, f7 - f6, f10, f11, f9);
        }
    }

    public float e(float f6) {
        float f7;
        float f8;
        float f9 = this.f10185d;
        if (f6 <= f9) {
            f7 = this.f10182a;
            f8 = this.f10183b;
        } else {
            int i6 = this.f10191j;
            if (i6 == 1) {
                return 0.0f;
            }
            f6 -= f9;
            f9 = this.f10186e;
            if (f6 >= f9) {
                if (i6 == 2) {
                    return this.f10189h;
                }
                float f10 = f6 - f9;
                float f11 = this.f10187f;
                if (f10 >= f11) {
                    return this.f10190i;
                }
                float f12 = this.f10184c;
                return f12 - ((f10 * f12) / f11);
            }
            f7 = this.f10183b;
            f8 = this.f10184c;
        }
        return f7 + (((f8 - f7) * f6) / f9);
    }

    @Override // c4.m
    public float getInterpolation(float f6) {
        float fC = c(f6);
        this.f10195n = f6;
        boolean z5 = this.f10193l;
        float f7 = this.f10194m;
        return z5 ? f7 - fC : f7 + fC;
    }
}
