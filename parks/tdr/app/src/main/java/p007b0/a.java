package p007b0;

import p012c0.e;

/* JADX INFO: compiled from: CamColor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f13096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f13097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f13098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f13099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f13100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f13101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f13102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f13103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f13104i;

    a(float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.f13096a = f5;
        this.f13097b = f6;
        this.f13098c = f7;
        this.f13099d = f8;
        this.f13100e = f9;
        this.f13101f = f10;
        this.f13102g = f11;
        this.f13103h = f12;
        this.f13104i = f13;
    }

    private static a b(float f5, float f6, float f7) {
        float f8 = 100.0f;
        float f9 = 1000.0f;
        float f10 = 0.0f;
        a aVar = null;
        float f11 = 1000.0f;
        while (Math.abs(f10 - f8) > 0.01f) {
            float f12 = ((f8 - f10) / 2.0f) + f10;
            int iP = e(f12, f6, f5).p();
            float fB = b.b(iP);
            float fAbs = Math.abs(f7 - fB);
            if (fAbs < 0.2f) {
                a aVarC = c(iP);
                float fA = aVarC.a(e(aVarC.k(), aVarC.i(), f5));
                if (fA <= 1.0f) {
                    aVar = aVarC;
                    f9 = fAbs;
                    f11 = fA;
                }
            }
            if (f9 == 0.0f && f11 == 0.0f) {
                return aVar;
            }
            if (fB < f7) {
                f10 = f12;
            } else {
                f8 = f12;
            }
        }
        return aVar;
    }

    static a c(int i5) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        d(i5, j.f13134k, fArr, fArr2);
        return new a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    static void d(int i5, j jVar, float[] fArr, float[] fArr2) {
        b.f(i5, fArr2);
        float[][] fArr3 = b.f13105a;
        float f5 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f6 = fArr4[0] * f5;
        float f7 = fArr2[1];
        float f8 = f6 + (fArr4[1] * f7);
        float f9 = fArr2[2];
        float f10 = f8 + (fArr4[2] * f9);
        float[] fArr5 = fArr3[1];
        float f11 = (fArr5[0] * f5) + (fArr5[1] * f7) + (fArr5[2] * f9);
        float[] fArr6 = fArr3[2];
        float f12 = (f5 * fArr6[0]) + (f7 * fArr6[1]) + (f9 * fArr6[2]);
        float f13 = jVar.i()[0] * f10;
        float f14 = jVar.i()[1] * f11;
        float f15 = jVar.i()[2] * f12;
        float fPow = (float) Math.pow(((double) (jVar.c() * Math.abs(f13))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (jVar.c() * Math.abs(f14))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (jVar.c() * Math.abs(f15))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f13) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f14) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f15) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d5 = fSignum3;
        float f16 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d5)) / 11.0f;
        float f17 = ((float) (((double) (fSignum + fSignum2)) - (d5 * 2.0d))) / 9.0f;
        float f18 = fSignum2 * 20.0f;
        float f19 = (((fSignum * 20.0f) + f18) + (21.0f * fSignum3)) / 20.0f;
        float f20 = (((fSignum * 40.0f) + f18) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f17, f16)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f21 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f20 * jVar.f()) / jVar.a(), jVar.b() * jVar.j())) * 100.0f;
        float fB = (4.0f / jVar.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (jVar.a() + 4.0f) * jVar.d();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, jVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * jVar.g()) * jVar.h()) * ((float) Math.sqrt((f16 * f16) + (f17 * f17)))) / (f19 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fD = jVar.d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * jVar.b()) / (jVar.a() + 4.0f))) * 50.0f;
        float f22 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD) + 1.0f)) * 43.85965f;
        double d6 = f21;
        float fCos = ((float) Math.cos(d6)) * fLog;
        float fSin = fLog * ((float) Math.sin(d6));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fB;
            fArr[2] = fD;
            fArr[3] = fSqrt2;
            fArr[4] = f22;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    private static a e(float f5, float f6, float f7) {
        return f(f5, f6, f7, j.f13134k);
    }

    private static a f(float f5, float f6, float f7, j jVar) {
        double d5 = ((double) f5) / 100.0d;
        float fB = (4.0f / jVar.b()) * ((float) Math.sqrt(d5)) * (jVar.a() + 4.0f) * jVar.d();
        float fD = jVar.d() * f6;
        float fSqrt = ((float) Math.sqrt(((f6 / ((float) Math.sqrt(d5))) * jVar.b()) / (jVar.a() + 4.0f))) * 50.0f;
        float f8 = (1.7f * f5) / ((0.007f * f5) + 1.0f);
        float fLog = ((float) Math.log((((double) fD) * 0.0228d) + 1.0d)) * 43.85965f;
        double d6 = (3.1415927f * f7) / 180.0f;
        return new a(f7, f6, f5, fB, fD, fSqrt, f8, ((float) Math.cos(d6)) * fLog, fLog * ((float) Math.sin(d6)));
    }

    public static int m(float f5, float f6, float f7) {
        return n(f5, f6, f7, j.f13134k);
    }

    static int n(float f5, float f6, float f7, j jVar) {
        if (f6 < 1.0d || Math.round(f7) <= 0.0d || Math.round(f7) >= 100.0d) {
            return b.a(f7);
        }
        float fMin = f5 < 0.0f ? 0.0f : Math.min(360.0f, f5);
        a aVar = null;
        boolean z4 = true;
        float f8 = 0.0f;
        float f9 = f6;
        while (Math.abs(f8 - f6) >= 0.4f) {
            a aVarB = b(fMin, f9, f7);
            if (!z4) {
                if (aVarB == null) {
                    f6 = f9;
                } else {
                    f8 = f9;
                    aVar = aVarB;
                }
                f9 = ((f6 - f8) / 2.0f) + f8;
            } else {
                if (aVarB != null) {
                    return aVarB.o(jVar);
                }
                f9 = ((f6 - f8) / 2.0f) + f8;
                z4 = false;
            }
        }
        return aVar == null ? b.a(f7) : aVar.o(jVar);
    }

    float a(a aVar) {
        float fL = l() - aVar.l();
        float fG = g() - aVar.g();
        float fH = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((fL * fL) + (fG * fG) + (fH * fH)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f13103h;
    }

    float h() {
        return this.f13104i;
    }

    float i() {
        return this.f13097b;
    }

    float j() {
        return this.f13096a;
    }

    float k() {
        return this.f13098c;
    }

    float l() {
        return this.f13102g;
    }

    int o(j jVar) {
        float fPow = (float) Math.pow(((double) ((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(((double) k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, jVar.e()), 0.73d), 1.1111111111111112d);
        double dJ = (j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dJ) + 3.8d)) * 0.25f;
        float fA = jVar.a() * ((float) Math.pow(((double) k()) / 100.0d, (1.0d / ((double) jVar.b())) / ((double) jVar.j())));
        float fG = fCos * 3846.1538f * jVar.g() * jVar.h();
        float f5 = fA / jVar.f();
        float fSin = (float) Math.sin(dJ);
        float fCos2 = (float) Math.cos(dJ);
        float f6 = (((0.305f + f5) * 23.0f) * fPow) / (((fG * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f7 = fCos2 * f6;
        float f8 = f6 * fSin;
        float f9 = f5 * 460.0f;
        float f10 = (((451.0f * f7) + f9) + (288.0f * f8)) / 1403.0f;
        float f11 = ((f9 - (891.0f * f7)) - (261.0f * f8)) / 1403.0f;
        float f12 = ((f9 - (f7 * 220.0f)) - (f8 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f10) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f10)) * 27.13d) / (400.0d - ((double) Math.abs(f10)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f11) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f11)) * 27.13d) / (400.0d - ((double) Math.abs(f11)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f12) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12)))), 2.380952380952381d));
        float f13 = fSignum / jVar.i()[0];
        float f14 = fSignum2 / jVar.i()[1];
        float f15 = fSignum3 / jVar.i()[2];
        float[][] fArr = b.f13106b;
        float[] fArr2 = fArr[0];
        float f16 = (fArr2[0] * f13) + (fArr2[1] * f14) + (fArr2[2] * f15);
        float[] fArr3 = fArr[1];
        float f17 = (fArr3[0] * f13) + (fArr3[1] * f14) + (fArr3[2] * f15);
        float[] fArr4 = fArr[2];
        return e.b(f16, f17, (f13 * fArr4[0]) + (f14 * fArr4[1]) + (f15 * fArr4[2]));
    }

    int p() {
        return o(j.f13134k);
    }
}
