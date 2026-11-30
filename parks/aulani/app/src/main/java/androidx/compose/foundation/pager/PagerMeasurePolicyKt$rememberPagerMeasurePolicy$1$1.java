package androidx.compose.foundation.pager;

import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PagerMeasurePolicy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 implements LazyLayoutMeasurePolicy {
    final /* synthetic */ int $beyondViewportPageCount;
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Alignment.Horizontal $horizontalAlignment;
    final /* synthetic */ Function0<PagerLazyLayoutItemProvider> $itemProviderLambda;
    final /* synthetic */ Orientation $orientation;
    final /* synthetic */ Function0<Integer> $pageCount;
    final /* synthetic */ PageSize $pageSize;
    final /* synthetic */ float $pageSpacing;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ SnapPosition $snapPosition;
    final /* synthetic */ PagerState $state;
    final /* synthetic */ Alignment.Vertical $verticalAlignment;

    /* JADX INFO: renamed from: $r8$lambda$v4UHRSNe-JsJwx2-Ev-7Tc20o8Q, reason: not valid java name */
    public static /* synthetic */ MeasureResult m1389$r8$lambda$v4UHRSNeJsJwx2Ev7Tc20o8Q(LazyLayoutMeasureScope r0, long r1, int r3, int r4, int r5, int r6, Function1 r7) {
        return measure_0kLqBqw$lambda$2(r0, r1, r3, r4, r5, r6, r7);
    }

    PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1(PagerState r1, Orientation r2, PaddingValues r3, boolean r4, float r5, PageSize r6, Function0<PagerLazyLayoutItemProvider> r7, Function0<Integer> r8, Alignment.Vertical r9, Alignment.Horizontal r10, int r11, SnapPosition r12, CoroutineScope r13) {
        this.$state = r1;
        this.$orientation = r2;
        this.$contentPadding = r3;
        this.$reverseLayout = r4;
        this.$pageSpacing = r5;
        this.$pageSize = r6;
        this.$itemProviderLambda = r7;
        this.$pageCount = r8;
        this.$verticalAlignment = r9;
        this.$horizontalAlignment = r10;
        this.$beyondViewportPageCount = r11;
        this.$snapPosition = r12;
        this.$coroutineScope = r13;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
    /* JADX INFO: renamed from: measure-0kLqBqw */
    public final MeasureResult mo1162measure0kLqBqw(final LazyLayoutMeasureScope r39, final long r40) {
        ObservableScopeInvalidator.m1296attachToScopeimpl(this.$state.m1392getMeasurementScopeInvalidatorzYiylxw$foundation_release());
        if (this.$orientation != Orientation.Vertical) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        Orientation r5 = Orientation.Vertical;
    L9:
        CheckScrollableContainerConstraintsKt.m382checkScrollableContainerConstraintsK40F9xA(r40, r5);
        if (r1 == false) goto L12;
        int r6 = r39.roundToPx-0680j_4(this.$contentPadding.mo957calculateLeftPaddingu2uoSUM(r39.getLayoutDirection()));
    L13:
        if (r1 == false) goto L15;
        int r7 = r39.roundToPx-0680j_4(this.$contentPadding.mo958calculateRightPaddingu2uoSUM(r39.getLayoutDirection()));
    L16:
        int r8 = r39.roundToPx-0680j_4(this.$contentPadding.mo959calculateTopPaddingD9Ej5fM());
        int r9 = r39.roundToPx-0680j_4(this.$contentPadding.mo956calculateBottomPaddingD9Ej5fM());
        final int r10 = r8 + r9;
        final int r11 = r6 + r7;
        if (r1 == false) goto L19;
        int r12 = r10;
    L20:
        if (r1 == true) goto L22;
    L24:
        if (r1 == true) goto L26;
    L28:
        if (r1 == false) goto L30;
    L32:
        int r17 = r7;
    L33:
        int r18 = r12 - r17;
        long r22 = ConstraintsKt.offset-NN6Ew-U(r40, -r11, -r10);
        Density r13 = (Density) r39;
        this.$state.setDensity$foundation_release(r13);
        int r14 = r39.roundToPx-0680j_4(this.$pageSpacing);
        if (r1 == false) goto L36;
        int r15 = Constraints.getMaxHeight-impl(r40) - r10;
    L38:
        if (this.$reverseLayout == false) goto L47;
        if (r15 > 0) goto L47;
        if (r1 == true) goto L44;
        r6 = r6 + r15;
    L44:
        if (r1 == false) goto L46;
        r8 = r8 + r15;
    L46:
        long r16 = ((long) r6) << 32;
        long r19 = IntOffset.constructor-impl((((long) r8) & 4294967295L) | r16);
    L48:
        long r20 = r19;
        int r110 = RangesKt.coerceAtLeast(this.$pageSize.calculateMainAxisPageSize(r13, r15, r14), 0);
        PagerState r2 = this.$state;
        if (this.$orientation != Orientation.Vertical) goto L51;
        int r25 = Constraints.getMaxWidth-impl(r22);
    L53:
        if (this.$orientation == Orientation.Vertical) goto L55;
        int r27 = Constraints.getMaxHeight-impl(r22);
    L56:
        r2.m1396setPremeasureConstraintsBRTryo0$foundation_release(ConstraintsKt.Constraints$default(0, r25, 0, r27, 5, null));
        PagerLazyLayoutItemProvider r21 = (PagerLazyLayoutItemProvider) this.$itemProviderLambda.invoke();
        int r111 = (r15 + r17) + r18;
        Snapshot.Companion r3 = Snapshot.Companion;
        PagerState r23 = this.$state;
        SnapPosition r112 = this.$snapPosition;
        Snapshot r24 = r3.getCurrentThreadSnapshot();
        if (r24 == null) goto L59;
        Function1 r113 = r24.getReadObserver();
    L60:
        Function1 r4 = r113;
        Snapshot r26 = r3.makeCurrentNonObservable(r24);
        int r28 = r23.matchScrollPositionWithKey$foundation_release(r21, r23.getCurrentPage());     // Catch: Throwable -> L64
        int r114 = PagerKt.currentPageOffset(r112, r111, r110, r14, r17, r18, r23.getCurrentPage(), r23.getCurrentPageOffsetFraction(), r23.getPageCount());     // Catch: Throwable -> L64
        Unit r29 = Unit.INSTANCE;     // Catch: Throwable -> L64
        r3.restoreNonObservable(r24, r26, r4);
        List<Integer> r210 = LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(r21, this.$state.getPinnedPages$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release());
        MutableIntObjectMap r211 = IntObjectMapKt.mutableIntObjectMapOf();
        int r115 = ((Number) this.$pageCount.invoke()).intValue();
        MutableState<Unit> r116 = this.$state.m1393getPlacementScopeInvalidatorzYiylxw$foundation_release();
        int r30 = r17;
        int r31 = r15;
        PagerMeasureResult r32 = PagerMeasureKt.m1387measurePagerBiYVr7A(r39, r115, r21, r31, r30, r18, r14, r28, r114, r22, this.$orientation, this.$verticalAlignment, this.$horizontalAlignment, this.$reverseLayout, r20, r110, this.$beyondViewportPageCount, r210, this.$snapPosition, r116, this.$coroutineScope, new PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0(r39, r40, r11, r10), r211);
        PagerState.applyMeasureResult$foundation_release$default(this.$state, r32, r39.isLookingAhead(), false, 4, null);
        return r32;
    L64:
        th = move-exception;
        r3.restoreNonObservable(r24, r26, r4);
        throw th;
    L59:
        r113 = null;
        goto L60
    L55:
        r27 = r110;
        goto L56
    L51:
        r25 = r110;
    L47:
        r19 = IntOffset.constructor-impl((((long) r6) << 32) | (((long) r8) & 4294967295L));
        goto L48
    L36:
        r15 = Constraints.getMaxWidth-impl(r40) - r11;
        goto L38
    L30:
        if (this.$reverseLayout == true) goto L32;
        r17 = r6;
        goto L33
    L26:
        if (this.$reverseLayout == false) goto L28;
        r17 = r9;
        goto L33
    L22:
        if (this.$reverseLayout == true) goto L24;
        r17 = r8;
        goto L33
    L19:
        r12 = r11;
        goto L20
    L15:
        r7 = r39.roundToPx-0680j_4(PaddingKt.calculateEndPadding(this.$contentPadding, r39.getLayoutDirection()));
        goto L16
    L12:
        r6 = r39.roundToPx-0680j_4(PaddingKt.calculateStartPadding(this.$contentPadding, r39.getLayoutDirection()));
        goto L13
    L8:
        r5 = Orientation.Horizontal;
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    private static final MeasureResult measure_0kLqBqw$lambda$2(LazyLayoutMeasureScope r0, long r1, int r3, int r4, int r5, int r6, Function1 r7) {
        return r0.layout(ConstraintsKt.constrainWidth-K40F9xA(r1, r5 + r3), ConstraintsKt.constrainHeight-K40F9xA(r1, r6 + r4), MapsKt.emptyMap(), r7);
    }
}
