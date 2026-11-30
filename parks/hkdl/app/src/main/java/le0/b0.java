package le0;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b0 extends z {
    @Override // le0.s
    public boolean[] d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + y.r(a0.s(str));
            } catch (vd0.h e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got " + length);
            }
            try {
                if (!y.i(a0.s(str))) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (vd0.h unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        s.c(str);
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            throw new IllegalArgumentException("Number system must be 0 or 1");
        }
        int i = a0.k[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iB = s.b(zArr, 0, y.d, true);
        for (int i2 = 1; i2 <= 6; i2++) {
            int iDigit2 = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                iDigit2 += 10;
            }
            iB += s.b(zArr, iB, y.h[iDigit2], false);
        }
        s.b(zArr, iB, y.f, false);
        return zArr;
    }

    @Override // le0.s
    protected Collection<vd0.a> g() {
        return Collections.singleton(vd0.a.UPC_E);
    }
}
