package a1;

import g3.TextLayoutResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lg3/u2;", "", "offset", "Lr3/i;", "a", "(Lg3/u2;I)Lr3/i;", "", "b", "(Lg3/u2;I)Z", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r0 {
    public static final r3.i a(TextLayoutResult u2Var, int i6) {
        return b(u2Var, i6) ? u2Var.y(i6) : u2Var.c(i6);
    }

    private static final boolean b(TextLayoutResult u2Var, int i6) {
        if (u2Var.getLayoutInput().getText().length() != 0) {
            int iQ = u2Var.q(i6);
            if (i6 != 0 && iQ == u2Var.q(i6 - 1)) {
                return false;
            }
            if (i6 != u2Var.getLayoutInput().getText().length() && iQ == u2Var.q(i6 + 1)) {
                return false;
            }
        }
        return true;
    }
}
