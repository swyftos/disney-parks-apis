package p007b0;

/* JADX INFO: compiled from: ViewingConditions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final j f13134k = k(b.f13107c, (float) ((((double) b.h(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f13135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f13136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f13137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f13138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f13139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f13140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f13141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f13142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f13143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f13144j;

    private j(float f5, float f6, float f7, float f8, float f9, float f10, float[] fArr, float f11, float f12, float f13) {
        this.f13140f = f5;
        this.f13135a = f6;
        this.f13136b = f7;
        this.f13137c = f8;
        this.f13138d = f9;
        this.f13139e = f10;
        this.f13141g = fArr;
        this.f13142h = f11;
        this.f13143i = f12;
        this.f13144j = f13;
    }

    static j k(float[] fArr, float f5, float f6, float f7, boolean z4) {
        float[][] fArr2 = b.f13105a;
        float f8 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f9 = fArr3[0] * f8;
        float f10 = fArr[1];
        float f11 = f9 + (fArr3[1] * f10);
        float f12 = fArr[2];
        float f13 = f11 + (fArr3[2] * f12);
        float[] fArr4 = fArr2[1];
        float f14 = (fArr4[0] * f8) + (fArr4[1] * f10) + (fArr4[2] * f12);
        float[] fArr5 = fArr2[2];
        float f15 = (f8 * fArr5[0]) + (f10 * fArr5[1]) + (f12 * fArr5[2]);
        float f16 = (f7 / 10.0f) + 0.8f;
        float fD = ((double) f16) >= 0.9d ? b.d(0.59f, 0.69f, (f16 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f16 - 0.8f) * 10.0f);
        float fExp = z4 ? 1.0f : (1.0f - (((float) Math.exp(((-f5) - 42.0f) / 92.0f)) * 0.2777778f)) * f16;
        double d5 = fExp;
        if (d5 > 1.0d) {
            fExp = 1.0f;
        } else if (d5 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f13) * fExp) + 1.0f) - fExp, (((100.0f / f14) * fExp) + 1.0f) - fExp, (((100.0f / f15) * fExp) + 1.0f) - fExp};
        float f17 = 1.0f / ((5.0f * f5) + 1.0f);
        float f18 = f17 * f17 * f17 * f17;
        float f19 = 1.0f - f18;
        float fCbrt = (f18 * f5) + (0.1f * f19 * f19 * ((float) Math.cbrt(((double) f5) * 5.0d)));
        float fH = b.h(f6) / fArr[1];
        double d6 = fH;
        float fSqrt = ((float) Math.sqrt(d6)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d6, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f13)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f14)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f15)) / 100.0d, 0.42d)};
        float f20 = fArr7[0];
        float f21 = (f20 * 400.0f) / (f20 + 27.13f);
        float f22 = fArr7[1];
        float f23 = (f22 * 400.0f) / (f22 + 27.13f);
        float f24 = fArr7[2];
        float[] fArr8 = {f21, f23, (400.0f * f24) / (f24 + 27.13f)};
        return new j(fH, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fD, f16, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    float a() {
        return this.f13135a;
    }

    float b() {
        return this.f13138d;
    }

    float c() {
        return this.f13142h;
    }

    float d() {
        return this.f13143i;
    }

    float e() {
        return this.f13140f;
    }

    float f() {
        return this.f13136b;
    }

    float g() {
        return this.f13139e;
    }

    float h() {
        return this.f13137c;
    }

    float[] i() {
        return this.f13141g;
    }

    float j() {
        return this.f13144j;
    }
}
