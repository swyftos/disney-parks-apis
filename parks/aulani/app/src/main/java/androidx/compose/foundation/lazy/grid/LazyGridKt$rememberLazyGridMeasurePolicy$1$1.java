package androidx.compose.foundation.lazy.grid;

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
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyGrid.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class LazyGridKt$rememberLazyGridMeasurePolicy$1$1 implements LazyLayoutMeasurePolicy {
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ GraphicsContext $graphicsContext;
    final /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ Function0<LazyGridItemProvider> $itemProviderLambda;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ LazyGridSlotsProvider $slots;
    final /* synthetic */ LazyGridState $state;
    final /* synthetic */ StickyItemsPlacement $stickyItemsScrollBehavior;
    final /* synthetic */ Arrangement.Vertical $verticalArrangement;

    /* JADX INFO: renamed from: $r8$lambda$-T0tftXa8kk9CcmwtVUK9Mjg9cI, reason: not valid java name */
    public static /* synthetic */ int m1210$r8$lambda$T0tftXa8kk9CcmwtVUK9Mjg9cI(LazyGridSpanLayoutProvider r0, int r1) {
        return measure_0kLqBqw$lambda$4(r0, r1);
    }

    public static /* synthetic */ MeasureResult $r8$lambda$MXM1jPCKQe6c_KDCvWFr8NEgY2Q(LazyLayoutMeasureScope r0, long r1, int r3, int r4, int r5, int r6, Function1 r7) {
        return measure_0kLqBqw$lambda$6(r0, r1, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ ArrayList $r8$lambda$_EyBfQ4M6klc8Pdg4N_s6Ou9FzU(LazyGridSpanLayoutProvider r0, LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 r1, int r2) {
        return measure_0kLqBqw$lambda$3(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    LazyGridKt$rememberLazyGridMeasurePolicy$1$1(LazyGridState r1, boolean r2, PaddingValues r3, boolean r4, Function0<? extends LazyGridItemProvider> r5, LazyGridSlotsProvider r6, Arrangement.Vertical r7, Arrangement.Horizontal r8, CoroutineScope r9, GraphicsContext r10, StickyItemsPlacement r11) {
        this.$state = r1;
        this.$isVertical = r2;
        this.$contentPadding = r3;
        this.$reverseLayout = r4;
        this.$itemProviderLambda = r5;
        this.$slots = r6;
        this.$verticalArrangement = r7;
        this.$horizontalArrangement = r8;
        this.$coroutineScope = r9;
        this.$graphicsContext = r10;
        this.$stickyItemsScrollBehavior = r11;
    }

    /* JADX WARN: Type inference failed for: r21v1, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1] */
    /* JADX WARN: Type inference failed for: r26v0, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1] */
    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
    /* JADX INFO: renamed from: measure-0kLqBqw */
    public final MeasureResult mo1162measure0kLqBqw(final LazyLayoutMeasureScope r46, final long r47) {
        ObservableScopeInvalidator.m1296attachToScopeimpl(this.$state.m1220getMeasurementScopeInvalidatorzYiylxw$foundation_release());
        if (this.$state.getHasLookaheadOccurred$foundation_release() == false) goto L5;
    L8:
        boolean r35 = true;
    L10:
        if (this.$isVertical == false) goto L12;
        Orientation r1 = Orientation.Vertical;
    L13:
        CheckScrollableContainerConstraintsKt.m382checkScrollableContainerConstraintsK40F9xA(r47, r1);
        if (this.$isVertical == false) goto L16;
        int r2 = r46.roundToPx-0680j_4(this.$contentPadding.mo957calculateLeftPaddingu2uoSUM(r46.getLayoutDirection()));
    L18:
        if (this.$isVertical == false) goto L20;
        int r3 = r46.roundToPx-0680j_4(this.$contentPadding.mo958calculateRightPaddingu2uoSUM(r46.getLayoutDirection()));
    L21:
        int r4 = r46.roundToPx-0680j_4(this.$contentPadding.mo959calculateTopPaddingD9Ej5fM());
        int r5 = r46.roundToPx-0680j_4(this.$contentPadding.mo956calculateBottomPaddingD9Ej5fM());
        final int r15 = r4 + r5;
        final int r6 = r2 + r3;
        boolean r7 = this.$isVertical;
        if (r7 == false) goto L24;
        int r8 = r15;
    L25:
        if (r7 == true) goto L27;
    L29:
        if (r7 == true) goto L31;
    L33:
        if (r7 == false) goto L35;
    L37:
        int r19 = r3;
    L38:
        final int r20 = r8 - r19;
        long r9 = ConstraintsKt.offset-NN6Ew-U(r47, -r6, -r15);
        final LazyGridItemProvider r10 = (LazyGridItemProvider) this.$itemProviderLambda.invoke();
        final LazyGridSpanLayoutProvider r11 = r10.getSpanLayoutProvider();
        Density r12 = (Density) r46;
        final LazyGridSlots r23 = this.$slots.mo1195invoke0kLqBqw(r12, r9);
        int r13 = r23.getSizes().length;
        r11.setSlotsPerLine(r13);
        if (this.$isVertical == false) goto L45;
        Arrangement.Vertical r14 = this.$verticalArrangement;
        if (r14 == null) goto L43;
        float r16 = r14.mo860getSpacingD9Ej5fM();
    L48:
        final int r21 = r46.roundToPx-0680j_4(r16);
        final int r24 = r10.getItemCount();
        if (this.$isVertical == false) goto L51;
        int r17 = Constraints.getMaxHeight-impl(r47) - r15;
    L52:
        int r18 = r17;
        if (this.$reverseLayout == false) goto L63;
        if (r18 > 0) goto L63;
        boolean r110 = this.$isVertical;
        if (r110 == true) goto L60;
        r2 = r2 + r18;
    L60:
        if (r110 == false) goto L62;
        r4 = r4 + r18;
    L62:
        long r22 = IntOffset.constructor-impl((((long) r4) & 4294967295L) | (((long) r2) << 32));
    L64:
        final LazyGridState r25 = this.$state;
        final boolean r26 = this.$isVertical;
        final boolean r27 = this.$reverseLayout;
        final int r28 = r19;
        final long r111 = r22;
        final ?? r29 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1(r10, r46, r21, r25, r26, r27, r28, r20, r111);
        final boolean r30 = this.$isVertical;
        final ?? r210 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1(r30, r23, r24, r21, r29, r11);
        Function1 r31 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0(r11, r210);
        Function1 r32 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda1(r11);
        Snapshot.Companion r33 = Snapshot.Companion;
        LazyGridState r34 = this.$state;
        Snapshot r36 = r33.getCurrentThreadSnapshot();
        if (r36 == null) goto L67;
        Function1 r112 = r36.getReadObserver();
    L68:
        Snapshot r113 = r33.makeCurrentNonObservable(r36);
        int r37 = r34.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(r10, r34.getFirstVisibleItemIndex());     // Catch: Throwable -> L90
        if (r37 < r24) goto L74;
        if (r24 <= 0) goto L74;
        int r38 = r11.getLineIndexOfItem(r24 - 1);     // Catch: Throwable -> L90
        int r211 = 0;
    L75:
        int r212 = r38;
        Unit r39 = Unit.INSTANCE;     // Catch: Throwable -> L90
        r33.restoreNonObservable(r36, r113, r112);
        List<Integer> r310 = LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(r10, this.$state.getPinnedItems$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release());
        if (r46.isLookingAhead() == true) goto L81;
        if (r35 == false) goto L81;
        float r40 = this.$state.getScrollDeltaBetweenPasses$foundation_release();
    L82:
        LazyGridMeasuredLineProvider r41 = (LazyGridMeasuredLineProvider) r210;
        LazyGridMeasureResult r42 = LazyGridMeasureKt.m1214measureLazyGridt1x4au0(r24, r41, (LazyGridMeasuredItemProvider) r29, r18, r19, r20, r21, r212, r211, r40, r9, this.$isVertical, this.$verticalArrangement, this.$horizontalArrangement, this.$reverseLayout, r12, this.$state.getItemAnimator$foundation_release(), r13, r310, r35, r46.isLookingAhead(), this.$state.getApproachLayoutInfo$foundation_release(), this.$coroutineScope, this.$state.m1221getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.$graphicsContext, r31, r32, this.$stickyItemsScrollBehavior, new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2(r46, r47, r6, r15));
        LazyGridState.applyMeasureResult$foundation_release$default(this.$state, r42, r46.isLookingAhead(), false, 4, null);
        Object r0 = this.$state.getPrefetchStrategy$foundation_release();
        if ((r0 instanceof CacheWindowLogic) == false) goto L85;
        CacheWindowLogic r114 = (CacheWindowLogic) r0;
    L86:
        if (r114 == null) goto L89;
        LazyGridKt.access$keepAroundItems(r114, r42.getOrientation(), r42.getVisibleItemsInfo(), r41);
    L89:
        return r42;
    L85:
        r114 = null;
    L81:
        r40 = this.$state.getScrollToBeConsumed$foundation_release();
    L74:
        r38 = r11.getLineIndexOfItem(r37);     // Catch: Throwable -> L90
        r211 = r34.getFirstVisibleItemScrollOffset();     // Catch: Throwable -> L90
    L90:
        th = move-exception;
        r33.restoreNonObservable(r36, r113, r112);
        throw th;
    L67:
        r112 = null;
    L63:
        r22 = IntOffset.constructor-impl((((long) r2) << 32) | (((long) r4) & 4294967295L));
        goto L64
    L51:
        r17 = Constraints.getMaxWidth-impl(r47) - r6;
        goto L52
    L43:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null verticalArrangement when isVertical == true");
        throw new KotlinNothingValueException();
    L45:
        Arrangement.Horizontal r115 = this.$horizontalArrangement;
        if (r115 == null) goto L93;
        r16 = r115.mo860getSpacingD9Ej5fM();
        goto L48
    L93:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null horizontalArrangement when isVertical == false");
        throw new KotlinNothingValueException();
    L35:
        if (this.$reverseLayout == true) goto L37;
        r19 = r2;
        goto L38
    L31:
        if (this.$reverseLayout == false) goto L33;
        r19 = r5;
        goto L38
    L27:
        if (this.$reverseLayout == true) goto L29;
        r19 = r4;
        goto L38
    L24:
        r8 = r6;
        goto L25
    L20:
        r3 = r46.roundToPx-0680j_4(PaddingKt.calculateEndPadding(this.$contentPadding, r46.getLayoutDirection()));
        goto L21
    L16:
        r2 = r46.roundToPx-0680j_4(PaddingKt.calculateStartPadding(this.$contentPadding, r46.getLayoutDirection()));
        goto L18
    L12:
        r1 = Orientation.Horizontal;
        goto L13
    L5:
        if (r46.isLookingAhead() == true) goto L8;
        r35 = false;
        goto L10
    }

    private static final ArrayList measure_0kLqBqw$lambda$3(LazyGridSpanLayoutProvider r8, LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 r9, int r10) {
        LazyGridSpanLayoutProvider.LineConfiguration r11 = r8.getLineConfiguration(r10);
        int r12 = r11.getFirstItemIndex();
        ArrayList r0 = new ArrayList(r11.getSpans().size());
        List<GridItemSpan> r13 = r11.getSpans();
        int r1 = r13.size();
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L5;
        int r4 = GridItemSpan.m1191getCurrentLineSpanimpl(r13.get(r2).m1194unboximpl());
        r0.add(TuplesKt.to(Integer.valueOf(r12), Constraints.box-impl(r9.m1218childConstraintsJhjzzOo$foundation_release(r3, r4))));
        r12 = r12 + 1;
        r3 = r3 + r4;
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    private static final int measure_0kLqBqw$lambda$4(LazyGridSpanLayoutProvider r0, int r1) {
        return r0.getLineIndexOfItem(r1);
    }

    private static final MeasureResult measure_0kLqBqw$lambda$6(LazyLayoutMeasureScope r0, long r1, int r3, int r4, int r5, int r6, Function1 r7) {
        return r0.layout(ConstraintsKt.constrainWidth-K40F9xA(r1, r5 + r3), ConstraintsKt.constrainHeight-K40F9xA(r1, r6 + r4), MapsKt.emptyMap(), r7);
    }
}
