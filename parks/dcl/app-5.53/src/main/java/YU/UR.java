package YU;

import android.os.SystemClock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class UR {
    public static char[] Ftn = null;
    public static int GNj = 5362;
    static String nXbWSn;
    static String qqiTtk;
    static String vlSuLs;

    static {
        Fbh(false);
    }

    public static /* synthetic */ void Fbh(boolean z) {
        if (z) {
            Fbh(false);
        }
        qqiTtk = UHu("r|JAlAYTLqR~S");
        vlSuLs = UHu("r|JAlAYTLqR~Syp}tpl?Saxc),");
        nXbWSn = UHu("Yj");
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String UHu(String str) {
        if (Ftn == null) {
            Ftn = new char[32767];
            int i = 3;
            int i2 = 0;
            while (i2 < 32767) {
                i = ((i + (i ^ i2)) + 46) % 63;
                Ftn[i2] = (char) i;
                i2++;
                if ((GNj ^ 5362) != 0) {
                    while (GNj + 39 != 52) {
                    }
                    while (true) {
                        GNj = ((GNj * 28) >> 60) * 19;
                    }
                }
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < str.length(); i3++) {
            cArr[i3] = (char) (cArr[i3] + ((char) (charArray[i3] ^ Ftn[i3])));
        }
        return new String(cArr);
    }

    public static long encode(long j, int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i2 = (int) j;
        int i3 = (int) (j >> 32);
        int i4 = 0;
        while (i4 < 16) {
            int iHWecqU = i3 ^ hWecqU(i2, i, i4);
            i4++;
            int i5 = i2;
            i2 = iHWecqU;
            i3 = i5;
        }
        long j2 = (((long) i3) << 32) | (((long) i2) & 4294967295L);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        O.i(qqiTtk, vlSuLs + jUptimeMillis2 + nXbWSn, new Throwable[0]);
        return j2;
    }

    private static int hWecqU(int i, int i2, int i3) {
        return i ^ ((i2 >>> (32 - i3)) | (i2 << i3));
    }
}
