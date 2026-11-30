package le0;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class l extends z {
    @Override // le0.s
    public boolean[] d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + y.r(str);
            } catch (vd0.h e) {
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
            } catch (vd0.h unused) {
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

    @Override // le0.s
    protected Collection<vd0.a> g() {
        return Collections.singleton(vd0.a.EAN_8);
    }
}
