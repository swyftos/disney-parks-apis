package l4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final m f18123k = k(b.f18092c, (float) ((((double) b.h(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f18124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f18125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f18126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f18127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f18128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f18129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f18130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f18131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f18132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f18133j;

    private m(float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr, float f12, float f13, float f14) {
        this.f18129f = f6;
        this.f18124a = f7;
        this.f18125b = f8;
        this.f18126c = f9;
        this.f18127d = f10;
        this.f18128e = f11;
        this.f18130g = fArr;
        this.f18131h = f12;
        this.f18132i = f13;
        this.f18133j = f14;
    }

    static m k(float[] fArr, float f6, float f7, float f8, boolean z5) {
        float[][] fArr2 = b.f18090a;
        float f9 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f10 = fArr3[0] * f9;
        float f11 = fArr[1];
        float f12 = f10 + (fArr3[1] * f11);
        float f13 = fArr[2];
        float f14 = f12 + (fArr3[2] * f13);
        float[] fArr4 = fArr2[1];
        float f15 = (fArr4[0] * f9) + (fArr4[1] * f11) + (fArr4[2] * f13);
        float[] fArr5 = fArr2[2];
        float f16 = (f9 * fArr5[0]) + (f11 * fArr5[1]) + (f13 * fArr5[2]);
        float f17 = (f8 / 10.0f) + 0.8f;
        float fD = ((double) f17) >= 0.9d ? b.d(0.59f, 0.69f, (f17 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f17 - 0.8f) * 10.0f);
        float fExp = z5 ? 1.0f : (1.0f - (((float) Math.exp(((-f6) - 42.0f) / 92.0f)) * 0.2777778f)) * f17;
        double d6 = fExp;
        if (d6 > 1.0d) {
            fExp = 1.0f;
        } else if (d6 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f14) * fExp) + 1.0f) - fExp, (((100.0f / f15) * fExp) + 1.0f) - fExp, (((100.0f / f16) * fExp) + 1.0f) - fExp};
        float f18 = 1.0f / ((5.0f * f6) + 1.0f);
        float f19 = f18 * f18 * f18 * f18;
        float f20 = 1.0f - f19;
        float fCbrt = (f19 * f6) + (0.1f * f20 * f20 * ((float) Math.cbrt(((double) f6) * 5.0d)));
        float fH = b.h(f7) / fArr[1];
        double d7 = fH;
        float fSqrt = ((float) Math.sqrt(d7)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d7, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f14)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f15)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f16)) / 100.0d, 0.42d)};
        float f21 = fArr7[0];
        float f22 = (f21 * 400.0f) / (f21 + 27.13f);
        float f23 = fArr7[1];
        float f24 = (f23 * 400.0f) / (f23 + 27.13f);
        float f25 = fArr7[2];
        float[] fArr8 = {f22, f24, (400.0f * f25) / (f25 + 27.13f)};
        return new m(fH, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fD, f17, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    float a() {
        return this.f18124a;
    }

    float b() {
        return this.f18127d;
    }

    float c() {
        return this.f18131h;
    }

    float d() {
        return this.f18132i;
    }

    float e() {
        return this.f18129f;
    }

    float f() {
        return this.f18125b;
    }

    float g() {
        return this.f18128e;
    }

    float h() {
        return this.f18126c;
    }

    float[] i() {
        return this.f18130g;
    }

    float j() {
        return this.f18133j;
    }
}
