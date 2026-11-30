package y3;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f23902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[][] f23903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[][] f23904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23905d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double[] f23906e;

    public g(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f23906e = new double[length2];
        int i6 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i6, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i7 = 0; i7 < length2; i7++) {
            int i8 = 0;
            while (i8 < i6) {
                int i9 = i8 + 1;
                double d7 = dArr[i9] - dArr[i8];
                double[] dArr5 = dArr3[i8];
                double d8 = (dArr2[i9][i7] - dArr2[i8][i7]) / d7;
                dArr5[i7] = d8;
                if (i8 == 0) {
                    dArr4[i8][i7] = d8;
                } else {
                    dArr4[i8][i7] = (dArr3[i8 - 1][i7] + d8) * 0.5d;
                }
                i8 = i9;
            }
            dArr4[i6][i7] = dArr3[length - 2][i7];
        }
        for (int i10 = 0; i10 < i6; i10++) {
            for (int i11 = 0; i11 < length2; i11++) {
                double d9 = dArr3[i10][i11];
                if (d9 == 0.0d) {
                    dArr4[i10][i11] = 0.0d;
                    dArr4[i10 + 1][i11] = 0.0d;
                } else {
                    double d10 = dArr4[i10][i11] / d9;
                    int i12 = i10 + 1;
                    double d11 = dArr4[i12][i11] / d9;
                    double dHypot = Math.hypot(d10, d11);
                    if (dHypot > 9.0d) {
                        double d12 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i10];
                        double[] dArr7 = dArr3[i10];
                        dArr6[i11] = d10 * d12 * dArr7[i11];
                        dArr4[i12][i11] = d12 * d11 * dArr7[i11];
                    }
                }
            }
        }
        this.f23902a = dArr;
        this.f23903b = dArr2;
        this.f23904c = dArr4;
    }

    public static g h(String str) {
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i6 = 0;
        while (iIndexOf2 != -1) {
            dArr[i6] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i6++;
        }
        dArr[i6] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        return i(Arrays.copyOf(dArr, i6 + 1));
    }

    private static g i(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d7 = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i6 = 0; i6 < dArr.length; i6++) {
            double d8 = dArr[i6];
            int i7 = i6 + length2;
            dArr2[i7][0] = d8;
            double d9 = ((double) i6) * d7;
            dArr3[i7] = d9;
            if (i6 > 0) {
                int i8 = (length2 * 2) + i6;
                dArr2[i8][0] = d8 + 1.0d;
                dArr3[i8] = d9 + 1.0d;
                int i9 = i6 - 1;
                dArr2[i9][0] = (d8 - 1.0d) - d7;
                dArr3[i9] = (d9 - 1.0d) - d7;
            }
        }
        return new g(dArr3, dArr2);
    }

    private static double j(double d7, double d8, double d9, double d10, double d11, double d12) {
        double d13 = d8 * d8;
        double d14 = d8 * 6.0d;
        double d15 = (((((-6.0d) * d13) * d10) + (d14 * d10)) + ((6.0d * d13) * d9)) - (d14 * d9);
        double d16 = 3.0d * d7;
        return ((((d15 + ((d16 * d12) * d13)) + ((d16 * d11) * d13)) - (((2.0d * d7) * d12) * d8)) - (((4.0d * d7) * d11) * d8)) + (d7 * d11);
    }

    private static double l(double d7, double d8, double d9, double d10, double d11, double d12) {
        double d13 = d8 * d8;
        double d14 = d13 * d8;
        double d15 = 3.0d * d13;
        double d16 = ((((((-2.0d) * d14) * d10) + (d15 * d10)) + ((d14 * 2.0d) * d9)) - (d15 * d9)) + d9;
        double d17 = d7 * d12;
        double d18 = d7 * d11;
        return ((((d16 + (d17 * d14)) + (d14 * d18)) - (d17 * d13)) - (((d7 * 2.0d) * d11) * d13)) + (d18 * d8);
    }

    @Override // y3.b
    public double c(double d7, int i6) {
        double d8;
        double d9;
        double dK;
        double[] dArr = this.f23902a;
        int length = dArr.length;
        int i7 = 0;
        if (this.f23905d) {
            double d10 = dArr[0];
            if (d7 <= d10) {
                d8 = this.f23903b[0][i6];
                d9 = d7 - d10;
                dK = k(d10, i6);
            } else {
                int i8 = length - 1;
                double d11 = dArr[i8];
                if (d7 >= d11) {
                    d8 = this.f23903b[i8][i6];
                    d9 = d7 - d11;
                    dK = k(d11, i6);
                }
            }
            return d8 + (d9 * dK);
        }
        if (d7 <= dArr[0]) {
            return this.f23903b[0][i6];
        }
        int i9 = length - 1;
        if (d7 >= dArr[i9]) {
            return this.f23903b[i9][i6];
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f23902a;
            double d12 = dArr2[i7];
            if (d7 == d12) {
                return this.f23903b[i7][i6];
            }
            int i10 = i7 + 1;
            double d13 = dArr2[i10];
            if (d7 < d13) {
                double d14 = d13 - d12;
                double d15 = (d7 - d12) / d14;
                double[][] dArr3 = this.f23903b;
                double d16 = dArr3[i7][i6];
                double d17 = dArr3[i10][i6];
                double[][] dArr4 = this.f23904c;
                return l(d14, d15, d16, d17, dArr4[i7][i6], dArr4[i10][i6]);
            }
            i7 = i10;
        }
        return 0.0d;
    }

    @Override // y3.b
    public void d(double d7, double[] dArr) {
        double[] dArr2 = this.f23902a;
        int length = dArr2.length;
        int i6 = 0;
        int length2 = this.f23903b[0].length;
        if (this.f23905d) {
            double d8 = dArr2[0];
            if (d7 <= d8) {
                f(d8, this.f23906e);
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.f23903b[0][i7] + ((d7 - this.f23902a[0]) * this.f23906e[i7]);
                }
                return;
            }
            int i8 = length - 1;
            double d9 = dArr2[i8];
            if (d7 >= d9) {
                f(d9, this.f23906e);
                while (i6 < length2) {
                    dArr[i6] = this.f23903b[i8][i6] + ((d7 - this.f23902a[i8]) * this.f23906e[i6]);
                    i6++;
                }
                return;
            }
        } else {
            if (d7 <= dArr2[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    dArr[i9] = this.f23903b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d7 >= dArr2[i10]) {
                while (i6 < length2) {
                    dArr[i6] = this.f23903b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d7 == this.f23902a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = this.f23903b[i11][i12];
                }
            }
            double[] dArr3 = this.f23902a;
            int i13 = i11 + 1;
            double d10 = dArr3[i13];
            if (d7 < d10) {
                double d11 = dArr3[i11];
                double d12 = d10 - d11;
                double d13 = (d7 - d11) / d12;
                while (i6 < length2) {
                    double[][] dArr4 = this.f23903b;
                    double d14 = dArr4[i11][i6];
                    double d15 = dArr4[i13][i6];
                    double[][] dArr5 = this.f23904c;
                    dArr[i6] = l(d12, d13, d14, d15, dArr5[i11][i6], dArr5[i13][i6]);
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    @Override // y3.b
    public void e(double d7, float[] fArr) {
        double[] dArr = this.f23902a;
        int length = dArr.length;
        int i6 = 0;
        int length2 = this.f23903b[0].length;
        if (this.f23905d) {
            double d8 = dArr[0];
            if (d7 <= d8) {
                f(d8, this.f23906e);
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) (this.f23903b[0][i7] + ((d7 - this.f23902a[0]) * this.f23906e[i7]));
                }
                return;
            }
            int i8 = length - 1;
            double d9 = dArr[i8];
            if (d7 >= d9) {
                f(d9, this.f23906e);
                while (i6 < length2) {
                    fArr[i6] = (float) (this.f23903b[i8][i6] + ((d7 - this.f23902a[i8]) * this.f23906e[i6]));
                    i6++;
                }
                return;
            }
        } else {
            if (d7 <= dArr[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    fArr[i9] = (float) this.f23903b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d7 >= dArr[i10]) {
                while (i6 < length2) {
                    fArr[i6] = (float) this.f23903b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d7 == this.f23902a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    fArr[i12] = (float) this.f23903b[i11][i12];
                }
            }
            double[] dArr2 = this.f23902a;
            int i13 = i11 + 1;
            double d10 = dArr2[i13];
            if (d7 < d10) {
                double d11 = dArr2[i11];
                double d12 = d10 - d11;
                double d13 = (d7 - d11) / d12;
                while (i6 < length2) {
                    double[][] dArr3 = this.f23903b;
                    double d14 = dArr3[i11][i6];
                    double d15 = dArr3[i13][i6];
                    double[][] dArr4 = this.f23904c;
                    fArr[i6] = (float) l(d12, d13, d14, d15, dArr4[i11][i6], dArr4[i13][i6]);
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    @Override // y3.b
    public void f(double d7, double[] dArr) {
        double[] dArr2 = this.f23902a;
        int length = dArr2.length;
        int length2 = this.f23903b[0].length;
        double d8 = dArr2[0];
        if (d7 > d8) {
            d8 = dArr2[length - 1];
            if (d7 < d8) {
                d8 = d7;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            double[] dArr3 = this.f23902a;
            int i7 = i6 + 1;
            double d9 = dArr3[i7];
            if (d8 <= d9) {
                double d10 = dArr3[i6];
                double d11 = d9 - d10;
                double d12 = (d8 - d10) / d11;
                for (int i8 = 0; i8 < length2; i8++) {
                    double[][] dArr4 = this.f23903b;
                    double d13 = dArr4[i6][i8];
                    double d14 = dArr4[i7][i8];
                    double[][] dArr5 = this.f23904c;
                    dArr[i8] = j(d11, d12, d13, d14, dArr5[i6][i8], dArr5[i7][i8]) / d11;
                }
                return;
            }
            i6 = i7;
        }
    }

    @Override // y3.b
    public double[] g() {
        return this.f23902a;
    }

    public double k(double d7, int i6) {
        double[] dArr = this.f23902a;
        int length = dArr.length;
        int i7 = 0;
        double d8 = dArr[0];
        if (d7 >= d8) {
            d8 = dArr[length - 1];
            if (d7 < d8) {
                d8 = d7;
            }
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f23902a;
            int i8 = i7 + 1;
            double d9 = dArr2[i8];
            if (d8 <= d9) {
                double d10 = dArr2[i7];
                double d11 = d9 - d10;
                double d12 = (d8 - d10) / d11;
                double[][] dArr3 = this.f23903b;
                double d13 = dArr3[i7][i6];
                double d14 = dArr3[i8][i6];
                double[][] dArr4 = this.f23904c;
                return j(d11, d12, d13, d14, dArr4[i7][i6], dArr4[i8][i6]) / d11;
            }
            i7 = i8;
        }
        return 0.0d;
    }
}
