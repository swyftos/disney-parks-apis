package rd0;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class l extends z {
    @Override // rd0.s
    public boolean[] d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + y.r(str);
            } catch (com.google.zxing.h e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got " + length);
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
        boolean[] zArr = new boolean[67];
        int iB = s.b(zArr, 0, y.d, true);
        for (int i = 0; i <= 3; i++) {
            iB += s.b(zArr, iB, y.g[Character.digit(str.charAt(i), 10)], false);
        }
        int iB2 = iB + s.b(zArr, iB, y.e, false);
        for (int i2 = 4; i2 <= 7; i2++) {
            iB2 += s.b(zArr, iB2, y.g[Character.digit(str.charAt(i2), 10)], true);
        }
        s.b(zArr, iB2, y.d, true);
        return zArr;
    }

    @Override // rd0.s
    protected Collection<com.google.zxing.a> g() {
        return Collections.singleton(com.google.zxing.a.EAN_8);
    }
}
