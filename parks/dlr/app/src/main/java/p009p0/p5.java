package p009p0;

import j3.c3;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003*\u0018\b\u0000\u0010\u0006\"\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0007"}, d2 = {"Lj3/c3;", "", "b", "(Lj3/c3;)Z", "Lj3/e$d;", "Lj3/p;", "LinkRange", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p5 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(c3 c3Var) {
        if (c3Var != null) {
            return c3Var.getStyle() == null && c3Var.getFocusedStyle() == null && c3Var.getHoveredStyle() == null && c3Var.getPressedStyle() == null;
        }
        return true;
    }
}
