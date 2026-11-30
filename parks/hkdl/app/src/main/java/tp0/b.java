package tp0;

import java.math.BigInteger;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class b {
    public static BigInteger a(String str) {
        return b(new fp0.b().a(str));
    }

    public static BigInteger b(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    public static String c(BigInteger bigInteger) {
        return new fp0.b().e(e(bigInteger));
    }

    public static String d(BigInteger bigInteger, int i) {
        return new fp0.b().e(f(bigInteger, i));
    }

    public static byte[] e(BigInteger bigInteger) {
        if (bigInteger.signum() >= 0) {
            byte[] byteArray = bigInteger.toByteArray();
            return (bigInteger.bitLength() % 8 == 0 && byteArray[0] == 0 && byteArray.length > 1) ? vp0.a.n(byteArray, 1, byteArray.length - 1) : byteArray;
        }
        throw new IllegalArgumentException("Cannot convert negative values to an unsigned magnitude byte array: " + bigInteger);
    }

    public static byte[] f(BigInteger bigInteger, int i) {
        byte[] bArrE = e(bigInteger);
        return i > bArrE.length ? vp0.a.d(new byte[i - bArrE.length], bArrE) : bArrE;
    }
}
