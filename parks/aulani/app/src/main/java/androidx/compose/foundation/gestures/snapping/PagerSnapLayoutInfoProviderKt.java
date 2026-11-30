package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.pager.PagerSnapDistance;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: PagerSnapLayoutInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000\u001a\u0014\u0010\t\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH\u0002\u001a\f\u0010\f\u001a\u00020\b*\u00020\u0003H\u0002\u001a\u0017\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082\b\u001a8\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0000¨\u0006\u0018"}, d2 = {"SnapLayoutInfoProvider", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "pagerState", "Landroidx/compose/foundation/pager/PagerState;", "pagerSnapDistance", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "calculateFinalSnappingBound", "Lkotlin/Function3;", "", "isScrollingForward", "", "velocity", "dragGestureDelta", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "snapPositionalThreshold", "flingVelocity", "lowerBoundOffset", "upperBoundOffset", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PagerSnapLayoutInfoProviderKt {
    public static final /* synthetic */ boolean access$isScrollingForward(PagerState r0, float r1) {
        return isScrollingForward(r0, r1);
    }

    private static final void debugLog(Function0<String> r0) {
    }

    public static final SnapLayoutInfoProvider SnapLayoutInfoProvider(final PagerState r1, final PagerSnapDistance r2, final Function3<? super Float, ? super Float, ? super Float, Float> r3) {
        return new AnonymousClass1(r1, r3, r2);
    }

    private static final boolean isScrollingForward(PagerState r2, float r3) {
        boolean r0 = r2.getLayoutInfo().getReverseLayout();
        if (r2.isNotGestureAction$foundation_release() == false) goto L5;
        float r4 = -r3;
    L7:
        if (r4 <= 0.0f) goto L9;
        boolean r5 = true;
    L10:
        if (r5 == false) goto L12;
        if (r0 == false) goto L12;
    L14:
        return true;
    L12:
        if (r5 == true) goto L15;
        if (r0 == false) goto L14;
    L15:
        return false;
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = dragGestureDelta(r2);
        goto L7
    }

    private static final float dragGestureDelta(PagerState r4) {
        if (r4.getLayoutInfo().getOrientation() != Orientation.Horizontal) goto L7;
        return Float.intBitsToFloat((int) (r4.m1395getUpDownDifferenceF1C5BW0$foundation_release() >> 32));
    L7:
        return Float.intBitsToFloat((int) (r4.m1395getUpDownDifferenceF1C5BW0$foundation_release() & 4294967295L));
    }

    public static final float calculateFinalSnappingBound(PagerState r4, LayoutDirection r5, float r6, float r7, float r8, float r9) {
        boolean r0 = isScrollingForward(r4, r7);
        if (r4.getLayoutInfo().getOrientation() != Orientation.Vertical) goto L6;
    L11:
        int r10 = r4.getLayoutInfo().getPageSize();
        if (r10 != 0) goto L14;
        float r2 = 0.0f;
    L15:
        float r11 = r2 - ((int) r2);
        int r12 = LazyListSnapLayoutInfoProviderKt.calculateFinalSnappingItem(r4.getDensity$foundation_release(), r7);
        if (FinalSnappingItem.m775equalsimpl0(r12, FinalSnappingItem.Companion.m779getClosestItembbeMdSM()) == false) goto L29;
        if (Math.abs(r11) <= r6) goto L22;
        if (r0 == true) goto L30;
    L33:
        return r8;
    L30:
        return r9;
    L22:
        if (Math.abs(r2) < Math.abs(r4.getPositionThresholdFraction$foundation_release())) goto L26;
        if (r0 == false) goto L30;
    L26:
        if (Math.abs(r8) >= Math.abs(r9)) goto L30;
    L29:
        if (FinalSnappingItem.m775equalsimpl0(r12, FinalSnappingItem.Companion.m780getNextItembbeMdSM()) == true) goto L30;
        if (FinalSnappingItem.m775equalsimpl0(r12, FinalSnappingItem.Companion.m781getPreviousItembbeMdSM()) == true) goto L33;
        return 0.0f;
    L14:
        r2 = dragGestureDelta(r4) / r10;
        goto L15
    L6:
        if (r5 == LayoutDirection.Ltr) goto L11;
        if (r0 == true) goto L10;
        r0 = true;
        goto L11
    L10:
        r0 = false;
        goto L11
    }
}
