package androidx.compose.foundation.lazy;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.CacheWindowLogic;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.foundation.lazy.layout.StickyItemsPlacement;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyList.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class LazyListKt$rememberLazyListMeasurePolicy$1$1 implements LazyLayoutMeasurePolicy {
    final /* synthetic */ int $beyondBoundsItemCount;
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ GraphicsContext $graphicsContext;
    final /* synthetic */ Alignment.Horizontal $horizontalAlignment;
    final /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ Function0<LazyListItemProvider> $itemProviderLambda;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ LazyListState $state;
    final /* synthetic */ StickyItemsPlacement $stickyItemsPlacement;
    final /* synthetic */ Alignment.Vertical $verticalAlignment;
    final /* synthetic */ Arrangement.Vertical $verticalArrangement;

    public static /* synthetic */ MeasureResult $r8$lambda$PElyazEzjopVBkQn4b832fFf4ic(LazyLayoutMeasureScope r0, long r1, int r3, int r4, int r5, int r6, Function1 r7) {
        return measure_0kLqBqw$lambda$3(r0, r1, r3, r4, r5, r6, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    LazyListKt$rememberLazyListMeasurePolicy$1$1(LazyListState r1, boolean r2, PaddingValues r3, boolean r4, Function0<? extends LazyListItemProvider> r5, Arrangement.Vertical r6, Arrangement.Horizontal r7, int r8, CoroutineScope r9, GraphicsContext r10, StickyItemsPlacement r11, Alignment.Horizontal r12, Alignment.Vertical r13) {
        this.$state = r1;
        this.$isVertical = r2;
        this.$contentPadding = r3;
        this.$reverseLayout = r4;
        this.$itemProviderLambda = r5;
        this.$verticalArrangement = r6;
        this.$horizontalArrangement = r7;
        this.$beyondBoundsItemCount = r8;
        this.$coroutineScope = r9;
        this.$graphicsContext = r10;
        this.$stickyItemsPlacement = r11;
        this.$horizontalAlignment = r12;
        this.$verticalAlignment = r13;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
    /* JADX INFO: renamed from: measure-0kLqBqw, reason: not valid java name */
    public final MeasureResult mo1162measure0kLqBqw(final LazyLayoutMeasureScope r39, final long r40) {
        ObservableScopeInvalidator.m1296attachToScopeimpl(this.$state.m1182getMeasurementScopeInvalidatorzYiylxw$foundation_release());
        if (this.$state.getHasLookaheadOccurred$foundation_release() == false) goto L5;
    L8:
        boolean r1 = true;
    L9:
        boolean r21 = r1;
        if (this.$isVertical == false) goto L12;
        Orientation r2 = Orientation.Vertical;
    L13:
        CheckScrollableContainerConstraintsKt.m382checkScrollableContainerConstraintsK40F9xA(r40, r2);
        if (this.$isVertical == false) goto L16;
        int r3 = r39.roundToPx-0680j_4(this.$contentPadding.mo957calculateLeftPaddingu2uoSUM(r39.getLayoutDirection()));
    L18:
        if (this.$isVertical == false) goto L20;
        int r5 = r39.roundToPx-0680j_4(this.$contentPadding.mo958calculateRightPaddingu2uoSUM(r39.getLayoutDirection()));
    L21:
        int r6 = r39.roundToPx-0680j_4(this.$contentPadding.mo959calculateTopPaddingD9Ej5fM());
        int r7 = r39.roundToPx-0680j_4(this.$contentPadding.mo956calculateBottomPaddingD9Ej5fM());
        final int r8 = r6 + r7;
        final int r9 = r3 + r5;
        boolean r10 = this.$isVertical;
        if (r10 == false) goto L24;
        int r11 = r8;
    L25:
        if (r10 == true) goto L27;
    L29:
        if (r10 == true) goto L31;
    L33:
        if (r10 == false) goto L35;
    L37:
        final int r12 = r5;
    L38:
        final int r13 = r11 - r12;
        final long r14 = ConstraintsKt.offset-NN6Ew-U(r40, -r9, -r8);
        final LazyListItemProvider r15 = (LazyListItemProvider) this.$itemProviderLambda.invoke();
        r15.getItemScope().setMaxSize(Constraints.getMaxWidth-impl(r14), Constraints.getMaxHeight-impl(r14));
        if (this.$isVertical == false) goto L45;
        Arrangement.Vertical r16 = this.$verticalArrangement;
        if (r16 == null) goto L43;
        float r17 = r16.mo860getSpacingD9Ej5fM();
    L48:
        final int r18 = r39.roundToPx-0680j_4(r17);
        final int r19 = r15.getItemCount();
        if (this.$isVertical == false) goto L51;
        int r110 = Constraints.getMaxHeight-impl(r40) - r8;
    L52:
        int r111 = r110;
        if (this.$reverseLayout == false) goto L63;
        if (r111 > 0) goto L63;
        boolean r112 = this.$isVertical;
        if (r112 == true) goto L60;
        r3 = r3 + r111;
    L60:
        if (r112 == false) goto L62;
        r6 = r6 + r111;
    L62:
        long r4 = IntOffset.constructor-impl((((long) r6) & 4294967295L) | (((long) r3) << 32));
    L64:
        final boolean r20 = this.$isVertical;
        final Alignment.Horizontal r22 = this.$horizontalAlignment;
        final long r36 = r4;
        final Alignment.Vertical r113 = this.$verticalAlignment;
        final boolean r114 = this.$reverseLayout;
        final LazyListState r23 = this.$state;
        LazyListMeasuredItemProvider r24 = new LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1(r14, r20, r15, r39, r19, r18, r22, r113, r114, r12, r13, r36, r23);
        Snapshot.Companion r25 = Snapshot.Companion;
        LazyListState r26 = this.$state;
        Snapshot r27 = r25.getCurrentThreadSnapshot();
        CacheWindowLogic r29 = null;
        if (r27 == null) goto L67;
        Function1 r28 = r27.getReadObserver();
    L68:
        Snapshot r115 = r25.makeCurrentNonObservable(r27);
        int r116 = r26.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(r15, r26.getFirstVisibleItemIndex());     // Catch: Throwable -> L84
        int r117 = r26.getFirstVisibleItemScrollOffset();     // Catch: Throwable -> L84
        Unit r30 = Unit.INSTANCE;     // Catch: Throwable -> L84
        r25.restoreNonObservable(r27, r115, r28);
        List<Integer> r210 = LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(r15, this.$state.getPinnedItems$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release());
        if (r39.isLookingAhead() == true) goto L75;
        if (r21 == false) goto L75;
        float r31 = this.$state.getScrollDeltaBetweenPasses$foundation_release();
    L76:
        LazyListMeasuredItemProvider r118 = r24;
        LazyListMeasureResult r32 = LazyListMeasureKt.m1169measureLazyListLCrQqZ4(r19, r118, r111, r12, r13, r18, r116, r117, r31, r14, this.$isVertical, this.$verticalArrangement, this.$horizontalArrangement, this.$reverseLayout, (Density) r39, this.$state.getItemAnimator$foundation_release(), this.$beyondBoundsItemCount, r210, r21, r39.isLookingAhead(), this.$state.getApproachLayoutInfo$foundation_release(), this.$coroutineScope, this.$state.m1183getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.$graphicsContext, this.$stickyItemsPlacement, new LazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0(r39, r40, r9, r8));
        LazyListState.applyMeasureResult$foundation_release$default(this.$state, r32, r39.isLookingAhead(), false, 4, null);
        Object r0 = this.$state.getPrefetchStrategy$foundation_release();
        if ((r0 instanceof CacheWindowLogic) == false) goto L79;
        r29 = (CacheWindowLogic) r0;
    L79:
        CacheWindowLogic r33 = r29;
        if (r33 == null) goto L83;
        LazyListKt.access$keepAroundItems(r33, r32.getVisibleItemsInfo(), r118);
    L83:
        return r32;
    L75:
        r31 = this.$state.getScrollToBeConsumed$foundation_release();
    L84:
        th = move-exception;
        r25.restoreNonObservable(r27, r115, r28);
        throw th;
    L67:
        r28 = null;
    L63:
        r4 = IntOffset.constructor-impl((((long) r6) & 4294967295L) | (((long) r3) << 32));
        goto L64
    L51:
        r110 = Constraints.getMaxWidth-impl(r40) - r9;
        goto L52
    L43:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null verticalArrangement when isVertical == true");
        throw new KotlinNothingValueException();
    L45:
        Arrangement.Horizontal r34 = this.$horizontalArrangement;
        if (r34 == null) goto L87;
        r17 = r34.mo860getSpacingD9Ej5fM();
        goto L48
    L87:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null horizontalAlignment when isVertical == false");
        throw new KotlinNothingValueException();
    L35:
        if (this.$reverseLayout == true) goto L37;
        r12 = r3;
        goto L38
    L31:
        if (this.$reverseLayout == false) goto L33;
        r12 = r7;
        goto L38
    L27:
        if (this.$reverseLayout == true) goto L29;
        r12 = r6;
        goto L38
    L24:
        r11 = r9;
        goto L25
    L20:
        r5 = r39.roundToPx-0680j_4(PaddingKt.calculateEndPadding(this.$contentPadding, r39.getLayoutDirection()));
        goto L21
    L16:
        r3 = r39.roundToPx-0680j_4(PaddingKt.calculateStartPadding(this.$contentPadding, r39.getLayoutDirection()));
        goto L18
    L12:
        r2 = Orientation.Horizontal;
        goto L13
    L5:
        if (r39.isLookingAhead() == true) goto L8;
        r1 = false;
        goto L9
    }

    private static final MeasureResult measure_0kLqBqw$lambda$3(LazyLayoutMeasureScope r0, long r1, int r3, int r4, int r5, int r6, Function1 r7) {
        return r0.layout(ConstraintsKt.constrainWidth-K40F9xA(r1, r5 + r3), ConstraintsKt.constrainHeight-K40F9xA(r1, r6 + r4), MapsKt.emptyMap(), r7);
    }
}
