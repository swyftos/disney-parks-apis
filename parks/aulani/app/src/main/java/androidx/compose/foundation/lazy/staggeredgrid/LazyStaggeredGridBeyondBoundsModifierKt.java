package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyStaggeredGridBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"rememberLazyStaggeredGridBeyondBoundsState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyStaggeredGridBeyondBoundsModifierKt {
    public static final LazyLayoutBeyondBoundsState rememberLazyStaggeredGridBeyondBoundsState(LazyStaggeredGridState r3, Composer r4, int r5) {
        ComposerKt.sourceInformationMarkerStart(r4, -363070453, "C(rememberLazyStaggeredGridBeyondBoundsState)N(state)26@980L61:LazyStaggeredGridBeyondBoundsModifier.kt#fzvcnm");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-363070453, r5, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridBeyondBoundsState (LazyStaggeredGridBeyondBoundsModifier.kt:25)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r4, -1018349592, "CC(remember):LazyStaggeredGridBeyondBoundsModifier.kt#9igjgp");
        if (((r5 & 14) ^ 6) <= 4) goto L10;
        if (r4.changed(r3) == false) goto L10;
    L11:
        boolean r6 = true;
    L13:
        Object r0 = r4.rememberedValue();
        if (r6 == false) goto L16;
    L17:
        r0 = new LazyStaggeredGridBeyondBoundsState(r3);
        r4.updateRememberedValue(r0);
    L18:
        LazyStaggeredGridBeyondBoundsState r1 = (LazyStaggeredGridBeyondBoundsState) r0;
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (ComposerKt.isTraceInProgress() == false) goto L21;
        ComposerKt.traceEventEnd();
    L21:
        ComposerKt.sourceInformationMarkerEnd(r4);
        return r1;
    L16:
        if (r0 != Composer.Companion.getEmpty()) goto L18;
    L10:
        if ((r5 & 6) == 4) goto L11;
        r6 = false;
        goto L13
    }
}
