package com.baidu.location;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class Jni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f11021a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f11022b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f11023c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f11024d = 11;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f11025e = 12;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f11026f = 13;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f11027g = 15;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f11028h = 1024;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f11029i = false;

    static {
        try {
            System.loadLibrary("locSDK8b");
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
            f11029i = true;
        }
    }

    private static native String a(byte[] bArr, int i6);

    static boolean a(double d7, double d8, String str) {
        if (BDLocation.BDLOCATION_BD09LL_TO_GCJ02.equals(str) || BDLocation.BDLOCATION_BD09_TO_GCJ02.equals(str)) {
            double[] dArrCoorEncrypt = coorEncrypt(d7, d8, str);
            double d9 = dArrCoorEncrypt[0];
            double d10 = dArrCoorEncrypt[1];
            d7 = d9;
            d8 = d10;
        }
        return isInChina(d7, d8, 0);
    }

    private static native String b(double d7, double d8, int i6, int i7);

    private static native String c(byte[] bArr, int i6);

    public static double[] coorEncrypt(double d7, double d8, String str) {
        int i6;
        double[] dArr = {0.0d, 0.0d};
        if (f11029i) {
            return dArr;
        }
        if (str.equals("bd09")) {
            i6 = f11021a;
        } else if (str.equals(BDLocation.BDLOCATION_GCJ02_TO_BD09LL)) {
            i6 = f11022b;
        } else if (str.equals(BDLocation.BDLOCATION_COOR_TYPE_GCJ02)) {
            i6 = f11023c;
        } else if (str.equals(BDLocation.BDLOCATION_WGS84_TO_GCJ02)) {
            i6 = f11024d;
        } else if (str.equals(BDLocation.BDLOCATION_BD09_TO_GCJ02)) {
            i6 = f11025e;
        } else if (str.equals(BDLocation.BDLOCATION_BD09LL_TO_GCJ02)) {
            i6 = f11026f;
        } else {
            i6 = str.equals("wgs842mc") ? f11027g : -1;
        }
        if (str.equals("gcj2wgs")) {
            i6 = 16;
        }
        try {
            String[] strArrSplit = b(d7, d8, i6, 132456).split(":");
            dArr[0] = Double.parseDouble(strArrSplit[0]);
            dArr[1] = Double.parseDouble(strArrSplit[1]);
            return dArr;
        } catch (Throwable unused) {
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            return dArr;
        }
    }

    private static native String ee(String str, int i6);

    public static String en1(String str) {
        if (f11029i) {
            return "err!";
        }
        if (str == null) {
            return "null";
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[f11028h];
        int length = bytes.length;
        if (length > 740) {
            length = 740;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            byte b7 = bytes[i7];
            if (b7 != 0) {
                bArr[i6] = b7;
                i6++;
            }
        }
        try {
            return a(bArr, 132456);
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
            return "err!";
        }
    }

    public static String encode(String str) {
        if (f11029i) {
            return "err!";
        }
        return en1(str) + "|tp=3";
    }

    public static String encode2(String str) {
        if (f11029i) {
            return "err!";
        }
        if (str == null) {
            return "null";
        }
        try {
            return c(str.getBytes(), 132456);
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
            return "err!";
        }
    }

    public static Long encode3(String str) {
        String str2;
        if (f11029i) {
            return null;
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            return Long.valueOf(murmur(str2));
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
            return null;
        }
    }

    private static native String encodeNotLimit(String str, int i6);

    public static String encodeOfflineLocationUpdateRequest(String str) {
        String str2;
        String strEncodeNotLimit = "err!";
        if (f11029i) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            strEncodeNotLimit = encodeNotLimit(str2, 132456);
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
        }
        return strEncodeNotLimit + "|tp=3";
    }

    public static String encodeTp4(String str) {
        String str2;
        String strEe = "err!";
        if (f11029i) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            strEe = ee(str2, 132456);
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
        }
        return strEe + "|tp=4";
    }

    public static String encodeTp4NoTag(String str) {
        String str2;
        if (f11029i) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            return ee(str2, 132456);
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
            return "err!";
        }
    }

    public static double getGpsSwiftRadius(float f6, double d7, double d8) {
        if (f11029i) {
            return 0.0d;
        }
        try {
            return gsr(f6, d7, d8);
        } catch (UnsatisfiedLinkError unused) {
            return 0.0d;
        }
    }

    public static String getldkaiv() {
        if (f11029i) {
            return null;
        }
        try {
            return ldkaiv();
        } catch (UnsatisfiedLinkError e7) {
            e7.printStackTrace();
            return null;
        }
    }

    private static native double gsr(float f6, double d7, double d8);

    private static native boolean isInChina(double d7, double d8, int i6);

    private static native String ldkaiv();

    private static native long murmur(String str);
}
