package le0;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class j extends z {
    @Override // le0.s
    public boolean[] d(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + y.r(str);
            } catch (vd0.h e) {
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
            } catch (vd0.h unused) {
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

    @Override // le0.s
    protected Collection<vd0.a> g() {
        return Collections.singleton(vd0.a.EAN_13);
    }
}
