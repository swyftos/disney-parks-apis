package p293w5;

import java.math.RoundingMode;
import p314y0.e;

/* JADX INFO: compiled from: DoubleMath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f57973a = Math.log(2.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final double[] f57974b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: renamed from: w5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DoubleMath.java */
    static /* synthetic */ class C0546a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f57975a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f57975a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57975a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57975a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57975a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57975a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57975a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57975a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57975a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static boolean a(double d10) {
        if (b.b(d10)) {
            return d10 == 0.0d || 52 - Long.numberOfTrailingZeros(b.a(d10)) <= Math.getExponent(d10);
        }
        return false;
    }

    static double b(double d10, RoundingMode roundingMode) {
        if (!b.b(d10)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (C0546a.f57975a[roundingMode.ordinal()]) {
            case 1:
                e.e(a(d10));
                return d10;
            case 2:
                return (d10 >= 0.0d || a(d10)) ? d10 : ((long) d10) - 1;
            case 3:
                return (d10 <= 0.0d || a(d10)) ? d10 : ((long) d10) + 1;
            case 4:
                return d10;
            case 5:
                if (a(d10)) {
                    return d10;
                }
                return ((long) d10) + ((long) (d10 > 0.0d ? 1 : -1));
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return Math.rint(d10);
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                double dRint = Math.rint(d10);
                return Math.abs(d10 - dRint) == 0.5d ? d10 + Math.copySign(0.5d, d10) : dRint;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                double dRint2 = Math.rint(d10);
                return Math.abs(d10 - dRint2) == 0.5d ? d10 : dRint2;
            default:
                throw new AssertionError();
        }
    }

    public static long c(double d10, RoundingMode roundingMode) {
        double dB = b(d10, roundingMode);
        e.a(((-9.223372036854776E18d) - dB < 1.0d) & (dB < 9.223372036854776E18d), d10, roundingMode);
        return (long) dB;
    }
}
