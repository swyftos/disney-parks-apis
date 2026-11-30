package kq0;

import EVv.KbF;
import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class q {
    static KbF a;

    static {
        b(false);
    }

    public static String a() {
        int i;
        int i2;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 1; i5 < 1000000; i5++) {
                if (((4508713 % i5) * 11) % i5 == 0) {
                    i3++;
                }
                if (i5 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis > 2) {
                    break;
                }
                i4++;
            }
            int i6 = i4 / 100;
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            float f = 33.34f;
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 1; i9 < 1000000; i9++) {
                f += i9;
                if ((19.239f * f) / 3.56f < 10000.0f) {
                    i7++;
                }
                if (i9 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis2 > 2) {
                    break;
                }
                i8++;
            }
            int i11 = i8 / 100;
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            int i12 = 0;
            int i13 = 0;
            for (double d = 1.0d; d < 1000000; d += 1.0d) {
                if (Math.sqrt(d) > 30.0d) {
                    i12++;
                }
                if (((int) d) % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis3 > 2) {
                    break;
                }
                i13++;
            }
            int i14 = i12;
            int i15 = i13 / 100;
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            int i16 = 1;
            int i17 = 0;
            int i18 = 0;
            while (true) {
                if (i16 >= 1000000) {
                    i = i3;
                    i2 = i7;
                    break;
                }
                i2 = i7;
                i = i3;
                if (Math.acos(i16 / 1000000) + Math.asin(i16 / 1000000) + Math.atan(i16 / 1000000) > 1.5d) {
                    i17++;
                }
                if (i16 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis4 > 2) {
                    break;
                }
                i18++;
                i16++;
                i7 = i2;
                i3 = i;
            }
            int i19 = i18 / 100;
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            int i20 = 0;
            for (int i21 = 1; i21 < 1000000 && SystemClock.uptimeMillis() - jUptimeMillis5 <= 2; i21++) {
                i20++;
            }
            return i + "," + i6 + "," + i2 + "," + i11 + "," + i14 + "," + i15 + "," + i17 + "," + i19 + "," + i20;
        } catch (Exception e) {
            f0.b(e);
            return a;
        }
    }

    public static /* synthetic */ void b(boolean z) {
        if (z) {
            b(false);
        }
        a = s0.b("\f,4\"\u0004.\f\u0012\u0006\u0004\u0019\u000b\u0003\u001c\u0000\u00062\u001c\u00039,\u001d\u0003\u001f\u0017\b");
    }
}
