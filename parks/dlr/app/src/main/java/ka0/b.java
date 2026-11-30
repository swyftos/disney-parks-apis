package ka0;

import com.google.common.base.s;
import java.math.RoundingMode;
import org.bouncycastle.asn1.BERTags;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class b {
    private static final double a = Math.log(2.0d);
    static final double[] b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static boolean a(double d, double d2, double d3) {
        f.d("tolerance", d3);
        if (Math.copySign(d - d2, 1.0d) <= d3 || d == d2) {
            return true;
        }
        return Double.isNaN(d) && Double.isNaN(d2);
    }

    public static boolean b(double d) {
        if (c.b(d)) {
            return d == 0.0d || 52 - Long.numberOfTrailingZeros(c.a(d)) <= Math.getExponent(d);
        }
        return false;
    }

    public static boolean c(double d) {
        if (d > 0.0d && c.b(d)) {
            long jA = c.a(d);
            if ((jA & (jA - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public static int d(double d, RoundingMode roundingMode) {
        boolean zC;
        boolean z = false;
        s.e(d > 0.0d && c.b(d), "x must be positive and finite");
        int exponent = Math.getExponent(d);
        if (!c.c(d)) {
            return d(d * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (a.a[roundingMode.ordinal()]) {
            case BERTags.BOOLEAN /* 1 */:
                f.g(c(d));
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case BERTags.INTEGER /* 2 */:
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case BERTags.BIT_STRING /* 3 */:
                z = !c(d);
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case BERTags.OCTET_STRING /* 4 */:
                z = exponent < 0;
                zC = c(d);
                z &= !zC;
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case BERTags.NULL /* 5 */:
                z = exponent >= 0;
                zC = c(d);
                z &= !zC;
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case BERTags.OBJECT_IDENTIFIER /* 6 */:
            case BERTags.OBJECT_DESCRIPTOR /* 7 */:
            case 8:
                double d2 = c.d(d);
                if (d2 * d2 > 2.0d) {
                    z = true;
                }
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }

    static double e(double d, RoundingMode roundingMode) {
        if (!c.b(d)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (a.a[roundingMode.ordinal()]) {
            case BERTags.BOOLEAN /* 1 */:
                f.g(b(d));
                return d;
            case BERTags.INTEGER /* 2 */:
                return (d >= 0.0d || b(d)) ? d : ((long) d) - 1;
            case BERTags.BIT_STRING /* 3 */:
                return (d <= 0.0d || b(d)) ? d : ((long) d) + 1;
            case BERTags.OCTET_STRING /* 4 */:
                return d;
            case BERTags.NULL /* 5 */:
                if (b(d)) {
                    return d;
                }
                return ((long) d) + ((long) (d > 0.0d ? 1 : -1));
            case BERTags.OBJECT_IDENTIFIER /* 6 */:
                return Math.rint(d);
            case BERTags.OBJECT_DESCRIPTOR /* 7 */:
                double dRint = Math.rint(d);
                return Math.abs(d - dRint) == 0.5d ? d + Math.copySign(0.5d, d) : dRint;
            case 8:
                double dRint2 = Math.rint(d);
                return Math.abs(d - dRint2) == 0.5d ? d : dRint2;
            default:
                throw new AssertionError();
        }
    }

    public static long f(double d, RoundingMode roundingMode) {
        double dE = e(d, roundingMode);
        f.a(((-9.223372036854776E18d) - dE < 1.0d) & (dE < 9.223372036854776E18d), d, roundingMode);
        return (long) dE;
    }
}
