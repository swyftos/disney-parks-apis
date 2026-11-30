package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f00 {
    public final t41 a;
    public long b;

    public f00(t41 t41Var) {
        vc0.j(t41Var, "source");
        this.a = t41Var;
        this.b = 262144L;
    }

    public final ff a() throws EOFException {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String strB = this.a.b(this.b);
            this.b -= (long) strB.length();
            if (strB.length() == 0) {
                return new ff((String[]) arrayList.toArray(new String[0]));
            }
            int iB = rn.b(strB, ':', 1, false, 4);
            if (iB != -1) {
                String strSubstring = strB.substring(0, iB);
                vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = strB.substring(iB + 1);
                vc0.i(strSubstring2, "this as java.lang.String).substring(startIndex)");
                arrayList.add(strSubstring);
                arrayList.add(rn.v(strSubstring2).toString());
            } else if (strB.charAt(0) == ':') {
                String strSubstring3 = strB.substring(1);
                vc0.i(strSubstring3, "this as java.lang.String).substring(startIndex)");
                arrayList.add(Utils.Str.EMPTY_STRING);
                arrayList.add(rn.v(strSubstring3).toString());
            } else {
                arrayList.add(Utils.Str.EMPTY_STRING);
                arrayList.add(rn.v(strB).toString());
            }
        }
    }
}
