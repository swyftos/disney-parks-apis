package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zi4 extends w64 {
    /* JADX WARN: Code duplicated, block: B:18:0x0072 A[PHI: r8
  0x0072: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v3 java.lang.String) binds: [B:17:0x0070, B:33:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    public static String a(String str) {
        vc0.j(str, "<this>");
        if (rn.l("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        pz5 pz5VarG = rn.g(str, new String[]{"\r\n", "\n", "\r"}, false, 0);
        ld ldVar = new ld(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = pz5VarG.iterator();
        while (it.hasNext()) {
            arrayList.add(ldVar.a(it.next()));
        }
        List listB = ss5.b(arrayList);
        int length = str.length();
        listB.size();
        int size = listB.size() - 1;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : listB) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            String str2 = (String) obj;
            String strSubstring = null;
            if ((i == 0 || i == size) && rn.l(str2)) {
                str2 = strSubstring;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    char cCharAt = str2.charAt(i3);
                    if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && str2.startsWith("|", i3)) {
                    strSubstring = str2.substring(i3 + 1);
                    vc0.i(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
            i = i2;
        }
        String string = ((StringBuilder) wy4.g(arrayList2, new StringBuilder(length), "\n", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, -1, "...", null)).toString();
        vc0.i(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }
}
