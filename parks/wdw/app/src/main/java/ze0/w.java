package ze0;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
final class w {
    private static final int[] c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};
    private final int[] a = new int[4];
    private final StringBuilder b = new StringBuilder();

    w() {
    }

    private int a(qe0.a aVar, int[] iArr, StringBuilder sb) throws com.google.zxing.m {
        int[] iArr2 = this.a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iK = aVar.k();
        int iJ = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 5 && iJ < iK; i2++) {
            int iJ2 = y.j(aVar, iArr2, iJ, y.h);
            sb.append((char) ((iJ2 % 10) + 48));
            for (int i3 : iArr2) {
                iJ += i3;
            }
            if (iJ2 >= 10) {
                i |= 1 << (4 - i2);
            }
            if (i2 != 4) {
                iJ = aVar.j(aVar.i(iJ));
            }
        }
        if (sb.length() != 5) {
            throw com.google.zxing.m.a();
        }
        if (d(sb.toString()) == c(i)) {
            return iJ;
        }
        throw com.google.zxing.m.a();
    }

    private static int c(int i) throws com.google.zxing.m {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == c[i2]) {
                return i2;
            }
        }
        throw com.google.zxing.m.a();
    }

    private static int d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i = length - 2; i >= 0; i -= 2) {
            iCharAt += charSequence.charAt(i) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            iCharAt2 += charSequence.charAt(i2) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    private static String e(String str) {
        String str2;
        byte b = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                switch (str.hashCode()) {
                    case 54118329:
                        if (!str.equals("90000")) {
                            b = -1;
                        }
                        break;
                    case 54395376:
                        b = !str.equals("99990") ? (byte) -1 : (byte) 1;
                        break;
                    case 54395377:
                        b = !str.equals("99991") ? (byte) -1 : (byte) 2;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        return null;
                    case 1:
                        return "Used";
                    case 2:
                        return "0.00";
                }
            }
        } else {
            str2 = "$";
        }
        int i = Integer.parseInt(str.substring(1));
        String strValueOf = String.valueOf(i / 100);
        int i2 = i % 100;
        return str2 + strValueOf + '.' + (i2 < 10 ? Constants.EMAIL_COMMUNICATION_PREFERENCE + i2 : String.valueOf(i2));
    }

    private static Map<com.google.zxing.s, Object> f(String str) {
        String strE;
        if (str.length() != 5 || (strE = e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.zxing.s.class);
        enumMap.put(com.google.zxing.s.SUGGESTED_PRICE, strE);
        return enumMap;
    }

    com.google.zxing.r b(int i, qe0.a aVar, int[] iArr) throws com.google.zxing.m {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        String string = sb.toString();
        Map<com.google.zxing.s, Object> mapF = f(string);
        float f = i;
        com.google.zxing.r rVar = new com.google.zxing.r(string, null, new com.google.zxing.t[]{new com.google.zxing.t((iArr[0] + iArr[1]) / 2.0f, f), new com.google.zxing.t(iA, f)}, com.google.zxing.a.UPC_EAN_EXTENSION);
        if (mapF != null) {
            rVar.h(mapF);
        }
        return rVar;
    }
}
