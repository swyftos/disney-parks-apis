package x2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0003\u001a\u00020\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"Lz2/t0;", "a", "(Lz2/t0;)Lz2/t0;", "rootLookaheadDelegate", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b0 {
    @NotNull
    public static final z2.t0 a(@NotNull z2.t0 t0Var) {
        z2.j0 layoutNode = t0Var.getLayoutNode();
        while (true) {
            z2.j0 j0VarA0 = layoutNode.A0();
            if ((j0VarA0 != null ? j0VarA0.getLookaheadRoot() : null) == null) {
                z2.t0 lookaheadDelegate = layoutNode.w0().getLookaheadDelegate();
                Intrinsics.checkNotNull(lookaheadDelegate);
                return lookaheadDelegate;
            }
            z2.j0 j0VarA1 = layoutNode.A0();
            z2.j0 lookaheadRoot = j0VarA1 != null ? j0VarA1.getLookaheadRoot() : null;
            Intrinsics.checkNotNull(lookaheadRoot);
            if (lookaheadRoot.getIsVirtualLookaheadRoot()) {
                layoutNode = layoutNode.A0();
                Intrinsics.checkNotNull(layoutNode);
            } else {
                z2.j0 j0VarA2 = layoutNode.A0();
                Intrinsics.checkNotNull(j0VarA2);
                layoutNode = j0VarA2.getLookaheadRoot();
                Intrinsics.checkNotNull(layoutNode);
            }
        }
    }
}
