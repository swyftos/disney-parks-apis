package com.disney.wdpro.facilityui.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GeoHasher {
    private static String BASE32 = "0123456789bcdefghjkmnpqrstuvwxyz";
    private static double EARTH_RADIUS = 6378.137d;

    public static double GetDistance(double d, double d2, double d3, double d4) {
        double dRad = rad(d);
        double dRad2 = rad(d3);
        return Math.asin(Math.sqrt(Math.pow(Math.sin((dRad - dRad2) / 2.0d), 2.0d) + (Math.cos(dRad) * Math.cos(dRad2) * Math.pow(Math.sin((rad(d2) - rad(d4)) / 2.0d), 2.0d)))) * 2.0d * EARTH_RADIUS;
    }

    private static double rad(double d) {
        return (d * 3.141592653589793d) / 180.0d;
    }

    public Map<String, Object> extractLonLatFromGeoStr(String str) {
        int i = 5;
        char[] cArr = {16, '\b', 4, 2, 1};
        boolean z = true;
        String str2 = "";
        long j = 0;
        long j2 = 0;
        int i2 = 0;
        String str3 = "";
        while (i2 < str.length()) {
            int iIndexOf = BASE32.indexOf(str.charAt(i2));
            int i3 = 0;
            while (i3 < i) {
                int i4 = cArr[i3] & iIndexOf;
                if (z) {
                    if (i4 != 0) {
                        str2 = str2 + "1";
                        j2 = (j2 * 2) + 1;
                    } else {
                        str2 = str2 + "0";
                        j2 *= 2;
                    }
                } else if (i4 != 0) {
                    str3 = str3 + "1";
                    j = (j * 2) + 1;
                } else {
                    str3 = str3 + "0";
                    j *= 2;
                }
                z = !z;
                i3++;
                i = 5;
            }
            i2++;
            i = 5;
        }
        HashMap map = new HashMap();
        map.put("lonBitStr", str2);
        map.put("latBitStr", str3);
        map.put("lat", Long.valueOf(j));
        map.put("lon", Long.valueOf(j2));
        return map;
    }

    public String getEastNeighbour(String str) {
        Map<String, Object> mapExtractLonLatFromGeoStr = extractLonLatFromGeoStr(str);
        return getGeoStrFrom(((Long) mapExtractLonLatFromGeoStr.get("lon")).longValue() + 1, (String) mapExtractLonLatFromGeoStr.get("latBitStr"), true);
    }

    public String getGeoStrFrom(long j, String str, boolean z) {
        String binaryString;
        if (z) {
            str = Long.toBinaryString(j);
            binaryString = str;
        } else {
            binaryString = Long.toBinaryString(j);
        }
        int length = (str.length() + binaryString.length()) / 5;
        String str2 = "";
        int i = 0;
        boolean z2 = true;
        while (i < str.length()) {
            int i2 = 0;
            int iCharAt = 0;
            while (i2 < 5) {
                if (z2) {
                    iCharAt = ((iCharAt * 2) + str.charAt(i)) - 48;
                } else {
                    if (i < binaryString.length()) {
                        iCharAt = ((iCharAt * 2) + binaryString.charAt(i)) - 48;
                    } else {
                        i2--;
                    }
                    i++;
                }
                z2 = !z2;
                i2++;
            }
            str2 = str2 + BASE32.charAt(iCharAt);
            if (str2.length() == length) {
                break;
            }
        }
        return str2;
    }

    public String getNorthNeibour(String str) {
        Map<String, Object> mapExtractLonLatFromGeoStr = extractLonLatFromGeoStr(str);
        return getGeoStrFrom(((Long) mapExtractLonLatFromGeoStr.get("lat")).longValue() + 1, (String) mapExtractLonLatFromGeoStr.get("lonBitStr"), false);
    }

    public String getSouthNeibour(String str) {
        Map<String, Object> mapExtractLonLatFromGeoStr = extractLonLatFromGeoStr(str);
        return getGeoStrFrom(((Long) mapExtractLonLatFromGeoStr.get("lat")).longValue() - 1, (String) mapExtractLonLatFromGeoStr.get("lonBitStr"), false);
    }

    public String getWestNeighbour(String str) {
        Map<String, Object> mapExtractLonLatFromGeoStr = extractLonLatFromGeoStr(str);
        return getGeoStrFrom(((Long) mapExtractLonLatFromGeoStr.get("lon")).longValue() - 1, (String) mapExtractLonLatFromGeoStr.get("latBitStr"), true);
    }
}
