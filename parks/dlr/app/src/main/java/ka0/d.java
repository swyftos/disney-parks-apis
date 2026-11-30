package ka0;

import com.google.common.base.s;
import com.google.common.primitives.g;
import java.math.RoundingMode;
import org.bouncycastle.asn1.BERTags;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class d {
    static final byte[] a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};
    static final int[] b = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    static final int[] c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};
    private static final int[] d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};
    static int[] e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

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
                a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static int a(int i, int i2) {
        long j = ((long) i) + ((long) i2);
        int i3 = (int) j;
        f.b(j == ((long) i3), "checkedAdd", i, i2);
        return i3;
    }

    public static int b(int i, int i2) {
        long j = ((long) i) * ((long) i2);
        int i3 = (int) j;
        f.b(j == ((long) i3), "checkedMultiply", i, i2);
        return i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int c(int i, int i2, RoundingMode roundingMode) {
        s.s(roundingMode);
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (a.a[roundingMode.ordinal()]) {
            case BERTags.BOOLEAN /* 1 */:
                f.g(i4 == 0);
                return i3;
            case BERTags.INTEGER /* 2 */:
                return i3;
            case BERTags.BIT_STRING /* 3 */:
                if (i5 >= 0) {
                    return i3;
                }
                return i3 + i5;
            case BERTags.OCTET_STRING /* 4 */:
                return i3 + i5;
            case BERTags.NULL /* 5 */:
                if (i5 <= 0) {
                    return i3;
                }
                return i3 + i5;
            case BERTags.OBJECT_IDENTIFIER /* 6 */:
            case BERTags.OBJECT_DESCRIPTOR /* 7 */:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i3 & 1) != 0))) {
                            return i3;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i3;
                }
                return i3 + i5;
            default:
                throw new AssertionError();
        }
    }

    public static boolean d(int i) {
        return (i > 0) & ((i & (i + (-1))) == 0);
    }

    static int e(int i, int i2) {
        return (~(~(i - i2))) >>> 31;
    }

    public static int f(int i, RoundingMode roundingMode) {
        f.f("x", i);
        switch (a.a[roundingMode.ordinal()]) {
            case BERTags.BOOLEAN /* 1 */:
                f.g(d(i));
                break;
            case BERTags.INTEGER /* 2 */:
            case BERTags.BIT_STRING /* 3 */:
                break;
            case BERTags.OCTET_STRING /* 4 */:
            case BERTags.NULL /* 5 */:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case BERTags.OBJECT_IDENTIFIER /* 6 */:
            case BERTags.OBJECT_DESCRIPTOR /* 7 */:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + e((-1257966797) >>> iNumberOfLeadingZeros, i);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static int g(int i, int i2) {
        if (i2 > 0) {
            int i3 = i % i2;
            return i3 >= 0 ? i3 : i3 + i2;
        }
        throw new ArithmeticException("Modulus " + i2 + " must be > 0");
    }

    public static int h(int i, int i2) {
        return g.o(((long) i) + ((long) i2));
    }

    public static int i(int i, int i2) {
        return g.o(((long) i) * ((long) i2));
    }
}
