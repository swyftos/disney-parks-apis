package org.hsluv;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class HUSLColorConverter {
    private static double[][] m = {new double[]{3.240969941904521d, -1.537383177570093d, -0.498610760293d}, new double[]{-0.96924363628087d, 1.87596750150772d, 0.041555057407175d}, new double[]{0.055630079696993d, -0.20397695888897d, 1.056971514242878d}};
    private static double[][] minv = {new double[]{0.41239079926595d, 0.35758433938387d, 0.18048078840183d}, new double[]{0.21263900587151d, 0.71516867876775d, 0.072192315360733d}, new double[]{0.019330818715591d, 0.11919477979462d, 0.95053215224966d}};
    private static double refY = 1.0d;
    private static double refU = 0.19783000664283d;
    private static double refV = 0.46831999493879d;
    private static double kappa = 903.2962962d;
    private static double epsilon = 0.0088564516d;

    private static List<double[]> getBounds(double d) {
        ArrayList arrayList = new ArrayList();
        double dPow = Math.pow(d + 16.0d, 3.0d) / 1560896.0d;
        if (dPow <= epsilon) {
            dPow = d / kappa;
        }
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            double[] dArr = m[i2];
            double d2 = dArr[i];
            char c = 1;
            double d3 = dArr[1];
            int i3 = 2;
            double d4 = dArr[2];
            int i4 = i;
            while (i4 < i3) {
                int i5 = i;
                char c2 = c;
                double d5 = d3;
                double d6 = (((632260.0d * d4) - (126452.0d * d5)) * dPow) + ((double) (126452 * i4));
                double[] dArr2 = new double[2];
                dArr2[i5] = (((284517.0d * d2) - (94839.0d * d4)) * dPow) / d6;
                dArr2[c2] = ((((((838422.0d * d4) + (769860.0d * d3)) + (731718.0d * d2)) * d) * dPow) - (((double) (i4 * 769860)) * d)) / d6;
                arrayList.add(dArr2);
                i4++;
                i3 = 2;
                c = c2;
                i = i5;
                d3 = d5;
                d4 = d4;
            }
        }
        return arrayList;
    }

    private static Length lengthOfRayUntilIntersect(double d, double[] dArr) {
        return new Length(dArr[1] / (Math.sin(d) - (dArr[0] * Math.cos(d))));
    }

    private static class Length {
        final boolean greaterEqualZero;
        final double length;

        private Length(double d) {
            this.greaterEqualZero = d >= FolioConstants.AMOUNT_ZERO;
            this.length = d;
        }
    }

    private static double maxChromaForLH(double d, double d2) {
        double d3 = (d2 / 360.0d) * 3.141592653589793d * 2.0d;
        Iterator<double[]> it = getBounds(d).iterator();
        double dMin = Double.MAX_VALUE;
        while (it.hasNext()) {
            Length lengthLengthOfRayUntilIntersect = lengthOfRayUntilIntersect(d3, it.next());
            if (lengthLengthOfRayUntilIntersect.greaterEqualZero) {
                dMin = Math.min(dMin, lengthLengthOfRayUntilIntersect.length);
            }
        }
        return dMin;
    }

    private static double dotProduct(double[] dArr, double[] dArr2) {
        double d = FolioConstants.AMOUNT_ZERO;
        for (int i = 0; i < dArr.length; i++) {
            d += dArr[i] * dArr2[i];
        }
        return d;
    }

    private static double fromLinear(double d) {
        return d <= 0.0031308d ? d * 12.92d : (Math.pow(d, 0.4166666666666667d) * 1.055d) - 0.055d;
    }

    public static double[] xyzToRgb(double[] dArr) {
        return new double[]{fromLinear(dotProduct(m[0], dArr)), fromLinear(dotProduct(m[1], dArr)), fromLinear(dotProduct(m[2], dArr))};
    }

    private static double lToY(double d) {
        if (d <= 8.0d) {
            return (refY * d) / kappa;
        }
        return refY * Math.pow((d + 16.0d) / 116.0d, 3.0d);
    }

    public static double[] luvToXyz(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        if (d == FolioConstants.AMOUNT_ZERO) {
            return new double[]{FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO};
        }
        double d4 = 13.0d * d;
        double d5 = (d2 / d4) + refU;
        double d6 = (d3 / d4) + refV;
        double dLToY = lToY(d);
        double d7 = 9.0d * dLToY;
        double d8 = FolioConstants.AMOUNT_ZERO - ((d7 * d5) / (((d5 - 4.0d) * d6) - (d5 * d6)));
        return new double[]{d8, dLToY, ((d7 - ((15.0d * d6) * dLToY)) - (d6 * d8)) / (d6 * 3.0d)};
    }

    public static double[] lchToLuv(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = (dArr[2] / 360.0d) * 2.0d * 3.141592653589793d;
        return new double[]{d, Math.cos(d3) * d2, Math.sin(d3) * d2};
    }

    public static double[] hsluvToLch(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        if (d3 > 99.9999999d) {
            return new double[]{100.0d, FolioConstants.AMOUNT_ZERO, d};
        }
        if (d3 < 1.0E-8d) {
            return new double[]{FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, d};
        }
        return new double[]{d3, (maxChromaForLH(d3, d) / 100.0d) * d2, d};
    }

    public static double[] lchToRgb(double[] dArr) {
        return xyzToRgb(luvToXyz(lchToLuv(dArr)));
    }

    public static double[] hsluvToRgb(double[] dArr) {
        return lchToRgb(hsluvToLch(dArr));
    }
}
