package y3;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double[] f23909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f23910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f23911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f23912f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float[] f23907a = new float[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double[] f23908b = new double[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    double f23913g = 6.283185307179586d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23914h = false;

    public void a(double d7, float f6) {
        int length = this.f23907a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f23908b, d7);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f23908b = Arrays.copyOf(this.f23908b, length);
        this.f23907a = Arrays.copyOf(this.f23907a, length);
        this.f23909c = new double[length];
        double[] dArr = this.f23908b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f23908b[iBinarySearch] = d7;
        this.f23907a[iBinarySearch] = f6;
        this.f23914h = false;
    }

    double b(double d7) {
        if (d7 < 0.0d) {
            d7 = 0.0d;
        } else if (d7 > 1.0d) {
            d7 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f23908b, d7);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i6 = -iBinarySearch;
        int i7 = i6 - 1;
        float[] fArr = this.f23907a;
        float f6 = fArr[i7];
        int i8 = i6 - 2;
        float f7 = fArr[i8];
        double[] dArr = this.f23908b;
        double d8 = dArr[i7];
        double d9 = dArr[i8];
        double d10 = ((double) (f6 - f7)) / (d8 - d9);
        return this.f23909c[i8] + ((((double) f7) - (d10 * d9)) * (d7 - d9)) + ((d10 * ((d7 * d7) - (d9 * d9))) / 2.0d);
    }

    public double c(double d7, double d8) {
        double dB = b(d7) + d8;
        switch (this.f23912f) {
            case 1:
                return Math.signum(0.5d - (dB % 1.0d));
            case 2:
                return 1.0d - Math.abs((((dB * 4.0d) + 1.0d) % 4.0d) - 2.0d);
            case 3:
                return (((dB * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                return 1.0d - (((dB * 2.0d) + 1.0d) % 2.0d);
            case 5:
                return Math.cos(this.f23913g * (d8 + dB));
            case 6:
                double dAbs = 1.0d - Math.abs(((dB * 4.0d) % 4.0d) - 2.0d);
                return 1.0d - (dAbs * dAbs);
            case 7:
                return this.f23911e.c(dB % 1.0d, 0);
            default:
                return Math.sin(this.f23913g * dB);
        }
    }

    public void d() {
        double d7 = 0.0d;
        int i6 = 0;
        while (true) {
            float[] fArr = this.f23907a;
            if (i6 >= fArr.length) {
                break;
            }
            d7 += (double) fArr[i6];
            i6++;
        }
        double d8 = 0.0d;
        int i7 = 1;
        while (true) {
            float[] fArr2 = this.f23907a;
            if (i7 >= fArr2.length) {
                break;
            }
            int i8 = i7 - 1;
            float f6 = (fArr2[i8] + fArr2[i7]) / 2.0f;
            double[] dArr = this.f23908b;
            d8 += (dArr[i7] - dArr[i8]) * ((double) f6);
            i7++;
        }
        int i9 = 0;
        while (true) {
            float[] fArr3 = this.f23907a;
            if (i9 >= fArr3.length) {
                break;
            }
            fArr3[i9] = (float) (((double) fArr3[i9]) * (d7 / d8));
            i9++;
        }
        this.f23909c[0] = 0.0d;
        int i10 = 1;
        while (true) {
            float[] fArr4 = this.f23907a;
            if (i10 >= fArr4.length) {
                this.f23914h = true;
                return;
            }
            int i11 = i10 - 1;
            float f7 = (fArr4[i11] + fArr4[i10]) / 2.0f;
            double[] dArr2 = this.f23908b;
            double d9 = dArr2[i10] - dArr2[i11];
            double[] dArr3 = this.f23909c;
            dArr3[i10] = dArr3[i11] + (d9 * ((double) f7));
            i10++;
        }
    }

    public void e(int i6, String str) {
        this.f23912f = i6;
        this.f23910d = str;
        if (str != null) {
            this.f23911e = g.h(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f23908b) + " period=" + Arrays.toString(this.f23907a);
    }
}
