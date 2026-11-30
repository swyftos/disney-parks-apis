package kl0;

import io.jsonwebtoken.JwtParser;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {
    static String a;
    static String b;
    static String c;
    public static char[] d;

    static {
        f(false);
    }

    private static char a(char c2) {
        if (c2 == '\\') {
            return JwtParser.SEPARATOR_CHAR;
        }
        return c2 == '.' ? AbstractJsonLexerKt.STRING_ESC : c2;
    }

    public static long b(long j) {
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

    public static String c(float[] fArr, float f, float f2, int i, int i2) {
        int length = fArr.length;
        StringBuilder sb = new StringBuilder();
        float f3 = (f2 - f) / i;
        for (int i3 = 0; i3 < length; i3++) {
            char cFloor = (char) (((int) Math.floor((fArr[i3] - f) / f3)) + i2);
            if (fArr[i3] == f2) {
                cFloor = (char) (i + i2);
            }
            sb.append(a(cFloor));
        }
        return sb.toString();
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String d(String str) {
        if (d == null) {
            d = new char[32767];
            int i = 3;
            for (int i2 = 0; i2 < 32767; i2++) {
                i = ((i + (i ^ i2)) + 81) % 63;
                d[i2] = (char) i;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < str.length(); i3++) {
            cArr[i3] = (char) (cArr[i3] + ((char) (charArray[i3] ^ d[i3])));
        }
        return new String(cArr);
    }

    public static float e(float[] fArr, float f) {
        int length = fArr.length;
        Float[] fArr2 = new Float[length];
        for (int i = 0; i < length; i++) {
            fArr2[i] = Float.valueOf(Math.abs(fArr[i]));
        }
        Arrays.sort(fArr2);
        float fFloatValue = fArr2[(int) Math.floor((length - 1) * f)].floatValue();
        for (int i2 = 0; i2 < length; i2++) {
            if (Math.abs(fArr[i2]) < fFloatValue) {
                fArr[i2] = 0.0f;
            }
        }
        return fFloatValue;
    }

    public static /* synthetic */ void f(boolean z) {
        if (z) {
            f(false);
        }
        a = d("0aq~^U\u0000");
        b = d("=*.h");
        c = d("0jibF\u0005");
    }
}
