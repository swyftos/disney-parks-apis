package l3;

import g3.x2;
import g3.y2;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lg3/x2;", "target", "deleted", "a", "(JJ)J", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {
    public static final long a(long j6, long j7) {
        int iJ;
        int iL = x2.l(j6);
        int iK = x2.k(j6);
        if (x2.p(j7, j6)) {
            if (x2.d(j7, j6)) {
                iL = x2.l(j7);
                iK = iL;
            } else {
                if (x2.d(j6, j7)) {
                    iJ = x2.j(j7);
                } else if (x2.e(j7, iL)) {
                    iL = x2.l(j7);
                    iJ = x2.j(j7);
                } else {
                    iK = x2.l(j7);
                }
                iK -= iJ;
            }
        } else if (iK > x2.l(j7)) {
            iL -= x2.j(j7);
            iJ = x2.j(j7);
            iK -= iJ;
        }
        return y2.b(iL, iK);
    }
}
