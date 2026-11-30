package c4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double[] f10388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f10389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f10390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f10391f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float[] f10386a = new float[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double[] f10387b = new double[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    double f10392g = 6.283185307179586d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10393h = false;

    public void a(double d6, float f6) {
        int length = this.f10386a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f10387b, d6);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f10387b = Arrays.copyOf(this.f10387b, length);
        this.f10386a = Arrays.copyOf(this.f10386a, length);
        this.f10388c = new double[length];
        double[] dArr = this.f10387b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f10387b[iBinarySearch] = d6;
        this.f10386a[iBinarySearch] = f6;
        this.f10393h = false;
    }

    double b(double d6) {
        if (d6 < 0.0d) {
            d6 = 0.0d;
        } else if (d6 > 1.0d) {
            d6 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f10387b, d6);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i6 = -iBinarySearch;
        int i7 = i6 - 1;
        float[] fArr = this.f10386a;
        float f6 = fArr[i7];
        int i8 = i6 - 2;
        float f7 = fArr[i8];
        double[] dArr = this.f10387b;
        double d7 = dArr[i7];
        double d8 = dArr[i8];
        double d9 = ((double) (f6 - f7)) / (d7 - d8);
        return this.f10388c[i8] + ((((double) f7) - (d9 * d8)) * (d6 - d8)) + ((d9 * ((d6 * d6) - (d8 * d8))) / 2.0d);
    }

    public double c(double d6, double d7) {
        double dB = b(d6) + d7;
        switch (this.f10391f) {
            case 1:
                return Math.signum(0.5d - (dB % 1.0d));
            case 2:
                return 1.0d - Math.abs((((dB * 4.0d) + 1.0d) % 4.0d) - 2.0d);
            case 3:
                return (((dB * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                return 1.0d - (((dB * 2.0d) + 1.0d) % 2.0d);
            case 5:
                return Math.cos(this.f10392g * (d7 + dB));
            case 6:
                double dAbs = 1.0d - Math.abs(((dB * 4.0d) % 4.0d) - 2.0d);
                return 1.0d - (dAbs * dAbs);
            case 7:
                return this.f10390e.c(dB % 1.0d, 0);
            default:
                return Math.sin(this.f10392g * dB);
        }
    }

    public void d() {
        double d6 = 0.0d;
        int i6 = 0;
        while (true) {
            float[] fArr = this.f10386a;
            if (i6 >= fArr.length) {
                break;
            }
            d6 += (double) fArr[i6];
            i6++;
        }
        double d7 = 0.0d;
        int i7 = 1;
        while (true) {
            float[] fArr2 = this.f10386a;
            if (i7 >= fArr2.length) {
                break;
            }
            int i8 = i7 - 1;
            float f6 = (fArr2[i8] + fArr2[i7]) / 2.0f;
            double[] dArr = this.f10387b;
            d7 += (dArr[i7] - dArr[i8]) * ((double) f6);
            i7++;
        }
        int i9 = 0;
        while (true) {
            float[] fArr3 = this.f10386a;
            if (i9 >= fArr3.length) {
                break;
            }
            fArr3[i9] = (float) (((double) fArr3[i9]) * (d6 / d7));
            i9++;
        }
        this.f10388c[0] = 0.0d;
        int i10 = 1;
        while (true) {
            float[] fArr4 = this.f10386a;
            if (i10 >= fArr4.length) {
                this.f10393h = true;
                return;
            }
            int i11 = i10 - 1;
            float f7 = (fArr4[i11] + fArr4[i10]) / 2.0f;
            double[] dArr2 = this.f10387b;
            double d8 = dArr2[i10] - dArr2[i11];
            double[] dArr3 = this.f10388c;
            dArr3[i10] = dArr3[i11] + (d8 * ((double) f7));
            i10++;
        }
    }

    public void e(int i6, String str) {
        this.f10391f = i6;
        this.f10389d = str;
        if (str != null) {
            this.f10390e = g.h(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f10387b) + " period=" + Arrays.toString(this.f10386a);
    }
}
