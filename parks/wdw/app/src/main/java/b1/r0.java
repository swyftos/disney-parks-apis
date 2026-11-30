package b1;

import j3.TextLayoutResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lj3/b3;", "", "offset", "Lu3/i;", "a", "(Lj3/b3;I)Lu3/i;", "", "b", "(Lj3/b3;I)Z", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r0 {
    @NotNull
    public static final u3.i a(@NotNull TextLayoutResult b3Var, int i6) {
        return b(b3Var, i6) ? b3Var.y(i6) : b3Var.c(i6);
    }

    private static final boolean b(TextLayoutResult b3Var, int i6) {
        if (b3Var.getLayoutInput().getText().length() != 0) {
            int iQ = b3Var.q(i6);
            if (i6 != 0 && iQ == b3Var.q(i6 - 1)) {
                return false;
            }
            if (i6 != b3Var.getLayoutInput().getText().length() && iQ == b3Var.q(i6 + 1)) {
                return false;
            }
        }
        return true;
    }
}
