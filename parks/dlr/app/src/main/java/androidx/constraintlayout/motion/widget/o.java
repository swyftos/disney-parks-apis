package androidx.constraintlayout.motion.widget;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class o implements Comparable<o> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static String[] f6669t = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c4.c f6670a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f6672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f6673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f6674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f6675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f6676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f6677h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f6680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f6681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f6682m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    m f6683n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f6684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f6685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f6686q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    double[] f6687r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    double[] f6688s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6671b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f6678i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f6679j = Float.NaN;

    public o() {
        int i6 = d.f6515f;
        this.f6680k = i6;
        this.f6681l = i6;
        this.f6682m = Float.NaN;
        this.f6683n = null;
        this.f6684o = new LinkedHashMap<>();
        this.f6685p = 0;
        this.f6687r = new double[18];
        this.f6688s = new double[18];
    }

    private boolean d(float f6, float f7) {
        if (Float.isNaN(f6) || Float.isNaN(f7)) {
            return Float.isNaN(f6) != Float.isNaN(f7);
        }
        return Math.abs(f6 - f7) > 1.0E-6f;
    }

    public void a(androidx.constraintlayout.widget.c.a aVar) {
        this.f6670a = c4.c.c(aVar.f6953d.f7018d);
        androidx.constraintlayout.widget.c.C0086c c0086c = aVar.f6953d;
        this.f6680k = c0086c.f7019e;
        this.f6681l = c0086c.f7016b;
        this.f6678i = c0086c.f7023i;
        this.f6671b = c0086c.f7020f;
        this.f6686q = c0086c.f7017c;
        this.f6679j = aVar.f6952c.f7033e;
        this.f6682m = aVar.f6954e.D;
        for (String str : aVar.f6956g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f6956g.get(str);
            if (aVar2 != null && aVar2.g()) {
                this.f6684o.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        return Float.compare(this.f6673d, oVar.f6673d);
    }

    void e(o oVar, boolean[] zArr, String[] strArr, boolean z5) {
        boolean zD = d(this.f6674e, oVar.f6674e);
        boolean zD2 = d(this.f6675f, oVar.f6675f);
        zArr[0] = zArr[0] | d(this.f6673d, oVar.f6673d);
        boolean z6 = zD | zD2 | z5;
        zArr[1] = zArr[1] | z6;
        zArr[2] = z6 | zArr[2];
        zArr[3] = zArr[3] | d(this.f6676g, oVar.f6676g);
        zArr[4] = d(this.f6677h, oVar.f6677h) | zArr[4];
    }

    void f(double[] dArr, int[] iArr) {
        float[] fArr = {this.f6673d, this.f6674e, this.f6675f, this.f6676g, this.f6677h, this.f6678i};
        int i6 = 0;
        for (int i7 : iArr) {
            if (i7 < 6) {
                dArr[i6] = fArr[i7];
                i6++;
            }
        }
    }

    void g(double d6, int[] iArr, double[] dArr, float[] fArr, int i6) {
        float f6 = this.f6674e;
        float fCos = this.f6675f;
        float f7 = this.f6676g;
        float f8 = this.f6677h;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f9 = (float) dArr[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f6 = f9;
            } else if (i8 == 2) {
                fCos = f9;
            } else if (i8 == 3) {
                f7 = f9;
            } else if (i8 == 4) {
                f8 = f9;
            }
        }
        m mVar = this.f6683n;
        if (mVar != null) {
            float[] fArr2 = new float[2];
            mVar.i(d6, fArr2, new float[2]);
            float f10 = fArr2[0];
            float f11 = fArr2[1];
            double d7 = f6;
            double d8 = fCos;
            float fSin = (float) ((((double) f10) + (Math.sin(d8) * d7)) - ((double) (f7 / 2.0f)));
            fCos = (float) ((((double) f11) - (d7 * Math.cos(d8))) - ((double) (f8 / 2.0f)));
            f6 = fSin;
        }
        fArr[i6] = f6 + (f7 / 2.0f) + 0.0f;
        fArr[i6 + 1] = fCos + (f8 / 2.0f) + 0.0f;
    }

    void h(double d6, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f6;
        float fSin = this.f6674e;
        float fCos = this.f6675f;
        float f7 = this.f6676g;
        float f8 = this.f6677h;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            float f13 = (float) dArr[i6];
            float f14 = (float) dArr2[i6];
            int i7 = iArr[i6];
            if (i7 == 1) {
                fSin = f13;
                f9 = f14;
            } else if (i7 == 2) {
                fCos = f13;
                f11 = f14;
            } else if (i7 == 3) {
                f7 = f13;
                f10 = f14;
            } else if (i7 == 4) {
                f8 = f13;
                f12 = f14;
            }
        }
        float f15 = (f10 / 2.0f) + f9;
        float fCos2 = (f12 / 2.0f) + f11;
        m mVar = this.f6683n;
        if (mVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            mVar.i(d6, fArr3, fArr4);
            float f16 = fArr3[0];
            float f17 = fArr3[1];
            float f18 = fArr4[0];
            float f19 = fArr4[1];
            double d7 = f16;
            f6 = 2.0f;
            double d8 = fSin;
            double d9 = fCos;
            fSin = (float) ((d7 + (Math.sin(d9) * d8)) - ((double) (f7 / 2.0f)));
            fCos = (float) ((((double) f17) - (Math.cos(d9) * d8)) - ((double) (f8 / 2.0f)));
            double d10 = f18;
            double d11 = f9;
            double d12 = f11;
            float fSin2 = (float) (d10 + (Math.sin(d9) * d11) + (Math.cos(d9) * d12));
            fCos2 = (float) ((((double) f19) - (d11 * Math.cos(d9))) + (Math.sin(d9) * d12));
            f15 = fSin2;
        } else {
            f6 = 2.0f;
        }
        fArr[0] = fSin + (f7 / f6) + 0.0f;
        fArr[1] = fCos + (f8 / f6) + 0.0f;
        fArr2[0] = f15;
        fArr2[1] = fCos2;
    }

    int i(String str, double[] dArr, int i6) {
        androidx.constraintlayout.widget.a aVar = this.f6684o.get(str);
        int i7 = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.h() == 1) {
            dArr[i6] = aVar.e();
            return 1;
        }
        int iH = aVar.h();
        float[] fArr = new float[iH];
        aVar.f(fArr);
        while (i7 < iH) {
            dArr[i6] = fArr[i7];
            i7++;
            i6++;
        }
        return iH;
    }

    int j(String str) {
        androidx.constraintlayout.widget.a aVar = this.f6684o.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.h();
    }

    void k(int[] iArr, double[] dArr, float[] fArr, int i6) {
        float f6 = this.f6674e;
        float fCos = this.f6675f;
        float f7 = this.f6676g;
        float f8 = this.f6677h;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f9 = (float) dArr[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f6 = f9;
            } else if (i8 == 2) {
                fCos = f9;
            } else if (i8 == 3) {
                f7 = f9;
            } else if (i8 == 4) {
                f8 = f9;
            }
        }
        m mVar = this.f6683n;
        if (mVar != null) {
            float fJ = mVar.j();
            float fK = this.f6683n.k();
            double d6 = f6;
            double d7 = fCos;
            float fSin = (float) ((((double) fJ) + (Math.sin(d7) * d6)) - ((double) (f7 / 2.0f)));
            fCos = (float) ((((double) fK) - (d6 * Math.cos(d7))) - ((double) (f8 / 2.0f)));
            f6 = fSin;
        }
        float f10 = f7 + f6;
        float f11 = f8 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i6] = f6 + 0.0f;
        fArr[i6 + 1] = fCos + 0.0f;
        fArr[i6 + 2] = f10 + 0.0f;
        fArr[i6 + 3] = fCos + 0.0f;
        fArr[i6 + 4] = f10 + 0.0f;
        fArr[i6 + 5] = f11 + 0.0f;
        fArr[i6 + 6] = f6 + 0.0f;
        fArr[i6 + 7] = f11 + 0.0f;
    }

    boolean l(String str) {
        return this.f6684o.containsKey(str);
    }

    void o(h hVar, o oVar, o oVar2) {
        float f6 = hVar.f6516a / 100.0f;
        this.f6672c = f6;
        this.f6671b = hVar.f6564j;
        float f7 = Float.isNaN(hVar.f6565k) ? f6 : hVar.f6565k;
        float f8 = Float.isNaN(hVar.f6566l) ? f6 : hVar.f6566l;
        float f9 = oVar2.f6676g;
        float f10 = oVar.f6676g;
        float f11 = oVar2.f6677h;
        float f12 = oVar.f6677h;
        this.f6673d = this.f6672c;
        float f13 = oVar.f6674e;
        float f14 = oVar.f6675f;
        float f15 = f6;
        float f16 = (oVar2.f6674e + (f9 / 2.0f)) - ((f10 / 2.0f) + f13);
        float f17 = (oVar2.f6675f + (f11 / 2.0f)) - (f14 + (f12 / 2.0f));
        float f18 = (f9 - f10) * f7;
        float f19 = f18 / 2.0f;
        this.f6674e = (int) ((f13 + (f16 * f15)) - f19);
        float f20 = (f11 - f12) * f8;
        float f21 = f20 / 2.0f;
        this.f6675f = (int) ((f14 + (f17 * f15)) - f21);
        this.f6676g = (int) (f10 + f18);
        this.f6677h = (int) (f12 + f20);
        float f22 = Float.isNaN(hVar.f6567m) ? f15 : hVar.f6567m;
        float f23 = Float.isNaN(hVar.f6570p) ? 0.0f : hVar.f6570p;
        if (!Float.isNaN(hVar.f6568n)) {
            f15 = hVar.f6568n;
        }
        float f24 = Float.isNaN(hVar.f6569o) ? 0.0f : hVar.f6569o;
        this.f6685p = 0;
        this.f6674e = (int) (((oVar.f6674e + (f22 * f16)) + (f24 * f17)) - f19);
        this.f6675f = (int) (((oVar.f6675f + (f16 * f23)) + (f17 * f15)) - f21);
        this.f6670a = c4.c.c(hVar.f6562h);
        this.f6680k = hVar.f6563i;
    }

    void p(h hVar, o oVar, o oVar2) {
        float f6 = hVar.f6516a / 100.0f;
        this.f6672c = f6;
        this.f6671b = hVar.f6564j;
        float f7 = Float.isNaN(hVar.f6565k) ? f6 : hVar.f6565k;
        float f8 = Float.isNaN(hVar.f6566l) ? f6 : hVar.f6566l;
        float f9 = oVar2.f6676g - oVar.f6676g;
        float f10 = oVar2.f6677h - oVar.f6677h;
        this.f6673d = this.f6672c;
        if (!Float.isNaN(hVar.f6567m)) {
            f6 = hVar.f6567m;
        }
        float f11 = oVar.f6674e;
        float f12 = oVar.f6676g;
        float f13 = oVar.f6675f;
        float f14 = oVar.f6677h;
        float f15 = f6;
        float f16 = (oVar2.f6674e + (oVar2.f6676g / 2.0f)) - ((f12 / 2.0f) + f11);
        float f17 = (oVar2.f6675f + (oVar2.f6677h / 2.0f)) - ((f14 / 2.0f) + f13);
        float f18 = f16 * f15;
        float f19 = f9 * f7;
        float f20 = f19 / 2.0f;
        this.f6674e = (int) ((f11 + f18) - f20);
        float f21 = f17 * f15;
        float f22 = f10 * f8;
        float f23 = f22 / 2.0f;
        this.f6675f = (int) ((f13 + f21) - f23);
        this.f6676g = (int) (f12 + f19);
        this.f6677h = (int) (f14 + f22);
        float f24 = Float.isNaN(hVar.f6568n) ? 0.0f : hVar.f6568n;
        this.f6685p = 1;
        float f25 = (int) ((oVar.f6674e + f18) - f20);
        float f26 = (int) ((oVar.f6675f + f21) - f23);
        this.f6674e = f25 + ((-f17) * f24);
        this.f6675f = f26 + (f16 * f24);
        this.f6681l = this.f6681l;
        this.f6670a = c4.c.c(hVar.f6562h);
        this.f6680k = hVar.f6563i;
    }

    void q(int i6, int i7, h hVar, o oVar, o oVar2) {
        float fMin;
        float f6;
        float f7 = hVar.f6516a / 100.0f;
        this.f6672c = f7;
        this.f6671b = hVar.f6564j;
        this.f6685p = hVar.f6571q;
        float f8 = Float.isNaN(hVar.f6565k) ? f7 : hVar.f6565k;
        float f9 = Float.isNaN(hVar.f6566l) ? f7 : hVar.f6566l;
        float f10 = oVar2.f6676g;
        float f11 = oVar.f6676g;
        float f12 = oVar2.f6677h;
        float f13 = oVar.f6677h;
        this.f6673d = this.f6672c;
        this.f6676g = (int) (f11 + ((f10 - f11) * f8));
        this.f6677h = (int) (f13 + ((f12 - f13) * f9));
        int i8 = hVar.f6571q;
        if (i8 == 1) {
            float f14 = Float.isNaN(hVar.f6567m) ? f7 : hVar.f6567m;
            float f15 = oVar2.f6674e;
            float f16 = oVar.f6674e;
            this.f6674e = (f14 * (f15 - f16)) + f16;
            if (!Float.isNaN(hVar.f6568n)) {
                f7 = hVar.f6568n;
            }
            float f17 = oVar2.f6675f;
            float f18 = oVar.f6675f;
            this.f6675f = (f7 * (f17 - f18)) + f18;
        } else if (i8 != 2) {
            float f19 = Float.isNaN(hVar.f6567m) ? f7 : hVar.f6567m;
            float f20 = oVar2.f6674e;
            float f21 = oVar.f6674e;
            this.f6674e = (f19 * (f20 - f21)) + f21;
            if (!Float.isNaN(hVar.f6568n)) {
                f7 = hVar.f6568n;
            }
            float f22 = oVar2.f6675f;
            float f23 = oVar.f6675f;
            this.f6675f = (f7 * (f22 - f23)) + f23;
        } else {
            if (Float.isNaN(hVar.f6567m)) {
                float f24 = oVar2.f6674e;
                float f25 = oVar.f6674e;
                fMin = ((f24 - f25) * f7) + f25;
            } else {
                fMin = Math.min(f9, f8) * hVar.f6567m;
            }
            this.f6674e = fMin;
            if (Float.isNaN(hVar.f6568n)) {
                float f26 = oVar2.f6675f;
                float f27 = oVar.f6675f;
                f6 = (f7 * (f26 - f27)) + f27;
            } else {
                f6 = hVar.f6568n;
            }
            this.f6675f = f6;
        }
        this.f6681l = oVar.f6681l;
        this.f6670a = c4.c.c(hVar.f6562h);
        this.f6680k = hVar.f6563i;
    }

    void r(int i6, int i7, h hVar, o oVar, o oVar2) {
        float f6 = hVar.f6516a / 100.0f;
        this.f6672c = f6;
        this.f6671b = hVar.f6564j;
        float f7 = Float.isNaN(hVar.f6565k) ? f6 : hVar.f6565k;
        float f8 = Float.isNaN(hVar.f6566l) ? f6 : hVar.f6566l;
        float f9 = oVar2.f6676g;
        float f10 = oVar.f6676g;
        float f11 = oVar2.f6677h;
        float f12 = oVar.f6677h;
        this.f6673d = this.f6672c;
        float f13 = oVar.f6674e;
        float f14 = oVar.f6675f;
        float f15 = oVar2.f6674e + (f9 / 2.0f);
        float f16 = oVar2.f6675f + (f11 / 2.0f);
        float f17 = (f9 - f10) * f7;
        this.f6674e = (int) ((f13 + ((f15 - ((f10 / 2.0f) + f13)) * f6)) - (f17 / 2.0f));
        float f18 = (f11 - f12) * f8;
        this.f6675f = (int) ((f14 + ((f16 - (f14 + (f12 / 2.0f))) * f6)) - (f18 / 2.0f));
        this.f6676g = (int) (f10 + f17);
        this.f6677h = (int) (f12 + f18);
        this.f6685p = 2;
        if (!Float.isNaN(hVar.f6567m)) {
            this.f6674e = (int) (hVar.f6567m * ((int) (i6 - this.f6676g)));
        }
        if (!Float.isNaN(hVar.f6568n)) {
            this.f6675f = (int) (hVar.f6568n * ((int) (i7 - this.f6677h)));
        }
        this.f6681l = this.f6681l;
        this.f6670a = c4.c.c(hVar.f6562h);
        this.f6680k = hVar.f6563i;
    }

    void s(float f6, float f7, float f8, float f9) {
        this.f6674e = f6;
        this.f6675f = f7;
        this.f6676g = f8;
        this.f6677h = f9;
    }

    void t(float f6, float f7, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            float f12 = (float) dArr[i6];
            double d6 = dArr2[i6];
            int i7 = iArr[i6];
            if (i7 == 1) {
                f8 = f12;
            } else if (i7 == 2) {
                f10 = f12;
            } else if (i7 == 3) {
                f9 = f12;
            } else if (i7 == 4) {
                f11 = f12;
            }
        }
        float f13 = f8 - ((0.0f * f9) / 2.0f);
        float f14 = f10 - ((0.0f * f11) / 2.0f);
        fArr[0] = (f13 * (1.0f - f6)) + (((f9 * 1.0f) + f13) * f6) + 0.0f;
        fArr[1] = (f14 * (1.0f - f7)) + (((f11 * 1.0f) + f14) * f7) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void u(float f6, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z5) {
        float f7;
        float f8 = this.f6674e;
        float f9 = this.f6675f;
        float f10 = this.f6676g;
        float f11 = this.f6677h;
        if (iArr.length != 0 && this.f6687r.length <= iArr[iArr.length - 1]) {
            int i6 = iArr[iArr.length - 1] + 1;
            this.f6687r = new double[i6];
            this.f6688s = new double[i6];
        }
        Arrays.fill(this.f6687r, Double.NaN);
        for (int i7 = 0; i7 < iArr.length; i7++) {
            double[] dArr4 = this.f6687r;
            int i8 = iArr[i7];
            dArr4[i8] = dArr[i7];
            this.f6688s[i8] = dArr2[i7];
        }
        float f12 = Float.NaN;
        int i9 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (true) {
            double[] dArr5 = this.f6687r;
            if (i9 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i9]) && (dArr3 == null || dArr3[i9] == 0.0d)) {
                f7 = f12;
            } else {
                double d6 = dArr3 != null ? dArr3[i9] : 0.0d;
                if (!Double.isNaN(this.f6687r[i9])) {
                    d6 = this.f6687r[i9] + d6;
                }
                f7 = f12;
                float f17 = (float) d6;
                float f18 = (float) this.f6688s[i9];
                if (i9 == 1) {
                    f12 = f7;
                    f8 = f17;
                    f13 = f18;
                } else if (i9 == 2) {
                    f12 = f7;
                    f9 = f17;
                    f14 = f18;
                } else if (i9 == 3) {
                    f12 = f7;
                    f10 = f17;
                    f15 = f18;
                } else if (i9 == 4) {
                    f12 = f7;
                    f11 = f17;
                    f16 = f18;
                } else if (i9 == 5) {
                    f12 = f17;
                }
                i9++;
            }
            f12 = f7;
            i9++;
        }
        float f19 = f12;
        m mVar = this.f6683n;
        if (mVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            mVar.i(f6, fArr, fArr2);
            float f20 = fArr[0];
            float f21 = fArr[1];
            float f22 = fArr2[0];
            float f23 = fArr2[1];
            double d7 = f8;
            double d8 = f9;
            float fSin = (float) ((((double) f20) + (Math.sin(d8) * d7)) - ((double) (f10 / 2.0f)));
            float fCos = (float) ((((double) f21) - (Math.cos(d8) * d7)) - ((double) (f11 / 2.0f)));
            double d9 = f22;
            double d10 = f13;
            double dSin = d9 + (Math.sin(d8) * d10);
            double dCos = Math.cos(d8) * d7;
            double d11 = f14;
            float f24 = (float) (dSin + (dCos * d11));
            float fCos2 = (float) ((((double) f23) - (d10 * Math.cos(d8))) + (Math.sin(d8) * d7 * d11));
            if (dArr2.length >= 2) {
                dArr2[0] = f24;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f19)) {
                view.setRotation((float) (((double) f19) + Math.toDegrees(Math.atan2(fCos2, f24))));
            }
            f8 = fSin;
            f9 = fCos;
        } else if (!Float.isNaN(f19)) {
            view.setRotation((float) (((double) 0.0f) + ((double) f19) + Math.toDegrees(Math.atan2(f14 + (f16 / 2.0f), f13 + (f15 / 2.0f)))));
        }
        if (view instanceof c) {
            ((c) view).a(f8, f9, f10 + f8, f11 + f9);
            return;
        }
        float f25 = f8 + 0.5f;
        int i10 = (int) f25;
        float f26 = f9 + 0.5f;
        int i11 = (int) f26;
        int i12 = (int) (f25 + f10);
        int i13 = (int) (f26 + f11);
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != view.getMeasuredWidth() || i15 != view.getMeasuredHeight() || z5) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
        }
        view.layout(i10, i11, i12, i13);
    }

    public void v(m mVar, o oVar) {
        double d6 = ((this.f6674e + (this.f6676g / 2.0f)) - oVar.f6674e) - (oVar.f6676g / 2.0f);
        double d7 = ((this.f6675f + (this.f6677h / 2.0f)) - oVar.f6675f) - (oVar.f6677h / 2.0f);
        this.f6683n = mVar;
        this.f6674e = (float) Math.hypot(d7, d6);
        if (Float.isNaN(this.f6682m)) {
            this.f6675f = (float) (Math.atan2(d7, d6) + 1.5707963267948966d);
        } else {
            this.f6675f = (float) Math.toRadians(this.f6682m);
        }
    }

    public o(int i6, int i7, h hVar, o oVar, o oVar2) {
        int i8 = d.f6515f;
        this.f6680k = i8;
        this.f6681l = i8;
        this.f6682m = Float.NaN;
        this.f6683n = null;
        this.f6684o = new LinkedHashMap<>();
        this.f6685p = 0;
        this.f6687r = new double[18];
        this.f6688s = new double[18];
        if (oVar.f6681l != d.f6515f) {
            q(i6, i7, hVar, oVar, oVar2);
            return;
        }
        int i9 = hVar.f6571q;
        if (i9 == 1) {
            p(hVar, oVar, oVar2);
        } else if (i9 != 2) {
            o(hVar, oVar, oVar2);
        } else {
            r(i6, i7, hVar, oVar, oVar2);
        }
    }
}
