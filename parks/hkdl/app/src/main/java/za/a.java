package za;

import FAn.JVt.Fpu;
import Rth.Hek.PCT.Gsn;
import android.os.SystemClock;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class a {
    public static int a = 6646;
    static Fpu b;
    static String c;
    static Gsn d;
    public static char[] e;

    static {
        c(false);
    }

    private static int a(int i, int i2, int i3) {
        int i4 = i2 << i3;
        if ((a ^ 6646) == 0) {
            return i ^ ((i2 >>> (32 - i3)) | i4);
        }
        while (a + 26 != 6) {
        }
        while (true) {
            a = (a >> 107) >> 57;
        }
    }

    public static long b(long j, int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i2 = (int) j;
        int i3 = (int) (j >> 32);
        int i4 = 0;
        while (i4 < 16) {
            int iA = i3 ^ a(i2, i, i4);
            i4++;
            int i5 = i2;
            i2 = iA;
            i3 = i5;
        }
        long j2 = (((long) i3) << 32) | (((long) i2) & 4294967295L);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        a.a.g(b, ((String) d) + jUptimeMillis2 + c, new Throwable[0]);
        return j2;
    }

    public static /* synthetic */ void c(boolean z) {
        if (z) {
            c(false);
        }
        b = d("F_DeValBm{nhz");
        c = d("mI");
        d = d("F_DeValBm{nhzBdjsGj\bEfOw,?");
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String d(String str) {
        if (e == null) {
            e = new char[32767];
            int i = 3;
            for (int i2 = 0; i2 < 32767; i2++) {
                i = ((i + (i ^ i2)) + 120) % 63;
                e[i2] = (char) i;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < str.length(); i3++) {
            cArr[i3] = (char) (cArr[i3] + ((char) (charArray[i3] ^ e[i3])));
        }
        return new String(cArr);
    }
}
