package androidx.compose.foundation;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ae\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/e;", "Ld0/z1;", "state", "Ld0/j1;", "orientation", "", "enabled", "reverseScrolling", "Ld0/w0;", "flingBehavior", "Lf0/m;", "interactionSource", "useLocalOverscrollFactory", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Ld0/s;", "bringIntoViewSpec", "a", "(Landroidx/compose/ui/e;Ld0/z1;Ld0/j1;ZZLd0/w0;Lf0/m;ZLandroidx/compose/foundation/OverscrollEffect;Ld0/s;)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x2 {
    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, @NotNull p001d0.z1 z1Var, @NotNull p001d0.j1 j1Var, boolean z5, boolean z6, @Nullable p001d0.w0 w0Var, @Nullable f0.m mVar, boolean z7, @Nullable OverscrollEffect overscrollEffect, @Nullable p001d0.s sVar) {
        return d0.a(eVar, j1Var).then(new ScrollingContainerElement(z1Var, j1Var, z5, z6, w0Var, mVar, sVar, z7, overscrollEffect));
    }
}
