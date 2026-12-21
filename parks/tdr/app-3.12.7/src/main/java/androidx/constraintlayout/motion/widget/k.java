package androidx.constraintlayout.motion.widget;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MotionPaths.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class k implements Comparable<k> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static String[] f17325s = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    V.b f17326a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f17328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f17329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f17330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f17332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f17333h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f17336k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f17337l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f17338m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    g f17339n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f17340o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f17341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    double[] f17342q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    double[] f17343r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f17327b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f17334i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f17335j = Float.NaN;

    public k() {
        int i10 = d.f17231a;
        this.f17336k = i10;
        this.f17337l = i10;
        this.f17338m = Float.NaN;
        this.f17339n = null;
        this.f17340o = new LinkedHashMap<>();
        this.f17341p = 0;
        this.f17342q = new double[18];
        this.f17343r = new double[18];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(k kVar) {
        return Float.compare(this.f17329d, kVar.f17329d);
    }

    void b(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        float fSin = this.f17330e;
        float fCos = this.f17331f;
        float f11 = this.f17332g;
        float f12 = this.f17333h;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f17 = (float) dArr[i10];
            float f18 = (float) dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fSin = f17;
                f13 = f18;
            } else if (i11 == 2) {
                fCos = f17;
                f15 = f18;
            } else if (i11 == 3) {
                f11 = f17;
                f14 = f18;
            } else if (i11 == 4) {
                f12 = f17;
                f16 = f18;
            }
        }
        float f19 = (f14 / 2.0f) + f13;
        float fCos2 = (f16 / 2.0f) + f15;
        g gVar = this.f17339n;
        if (gVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            gVar.b(d10, fArr3, fArr4);
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr4[0];
            float f23 = fArr4[1];
            double d11 = f20;
            f10 = 2.0f;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) f21) - (Math.cos(d13) * d12)) - ((double) (f12 / 2.0f)));
            double d14 = f22;
            double d15 = f13;
            double d16 = f15;
            float fSin2 = (float) (d14 + (Math.sin(d13) * d15) + (Math.cos(d13) * d16));
            fCos2 = (float) ((((double) f23) - (d15 * Math.cos(d13))) + (Math.sin(d13) * d16));
            f19 = fSin2;
        } else {
            f10 = 2.0f;
        }
        fArr[0] = fSin + (f11 / f10) + 0.0f;
        fArr[1] = fCos + (f12 / f10) + 0.0f;
        fArr2[0] = f19;
        fArr2[1] = fCos2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void g(float f10, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f11;
        float f12 = this.f17330e;
        float f13 = this.f17331f;
        float f14 = this.f17332g;
        float f15 = this.f17333h;
        if (iArr.length != 0 && this.f17342q.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.f17342q = new double[i10];
            this.f17343r = new double[i10];
        }
        Arrays.fill(this.f17342q, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.f17342q;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.f17343r[i12] = dArr2[i11];
        }
        float f16 = Float.NaN;
        int i13 = 0;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        while (true) {
            double[] dArr5 = this.f17342q;
            if (i13 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i13]) && (dArr3 == null || dArr3[i13] == 0.0d)) {
                f11 = f16;
            } else {
                double d10 = dArr3 != null ? dArr3[i13] : 0.0d;
                if (!Double.isNaN(this.f17342q[i13])) {
                    d10 = this.f17342q[i13] + d10;
                }
                f11 = f16;
                float f21 = (float) d10;
                float f22 = (float) this.f17343r[i13];
                if (i13 == 1) {
                    f16 = f11;
                    f12 = f21;
                    f17 = f22;
                } else if (i13 == 2) {
                    f16 = f11;
                    f13 = f21;
                    f18 = f22;
                } else if (i13 == 3) {
                    f16 = f11;
                    f14 = f21;
                    f19 = f22;
                } else if (i13 == 4) {
                    f16 = f11;
                    f15 = f21;
                    f20 = f22;
                } else if (i13 == 5) {
                    f16 = f21;
                }
                i13++;
            }
            f16 = f11;
            i13++;
        }
        float f23 = f16;
        g gVar = this.f17339n;
        if (gVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            gVar.b(f10, fArr, fArr2);
            float f24 = fArr[0];
            float f25 = fArr[1];
            float f26 = fArr2[0];
            float f27 = fArr2[1];
            double d11 = f12;
            double d12 = f13;
            float fSin = (float) ((((double) f24) + (Math.sin(d12) * d11)) - ((double) (f14 / 2.0f)));
            float fCos = (float) ((((double) f25) - (Math.cos(d12) * d11)) - ((double) (f15 / 2.0f)));
            double d13 = f26;
            double d14 = f17;
            double dSin = d13 + (Math.sin(d12) * d14);
            double dCos = Math.cos(d12) * d11;
            double d15 = f18;
            float f28 = (float) (dSin + (dCos * d15));
            float fCos2 = (float) ((((double) f27) - (d14 * Math.cos(d12))) + (Math.sin(d12) * d11 * d15));
            if (dArr2.length >= 2) {
                dArr2[0] = f28;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f23)) {
                view.setRotation((float) (((double) f23) + Math.toDegrees(Math.atan2(fCos2, f28))));
            }
            f12 = fSin;
            f13 = fCos;
        } else if (!Float.isNaN(f23)) {
            view.setRotation((float) (((double) 0.0f) + ((double) f23) + Math.toDegrees(Math.atan2(f18 + (f20 / 2.0f), f17 + (f19 / 2.0f)))));
        }
        if (view instanceof c) {
            ((c) view).a(f12, f13, f14 + f12, f15 + f13);
            return;
        }
        float f29 = f12 + 0.5f;
        int i14 = (int) f29;
        float f30 = f13 + 0.5f;
        int i15 = (int) f30;
        int i16 = (int) (f29 + f14);
        int i17 = (int) (f30 + f15);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (i18 != view.getMeasuredWidth() || i19 != view.getMeasuredHeight() || z10) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
        }
        view.layout(i14, i15, i16, i17);
    }
}
