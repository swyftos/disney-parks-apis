package com.disney.wdpro.wayfindingui.utils;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public final class l {
    private static final double DEFAULT_TOLERANCE = 0.1d;

    public static boolean a(com.disney.wdpro.commons.utils.p pVar, List<com.disney.wdpro.commons.utils.p> list, boolean z, double d) {
        return b(pVar, list, true, z, d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean b(com.disney.wdpro.commons.utils.p pVar, List<com.disney.wdpro.commons.utils.p> list, boolean z, boolean z2, double d) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return false;
        }
        double d2 = d / 6371009.0d;
        double dC = j.c(d2);
        double radians = Math.toRadians(pVar.getLatitude());
        double radians2 = Math.toRadians(pVar.getLongitude());
        com.disney.wdpro.commons.utils.p pVar2 = list.get(z ? size - 1 : 0);
        double radians3 = Math.toRadians(pVar2.getLatitude());
        double radians4 = Math.toRadians(pVar2.getLongitude());
        if (z2) {
            double d3 = radians3;
            double d4 = radians4;
            for (com.disney.wdpro.commons.utils.p pVar3 : list) {
                double radians5 = Math.toRadians(pVar3.getLatitude());
                double radians6 = Math.toRadians(pVar3.getLongitude());
                if (c(d3, d4, radians5, radians6, radians, radians2, dC)) {
                    return true;
                }
                d3 = radians5;
                d4 = radians6;
            }
        } else {
            double d5 = radians - d2;
            double d6 = d2 + radians;
            double dG = j.g(radians3);
            double dG2 = j.g(radians);
            for (Iterator<com.disney.wdpro.commons.utils.p> it = list.iterator(); it.hasNext(); it = it) {
                com.disney.wdpro.commons.utils.p next = it.next();
                int i3 = i2;
                double d7 = d6;
                double radians7 = Math.toRadians(next.getLongitude());
                double dG3 = j.g(radians7);
                double radians8 = Math.toRadians(next.getLongitude());
                if (Math.max(radians3, radians7) < d5 || Math.min(radians3, radians7) > d7) {
                    i = i3;
                } else {
                    double dK = j.k(radians8 - radians4, -3.141592653589793d, 3.141592653589793d);
                    double dK2 = j.k(radians2 - radians4, -3.141592653589793d, 3.141592653589793d);
                    i = i3;
                    double[] dArr = new double[3];
                    dArr[i] = dK2;
                    dArr[1] = dK2 + 6.283185307179586d;
                    dArr[2] = dK2 - 6.283185307179586d;
                    int i4 = i;
                    while (i4 < 3) {
                        double d8 = dArr[i4];
                        double d9 = dG3 - dG;
                        double d10 = (dK * dK) + (d9 * d9);
                        double dB = d10 > 0.0d ? j.b(((d8 * dK) + ((dG2 - dG) * d9)) / d10, 0.0d, 1.0d) : 0.0d;
                        double d11 = radians;
                        if (j.d(d11, j.f(dG + (dB * d9)), d8 - (dB * dK)) < dC) {
                            return true;
                        }
                        i4++;
                        radians = d11;
                    }
                }
                radians3 = radians7;
                radians4 = radians8;
                dG = dG3;
                d6 = d7;
                radians = radians;
                i2 = i;
            }
        }
        return i2;
    }

    private static boolean c(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = j.d(d, d5, d2 - d6);
        if (d8 <= d7) {
            return true;
        }
        double d9 = j.d(d3, d5, d4 - d6);
        if (d9 <= d7) {
            return true;
        }
        double dE = j.e(j.i(d8) * d(d, d2, d3, d4, d5, d6));
        if (dE > d7) {
            return false;
        }
        double d10 = j.d(d, d3, d2 - d4);
        double d11 = ((1.0d - (d10 * 2.0d)) * dE) + d10;
        if (d8 <= d11 && d9 <= d11) {
            if (d10 < 0.74d) {
                return true;
            }
            double d12 = 1.0d - (2.0d * dE);
            if (j.j((d8 - dE) / d12, (d9 - dE) / d12) > 0.0d) {
                return true;
            }
        }
        return false;
    }

    private static double d(double d, double d2, double d3, double d4, double d5, double d6) {
        double dSin = Math.sin(d);
        double dCos = Math.cos(d3);
        double dCos2 = Math.cos(d5);
        double d7 = d6 - d2;
        double d8 = d4 - d2;
        double dSin2 = Math.sin(d7) * dCos2;
        double dSin3 = Math.sin(d8) * dCos;
        double d9 = dSin * 2.0d;
        double dSin4 = Math.sin(d5 - d) + (dCos2 * d9 * j.c(d7));
        double dSin5 = Math.sin(d3 - d) + (d9 * dCos * j.c(d8));
        double d10 = ((dSin2 * dSin2) + (dSin4 * dSin4)) * ((dSin3 * dSin3) + (dSin5 * dSin5));
        if (d10 <= 0.0d) {
            return 1.0d;
        }
        return ((dSin2 * dSin5) - (dSin4 * dSin3)) / Math.sqrt(d10);
    }
}
