package p009o0;

import g3.v2;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003*\u0018\b\u0000\u0010\u0006\"\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0007"}, d2 = {"Lg3/v2;", "", "b", "(Lg3/v2;)Z", "Lg3/e$d;", "Lg3/k;", "LinkRange", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p5 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(v2 v2Var) {
        if (v2Var != null) {
            return v2Var.getStyle() == null && v2Var.getFocusedStyle() == null && v2Var.getHoveredStyle() == null && v2Var.getPressedStyle() == null;
        }
        return true;
    }
}
