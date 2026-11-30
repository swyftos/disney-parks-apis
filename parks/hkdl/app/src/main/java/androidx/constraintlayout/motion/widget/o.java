package androidx.constraintlayout.motion.widget;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class o implements Comparable<o> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static String[] f6589t = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    y3.c f6590a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f6592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f6593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f6594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f6595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f6596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f6597h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f6600k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f6601l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f6602m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    m f6603n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f6604o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f6605p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f6606q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    double[] f6607r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    double[] f6608s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6591b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f6598i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f6599j = Float.NaN;

    public o() {
        int i6 = d.f6435f;
        this.f6600k = i6;
        this.f6601l = i6;
        this.f6602m = Float.NaN;
        this.f6603n = null;
        this.f6604o = new LinkedHashMap<>();
        this.f6605p = 0;
        this.f6607r = new double[18];
        this.f6608s = new double[18];
    }

    private boolean d(float f6, float f7) {
        if (Float.isNaN(f6) || Float.isNaN(f7)) {
            return Float.isNaN(f6) != Float.isNaN(f7);
        }
        return Math.abs(f6 - f7) > 1.0E-6f;
    }

    public void b(androidx.constraintlayout.widget.c.a aVar) {
        this.f6590a = y3.c.c(aVar.f6848d.f6913d);
        androidx.constraintlayout.widget.c.C0090c c0090c = aVar.f6848d;
        this.f6600k = c0090c.f6914e;
        this.f6601l = c0090c.f6911b;
        this.f6598i = c0090c.f6918i;
        this.f6591b = c0090c.f6915f;
        this.f6606q = c0090c.f6912c;
        this.f6599j = aVar.f6847c.f6928e;
        this.f6602m = aVar.f6849e.D;
        for (String str : aVar.f6851g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f6851g.get(str);
            if (aVar2 != null && aVar2.g()) {
                this.f6604o.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        return Float.compare(this.f6593d, oVar.f6593d);
    }

    void e(o oVar, boolean[] zArr, String[] strArr, boolean z6) {
        boolean zD = d(this.f6594e, oVar.f6594e);
        boolean zD2 = d(this.f6595f, oVar.f6595f);
        zArr[0] = zArr[0] | d(this.f6593d, oVar.f6593d);
        boolean z7 = zD | zD2 | z6;
        zArr[1] = zArr[1] | z7;
        zArr[2] = z7 | zArr[2];
        zArr[3] = zArr[3] | d(this.f6596g, oVar.f6596g);
        zArr[4] = d(this.f6597h, oVar.f6597h) | zArr[4];
    }

    void f(double[] dArr, int[] iArr) {
        float[] fArr = {this.f6593d, this.f6594e, this.f6595f, this.f6596g, this.f6597h, this.f6598i};
        int i6 = 0;
        for (int i7 : iArr) {
            if (i7 < 6) {
                dArr[i6] = fArr[i7];
                i6++;
            }
        }
    }

    void g(double d7, int[] iArr, double[] dArr, float[] fArr, int i6) {
        float f6 = this.f6594e;
        float fCos = this.f6595f;
        float f7 = this.f6596g;
        float f8 = this.f6597h;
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
        m mVar = this.f6603n;
        if (mVar != null) {
            float[] fArr2 = new float[2];
            mVar.i(d7, fArr2, new float[2]);
            float f10 = fArr2[0];
            float f11 = fArr2[1];
            double d8 = f6;
            double d9 = fCos;
            float fSin = (float) ((((double) f10) + (Math.sin(d9) * d8)) - ((double) (f7 / 2.0f)));
            fCos = (float) ((((double) f11) - (d8 * Math.cos(d9))) - ((double) (f8 / 2.0f)));
            f6 = fSin;
        }
        fArr[i6] = f6 + (f7 / 2.0f) + 0.0f;
        fArr[i6 + 1] = fCos + (f8 / 2.0f) + 0.0f;
    }

    void h(double d7, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f6;
        float fSin = this.f6594e;
        float fCos = this.f6595f;
        float f7 = this.f6596g;
        float f8 = this.f6597h;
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
        m mVar = this.f6603n;
        if (mVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            mVar.i(d7, fArr3, fArr4);
            float f16 = fArr3[0];
            float f17 = fArr3[1];
            float f18 = fArr4[0];
            float f19 = fArr4[1];
            double d8 = f16;
            f6 = 2.0f;
            double d9 = fSin;
            double d10 = fCos;
            fSin = (float) ((d8 + (Math.sin(d10) * d9)) - ((double) (f7 / 2.0f)));
            fCos = (float) ((((double) f17) - (Math.cos(d10) * d9)) - ((double) (f8 / 2.0f)));
            double d11 = f18;
            double d12 = f9;
            double d13 = f11;
            float fSin2 = (float) (d11 + (Math.sin(d10) * d12) + (Math.cos(d10) * d13));
            fCos2 = (float) ((((double) f19) - (d12 * Math.cos(d10))) + (Math.sin(d10) * d13));
            f15 = fSin2;
        } else {
            f6 = 2.0f;
        }
        fArr[0] = fSin + (f7 / f6) + 0.0f;
        fArr[1] = fCos + (f8 / f6) + 0.0f;
        fArr2[0] = f15;
        fArr2[1] = fCos2;
    }

    int j(String str, double[] dArr, int i6) {
        androidx.constraintlayout.widget.a aVar = this.f6604o.get(str);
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

    int l(String str) {
        androidx.constraintlayout.widget.a aVar = this.f6604o.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.h();
    }

    void m(int[] iArr, double[] dArr, float[] fArr, int i6) {
        float f6 = this.f6594e;
        float fCos = this.f6595f;
        float f7 = this.f6596g;
        float f8 = this.f6597h;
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
        m mVar = this.f6603n;
        if (mVar != null) {
            float fJ = mVar.j();
            float fK = this.f6603n.k();
            double d7 = f6;
            double d8 = fCos;
            float fSin = (float) ((((double) fJ) + (Math.sin(d8) * d7)) - ((double) (f7 / 2.0f)));
            fCos = (float) ((((double) fK) - (d7 * Math.cos(d8))) - ((double) (f8 / 2.0f)));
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

    boolean n(String str) {
        return this.f6604o.containsKey(str);
    }

    void o(h hVar, o oVar, o oVar2) {
        float f6 = hVar.f6436a / 100.0f;
        this.f6592c = f6;
        this.f6591b = hVar.f6484j;
        float f7 = Float.isNaN(hVar.f6485k) ? f6 : hVar.f6485k;
        float f8 = Float.isNaN(hVar.f6486l) ? f6 : hVar.f6486l;
        float f9 = oVar2.f6596g;
        float f10 = oVar.f6596g;
        float f11 = oVar2.f6597h;
        float f12 = oVar.f6597h;
        this.f6593d = this.f6592c;
        float f13 = oVar.f6594e;
        float f14 = oVar.f6595f;
        float f15 = f6;
        float f16 = (oVar2.f6594e + (f9 / 2.0f)) - ((f10 / 2.0f) + f13);
        float f17 = (oVar2.f6595f + (f11 / 2.0f)) - (f14 + (f12 / 2.0f));
        float f18 = (f9 - f10) * f7;
        float f19 = f18 / 2.0f;
        this.f6594e = (int) ((f13 + (f16 * f15)) - f19);
        float f20 = (f11 - f12) * f8;
        float f21 = f20 / 2.0f;
        this.f6595f = (int) ((f14 + (f17 * f15)) - f21);
        this.f6596g = (int) (f10 + f18);
        this.f6597h = (int) (f12 + f20);
        float f22 = Float.isNaN(hVar.f6487m) ? f15 : hVar.f6487m;
        float f23 = Float.isNaN(hVar.f6490p) ? 0.0f : hVar.f6490p;
        if (!Float.isNaN(hVar.f6488n)) {
            f15 = hVar.f6488n;
        }
        float f24 = Float.isNaN(hVar.f6489o) ? 0.0f : hVar.f6489o;
        this.f6605p = 0;
        this.f6594e = (int) (((oVar.f6594e + (f22 * f16)) + (f24 * f17)) - f19);
        this.f6595f = (int) (((oVar.f6595f + (f16 * f23)) + (f17 * f15)) - f21);
        this.f6590a = y3.c.c(hVar.f6482h);
        this.f6600k = hVar.f6483i;
    }

    void p(h hVar, o oVar, o oVar2) {
        float f6 = hVar.f6436a / 100.0f;
        this.f6592c = f6;
        this.f6591b = hVar.f6484j;
        float f7 = Float.isNaN(hVar.f6485k) ? f6 : hVar.f6485k;
        float f8 = Float.isNaN(hVar.f6486l) ? f6 : hVar.f6486l;
        float f9 = oVar2.f6596g - oVar.f6596g;
        float f10 = oVar2.f6597h - oVar.f6597h;
        this.f6593d = this.f6592c;
        if (!Float.isNaN(hVar.f6487m)) {
            f6 = hVar.f6487m;
        }
        float f11 = oVar.f6594e;
        float f12 = oVar.f6596g;
        float f13 = oVar.f6595f;
        float f14 = oVar.f6597h;
        float f15 = f6;
        float f16 = (oVar2.f6594e + (oVar2.f6596g / 2.0f)) - ((f12 / 2.0f) + f11);
        float f17 = (oVar2.f6595f + (oVar2.f6597h / 2.0f)) - ((f14 / 2.0f) + f13);
        float f18 = f16 * f15;
        float f19 = f9 * f7;
        float f20 = f19 / 2.0f;
        this.f6594e = (int) ((f11 + f18) - f20);
        float f21 = f17 * f15;
        float f22 = f10 * f8;
        float f23 = f22 / 2.0f;
        this.f6595f = (int) ((f13 + f21) - f23);
        this.f6596g = (int) (f12 + f19);
        this.f6597h = (int) (f14 + f22);
        float f24 = Float.isNaN(hVar.f6488n) ? 0.0f : hVar.f6488n;
        this.f6605p = 1;
        float f25 = (int) ((oVar.f6594e + f18) - f20);
        float f26 = (int) ((oVar.f6595f + f21) - f23);
        this.f6594e = f25 + ((-f17) * f24);
        this.f6595f = f26 + (f16 * f24);
        this.f6601l = this.f6601l;
        this.f6590a = y3.c.c(hVar.f6482h);
        this.f6600k = hVar.f6483i;
    }

    void q(int i6, int i7, h hVar, o oVar, o oVar2) {
        float fMin;
        float f6;
        float f7 = hVar.f6436a / 100.0f;
        this.f6592c = f7;
        this.f6591b = hVar.f6484j;
        this.f6605p = hVar.f6491q;
        float f8 = Float.isNaN(hVar.f6485k) ? f7 : hVar.f6485k;
        float f9 = Float.isNaN(hVar.f6486l) ? f7 : hVar.f6486l;
        float f10 = oVar2.f6596g;
        float f11 = oVar.f6596g;
        float f12 = oVar2.f6597h;
        float f13 = oVar.f6597h;
        this.f6593d = this.f6592c;
        this.f6596g = (int) (f11 + ((f10 - f11) * f8));
        this.f6597h = (int) (f13 + ((f12 - f13) * f9));
        int i8 = hVar.f6491q;
        if (i8 == 1) {
            float f14 = Float.isNaN(hVar.f6487m) ? f7 : hVar.f6487m;
            float f15 = oVar2.f6594e;
            float f16 = oVar.f6594e;
            this.f6594e = (f14 * (f15 - f16)) + f16;
            if (!Float.isNaN(hVar.f6488n)) {
                f7 = hVar.f6488n;
            }
            float f17 = oVar2.f6595f;
            float f18 = oVar.f6595f;
            this.f6595f = (f7 * (f17 - f18)) + f18;
        } else if (i8 != 2) {
            float f19 = Float.isNaN(hVar.f6487m) ? f7 : hVar.f6487m;
            float f20 = oVar2.f6594e;
            float f21 = oVar.f6594e;
            this.f6594e = (f19 * (f20 - f21)) + f21;
            if (!Float.isNaN(hVar.f6488n)) {
                f7 = hVar.f6488n;
            }
            float f22 = oVar2.f6595f;
            float f23 = oVar.f6595f;
            this.f6595f = (f7 * (f22 - f23)) + f23;
        } else {
            if (Float.isNaN(hVar.f6487m)) {
                float f24 = oVar2.f6594e;
                float f25 = oVar.f6594e;
                fMin = ((f24 - f25) * f7) + f25;
            } else {
                fMin = Math.min(f9, f8) * hVar.f6487m;
            }
            this.f6594e = fMin;
            if (Float.isNaN(hVar.f6488n)) {
                float f26 = oVar2.f6595f;
                float f27 = oVar.f6595f;
                f6 = (f7 * (f26 - f27)) + f27;
            } else {
                f6 = hVar.f6488n;
            }
            this.f6595f = f6;
        }
        this.f6601l = oVar.f6601l;
        this.f6590a = y3.c.c(hVar.f6482h);
        this.f6600k = hVar.f6483i;
    }

    void r(int i6, int i7, h hVar, o oVar, o oVar2) {
        float f6 = hVar.f6436a / 100.0f;
        this.f6592c = f6;
        this.f6591b = hVar.f6484j;
        float f7 = Float.isNaN(hVar.f6485k) ? f6 : hVar.f6485k;
        float f8 = Float.isNaN(hVar.f6486l) ? f6 : hVar.f6486l;
        float f9 = oVar2.f6596g;
        float f10 = oVar.f6596g;
        float f11 = oVar2.f6597h;
        float f12 = oVar.f6597h;
        this.f6593d = this.f6592c;
        float f13 = oVar.f6594e;
        float f14 = oVar.f6595f;
        float f15 = oVar2.f6594e + (f9 / 2.0f);
        float f16 = oVar2.f6595f + (f11 / 2.0f);
        float f17 = (f9 - f10) * f7;
        this.f6594e = (int) ((f13 + ((f15 - ((f10 / 2.0f) + f13)) * f6)) - (f17 / 2.0f));
        float f18 = (f11 - f12) * f8;
        this.f6595f = (int) ((f14 + ((f16 - (f14 + (f12 / 2.0f))) * f6)) - (f18 / 2.0f));
        this.f6596g = (int) (f10 + f17);
        this.f6597h = (int) (f12 + f18);
        this.f6605p = 2;
        if (!Float.isNaN(hVar.f6487m)) {
            this.f6594e = (int) (hVar.f6487m * ((int) (i6 - this.f6596g)));
        }
        if (!Float.isNaN(hVar.f6488n)) {
            this.f6595f = (int) (hVar.f6488n * ((int) (i7 - this.f6597h)));
        }
        this.f6601l = this.f6601l;
        this.f6590a = y3.c.c(hVar.f6482h);
        this.f6600k = hVar.f6483i;
    }

    void s(float f6, float f7, float f8, float f9) {
        this.f6594e = f6;
        this.f6595f = f7;
        this.f6596g = f8;
        this.f6597h = f9;
    }

    void t(float f6, float f7, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            float f12 = (float) dArr[i6];
            double d7 = dArr2[i6];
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
    void u(float f6, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z6) {
        float f7;
        float f8 = this.f6594e;
        float f9 = this.f6595f;
        float f10 = this.f6596g;
        float f11 = this.f6597h;
        if (iArr.length != 0 && this.f6607r.length <= iArr[iArr.length - 1]) {
            int i6 = iArr[iArr.length - 1] + 1;
            this.f6607r = new double[i6];
            this.f6608s = new double[i6];
        }
        Arrays.fill(this.f6607r, Double.NaN);
        for (int i7 = 0; i7 < iArr.length; i7++) {
            double[] dArr4 = this.f6607r;
            int i8 = iArr[i7];
            dArr4[i8] = dArr[i7];
            this.f6608s[i8] = dArr2[i7];
        }
        float f12 = Float.NaN;
        int i9 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (true) {
            double[] dArr5 = this.f6607r;
            if (i9 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i9]) && (dArr3 == null || dArr3[i9] == 0.0d)) {
                f7 = f12;
            } else {
                double d7 = dArr3 != null ? dArr3[i9] : 0.0d;
                if (!Double.isNaN(this.f6607r[i9])) {
                    d7 = this.f6607r[i9] + d7;
                }
                f7 = f12;
                float f17 = (float) d7;
                float f18 = (float) this.f6608s[i9];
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
        m mVar = this.f6603n;
        if (mVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            mVar.i(f6, fArr, fArr2);
            float f20 = fArr[0];
            float f21 = fArr[1];
            float f22 = fArr2[0];
            float f23 = fArr2[1];
            double d8 = f8;
            double d9 = f9;
            float fSin = (float) ((((double) f20) + (Math.sin(d9) * d8)) - ((double) (f10 / 2.0f)));
            float fCos = (float) ((((double) f21) - (Math.cos(d9) * d8)) - ((double) (f11 / 2.0f)));
            double d10 = f22;
            double d11 = f13;
            double dSin = d10 + (Math.sin(d9) * d11);
            double dCos = Math.cos(d9) * d8;
            double d12 = f14;
            float f24 = (float) (dSin + (dCos * d12));
            float fCos2 = (float) ((((double) f23) - (d11 * Math.cos(d9))) + (Math.sin(d9) * d8 * d12));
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
        if (i14 != view.getMeasuredWidth() || i15 != view.getMeasuredHeight() || z6) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
        }
        view.layout(i10, i11, i12, i13);
    }

    public void v(m mVar, o oVar) {
        double d7 = ((this.f6594e + (this.f6596g / 2.0f)) - oVar.f6594e) - (oVar.f6596g / 2.0f);
        double d8 = ((this.f6595f + (this.f6597h / 2.0f)) - oVar.f6595f) - (oVar.f6597h / 2.0f);
        this.f6603n = mVar;
        this.f6594e = (float) Math.hypot(d8, d7);
        if (Float.isNaN(this.f6602m)) {
            this.f6595f = (float) (Math.atan2(d8, d7) + 1.5707963267948966d);
        } else {
            this.f6595f = (float) Math.toRadians(this.f6602m);
        }
    }

    public o(int i6, int i7, h hVar, o oVar, o oVar2) {
        int i8 = d.f6435f;
        this.f6600k = i8;
        this.f6601l = i8;
        this.f6602m = Float.NaN;
        this.f6603n = null;
        this.f6604o = new LinkedHashMap<>();
        this.f6605p = 0;
        this.f6607r = new double[18];
        this.f6608s = new double[18];
        if (oVar.f6601l != d.f6435f) {
            q(i6, i7, hVar, oVar, oVar2);
            return;
        }
        int i9 = hVar.f6491q;
        if (i9 == 1) {
            p(hVar, oVar, oVar2);
        } else if (i9 != 2) {
            o(hVar, oVar, oVar2);
        } else {
            r(i6, i7, hVar, oVar, oVar2);
        }
    }
}
