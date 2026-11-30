package y3;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f23917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int[] f23918b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float[] f23919c = new float[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23921e;

    private static class a {
        static void a(int[] iArr, float[] fArr, int i6, int i7) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i7;
            iArr2[1] = i6;
            int i8 = 2;
            while (i8 > 0) {
                int i9 = iArr2[i8 - 1];
                int i10 = i8 - 2;
                int i11 = iArr2[i10];
                if (i9 < i11) {
                    int iB = b(iArr, fArr, i9, i11);
                    iArr2[i10] = iB - 1;
                    iArr2[i8 - 1] = i9;
                    int i12 = i8 + 1;
                    iArr2[i8] = i11;
                    i8 += 2;
                    iArr2[i12] = iB + 1;
                } else {
                    i8 = i10;
                }
            }
        }

        private static int b(int[] iArr, float[] fArr, int i6, int i7) {
            int i8 = iArr[i7];
            int i9 = i6;
            while (i6 < i7) {
                if (iArr[i6] <= i8) {
                    c(iArr, fArr, i9, i6);
                    i9++;
                }
                i6++;
            }
            c(iArr, fArr, i9, i7);
            return i9;
        }

        private static void c(int[] iArr, float[] fArr, int i6, int i7) {
            int i8 = iArr[i6];
            iArr[i6] = iArr[i7];
            iArr[i7] = i8;
            float f6 = fArr[i6];
            fArr[i6] = fArr[i7];
            fArr[i7] = f6;
        }
    }

    public float a(float f6) {
        return (float) this.f23917a.c(f6, 0);
    }

    public void b(int i6, float f6) {
        int[] iArr = this.f23918b;
        if (iArr.length < this.f23920d + 1) {
            this.f23918b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f23919c;
            this.f23919c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f23918b;
        int i7 = this.f23920d;
        iArr2[i7] = i6;
        this.f23919c[i7] = f6;
        this.f23920d = i7 + 1;
    }

    public void c(String str) {
        this.f23921e = str;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public void d(int i6) {
        int i7 = this.f23920d;
        if (i7 == 0) {
            return;
        }
        a.a(this.f23918b, this.f23919c, 0, i7 - 1);
        int i8 = 1;
        for (int i9 = 1; i9 < this.f23920d; i9++) {
            int[] iArr = this.f23918b;
            if (iArr[i9 - 1] != iArr[i9]) {
                i8++;
            }
        }
        double[] dArr = new double[i8];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i8, 1);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f23920d; i11++) {
            if (i11 > 0) {
                int[] iArr2 = this.f23918b;
                if (iArr2[i11] != iArr2[i11 - 1]) {
                    dArr[i10] = ((double) this.f23918b[i11]) * 0.01d;
                    dArr2[i10][0] = this.f23919c[i11];
                    i10++;
                }
            } else {
                dArr[i10] = ((double) this.f23918b[i11]) * 0.01d;
                dArr2[i10][0] = this.f23919c[i11];
                i10++;
            }
        }
        this.f23917a = b.a(i6, dArr, dArr2);
    }

    public String toString() {
        String str = this.f23921e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i6 = 0; i6 < this.f23920d; i6++) {
            str = str + "[" + this.f23918b[i6] + " , " + decimalFormat.format(this.f23919c[i6]) + "] ";
        }
        return str;
    }
}
