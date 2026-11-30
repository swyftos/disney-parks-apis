package y3;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static float f23949k = 6.2831855f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f23950a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f23954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f23955f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f23958i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f23951b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int[] f23952c = new int[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float[][] f23953d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float[] f23956g = new float[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f23957h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f23959j = Float.NaN;

    protected static class a {
        static void a(int[] iArr, float[][] fArr, int i6, int i7) {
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

        private static int b(int[] iArr, float[][] fArr, int i6, int i7) {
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

        private static void c(int[] iArr, float[][] fArr, int i6, int i7) {
            int i8 = iArr[i6];
            iArr[i6] = iArr[i7];
            iArr[i7] = i8;
            float[] fArr2 = fArr[i6];
            fArr[i6] = fArr[i7];
            fArr[i7] = fArr2;
        }
    }

    protected float a(float f6) {
        switch (this.f23951b) {
            case 1:
                return Math.signum(f6 * f23949k);
            case 2:
                return 1.0f - Math.abs(f6);
            case 3:
                return (((f6 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                return 1.0f - (((f6 * 2.0f) + 1.0f) % 2.0f);
            case 5:
                return (float) Math.cos(f6 * f23949k);
            case 6:
                float fAbs = 1.0f - Math.abs(((f6 * 4.0f) % 4.0f) - 2.0f);
                return 1.0f - (fAbs * fAbs);
            default:
                return (float) Math.sin(f6 * f23949k);
        }
    }

    public void b(int i6, float f6, float f7, int i7, float f8) {
        int[] iArr = this.f23952c;
        int i8 = this.f23954e;
        iArr[i8] = i6;
        float[] fArr = this.f23953d[i8];
        fArr[0] = f6;
        fArr[1] = f7;
        fArr[2] = f8;
        this.f23951b = Math.max(this.f23951b, i7);
        this.f23954e++;
    }

    protected void c(long j6) {
        this.f23958i = j6;
    }

    public void d(String str) {
        this.f23955f = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    public void e(int i6) {
        int i7 = this.f23954e;
        if (i7 == 0) {
            System.err.println("Error no points added to " + this.f23955f);
            return;
        }
        a.a(this.f23952c, this.f23953d, 0, i7 - 1);
        int i8 = 1;
        int i9 = 0;
        while (true) {
            int[] iArr = this.f23952c;
            if (i8 >= iArr.length) {
                break;
            }
            if (iArr[i8] != iArr[i8 - 1]) {
                i9++;
            }
            i8++;
        }
        if (i9 == 0) {
            i9 = 1;
        }
        double[] dArr = new double[i9];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i9, 3);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f23954e; i11++) {
            if (i11 > 0) {
                int[] iArr2 = this.f23952c;
                if (iArr2[i11] != iArr2[i11 - 1]) {
                    dArr[i10] = ((double) this.f23952c[i11]) * 0.01d;
                    double[] dArr3 = dArr2[i10];
                    float[] fArr = this.f23953d[i11];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i10++;
                }
            } else {
                dArr[i10] = ((double) this.f23952c[i11]) * 0.01d;
                double[] dArr4 = dArr2[i10];
                float[] fArr2 = this.f23953d[i11];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i10++;
            }
        }
        this.f23950a = b.a(i6, dArr, dArr2);
    }

    public String toString() {
        String str = this.f23955f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i6 = 0; i6 < this.f23954e; i6++) {
            str = str + "[" + this.f23952c[i6] + " , " + decimalFormat.format(this.f23953d[i6]) + "] ";
        }
        return str;
    }
}
