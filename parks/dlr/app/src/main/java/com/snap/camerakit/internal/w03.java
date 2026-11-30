package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.net.ProtocolException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class w03 {
    public static ua3 a(String str) throws ProtocolException {
        qj0 qj0Var;
        int i;
        String strSubstring;
        vc0.j(str, "statusLine");
        if (rn.r(str, "HTTP/1.", false)) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                qj0Var = qj0.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                qj0Var = qj0.HTTP_1_1;
            }
        } else {
            if (!rn.r(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            qj0Var = qj0.HTTP_1_0;
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            String strSubstring2 = str.substring(i, i2);
            vc0.i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int i3 = Integer.parseInt(strSubstring2);
            if (str.length() <= i2) {
                strSubstring = Utils.Str.EMPTY_STRING;
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
                vc0.i(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
            return new ua3(qj0Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }
}
