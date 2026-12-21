package YU;

import Eiv.EEG.NFc;
import GWu.SMg;
import android.util.Pair;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Fs {
    static String AKuhwx = null;
    static String AfIBNr = null;
    static String UYlNBz = null;
    static String VFsrgc = null;
    static SMg XACRKt = null;
    public static int aGq = 5091;
    static String eSdgfk = null;
    static String eqfXBn = null;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String iTTQEp = null;
    static String nWjBkm = null;
    static NFc nXxWOS = null;
    public static int xKr = 5536;
    static String xwGJAA;

    static {
        Ult(false);
    }

    public static /* synthetic */ void Ult(boolean z) {
        if (z) {
            Ult(false);
        }
        VFsrgc = J.UuL("\b18bTz\t");
        UYlNBz = J.UuL("\u001b=");
        eSdgfk = J.UuL("e~lJ[aNGCGO");
        AfIBNr = J.UuL("\u0013&=!\u0007d\u001a\u0006\u0004\u001bN\u001c\u000bI\u0017\u000ep");
        AKuhwx = J.UuL("\b18lGa\t");
        xwGJAA = J.UuL("hs{`GpD@^\t[B@^CY#TO|a");
        iTTQEp = J.UuL("\b18b\\l\t");
        nWjBkm = J.UuL("g|qcPf\u0001JD\tldz\r\\YlSK{sY\\T\u0000\u0019");
        XACRKt = J.UuL("\u0010&=!\u0007d\u001a\u0006\u0004\u001bN\u001c\u000b\u0003\u001eM8\u0015J3%C");
        eqfXBn = J.UuL("\u0011&");
        nXxWOS = J.UuL("ex{`QgE\u0019\njGBH\u0005");
    }

    private static Z<String, Integer, Long> Vjqmkc(float[] fArr) {
        Pair<Float, Float> pairWRsbaN = wRsbaN(fArr);
        float fFloatValue = ((Float) pairWRsbaN.first).floatValue();
        float fFloatValue2 = ((Float) pairWRsbaN.second).floatValue();
        String strEncode = J.encode(Aq.quantize(fArr, fFloatValue, fFloatValue2, 60, 65));
        int length = strEncode.length();
        long jCrc32 = UF.crc32(strEncode);
        float fEjBwva = ejBwva(fFloatValue);
        float fEjBwva2 = ejBwva(fFloatValue2);
        return new Z<>(String.format(Locale.US, AfIBNr, Float.valueOf(fEjBwva), Float.valueOf(fEjBwva2), Long.valueOf(jCrc32), strEncode), Integer.valueOf(length), Long.valueOf(((long) Math.round((fEjBwva * 100.0f) + (fEjBwva2 * 100.0f))) + jCrc32));
    }

    private static float ejBwva(float f) {
        return Math.round(f * 100.0f) / 100.0f;
    }

    public static Pair<String, Long> encode(float[] fArr) {
        return encode(fArr, 0.6f);
    }

    public static Pair<String, Long> encode(float[] fArr, float f) {
        String str;
        long jLongValue;
        String str2 = "";
        String str3 = xwGJAA;
        long j = 0;
        try {
            float[] fArr2 = new float[fArr.length];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            Z<String, Integer, Long> zVjqmkc = Vjqmkc(fArr);
            int iIntValue = zVjqmkc.second.intValue();
            Z<String, Integer, Long> zNgxzQO = ngxzQO(fArr2, f);
            if (iIntValue - zNgxzQO.second.intValue() < 20) {
                str = zVjqmkc.first;
                try {
                    jLongValue = zVjqmkc.third.longValue();
                } catch (Exception e) {
                    e = e;
                    str2 = str;
                    String message = e.getMessage();
                    O.e(eSdgfk, nWjBkm + message, new Throwable[0]);
                    str3 = str3 + UYlNBz + message;
                    str = str2;
                    jLongValue = 0;
                }
            } else {
                String str4 = zNgxzQO.first;
                try {
                    jLongValue = zNgxzQO.third.longValue();
                    str = str4;
                } catch (Exception e2) {
                    str2 = str4;
                    e = e2;
                    String message2 = e.getMessage();
                    O.e(eSdgfk, nWjBkm + message2, new Throwable[0]);
                    str3 = str3 + UYlNBz + message2;
                    str = str2;
                    jLongValue = 0;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        if (str.isEmpty()) {
            O.e(eSdgfk, str3, new Throwable[0]);
            str = eqfXBn + str3;
        } else {
            j = jLongValue;
        }
        return new Pair<>(str, Long.valueOf(j));
    }

    private static Z<String, Integer, Long> ngxzQO(float[] fArr, float f) {
        Uw.vKmZji(fArr);
        Aq.shrinkCoef(fArr, f);
        float f2 = fArr[0];
        float[] fArr2 = new float[fArr.length - 1];
        System.arraycopy(fArr, 1, fArr2, 0, fArr.length - 1);
        Pair<Float, Float> pairWRsbaN = wRsbaN(fArr2);
        float fFloatValue = ((Float) pairWRsbaN.first).floatValue();
        float fFloatValue2 = ((Float) pairWRsbaN.second).floatValue();
        String strEncode = J.encode(Aq.quantize(fArr2, fFloatValue, fFloatValue2, 60, 65));
        int length = strEncode.length();
        long jCrc32 = UF.crc32(strEncode);
        float fEjBwva = ejBwva(fFloatValue);
        float fEjBwva2 = ejBwva(fFloatValue2);
        float fEjBwva3 = ejBwva(f2);
        return new Z<>(String.format(Locale.US, XACRKt, Float.valueOf(fEjBwva), Float.valueOf(fEjBwva2), Float.valueOf(fEjBwva3), Long.valueOf(jCrc32), strEncode), Integer.valueOf(length), Long.valueOf(((long) Math.round((fEjBwva * 100.0f) + (fEjBwva2 * 100.0f) + (fEjBwva3 * 100.0f))) + jCrc32));
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0019
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static android.util.Pair<java.lang.Float, java.lang.Float> wRsbaN(float[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            int r2 = r7.length
            r3 = r1
        L5:
            if (r0 >= r2) goto L68
            r4 = r7[r0]
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 >= 0) goto L60
            int r1 = YU.Fs.aGq
            r5 = 5090(0x13e2, float:7.133E-42)
            if (r1 > r5) goto L5e
            int r1 = YU.Fs.xKr
            r5 = 5535(0x159f, float:7.756E-42)
            if (r1 > r5) goto L4d
        L19:
            int r1 = YU.Fs.xKr
            int r5 = r1 + 52
            r6 = 82
            if (r5 == r6) goto L3b
            r6 = 194(0xc2, float:2.72E-43)
            if (r5 == r6) goto L35
            r6 = 237(0xed, float:3.32E-43)
            if (r5 == r6) goto L2e
            r6 = 297(0x129, float:4.16E-43)
            if (r5 == r6) goto L45
            goto L19
        L2e:
            int r1 = r1 * 114
            int r1 = r1 % 95
            YU.Fs.xKr = r1
            goto L4d
        L35:
            int r7 = r1 >> 119
            int r7 = r7 + r1
            r7 = r7 ^ 2755(0xac3, float:3.86E-42)
            goto L43
        L3b:
            int r7 = YU.Fs.xKr
            r7 = r7 ^ 1771(0x6eb, float:2.482E-42)
            int r7 = r7 % 46
            int r7 = r7 >> 40
        L43:
            YU.Fs.xKr = r7
        L45:
            int r7 = YU.Fs.xKr
            int r7 = r7 + r1
            r7 = r7 ^ 4256(0x10a0, float:5.964E-42)
            YU.Fs.xKr = r7
            goto L3b
        L4d:
            int r1 = YU.Fs.aGq
            int r5 = r1 + 39
            r6 = 18
            if (r5 == r6) goto L56
            goto L4d
        L56:
            r1 = r1 ^ 5280(0x14a0, float:7.399E-42)
            int r1 = r1 % 84
            int r1 = r1 >> 11
            YU.Fs.aGq = r1
        L5e:
            r1 = r4
            goto L65
        L60:
            int r5 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r5 <= 0) goto L65
            r3 = r4
        L65:
            int r0 = r0 + 1
            goto L5
        L68:
            android.util.Pair r7 = new android.util.Pair
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            r7.<init>(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: YU.Fs.wRsbaN(float[]):android.util.Pair");
    }
}
