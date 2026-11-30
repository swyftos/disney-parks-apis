package rd0;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class j extends z {
    @Override // rd0.s
    public boolean[] d(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + y.r(str);
            } catch (com.google.zxing.h e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got " + length);
            }
            try {
                if (!y.i(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (com.google.zxing.h unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        s.c(str);
        int i = i.j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iB = s.b(zArr, 0, y.d, true);
        for (int i2 = 1; i2 <= 6; i2++) {
            int iDigit = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                iDigit += 10;
            }
            iB += s.b(zArr, iB, y.h[iDigit], false);
        }
        int iB2 = iB + s.b(zArr, iB, y.e, false);
        for (int i3 = 7; i3 <= 12; i3++) {
            iB2 += s.b(zArr, iB2, y.g[Character.digit(str.charAt(i3), 10)], true);
        }
        s.b(zArr, iB2, y.d, true);
        return zArr;
    }

    @Override // rd0.s
    protected Collection<com.google.zxing.a> g() {
        return Collections.singleton(com.google.zxing.a.EAN_13);
    }
}
