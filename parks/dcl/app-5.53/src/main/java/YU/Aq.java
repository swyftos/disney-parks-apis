package YU;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Aq {
    static String UiOPWu = null;
    static String XaQxhz = null;
    static String hvkqOA = null;
    public static int lTK = 8610;

    static {
        AGY(false);
    }

    public static /* synthetic */ void AGY(boolean z) {
        if (z) {
            AGY(false);
        }
        UiOPWu = J.UuL("\txu\u007fA{\b");
        hvkqOA = J.UuL("\tsmcY+");
        XaQxhz = J.UuL("\u00043*i");
    }

    public static long prevPowerOfTwo(long j) {
        if (j == 0) {
            return 0L;
        }
        long j2 = j | (j >>> 1);
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        return j6 - (j6 >>> 1);
    }

    private static char qfDcM(char c) {
        if (c == '\\') {
            return '.';
        }
        if (c == '.') {
            return '\\';
        }
        return c;
    }

    public static String quantize(float[] fArr, float f, float f2, int i, int i2) {
        int length = fArr.length;
        StringBuilder sb = new StringBuilder();
        float f3 = (f2 - f) / i;
        for (int i3 = 0; i3 < length; i3++) {
            char cFloor = (char) (((int) Math.floor((fArr[i3] - f) / f3)) + i2);
            if (fArr[i3] == f2) {
                cFloor = (char) (i + i2);
            }
            sb.append(qfDcM(cFloor));
        }
        return sb.toString();
    }

    public static float shrinkCoef(float[] fArr, float f) {
        int length = fArr.length;
        Float[] fArr2 = new Float[length];
        int i = 0;
        while (i < length) {
            fArr2[i] = Float.valueOf(Math.abs(fArr[i]));
            i++;
            if (lTK <= 8609) {
                while (true) {
                    int i2 = lTK;
                    int i3 = i2 + 26;
                    if (i3 == 33) {
                        lTK = ((i2 * 125) >> 65) % 71;
                    } else if (i3 != 67) {
                        if (i3 == 85) {
                            lTK = ((i2 % 50) % 113) + i2;
                        }
                    }
                    lTK ^= 379;
                }
            }
        }
        Arrays.sort(fArr2);
        float fFloatValue = fArr2[(int) Math.floor((length - 1) * f)].floatValue();
        for (int i4 = 0; i4 < length; i4++) {
            if (Math.abs(fArr[i4]) < fFloatValue) {
                fArr[i4] = 0.0f;
            }
        }
        return fFloatValue;
    }
}
