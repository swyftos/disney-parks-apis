package androidx.constraintlayout.motion.widget;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MotionPaths.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class k implements Comparable<k> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static String[] f7973s = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    V.b f7974a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f7976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f7977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f7978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f7979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f7980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f7981h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f7984k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f7985l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f7986m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    g f7987n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f7988o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f7989p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    double[] f7990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    double[] f7991r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7975b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f7982i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f7983j = Float.NaN;

    public k() {
        int i5 = d.f7879a;
        this.f7984k = i5;
        this.f7985l = i5;
        this.f7986m = Float.NaN;
        this.f7987n = null;
        this.f7988o = new LinkedHashMap<>();
        this.f7989p = 0;
        this.f7990q = new double[18];
        this.f7991r = new double[18];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(k kVar) {
        return Float.compare(this.f7977d, kVar.f7977d);
    }

    void b(double d5, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f5;
        float fSin = this.f7978e;
        float fCos = this.f7979f;
        float f6 = this.f7980g;
        float f7 = this.f7981h;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i5 = 0; i5 < iArr.length; i5++) {
            float f12 = (float) dArr[i5];
            float f13 = (float) dArr2[i5];
            int i6 = iArr[i5];
            if (i6 == 1) {
                fSin = f12;
                f8 = f13;
            } else if (i6 == 2) {
                fCos = f12;
                f10 = f13;
            } else if (i6 == 3) {
                f6 = f12;
                f9 = f13;
            } else if (i6 == 4) {
                f7 = f12;
                f11 = f13;
            }
        }
        float f14 = (f9 / 2.0f) + f8;
        float fCos2 = (f11 / 2.0f) + f10;
        g gVar = this.f7987n;
        if (gVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            gVar.b(d5, fArr3, fArr4);
            float f15 = fArr3[0];
            float f16 = fArr3[1];
            float f17 = fArr4[0];
            float f18 = fArr4[1];
            double d6 = f15;
            f5 = 2.0f;
            double d7 = fSin;
            double d8 = fCos;
            fSin = (float) ((d6 + (Math.sin(d8) * d7)) - ((double) (f6 / 2.0f)));
            fCos = (float) ((((double) f16) - (Math.cos(d8) * d7)) - ((double) (f7 / 2.0f)));
            double d9 = f17;
            double d10 = f8;
            double d11 = f10;
            float fSin2 = (float) (d9 + (Math.sin(d8) * d10) + (Math.cos(d8) * d11));
            fCos2 = (float) ((((double) f18) - (d10 * Math.cos(d8))) + (Math.sin(d8) * d11));
            f14 = fSin2;
        } else {
            f5 = 2.0f;
        }
        fArr[0] = fSin + (f6 / f5) + 0.0f;
        fArr[1] = fCos + (f7 / f5) + 0.0f;
        fArr2[0] = f14;
        fArr2[1] = fCos2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void g(float f5, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z4) {
        float f6;
        float f7 = this.f7978e;
        float f8 = this.f7979f;
        float f9 = this.f7980g;
        float f10 = this.f7981h;
        if (iArr.length != 0 && this.f7990q.length <= iArr[iArr.length - 1]) {
            int i5 = iArr[iArr.length - 1] + 1;
            this.f7990q = new double[i5];
            this.f7991r = new double[i5];
        }
        Arrays.fill(this.f7990q, Double.NaN);
        for (int i6 = 0; i6 < iArr.length; i6++) {
            double[] dArr4 = this.f7990q;
            int i7 = iArr[i6];
            dArr4[i7] = dArr[i6];
            this.f7991r[i7] = dArr2[i6];
        }
        float f11 = Float.NaN;
        int i8 = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (true) {
            double[] dArr5 = this.f7990q;
            if (i8 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i8]) && (dArr3 == null || dArr3[i8] == 0.0d)) {
                f6 = f11;
            } else {
                double d5 = dArr3 != null ? dArr3[i8] : 0.0d;
                if (!Double.isNaN(this.f7990q[i8])) {
                    d5 = this.f7990q[i8] + d5;
                }
                f6 = f11;
                float f16 = (float) d5;
                float f17 = (float) this.f7991r[i8];
                if (i8 == 1) {
                    f11 = f6;
                    f7 = f16;
                    f12 = f17;
                } else if (i8 == 2) {
                    f11 = f6;
                    f8 = f16;
                    f13 = f17;
                } else if (i8 == 3) {
                    f11 = f6;
                    f9 = f16;
                    f14 = f17;
                } else if (i8 == 4) {
                    f11 = f6;
                    f10 = f16;
                    f15 = f17;
                } else if (i8 == 5) {
                    f11 = f16;
                }
                i8++;
            }
            f11 = f6;
            i8++;
        }
        float f18 = f11;
        g gVar = this.f7987n;
        if (gVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            gVar.b(f5, fArr, fArr2);
            float f19 = fArr[0];
            float f20 = fArr[1];
            float f21 = fArr2[0];
            float f22 = fArr2[1];
            double d6 = f7;
            double d7 = f8;
            float fSin = (float) ((((double) f19) + (Math.sin(d7) * d6)) - ((double) (f9 / 2.0f)));
            float fCos = (float) ((((double) f20) - (Math.cos(d7) * d6)) - ((double) (f10 / 2.0f)));
            double d8 = f21;
            double d9 = f12;
            double dSin = d8 + (Math.sin(d7) * d9);
            double dCos = Math.cos(d7) * d6;
            double d10 = f13;
            float f23 = (float) (dSin + (dCos * d10));
            float fCos2 = (float) ((((double) f22) - (d9 * Math.cos(d7))) + (Math.sin(d7) * d6 * d10));
            if (dArr2.length >= 2) {
                dArr2[0] = f23;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f18)) {
                view.setRotation((float) (((double) f18) + Math.toDegrees(Math.atan2(fCos2, f23))));
            }
            f7 = fSin;
            f8 = fCos;
        } else if (!Float.isNaN(f18)) {
            view.setRotation((float) (((double) 0.0f) + ((double) f18) + Math.toDegrees(Math.atan2(f13 + (f15 / 2.0f), f12 + (f14 / 2.0f)))));
        }
        if (view instanceof c) {
            ((c) view).a(f7, f8, f9 + f7, f10 + f8);
            return;
        }
        float f24 = f7 + 0.5f;
        int i9 = (int) f24;
        float f25 = f8 + 0.5f;
        int i10 = (int) f25;
        int i11 = (int) (f24 + f9);
        int i12 = (int) (f25 + f10);
        int i13 = i11 - i9;
        int i14 = i12 - i10;
        if (i13 != view.getMeasuredWidth() || i14 != view.getMeasuredHeight() || z4) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i13, 1073741824), View.MeasureSpec.makeMeasureSpec(i14, 1073741824));
        }
        view.layout(i9, i10, i11, i12);
    }
}
