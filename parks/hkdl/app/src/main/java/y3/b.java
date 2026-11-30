package y3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class b {

    static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f23856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double[] f23857b;

        a(double d7, double[] dArr) {
            this.f23856a = d7;
            this.f23857b = dArr;
        }

        @Override // y3.b
        public double c(double d7, int i6) {
            return this.f23857b[i6];
        }

        @Override // y3.b
        public void d(double d7, double[] dArr) {
            double[] dArr2 = this.f23857b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // y3.b
        public void e(double d7, float[] fArr) {
            int i6 = 0;
            while (true) {
                double[] dArr = this.f23857b;
                if (i6 >= dArr.length) {
                    return;
                }
                fArr[i6] = (float) dArr[i6];
                i6++;
            }
        }

        @Override // y3.b
        public void f(double d7, double[] dArr) {
            for (int i6 = 0; i6 < this.f23857b.length; i6++) {
                dArr[i6] = 0.0d;
            }
        }

        @Override // y3.b
        public double[] g() {
            return new double[]{this.f23856a};
        }
    }

    public static b a(int i6, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i6 = 2;
        }
        if (i6 != 0) {
            return i6 != 2 ? new f(dArr, dArr2) : new a(dArr[0], dArr2[0]);
        }
        return new g(dArr, dArr2);
    }

    public static b b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new y3.a(iArr, dArr, dArr2);
    }

    public abstract double c(double d7, int i6);

    public abstract void d(double d7, double[] dArr);

    public abstract void e(double d7, float[] fArr);

    public abstract void f(double d7, double[] dArr);

    public abstract double[] g();
}
