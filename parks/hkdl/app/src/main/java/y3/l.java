package y3;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g f23933d;

    l(String str) {
        this.f23860a = str;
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
        this.f23933d = d(Arrays.copyOf(dArr, i6 + 1));
    }

    private static g d(double[] dArr) {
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
        g gVar = new g(dArr3, dArr2);
        System.out.println(" 0 " + gVar.c(0.0d, 0));
        System.out.println(" 1 " + gVar.c(1.0d, 0));
        return gVar;
    }

    @Override // y3.c
    public double a(double d7) {
        return this.f23933d.c(d7, 0);
    }

    @Override // y3.c
    public double b(double d7) {
        return this.f23933d.k(d7, 0);
    }
}
