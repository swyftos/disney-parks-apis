package xr0;

import EVv.KbF;
import android.os.SystemClock;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;

/* JADX INFO: loaded from: classes10.dex */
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
            int i10 = i8 / 100;
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            int i11 = 0;
            int i12 = 0;
            for (double d = 1.0d; d < 1000000; d += 1.0d) {
                if (Math.sqrt(d) > 30.0d) {
                    i11++;
                }
                if (((int) d) % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis3 > 2) {
                    break;
                }
                i12++;
            }
            int i13 = i11;
            int i14 = i12 / 100;
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            int i15 = 1;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i15 >= 1000000) {
                    i = i3;
                    i2 = i7;
                    break;
                }
                i2 = i7;
                i = i3;
                if (Math.acos(i15 / 1000000) + Math.asin(i15 / 1000000) + Math.atan(i15 / 1000000) > 1.5d) {
                    i16++;
                }
                if (i15 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis4 > 2) {
                    break;
                }
                i17++;
                i15++;
                i7 = i2;
                i3 = i;
            }
            int i18 = i17 / 100;
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            int i19 = 0;
            for (int i20 = 1; i20 < 1000000 && SystemClock.uptimeMillis() - jUptimeMillis5 <= 2; i20++) {
                i19++;
            }
            return i + MyPlansAnalytics.COMMA_SEPARATOR + i6 + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + i10 + MyPlansAnalytics.COMMA_SEPARATOR + i13 + MyPlansAnalytics.COMMA_SEPARATOR + i14 + MyPlansAnalytics.COMMA_SEPARATOR + i16 + MyPlansAnalytics.COMMA_SEPARATOR + i18 + MyPlansAnalytics.COMMA_SEPARATOR + i19;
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
