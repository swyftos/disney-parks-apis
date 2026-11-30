package h4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f16649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f16650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f16651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f16652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f16653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f16654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f16655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f16656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f16657i;

    a(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f16649a = f6;
        this.f16650b = f7;
        this.f16651c = f8;
        this.f16652d = f9;
        this.f16653e = f10;
        this.f16654f = f11;
        this.f16655g = f12;
        this.f16656h = f13;
        this.f16657i = f14;
    }

    private static a b(float f6, float f7, float f8) {
        float f9 = 100.0f;
        float f10 = 1000.0f;
        float f11 = 0.0f;
        a aVar = null;
        float f12 = 1000.0f;
        while (Math.abs(f11 - f9) > 0.01f) {
            float f13 = ((f9 - f11) / 2.0f) + f11;
            int iP = e(f13, f7, f6).p();
            float fB = b.b(iP);
            float fAbs = Math.abs(f8 - fB);
            if (fAbs < 0.2f) {
                a aVarC = c(iP);
                float fA = aVarC.a(e(aVarC.k(), aVarC.i(), f6));
                if (fA <= 1.0f) {
                    aVar = aVarC;
                    f10 = fAbs;
                    f12 = fA;
                }
            }
            if (f10 == 0.0f && f12 == 0.0f) {
                return aVar;
            }
            if (fB < f8) {
                f11 = f13;
            } else {
                f9 = f13;
            }
        }
        return aVar;
    }

    static a c(int i6) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        d(i6, m.f16691k, fArr, fArr2);
        return new a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    static void d(int i6, m mVar, float[] fArr, float[] fArr2) {
        b.f(i6, fArr2);
        float[][] fArr3 = b.f16658a;
        float f6 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f7 = fArr4[0] * f6;
        float f8 = fArr2[1];
        float f9 = f7 + (fArr4[1] * f8);
        float f10 = fArr2[2];
        float f11 = f9 + (fArr4[2] * f10);
        float[] fArr5 = fArr3[1];
        float f12 = (fArr5[0] * f6) + (fArr5[1] * f8) + (fArr5[2] * f10);
        float[] fArr6 = fArr3[2];
        float f13 = (f6 * fArr6[0]) + (f8 * fArr6[1]) + (f10 * fArr6[2]);
        float f14 = mVar.i()[0] * f11;
        float f15 = mVar.i()[1] * f12;
        float f16 = mVar.i()[2] * f13;
        float fPow = (float) Math.pow(((double) (mVar.c() * Math.abs(f14))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (mVar.c() * Math.abs(f15))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (mVar.c() * Math.abs(f16))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f14) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f15) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f16) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d7 = fSignum3;
        float f17 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d7)) / 11.0f;
        float f18 = ((float) (((double) (fSignum + fSignum2)) - (d7 * 2.0d))) / 9.0f;
        float f19 = fSignum2 * 20.0f;
        float f20 = (((fSignum * 20.0f) + f19) + (21.0f * fSignum3)) / 20.0f;
        float f21 = (((fSignum * 40.0f) + f19) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f18, f17)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f22 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f21 * mVar.f()) / mVar.a(), mVar.b() * mVar.j())) * 100.0f;
        float fB = (4.0f / mVar.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (mVar.a() + 4.0f) * mVar.d();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, mVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * mVar.g()) * mVar.h()) * ((float) Math.sqrt((f17 * f17) + (f18 * f18)))) / (f20 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fD = mVar.d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * mVar.b()) / (mVar.a() + 4.0f))) * 50.0f;
        float f23 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD) + 1.0f)) * 43.85965f;
        double d8 = f22;
        float fCos = ((float) Math.cos(d8)) * fLog;
        float fSin = fLog * ((float) Math.sin(d8));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fB;
            fArr[2] = fD;
            fArr[3] = fSqrt2;
            fArr[4] = f23;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    private static a e(float f6, float f7, float f8) {
        return f(f6, f7, f8, m.f16691k);
    }

    private static a f(float f6, float f7, float f8, m mVar) {
        double d7 = ((double) f6) / 100.0d;
        float fB = (4.0f / mVar.b()) * ((float) Math.sqrt(d7)) * (mVar.a() + 4.0f) * mVar.d();
        float fD = mVar.d() * f7;
        float fSqrt = ((float) Math.sqrt(((f7 / ((float) Math.sqrt(d7))) * mVar.b()) / (mVar.a() + 4.0f))) * 50.0f;
        float f9 = (1.7f * f6) / ((0.007f * f6) + 1.0f);
        float fLog = ((float) Math.log((((double) fD) * 0.0228d) + 1.0d)) * 43.85965f;
        double d8 = (3.1415927f * f8) / 180.0f;
        return new a(f8, f7, f6, fB, fD, fSqrt, f9, ((float) Math.cos(d8)) * fLog, fLog * ((float) Math.sin(d8)));
    }

    public static int m(float f6, float f7, float f8) {
        return n(f6, f7, f8, m.f16691k);
    }

    static int n(float f6, float f7, float f8, m mVar) {
        if (f7 < 1.0d || Math.round(f8) <= 0.0d || Math.round(f8) >= 100.0d) {
            return b.a(f8);
        }
        float fMin = f6 < 0.0f ? 0.0f : Math.min(360.0f, f6);
        a aVar = null;
        boolean z6 = true;
        float f9 = 0.0f;
        float f10 = f7;
        while (Math.abs(f9 - f7) >= 0.4f) {
            a aVarB = b(fMin, f10, f8);
            if (!z6) {
                if (aVarB == null) {
                    f7 = f10;
                } else {
                    f9 = f10;
                    aVar = aVarB;
                }
                f10 = ((f7 - f9) / 2.0f) + f9;
            } else {
                if (aVarB != null) {
                    return aVarB.o(mVar);
                }
                f10 = ((f7 - f9) / 2.0f) + f9;
                z6 = false;
            }
        }
        return aVar == null ? b.a(f8) : aVar.o(mVar);
    }

    float a(a aVar) {
        float fL = l() - aVar.l();
        float fG = g() - aVar.g();
        float fH = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((fL * fL) + (fG * fG) + (fH * fH)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f16656h;
    }

    float h() {
        return this.f16657i;
    }

    float i() {
        return this.f16650b;
    }

    float j() {
        return this.f16649a;
    }

    float k() {
        return this.f16651c;
    }

    float l() {
        return this.f16655g;
    }

    int o(m mVar) {
        float fPow = (float) Math.pow(((double) ((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(((double) k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, mVar.e()), 0.73d), 1.1111111111111112d);
        double dJ = (j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dJ) + 3.8d)) * 0.25f;
        float fA = mVar.a() * ((float) Math.pow(((double) k()) / 100.0d, (1.0d / ((double) mVar.b())) / ((double) mVar.j())));
        float fG = fCos * 3846.1538f * mVar.g() * mVar.h();
        float f6 = fA / mVar.f();
        float fSin = (float) Math.sin(dJ);
        float fCos2 = (float) Math.cos(dJ);
        float f7 = (((0.305f + f6) * 23.0f) * fPow) / (((fG * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f8 = fCos2 * f7;
        float f9 = f7 * fSin;
        float f10 = f6 * 460.0f;
        float f11 = (((451.0f * f8) + f10) + (288.0f * f9)) / 1403.0f;
        float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
        float f13 = ((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f11) * (100.0f / mVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f11)) * 27.13d) / (400.0d - ((double) Math.abs(f11)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f12) * (100.0f / mVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f13) * (100.0f / mVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13)))), 2.380952380952381d));
        float f14 = fSignum / mVar.i()[0];
        float f15 = fSignum2 / mVar.i()[1];
        float f16 = fSignum3 / mVar.i()[2];
        float[][] fArr = b.f16659b;
        float[] fArr2 = fArr[0];
        float f17 = (fArr2[0] * f14) + (fArr2[1] * f15) + (fArr2[2] * f16);
        float[] fArr3 = fArr[1];
        float f18 = (fArr3[0] * f14) + (fArr3[1] * f15) + (fArr3[2] * f16);
        float[] fArr4 = fArr[2];
        return i4.d.b(f17, f18, (f14 * fArr4[0]) + (f15 * fArr4[1]) + (f16 * fArr4[2]));
    }

    int p() {
        return o(m.f16691k);
    }
}
