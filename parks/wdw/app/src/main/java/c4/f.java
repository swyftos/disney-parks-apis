package c4;

/* JADX INFO: loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f10145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[][] f10146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f10147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10148d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double[] f10149e;

    public f(double[] dArr, double[][] dArr2) {
        this.f10147c = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f10149e = new double[length2];
        this.f10145a = dArr;
        this.f10146b = dArr2;
        if (length2 <= 2) {
            return;
        }
        int i6 = 0;
        double d6 = 0.0d;
        while (true) {
            double d7 = d6;
            if (i6 >= dArr.length) {
                this.f10147c = 0.0d;
                return;
            }
            double d8 = dArr2[i6][0];
            if (i6 > 0) {
                Math.hypot(d8 - d6, d8 - d7);
            }
            i6++;
            d6 = d8;
        }
    }

    @Override // c4.b
    public double c(double d6, int i6) {
        double[] dArr = this.f10145a;
        int length = dArr.length;
        int i7 = 0;
        if (this.f10148d) {
            double d7 = dArr[0];
            if (d6 <= d7) {
                return this.f10146b[0][i6] + ((d6 - d7) * h(d7, i6));
            }
            int i8 = length - 1;
            double d8 = dArr[i8];
            if (d6 >= d8) {
                return this.f10146b[i8][i6] + ((d6 - d8) * h(d8, i6));
            }
        } else {
            if (d6 <= dArr[0]) {
                return this.f10146b[0][i6];
            }
            int i9 = length - 1;
            if (d6 >= dArr[i9]) {
                return this.f10146b[i9][i6];
            }
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f10145a;
            double d9 = dArr2[i7];
            if (d6 == d9) {
                return this.f10146b[i7][i6];
            }
            int i10 = i7 + 1;
            double d10 = dArr2[i10];
            if (d6 < d10) {
                double d11 = (d6 - d9) / (d10 - d9);
                double[][] dArr3 = this.f10146b;
                return (dArr3[i7][i6] * (1.0d - d11)) + (dArr3[i10][i6] * d11);
            }
            i7 = i10;
        }
        return 0.0d;
    }

    @Override // c4.b
    public void d(double d6, double[] dArr) {
        double[] dArr2 = this.f10145a;
        int length = dArr2.length;
        int i6 = 0;
        int length2 = this.f10146b[0].length;
        if (this.f10148d) {
            double d7 = dArr2[0];
            if (d6 <= d7) {
                f(d7, this.f10149e);
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.f10146b[0][i7] + ((d6 - this.f10145a[0]) * this.f10149e[i7]);
                }
                return;
            }
            int i8 = length - 1;
            double d8 = dArr2[i8];
            if (d6 >= d8) {
                f(d8, this.f10149e);
                while (i6 < length2) {
                    dArr[i6] = this.f10146b[i8][i6] + ((d6 - this.f10145a[i8]) * this.f10149e[i6]);
                    i6++;
                }
                return;
            }
        } else {
            if (d6 <= dArr2[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    dArr[i9] = this.f10146b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d6 >= dArr2[i10]) {
                while (i6 < length2) {
                    dArr[i6] = this.f10146b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d6 == this.f10145a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = this.f10146b[i11][i12];
                }
            }
            double[] dArr3 = this.f10145a;
            int i13 = i11 + 1;
            double d9 = dArr3[i13];
            if (d6 < d9) {
                double d10 = dArr3[i11];
                double d11 = (d6 - d10) / (d9 - d10);
                while (i6 < length2) {
                    double[][] dArr4 = this.f10146b;
                    dArr[i6] = (dArr4[i11][i6] * (1.0d - d11)) + (dArr4[i13][i6] * d11);
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    @Override // c4.b
    public void e(double d6, float[] fArr) {
        double[] dArr = this.f10145a;
        int length = dArr.length;
        int i6 = 0;
        int length2 = this.f10146b[0].length;
        if (this.f10148d) {
            double d7 = dArr[0];
            if (d6 <= d7) {
                f(d7, this.f10149e);
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) (this.f10146b[0][i7] + ((d6 - this.f10145a[0]) * this.f10149e[i7]));
                }
                return;
            }
            int i8 = length - 1;
            double d8 = dArr[i8];
            if (d6 >= d8) {
                f(d8, this.f10149e);
                while (i6 < length2) {
                    fArr[i6] = (float) (this.f10146b[i8][i6] + ((d6 - this.f10145a[i8]) * this.f10149e[i6]));
                    i6++;
                }
                return;
            }
        } else {
            if (d6 <= dArr[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    fArr[i9] = (float) this.f10146b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d6 >= dArr[i10]) {
                while (i6 < length2) {
                    fArr[i6] = (float) this.f10146b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d6 == this.f10145a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    fArr[i12] = (float) this.f10146b[i11][i12];
                }
            }
            double[] dArr2 = this.f10145a;
            int i13 = i11 + 1;
            double d9 = dArr2[i13];
            if (d6 < d9) {
                double d10 = dArr2[i11];
                double d11 = (d6 - d10) / (d9 - d10);
                while (i6 < length2) {
                    double[][] dArr3 = this.f10146b;
                    fArr[i6] = (float) ((dArr3[i11][i6] * (1.0d - d11)) + (dArr3[i13][i6] * d11));
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // c4.b
    public void f(double d6, double[] dArr) {
        double[] dArr2 = this.f10145a;
        int length = dArr2.length;
        int length2 = this.f10146b[0].length;
        double d7 = dArr2[0];
        if (d6 <= d7) {
            d6 = d7;
        } else {
            d7 = dArr2[length - 1];
            if (d6 >= d7) {
                d6 = d7;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            double[] dArr3 = this.f10145a;
            int i7 = i6 + 1;
            double d8 = dArr3[i7];
            if (d6 <= d8) {
                double d9 = d8 - dArr3[i6];
                for (int i8 = 0; i8 < length2; i8++) {
                    double[][] dArr4 = this.f10146b;
                    dArr[i8] = (dArr4[i7][i8] - dArr4[i6][i8]) / d9;
                }
                return;
            }
            i6 = i7;
        }
    }

    @Override // c4.b
    public double[] g() {
        return this.f10145a;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    public double h(double d6, int i6) {
        double[] dArr = this.f10145a;
        int length = dArr.length;
        int i7 = 0;
        double d7 = dArr[0];
        if (d6 < d7) {
            d6 = d7;
        } else {
            d7 = dArr[length - 1];
            if (d6 >= d7) {
                d6 = d7;
            }
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f10145a;
            int i8 = i7 + 1;
            double d8 = dArr2[i8];
            if (d6 <= d8) {
                double d9 = d8 - dArr2[i7];
                double[][] dArr3 = this.f10146b;
                return (dArr3[i8][i6] - dArr3[i7][i6]) / d9;
            }
            i7 = i8;
        }
        return 0.0d;
    }
}
