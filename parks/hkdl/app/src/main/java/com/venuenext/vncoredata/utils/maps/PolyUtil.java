package com.venuenext.vncoredata.utils.maps;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class PolyUtil {
    private static final double DEFAULT_TOLERANCE = 0.1d;

    private PolyUtil() {
    }

    public static boolean containsLocation(LatLng latLng, List<LatLng> list, boolean z) {
        int size = list.size();
        boolean z2 = false;
        if (size == 0) {
            return false;
        }
        double radians = Math.toRadians(latLng.latitude);
        double radians2 = Math.toRadians(latLng.longitude);
        boolean z3 = true;
        LatLng latLng2 = list.get(size - 1);
        double radians3 = Math.toRadians(latLng2.latitude);
        double radians4 = Math.toRadians(latLng2.longitude);
        Iterator<LatLng> it = list.iterator();
        int i = 0;
        double d = radians3;
        while (it.hasNext()) {
            LatLng next = it.next();
            double dWrap = MathUtil.wrap(radians2 - radians4, -3.141592653589793d, 3.141592653589793d);
            if (radians == d && dWrap == 0.0d) {
                return z3;
            }
            boolean z4 = z3;
            Iterator<LatLng> it2 = it;
            double radians5 = Math.toRadians(next.latitude);
            boolean z5 = z2;
            double d2 = radians2;
            double radians6 = Math.toRadians(next.longitude);
            if (intersects(d, radians5, MathUtil.wrap(radians6 - radians4, -3.141592653589793d, 3.141592653589793d), radians, dWrap, z)) {
                i++;
            }
            z3 = z4;
            it = it2;
            d = radians5;
            radians4 = radians6;
            z2 = z5;
            radians2 = d2;
        }
        return (i & 1) != 0 ? z3 : z2;
    }

    public static ArrayList<LatLng> decode(String str) {
        ArrayList<LatLng> arrayList = new ArrayList<>();
        decode(arrayList, str);
        return arrayList;
    }

    public static String encode(List<LatLng> list) {
        StringBuffer stringBuffer = new StringBuffer();
        long j = 0;
        long j2 = 0;
        for (LatLng latLng : list) {
            long jRound = Math.round(latLng.latitude * 100000.0d);
            long jRound2 = Math.round(latLng.longitude * 100000.0d);
            encode(jRound - j, stringBuffer);
            encode(jRound2 - j2, stringBuffer);
            j = jRound;
            j2 = jRound2;
        }
        return stringBuffer.toString();
    }

    public static int getLocationPathIndex(LatLng latLng, List<LatLng> list, boolean z, double d) {
        return isLocationOnEdgeOrPath(latLng, list, false, z, d);
    }

    private static boolean intersects(double d, double d2, double d3, double d4, double d5, boolean z) {
        if ((d5 >= 0.0d && d5 >= d3) || ((d5 < 0.0d && d5 < d3) || d4 <= -1.5707963267948966d || d <= -1.5707963267948966d || d2 <= -1.5707963267948966d || d >= 1.5707963267948966d || d2 >= 1.5707963267948966d || d3 <= -3.141592653589793d)) {
            return false;
        }
        double d6 = (((d3 - d5) * d) + (d2 * d5)) / d3;
        if (d >= 0.0d && d2 >= 0.0d && d4 < d6) {
            return false;
        }
        if ((d <= 0.0d && d2 <= 0.0d && d4 >= d6) || d4 >= 1.5707963267948966d) {
            return true;
        }
        if (z) {
            return Math.tan(d4) >= tanLatGC(d, d2, d3, d5);
        }
        return MathUtil.mercator(d4) >= mercatorLatRhumb(d, d2, d3, d5);
    }

    public static boolean isLocationOnEdge(LatLng latLng, List<LatLng> list, boolean z, double d) {
        return isLocationOnEdgeOrPath(latLng, list, true, z, d) >= 0;
    }

    private static int isLocationOnEdgeOrPath(LatLng latLng, List<LatLng> list, boolean z, boolean z2, double d) {
        char c;
        int size = list.size();
        int i = -1;
        if (size == 0) {
            return -1;
        }
        double d2 = d / 6371009.0d;
        double dHav = MathUtil.hav(d2);
        double radians = Math.toRadians(latLng.latitude);
        double radians2 = Math.toRadians(latLng.longitude);
        char c2 = 1;
        LatLng latLng2 = list.get(z ? size - 1 : 0);
        double radians3 = Math.toRadians(latLng2.latitude);
        double radians4 = Math.toRadians(latLng2.longitude);
        if (z2) {
            double d3 = radians3;
            double d4 = radians4;
            int i2 = 0;
            for (LatLng latLng3 : list) {
                double radians5 = Math.toRadians(latLng3.latitude);
                double radians6 = Math.toRadians(latLng3.longitude);
                if (isOnSegmentGC(d3, d4, radians5, radians6, radians, radians2, dHav)) {
                    return i2;
                }
                i2++;
                d3 = radians5;
                d4 = radians6;
            }
        } else {
            double d5 = radians - d2;
            double d6 = d2 + radians;
            double dMercator = MathUtil.mercator(radians3);
            double dMercator2 = MathUtil.mercator(radians);
            int i3 = 0;
            for (LatLng latLng4 : list) {
                int i4 = i;
                double d7 = d6;
                double radians7 = Math.toRadians(latLng4.latitude);
                double dMercator3 = MathUtil.mercator(radians7);
                char c3 = c2;
                int i5 = i3;
                double radians8 = Math.toRadians(latLng4.longitude);
                if (Math.max(radians3, radians7) < d5 || Math.min(radians3, radians7) > d7) {
                    c = c3;
                } else {
                    double dWrap = MathUtil.wrap(radians8 - radians4, -3.141592653589793d, 3.141592653589793d);
                    double dWrap2 = MathUtil.wrap(radians2 - radians4, -3.141592653589793d, 3.141592653589793d);
                    c = c3;
                    double[] dArr = new double[3];
                    dArr[0] = dWrap2;
                    dArr[c] = dWrap2 + 6.283185307179586d;
                    dArr[2] = dWrap2 - 6.283185307179586d;
                    int i6 = 0;
                    while (i6 < 3) {
                        double d8 = dArr[i6];
                        double d9 = dMercator3 - dMercator;
                        double d10 = (dWrap * dWrap) + (d9 * d9);
                        double dClamp = d10 > 0.0d ? MathUtil.clamp(((d8 * dWrap) + ((dMercator2 - dMercator) * d9)) / d10, 0.0d, 1.0d) : 0.0d;
                        double d11 = radians;
                        if (MathUtil.havDistance(d11, MathUtil.inverseMercator(dMercator + (dClamp * d9)), d8 - (dClamp * dWrap)) < dHav) {
                            return i5;
                        }
                        i6++;
                        radians = d11;
                    }
                }
                radians3 = radians7;
                radians4 = radians8;
                i = i4;
                d6 = d7;
                dMercator = dMercator3;
                radians = radians;
                c2 = c;
                i3 = i5 + 1;
            }
        }
        return i;
    }

    public static boolean isLocationOnPath(LatLng latLng, List<LatLng> list, boolean z, double d) {
        return isLocationOnEdgeOrPath(latLng, list, false, z, d) >= 0;
    }

    private static boolean isOnSegmentGC(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        double dHavDistance = MathUtil.havDistance(d, d5, d2 - d6);
        if (dHavDistance <= d7) {
            return true;
        }
        double dHavDistance2 = MathUtil.havDistance(d3, d5, d4 - d6);
        if (dHavDistance2 <= d7) {
            return true;
        }
        double dHavFromSin = MathUtil.havFromSin(MathUtil.sinFromHav(dHavDistance) * sinDeltaBearing(d, d2, d3, d4, d5, d6));
        if (dHavFromSin > d7) {
            return false;
        }
        double dHavDistance3 = MathUtil.havDistance(d, d3, d2 - d4);
        double d8 = ((1.0d - (dHavDistance3 * 2.0d)) * dHavFromSin) + dHavDistance3;
        if (dHavDistance <= d8 && dHavDistance2 <= d8) {
            if (dHavDistance3 < 0.74d) {
                return true;
            }
            double d9 = 1.0d - (2.0d * dHavFromSin);
            if (MathUtil.sinSumFromHav((dHavDistance - dHavFromSin) / d9, (dHavDistance2 - dHavFromSin) / d9) > 0.0d) {
                return true;
            }
        }
        return false;
    }

    private static double mercatorLatRhumb(double d, double d2, double d3, double d4) {
        return ((MathUtil.mercator(d) * (d3 - d4)) + (MathUtil.mercator(d2) * d4)) / d3;
    }

    private static double sinDeltaBearing(double d, double d2, double d3, double d4, double d5, double d6) {
        double dSin = Math.sin(d);
        double dCos = Math.cos(d3);
        double dCos2 = Math.cos(d5);
        double d7 = d6 - d2;
        double d8 = d4 - d2;
        double dSin2 = Math.sin(d7) * dCos2;
        double dSin3 = Math.sin(d8) * dCos;
        double d9 = dSin * 2.0d;
        double dSin4 = Math.sin(d5 - d) + (dCos2 * d9 * MathUtil.hav(d7));
        double dSin5 = Math.sin(d3 - d) + (d9 * dCos * MathUtil.hav(d8));
        double d10 = ((dSin2 * dSin2) + (dSin4 * dSin4)) * ((dSin3 * dSin3) + (dSin5 * dSin5));
        if (d10 <= 0.0d) {
            return 1.0d;
        }
        return ((dSin2 * dSin5) - (dSin4 * dSin3)) / Math.sqrt(d10);
    }

    private static double tanLatGC(double d, double d2, double d3, double d4) {
        return ((Math.tan(d) * Math.sin(d3 - d4)) + (Math.tan(d2) * Math.sin(d4))) / Math.sin(d3);
    }

    public static int getLocationPathIndex(LatLng latLng, List<LatLng> list, boolean z) {
        return isLocationOnEdgeOrPath(latLng, list, false, z, DEFAULT_TOLERANCE);
    }

    public static boolean isLocationOnEdge(LatLng latLng, List<LatLng> list, boolean z) {
        return isLocationOnEdgeOrPath(latLng, list, true, z, DEFAULT_TOLERANCE) >= 0;
    }

    public static boolean isLocationOnPath(LatLng latLng, List<LatLng> list, boolean z) {
        return isLocationOnEdgeOrPath(latLng, list, false, z, DEFAULT_TOLERANCE) >= 0;
    }

    public static void decode(ArrayList<LatLng> arrayList, String str) {
        int i;
        int i2;
        int length = str != null ? str.length() : 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            int i6 = 1;
            int i7 = 0;
            int i8 = 1;
            while (true) {
                i = i3 + 1;
                int iCharAt = str.charAt(i3) - '@';
                i8 += iCharAt << i7;
                i7 += 5;
                if (iCharAt < 31) {
                    break;
                } else {
                    i3 = i;
                }
            }
            int i9 = ((i8 & 1) != 0 ? ~(i8 >> 1) : i8 >> 1) + i4;
            int i10 = 0;
            while (true) {
                i2 = i + 1;
                int iCharAt2 = str.charAt(i) - '@';
                i6 += iCharAt2 << i10;
                i10 += 5;
                if (iCharAt2 < 31) {
                    break;
                } else {
                    i = i2;
                }
            }
            i5 += (i6 & 1) != 0 ? ~(i6 >> 1) : i6 >> 1;
            arrayList.add(new LatLng(((double) i9) * 1.0E-5d, ((double) i5) * 1.0E-5d));
            i4 = i9;
            i3 = i2;
        }
    }

    private static void encode(long j, StringBuffer stringBuffer) {
        long j2 = j << 1;
        if (j < 0) {
            j2 = ~j2;
        }
        while (j2 >= 32) {
            stringBuffer.append(Character.toChars((int) ((32 | (31 & j2)) + 63)));
            j2 >>= 5;
        }
        stringBuffer.append(Character.toChars((int) (j2 + 63)));
    }
}
