package y3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f23897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[][] f23898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f23899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23900d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double[] f23901e;

    public f(double[] dArr, double[][] dArr2) {
        this.f23899c = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f23901e = new double[length2];
        this.f23897a = dArr;
        this.f23898b = dArr2;
        if (length2 <= 2) {
            return;
        }
        int i6 = 0;
        double d7 = 0.0d;
        while (true) {
            double d8 = d7;
            if (i6 >= dArr.length) {
                this.f23899c = 0.0d;
                return;
            }
            double d9 = dArr2[i6][0];
            if (i6 > 0) {
                Math.hypot(d9 - d7, d9 - d8);
            }
            i6++;
            d7 = d9;
        }
    }

    @Override // y3.b
    public double c(double d7, int i6) {
        double[] dArr = this.f23897a;
        int length = dArr.length;
        int i7 = 0;
        if (this.f23900d) {
            double d8 = dArr[0];
            if (d7 <= d8) {
                return this.f23898b[0][i6] + ((d7 - d8) * h(d8, i6));
            }
            int i8 = length - 1;
            double d9 = dArr[i8];
            if (d7 >= d9) {
                return this.f23898b[i8][i6] + ((d7 - d9) * h(d9, i6));
            }
        } else {
            if (d7 <= dArr[0]) {
                return this.f23898b[0][i6];
            }
            int i9 = length - 1;
            if (d7 >= dArr[i9]) {
                return this.f23898b[i9][i6];
            }
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f23897a;
            double d10 = dArr2[i7];
            if (d7 == d10) {
                return this.f23898b[i7][i6];
            }
            int i10 = i7 + 1;
            double d11 = dArr2[i10];
            if (d7 < d11) {
                double d12 = (d7 - d10) / (d11 - d10);
                double[][] dArr3 = this.f23898b;
                return (dArr3[i7][i6] * (1.0d - d12)) + (dArr3[i10][i6] * d12);
            }
            i7 = i10;
        }
        return 0.0d;
    }

    @Override // y3.b
    public void d(double d7, double[] dArr) {
        double[] dArr2 = this.f23897a;
        int length = dArr2.length;
        int i6 = 0;
        int length2 = this.f23898b[0].length;
        if (this.f23900d) {
            double d8 = dArr2[0];
            if (d7 <= d8) {
                f(d8, this.f23901e);
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.f23898b[0][i7] + ((d7 - this.f23897a[0]) * this.f23901e[i7]);
                }
                return;
            }
            int i8 = length - 1;
            double d9 = dArr2[i8];
            if (d7 >= d9) {
                f(d9, this.f23901e);
                while (i6 < length2) {
                    dArr[i6] = this.f23898b[i8][i6] + ((d7 - this.f23897a[i8]) * this.f23901e[i6]);
                    i6++;
                }
                return;
            }
        } else {
            if (d7 <= dArr2[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    dArr[i9] = this.f23898b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d7 >= dArr2[i10]) {
                while (i6 < length2) {
                    dArr[i6] = this.f23898b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d7 == this.f23897a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = this.f23898b[i11][i12];
                }
            }
            double[] dArr3 = this.f23897a;
            int i13 = i11 + 1;
            double d10 = dArr3[i13];
            if (d7 < d10) {
                double d11 = dArr3[i11];
                double d12 = (d7 - d11) / (d10 - d11);
                while (i6 < length2) {
                    double[][] dArr4 = this.f23898b;
                    dArr[i6] = (dArr4[i11][i6] * (1.0d - d12)) + (dArr4[i13][i6] * d12);
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    @Override // y3.b
    public void e(double d7, float[] fArr) {
        double[] dArr = this.f23897a;
        int length = dArr.length;
        int i6 = 0;
        int length2 = this.f23898b[0].length;
        if (this.f23900d) {
            double d8 = dArr[0];
            if (d7 <= d8) {
                f(d8, this.f23901e);
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) (this.f23898b[0][i7] + ((d7 - this.f23897a[0]) * this.f23901e[i7]));
                }
                return;
            }
            int i8 = length - 1;
            double d9 = dArr[i8];
            if (d7 >= d9) {
                f(d9, this.f23901e);
                while (i6 < length2) {
                    fArr[i6] = (float) (this.f23898b[i8][i6] + ((d7 - this.f23897a[i8]) * this.f23901e[i6]));
                    i6++;
                }
                return;
            }
        } else {
            if (d7 <= dArr[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    fArr[i9] = (float) this.f23898b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d7 >= dArr[i10]) {
                while (i6 < length2) {
                    fArr[i6] = (float) this.f23898b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d7 == this.f23897a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    fArr[i12] = (float) this.f23898b[i11][i12];
                }
            }
            double[] dArr2 = this.f23897a;
            int i13 = i11 + 1;
            double d10 = dArr2[i13];
            if (d7 < d10) {
                double d11 = dArr2[i11];
                double d12 = (d7 - d11) / (d10 - d11);
                while (i6 < length2) {
                    double[][] dArr3 = this.f23898b;
                    fArr[i6] = (float) ((dArr3[i11][i6] * (1.0d - d12)) + (dArr3[i13][i6] * d12));
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // y3.b
    public void f(double d7, double[] dArr) {
        double[] dArr2 = this.f23897a;
        int length = dArr2.length;
        int length2 = this.f23898b[0].length;
        double d8 = dArr2[0];
        if (d7 <= d8) {
            d7 = d8;
        } else {
            d8 = dArr2[length - 1];
            if (d7 >= d8) {
                d7 = d8;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            double[] dArr3 = this.f23897a;
            int i7 = i6 + 1;
            double d9 = dArr3[i7];
            if (d7 <= d9) {
                double d10 = d9 - dArr3[i6];
                for (int i8 = 0; i8 < length2; i8++) {
                    double[][] dArr4 = this.f23898b;
                    dArr[i8] = (dArr4[i7][i8] - dArr4[i6][i8]) / d10;
                }
                return;
            }
            i6 = i7;
        }
    }

    @Override // y3.b
    public double[] g() {
        return this.f23897a;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    public double h(double d7, int i6) {
        double[] dArr = this.f23897a;
        int length = dArr.length;
        int i7 = 0;
        double d8 = dArr[0];
        if (d7 < d8) {
            d7 = d8;
        } else {
            d8 = dArr[length - 1];
            if (d7 >= d8) {
                d7 = d8;
            }
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f23897a;
            int i8 = i7 + 1;
            double d9 = dArr2[i8];
            if (d7 <= d9) {
                double d10 = d9 - dArr2[i7];
                double[][] dArr3 = this.f23898b;
                return (dArr3[i8][i6] - dArr3[i7][i6]) / d10;
            }
            i7 = i8;
        }
        return 0.0d;
    }
}
