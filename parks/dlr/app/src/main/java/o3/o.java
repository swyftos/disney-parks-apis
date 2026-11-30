package o3;

import j3.e3;
import j3.f3;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lj3/e3;", "target", "deleted", "a", "(JJ)J", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {
    public static final long a(long j6, long j7) {
        int iJ;
        int iL = e3.l(j6);
        int iK = e3.k(j6);
        if (e3.p(j7, j6)) {
            if (e3.d(j7, j6)) {
                iL = e3.l(j7);
                iK = iL;
            } else {
                if (e3.d(j6, j7)) {
                    iJ = e3.j(j7);
                } else if (e3.e(j7, iL)) {
                    iL = e3.l(j7);
                    iJ = e3.j(j7);
                } else {
                    iK = e3.l(j7);
                }
                iK -= iJ;
            }
        } else if (iK > e3.l(j7)) {
            iL -= e3.j(j7);
            iJ = e3.j(j7);
            iK -= iJ;
        }
        return f3.b(iL, iK);
    }
}
