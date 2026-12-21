package p001a0;

/* JADX INFO: compiled from: ViewingConditions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final j f14355k = k(b.f14328c, (float) ((((double) b.h(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f14356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f14357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f14358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f14359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f14360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f14361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f14362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f14363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f14364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f14365j;

    private j(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f14361f = f10;
        this.f14356a = f11;
        this.f14357b = f12;
        this.f14358c = f13;
        this.f14359d = f14;
        this.f14360e = f15;
        this.f14362g = fArr;
        this.f14363h = f16;
        this.f14364i = f17;
        this.f14365j = f18;
    }

    static j k(float[] fArr, float f10, float f11, float f12, boolean z10) {
        float[][] fArr2 = b.f14326a;
        float f13 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f14 = fArr3[0] * f13;
        float f15 = fArr[1];
        float f16 = f14 + (fArr3[1] * f15);
        float f17 = fArr[2];
        float f18 = f16 + (fArr3[2] * f17);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[0] * f13) + (fArr4[1] * f15) + (fArr4[2] * f17);
        float[] fArr5 = fArr2[2];
        float f20 = (f13 * fArr5[0]) + (f15 * fArr5[1]) + (f17 * fArr5[2]);
        float f21 = (f12 / 10.0f) + 0.8f;
        float fD = ((double) f21) >= 0.9d ? b.d(0.59f, 0.69f, (f21 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f21 - 0.8f) * 10.0f);
        float fExp = z10 ? 1.0f : (1.0f - (((float) Math.exp(((-f10) - 42.0f) / 92.0f)) * 0.2777778f)) * f21;
        double d10 = fExp;
        if (d10 > 1.0d) {
            fExp = 1.0f;
        } else if (d10 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f18) * fExp) + 1.0f) - fExp, (((100.0f / f19) * fExp) + 1.0f) - fExp, (((100.0f / f20) * fExp) + 1.0f) - fExp};
        float f22 = 1.0f / ((5.0f * f10) + 1.0f);
        float f23 = f22 * f22 * f22 * f22;
        float f24 = 1.0f - f23;
        float fCbrt = (f23 * f10) + (0.1f * f24 * f24 * ((float) Math.cbrt(((double) f10) * 5.0d)));
        float fH = b.h(f11) / fArr[1];
        double d11 = fH;
        float fSqrt = ((float) Math.sqrt(d11)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d11, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f18)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f19)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f20)) / 100.0d, 0.42d)};
        float f25 = fArr7[0];
        float f26 = (f25 * 400.0f) / (f25 + 27.13f);
        float f27 = fArr7[1];
        float f28 = (f27 * 400.0f) / (f27 + 27.13f);
        float f29 = fArr7[2];
        float[] fArr8 = {f26, f28, (400.0f * f29) / (f29 + 27.13f)};
        return new j(fH, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fD, f21, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    float a() {
        return this.f14356a;
    }

    float b() {
        return this.f14359d;
    }

    float c() {
        return this.f14363h;
    }

    float d() {
        return this.f14364i;
    }

    float e() {
        return this.f14361f;
    }

    float f() {
        return this.f14357b;
    }

    float g() {
        return this.f14360e;
    }

    float h() {
        return this.f14358c;
    }

    float[] i() {
        return this.f14362g;
    }

    float j() {
        return this.f14365j;
    }
}
