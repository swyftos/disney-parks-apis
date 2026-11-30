package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class uf {
    public static final yn3 a;
    public static final String[] b;
    public static final String[] c;
    public static final String[] d;

    static {
        yn3 yn3Var = new yn3(by0.b("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n"));
        yn3Var.c = "PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n";
        a = yn3Var;
        b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        c = new String[64];
        String[] strArr = new String[n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            vc0.i(binaryString, "toBinaryString(it)");
            String strReplace = bf3.k("%8s", binaryString).replace(' ', '0');
            vc0.i(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
            strArr[i] = strReplace;
        }
        d = strArr;
        String[] strArr2 = c;
        strArr2[0] = Utils.Str.EMPTY_STRING;
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i2 = iArr[0];
        strArr2[i2 | 8] = ej1.a(new StringBuilder(), strArr2[i2], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = iArr2[i3];
            int i5 = iArr[0];
            String[] strArr3 = c;
            int i6 = i5 | i4;
            strArr3[i6] = strArr3[i5] + '|' + strArr3[i4];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i5]);
            sb.append('|');
            strArr3[i6 | 8] = ej1.a(sb, strArr3[i4], "|PADDED");
        }
        int length = c.length;
        for (int i7 = 0; i7 < length; i7++) {
            String[] strArr4 = c;
            if (strArr4[i7] == null) {
                strArr4[i7] = d[i7];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    public static String a(boolean z, int i, int i2, int i3, int i4) {
        String strH;
        String str;
        String[] strArr = b;
        String strK = i3 < strArr.length ? strArr[i3] : bf3.k("0x%02x", Integer.valueOf(i3));
        if (i4 == 0) {
            strH = Utils.Str.EMPTY_STRING;
        } else if (i3 == 2 || i3 == 3) {
            strH = d[i4];
        } else if (i3 == 4 || i3 == 6) {
            strH = i4 == 1 ? "ACK" : d[i4];
        } else if (i3 == 7 || i3 == 8) {
            strH = d[i4];
        } else {
            String[] strArr2 = c;
            if (i4 < strArr2.length) {
                str = strArr2[i4];
                vc0.d(str);
            } else {
                str = d[i4];
            }
            if (i3 != 5 || (i4 & 4) == 0) {
                strH = (i3 != 0 || (i4 & 32) == 0) ? str : rn.h(str, "PRIORITY", "COMPRESSED");
            } else {
                strH = rn.h(str, "HEADERS", "PUSH_PROMISE");
            }
        }
        return bf3.k("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), strK, strH);
    }
}
