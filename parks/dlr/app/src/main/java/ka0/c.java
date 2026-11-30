package ka0;

import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class c {
    static long a(double d) {
        s.e(b(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    static boolean b(double d) {
        return Math.getExponent(d) <= 1023;
    }

    static boolean c(double d) {
        return Math.getExponent(d) >= -1022;
    }

    static double d(double d) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
    }
}
