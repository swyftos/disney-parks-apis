package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a5\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00030\u0007¢\u0006\u0002\b\bH\u0082\b¢\u0006\u0002\u0010\t\u001a\u001d\u0010\n\u001a\u00020\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0002¢\u0006\u0002\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0082\b\u001a£\u0001\u0010\u0014\u001a\u00020\u0015*\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u000200H\u0000¢\u0006\u0004\b1\u00102\u001a,\u00103\u001a\u00020\u0015*\u0002042\u0006\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0001H\u0002\u001aK\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019*\u0002042\u0012\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001aH\u0002¢\u0006\u0002\u0010@\u001aG\u0010A\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019*\u0002042\u0006\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u00012\u0018\u0010D\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110EH\u0082\b\u001aR\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019*\u0002042\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u00072!\u0010G\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010K\u001a\u00020\u0001H\u0082\b\u001a7\u0010L\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00192\b\b\u0002\u0010M\u001a\u00020\u00012\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u00110\u0007H\u0082\b\u001a(\u0010O\u001a\u00020\u0011*\u00020P2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110\u0007H\u0082\b¢\u0006\u0004\bQ\u0010R\u001a\u0014\u0010S\u001a\u00020\u0011*\u0002072\u0006\u0010T\u001a\u00020\u001aH\u0002\u001a\u001b\u0010U\u001a\u00020\u001a*\u0002072\u0006\u0010V\u001a\u00020PH\u0002¢\u0006\u0004\bW\u0010X\u001a\u0016\u0010Y\u001a\u00020\u001a*\u0002072\b\b\u0002\u0010Z\u001a\u00020\u001aH\u0000\u001a2\u0010[\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\f2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u001a0\u0007H\u0082\b¢\u0006\u0002\u0010\\\u001a\f\u0010]\u001a\u00020\u001a*\u000207H\u0002\u001a!\u0010^\u001a\u000207*\u0002072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0007H\u0082\b\u001a\u001c\u0010_\u001a\u00020\u0011*\u0002042\u0006\u0010`\u001a\u0002072\u0006\u0010a\u001a\u00020\u001aH\u0002\u001a\u001c\u0010b\u001a\u00020\u001a*\u0002042\u0006\u0010c\u001a\u00020\u001a2\u0006\u0010d\u001a\u00020\u001aH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010e\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"DebugLoggingEnabled", "", "withDebugLogging", "T", "scope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "debugRender", "", "", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "([Lkotlin/collections/ArrayDeque;)Ljava/lang/String;", "debugLog", "", "message", "Lkotlin/Function0;", "measureStaggeredGrid", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "pinnedItems", "", "", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "reverseLayout", "contentOffset", "Landroidx/compose/ui/unit/IntOffset;", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "isInLookaheadScope", "isLookingAhead", "approachLayoutInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "measureStaggeredGrid-C6celF4", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;ZZLandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;Landroidx/compose/ui/graphics/GraphicsContext;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "measure", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "initialScrollDelta", "initialItemIndices", "", "initialItemOffsets", "canRestartMeasure", "calculateVisibleItems", "measuredItems", "itemScrollOffsets", "mainAxisLayoutSize", "minOffset", "maxOffset", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[Lkotlin/collections/ArrayDeque;[IIII)Ljava/util/List;", "itemsRetainedForLookahead", "lastVisibleItemIndex", "itemsCount", "position", "Lkotlin/Function2;", "calculateExtraItems", "filter", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "itemIndex", "beforeVisibleBounds", "fastForEach", "reverse", "action", "forEach", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "forEach-nIS5qE8", "(JLkotlin/jvm/functions/Function1;)V", "offsetBy", "delta", "maxInRange", "indexRange", "maxInRange-jy6DScQ", "([IJ)I", "indexOfMinValue", "minBound", "indexOfMinBy", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "indexOfMaxValue", "transform", "ensureIndicesInRange", "indices", "itemCount", "findPreviousItemIndex", "item", "lane", "Unset", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyStaggeredGridMeasureKt {
    private static final boolean DebugLoggingEnabled = false;
    private static final int Unset = Integer.MIN_VALUE;

    public static /* synthetic */ Unit $r8$lambda$JV1I7JiyJ8OVo7vV3ynQCk0mlJw(LazyStaggeredGridMeasureContext r0, List r1, LazyLayoutMeasureScope r2, Placeable.PlacementScope r3) {
        return measure$lambda$49$lambda$48(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$TEnZS_MsrRyBOF3ff2Rq0csrNTw(Placeable.PlacementScope r0) {
        return measure$lambda$49$lambda$4(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$wGfpSkGjLcgNwZ30_KD5GXMW9ak(List r0, LazyStaggeredGridMeasureContext r1, LazyLayoutMeasureScope r2, Placeable.PlacementScope r3) {
        return measure$lambda$49$lambda$48$lambda$47(r0, r1, r2, r3);
    }

    private static final void debugLog(Function0<String> r0) {
    }

    private static final <T> T withDebugLogging(LazyLayoutMeasureScope r0, Function1<? super LazyLayoutMeasureScope, ? extends T> r1) {
        return (T) r1.invoke(r0);
    }

    private static final String debugRender(ArrayDeque<LazyStaggeredGridMeasuredItem>[] r0) {
        return "";
    }

    /* JADX INFO: renamed from: measureStaggeredGrid-C6celF4, reason: not valid java name */
    public static final LazyStaggeredGridMeasureResult m1342measureStaggeredGridC6celF4(LazyLayoutMeasureScope r22, LazyStaggeredGridState r23, List<Integer> r24, LazyStaggeredGridItemProvider r25, LazyStaggeredGridSlots r26, long r27, boolean r29, boolean r30, long r31, int r33, int r34, int r35, int r36, CoroutineScope r37, boolean r38, boolean r39, LazyStaggeredGridLayoutInfo r40, GraphicsContext r41) {
        LazyStaggeredGridMeasureContext r0 = new LazyStaggeredGridMeasureContext(r23, r24, r25, r26, r27, r29, r22, r33, r31, r35, r36, r30, r34, r37, r38, r39, r40, r41, null);
        int[] r2 = r23.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(r25, r23.getScrollPosition$foundation_release().getIndices());
        int[] r3 = r23.getScrollPosition$foundation_release().getScrollOffsets();
        if (r2.length == r0.getLaneCount()) goto L18;
        r0.getLaneInfo().reset();
        int r4 = r0.getLaneCount();
        int[] r5 = new int[r4];
        int r8 = 0;
    L6:
        if (r8 >= r4) goto L16;
        if (r8 >= r2.length) goto L12;
        int r9 = r2[r8];
        if (r9 == (-1)) goto L12;
    L15:
        r5[r8] = r9;
        r0.getLaneInfo().setLane(r5[r8], r8);
        r8 = r8 + 1;
    L12:
        if (r8 != 0) goto L14;
        r9 = 0;
        goto L15
    L14:
        r9 = m1341maxInRangejy6DScQ(r5, SpanRange.m1354constructorimpl(0, r8)) + 1;
        goto L15
    L16:
        r2 = r5;
    L18:
        if (r3.length == r0.getLaneCount()) goto L31;
        int r6 = r0.getLaneCount();
        int[] r7 = new int[r6];
        int r10 = 0;
    L21:
        if (r10 >= r6) goto L29;
        if (r10 >= r3.length) goto L25;
        int r11 = r3[r10];
    L28:
        r7[r10] = r11;
        r10 = r10 + 1;
        goto L21
    L25:
        if (r10 != 0) goto L27;
        r11 = 0;
        goto L28
    L27:
        r11 = r7[r10 - 1];
        goto L28
    L29:
        r3 = r7;
    L31:
        return measure(r0, Math.round(r23.scrollToBeConsumed$foundation_release(r39)), r2, r3, true);
    }

    private static final LazyStaggeredGridMeasureResult measure(LazyStaggeredGridMeasureContext r46, int r47, int[] r48, int[] r49, boolean r50) {
        final LazyStaggeredGridMeasureContext r0 = r46;
        LazyLayoutMeasureScope r6 = r0.getMeasureScope();
        int r12 = r0.getItemProvider().getItemCount();
        if (r12 > 0) goto L5;
    L480:
        int r21 = Constraints.getMinWidth-impl(r46.m1334getConstraintsmsEJaDk());
        int r22 = Constraints.getMinHeight-impl(r46.m1334getConstraintsmsEJaDk());
        LazyLayoutItemAnimator<LazyStaggeredGridMeasuredItem> r19 = r46.getState().getItemAnimator$foundation_release();
        ArrayList r23 = new ArrayList();
        LazyLayoutKeyIndexMap r24 = r46.getMeasuredItemProvider().getKeyIndexMap();
        LazyStaggeredGridMeasureProvider r1 = r46.getMeasuredItemProvider();
        LazyStaggeredGridMeasureProvider r25 = r1;
        r19.onMeasured(0, r21, r22, r23, r24, r25, r46.isVertical(), r6.isLookingAhead(), r46.getLaneCount(), r46.isInLookaheadScope(), 0, 0, r46.getCoroutineScope(), r46.getGraphicsContext());
        if (r6.isLookingAhead() == true) goto L485;
        long r2 = r46.getState().getItemAnimator$foundation_release().m1250getMinSizeToFitDisappearingItemsYbymL2g();
        if (IntSize.equals-impl0(r2, IntSize.Companion.getZero-YbymL2g()) == true) goto L485;
        r21 = ConstraintsKt.constrainWidth-K40F9xA(r46.m1334getConstraintsmsEJaDk(), (int) (r2 >> 32));
        r22 = ConstraintsKt.constrainHeight-K40F9xA(r46.m1334getConstraintsmsEJaDk(), (int) (r2 & 4294967295L));
    L485:
        MeasureResult r4 = MeasureScope.layout$default(r6, r21, r22, null, new LazyStaggeredGridMeasureKt$$ExternalSyntheticLambda1(), 4, null);
        boolean r7 = r46.isVertical();
        List r13 = CollectionsKt.emptyList();
        int r3 = Constraints.getMinWidth-impl(r46.m1334getConstraintsmsEJaDk());
        long r5 = ((long) r3) << 32;
        return new LazyStaggeredGridMeasureResult(r48, r49, 0.0f, r4, 0.0f, false, r7, false, r46.getResolvedSlots(), r46.getItemProvider().getSpanProvider(), (Density) r6, r12, r13, IntSize.constructor-impl((((long) Constraints.getMinHeight-impl(r46.m1334getConstraintsmsEJaDk())) & 4294967295L) | r5), -r46.getBeforeContentPadding(), r46.getMainAxisAvailableSize() + r46.getAfterContentPadding(), r46.getBeforeContentPadding(), r46.getAfterContentPadding(), r46.getMainAxisSpacing(), r46.getCoroutineScope(), null);
    L5:
        if (r0.getLaneCount() == 0) goto L480;
        int[] r10 = Arrays.copyOf(r48, r48.length);
        String r8 = "copyOf(...)";
        Intrinsics.checkNotNullExpressionValue(r10, "copyOf(...)");
        int[] r11 = Arrays.copyOf(r49, r49.length);
        Intrinsics.checkNotNullExpressionValue(r11, "copyOf(...)");
        ensureIndicesInRange(r0, r10, r12);
        offsetBy(r11, -r47);
        int r9 = r0.getLaneCount();
        ArrayDeque[] r14 = new ArrayDeque[r9];
        int r15 = 0;
    L8:
        if (r15 >= r9) goto L10;
        r14[r15] = new ArrayDeque(16);
        r15 = r15 + 1;
        goto L8
    L10:
        offsetBy(r11, -r0.getBeforeContentPadding());
        boolean r16 = false;
    L12:
        if (measure$lambda$49$hasSpaceBeforeFirst(r10, r11, r0) == false) goto L43;
        int r17 = indexOfMaxValue(r10);
        char r18 = ' ';
        int r20 = r10[r17];
        int r110 = r11.length;
        int r111 = 0;
    L14:
        if (r111 >= r110) goto L21;
        if (r10[r111] == r10[r17]) goto L20;
        int r26 = r11[r111];
        int r112 = r11[r17];
        if (r26 >= r112) goto L20;
        r11[r111] = r112;
    L20:
        r111 = r111 + 1;
        goto L14
    L21:
        int r27 = 0;
        int r28 = findPreviousItemIndex(r0, r20, r17);
        if (r28 < 0) goto L44;
        long r113 = r0.m1337getSpanRangelOCCd4c(r0.getItemProvider(), r28, r17);
        LazyStaggeredGridLaneInfo r29 = r0.getLaneInfo();
        int r30 = (int) (r113 & 4294967295L);
        ArrayDeque[] r31 = r14;
        boolean r410 = r16;
        int r32 = (int) (r113 >> 32);
        int r33 = r30 - r32;
        if (r33 == 1) goto L27;
        int r114 = -2;
    L28:
        r29.setLane(r28, r114);
        LazyStaggeredGridMeasuredItem r34 = r0.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r28, r113);
        int r115 = m1341maxInRangejy6DScQ(r11, r113);
        if (r33 == 1) goto L31;
        int[] r35 = r0.getLaneInfo().getGaps(r28);
    L32:
        boolean r116 = r410;
    L33:
        if (r32 >= r30) goto L42;
        r10[r32] = r28;
        if (r35 != null) goto L37;
        int r117 = 0;
    L38:
        int r210 = (r115 + r34.getMainAxisSizeWithSpacings()) + r117;
        r11[r32] = r210;
        if ((r0.getMainAxisAvailableSize() + r210) > 0) goto L41;
        r116 = true;
    L41:
        r32 = r32 + 1;
        goto L33
    L37:
        r117 = r35[r32];
        goto L38
    L42:
        r14 = r31;
        r16 = r116;
        goto L12
    L31:
        r35 = null;
        goto L32
    L27:
        r114 = r32;
    L44:
        ArrayDeque[] r36 = r14;
        boolean r411 = r16;
        int r37 = -r0.getBeforeContentPadding();
        int r38 = r11[r27];
        if (r38 >= r37) goto L47;
        offsetBy(r11, r37 - r38);
        int r39 = r47 - (r37 - r38);
    L48:
        offsetBy(r11, r0.getBeforeContentPadding());
        int r40 = -1;
        if (r17 != (-1)) goto L51;
        r17 = ArraysKt.indexOf(r10, r27);
    L51:
        if (r17 != (-1)) goto L53;
    L63:
        int[] r41 = Arrays.copyOf(r10, r10.length);
        Intrinsics.checkNotNullExpressionValue(r41, "copyOf(...)");
        int r118 = r11.length;
        int[] r119 = new int[r118];
        int r42 = 0;
    L64:
        if (r42 >= r118) goto L66;
        r119[r42] = -r11[r42];
        r42 = r42 + 1;
        goto L64
    L66:
        int r43 = r0.getMainAxisSpacing() + r37;
        int r44 = RangesKt.coerceAtLeast(r0.getMainAxisAvailableSize() + r0.getAfterContentPadding(), 0);
        ArrayDeque[] r412 = r36;
        int r120 = indexOfMinValue$default(r41, 0, 1, null);
        int r45 = 0;
    L68:
        if (r120 == (-1)) goto L91;
        if (r45 >= r0.getLaneCount()) goto L91;
        int r51 = r41[r120];
        r120 = indexOfMinValue(r41, r51);
        r45 = r45 + 1;
        if (r51 >= 0) goto L73;
        r120 = r120;
        goto L68
    L73:
        LazyLayoutMeasureScope r211 = r6;
        int r212 = r39;
        long r52 = r0.m1337getSpanRangelOCCd4c(r0.getItemProvider(), r51, r120);
        LazyStaggeredGridMeasuredItem r53 = r0.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r51, r52);
        LazyStaggeredGridLaneInfo r121 = r0.getLaneInfo();
        int[] r213 = r10;
        int[] r214 = r11;
        int r122 = (int) (r52 & 4294967295L);
        int r310 = r12;
        int r123 = (int) (r52 >> r18);
        int r124 = r122 - r123;
        if (r124 == 1) goto L76;
        int r125 = -2;
    L77:
        r121.setLane(r51, r125);
        int r54 = m1341maxInRangejy6DScQ(r119, r52);
        int r55 = r123;
    L78:
        if (r55 >= r122) goto L80;
        r119[r55] = r53.getMainAxisSizeWithSpacings() + r54;
        r41[r55] = r51;
        r412[r55].addLast(r53);
        r55 = r55 + 1;
        goto L78
    L80:
        if (r54 < r43) goto L82;
    L84:
        r411 = r411;
    L86:
        if (r124 == 1) goto L88;
        r45 = r0.getLaneCount();
    L89:
        r6 = r211;
        r39 = r212;
        r10 = r213;
        r11 = r214;
        r12 = r310;
        goto L68
    L88:
        r45 = r45;
        goto L89
    L82:
        if (r119[r123] > r43) goto L84;
        r53.setVisible(false);
        r411 = true;
        goto L86
    L76:
        r125 = r123;
    L91:
        LazyLayoutMeasureScope r215 = r6;
        int r216 = r39;
        int[] r217 = r10;
        int[] r218 = r11;
        int r311 = r12;
    L92:
        int r56 = 0;
    L93:
        if (r56 >= r118) goto L100;
        int r57 = r119[r56];
        if (r57 < r44) goto L99;
        if (r57 <= 0) goto L99;
        r56 = r56 + 1;
    L99:
        int r126 = 1;
        int r58 = indexOfMinValue$default(r119, 0, 1, null);
        int r59 = ArraysKt.maxOrThrow(r41) + 1;
        int r127 = r311;
        if (r59 >= r127) goto L108;
        int r60 = r118;
        String r128 = r8;
        boolean r129 = r411;
        ArrayDeque[] r61 = r412;
        int r219 = r44;
        LazyLayoutMeasureScope r130 = r215;
        int r131 = r216;
        long r62 = r0.m1337getSpanRangelOCCd4c(r0.getItemProvider(), r59, r58);
        LazyStaggeredGridLaneInfo r63 = r0.getLaneInfo();
        int[] r413 = r41;
        int r64 = (int) (r62 & 4294967295L);
        int r65 = (int) (r62 >> r18);
        int r66 = r64 - r65;
        if (r66 == 1) goto L462;
        int r67 = -2;
    L463:
        r63.setLane(r59, r67);
        LazyStaggeredGridMeasuredItem r68 = r46.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r59, r62);
        int r69 = m1341maxInRangejy6DScQ(r119, r62);
        if (r66 == 1) goto L468;
        int[] r70 = r46.getLaneInfo().getGaps(r59);
        if (r70 != null) goto L469;
        r70 = new int[r46.getLaneCount()];
    L469:
        int r71 = r65;
    L470:
        if (r71 >= r64) goto L474;
        if (r70 == null) goto L473;
        r70[r71] = r69 - r119[r71];
    L473:
        r413[r71] = r59;
        r119[r71] = r69 + r68.getMainAxisSizeWithSpacings();
        r61[r71].addLast(r68);
        r71 = r71 + 1;
        goto L470
    L474:
        r46.getLaneInfo().setGaps(r59, r70);
        if (r69 >= r43) goto L479;
        if (r119[r65] > r43) goto L479;
        r68.setVisible(false);
    L479:
        r0 = r46;
        r41 = r413;
        r411 = r129;
        r311 = r127;
        r8 = r128;
        r215 = r130;
        r44 = r219;
        r412 = r61;
        r118 = r60;
        r216 = r131;
        goto L92
    L468:
        r70 = null;
        goto L469
    L462:
        r67 = r65;
    L108:
        int r72 = 0;
    L109:
        if (r72 >= r9) goto L129;
        ArrayDeque r73 = r412[r72];
    L112:
        if (r73.size() <= r126) goto L124;
        if (((LazyStaggeredGridMeasuredItem) r73.first()).isVisible() == true) goto L124;
        LazyStaggeredGridMeasuredItem r74 = (LazyStaggeredGridMeasuredItem) r73.removeFirst();
        if (r74.getSpan() == r126) goto L118;
        int[] r75 = r0.getLaneInfo().getGaps(r74.getIndex());
    L119:
        int r76 = r218[r72];
        int r77 = r74.getMainAxisSizeWithSpacings();
        if (r75 != null) goto L122;
        int r78 = 0;
    L123:
        r218[r72] = r76 - (r77 + r78);
        r126 = 1;
        goto L112
    L122:
        r78 = r75[r72];
        goto L123
    L118:
        r75 = null;
    L124:
        LazyStaggeredGridMeasuredItem r79 = (LazyStaggeredGridMeasuredItem) r73.firstOrNull();
        if (r79 == null) goto L127;
        int r80 = r79.getIndex();
    L128:
        r217[r72] = r80;
        r72 = r72 + 1;
        r126 = 1;
        goto L109
    L127:
        r80 = -1;
        goto L128
    L129:
        int r81 = r41.length;
        int r82 = 0;
    L130:
        if (r82 >= r81) goto L135;
        if (r41[r82] == (r127 - 1)) goto L133;
        r82 = r82 + 1;
        goto L130
    L133:
        offsetBy(r119, -r0.getMainAxisSpacing());
    L135:
        int r83 = 0;
    L136:
        if (r83 >= r118) goto L141;
        if (r119[r83] >= r0.getMainAxisAvailableSize()) goto L140;
        r83 = r83 + 1;
        goto L136
    L140:
        r127 = r127;
        int r84 = r216;
        r216 = r84;
        int[] r132 = r217;
        int[] r85 = r218;
        r44 = r44;
        int r220 = r118;
        String r133 = r8;
    L208:
        float r86 = r0.getState().scrollToBeConsumed$foundation_release(r215.isLookingAhead());
        if (MathKt.getSign(Math.round(r86)) == MathKt.getSign(r84)) goto L211;
    L213:
        float r134 = r86;
    L214:
        float r87 = r86 - r134;
        float r88 = 0.0f;
        if (r215.isLookingAhead() == false) goto L220;
        if (r84 <= r216) goto L220;
        if (r87 > 0.0f) goto L220;
        r88 = (r84 - r216) + r87;
    L220:
        float r89 = r88;
        int[] r90 = Arrays.copyOf(r85, r85.length);
        Intrinsics.checkNotNullExpressionValue(r90, r133);
        int r91 = r90.length;
        int r92 = 0;
    L221:
        if (r92 >= r91) goto L224;
        r90[r92] = -r90[r92];
        r92 = r92 + 1;
        goto L221
    L224:
        if (r0.getBeforeContentPadding() <= r0.getMainAxisSpacing()) goto L240;
        int r93 = 0;
    L226:
        if (r93 >= r9) goto L240;
        ArrayDeque r94 = r412[r93];
        int r95 = ((Collection) r94).size();
        int r135 = 0;
    L228:
        if (r135 >= r95) goto L239;
        LazyStaggeredGridMeasuredItem r136 = (LazyStaggeredGridMeasuredItem) r94.get(r135);
        int[] r137 = r0.getLaneInfo().getGaps(r136.getIndex());
        int r138 = r136.getMainAxisSizeWithSpacings();
        if (r137 != null) goto L232;
        int r139 = 0;
    L233:
        int r140 = r138 + r139;
        if (r135 == CollectionsKt.getLastIndex((List) r94)) goto L239;
        int r141 = r85[r93];
        if (r141 == 0) goto L239;
        if (r141 < r140) goto L239;
        r85[r93] = r141 - r140;
        r135 = r135 + 1;
        r132[r93] = ((LazyStaggeredGridMeasuredItem) r94.get(r135)).getIndex();
        goto L228
    L232:
        r139 = r137[r93];
    L239:
        r93 = r93 + 1;
    L240:
        int r142 = r0.getBeforeContentPadding() + r0.getAfterContentPadding();
        if (r0.isVertical() == false) goto L243;
        int r96 = Constraints.getMaxWidth-impl(r0.m1334getConstraintsmsEJaDk());
    L244:
        int r312 = r96;
        if (r0.isVertical() == false) goto L247;
        int r97 = ConstraintsKt.constrainHeight-K40F9xA(r0.m1334getConstraintsmsEJaDk(), ArraysKt.maxOrThrow(r119) + r142);
    L248:
        int r313 = r97;
        if (r0.isVertical() == false) goto L251;
        int r98 = r313;
    L252:
        int r99 = r0.getAfterContentPadding() + (Math.min(r98, r0.getMainAxisAvailableSize()) - r0.getBeforeContentPadding());
        int r100 = r90[0];
        List<Integer> r101 = r0.getPinnedItems();
        int r143 = r101.size() - 1;
        if (r143 < 0) goto L288;
        int r144 = r143;
        ArrayList r145 = null;
    L255:
        int r221 = r144 - 1;
        int r146 = r101.get(r144).intValue();
        int r147 = r0.getLaneInfo().getLane(r146);
        int r510 = r100;
        if (r147 != (-2)) goto L258;
    L266:
        int r102 = 0;
    L267:
        if (r102 >= r9) goto L278;
        LazyStaggeredGridMeasuredItem r148 = (LazyStaggeredGridMeasuredItem) r412[r102].firstOrNull();
        if (r148 == null) goto L271;
        int r149 = r148.getIndex();
    L272:
        if (r149 <= r146) goto L274;
        boolean r150 = true;
    L275:
        if (r150 == false) goto L265;
        r102 = r102 + 1;
    L265:
        boolean r103 = false;
    L279:
        if (r103 == false) goto L284;
        long r104 = r0.m1337getSpanRangelOCCd4c(r0.getItemProvider(), r146, 0);
        if (r145 != null) goto L283;
        r145 = new ArrayList();
    L283:
        LazyStaggeredGridMeasuredItem r105 = r0.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r146, r104);
        int r106 = r510 - r105.getMainAxisSizeWithSpacings();
        r105.position(r106, 0, r99);
        r145.add(r105);
        r100 = r106;
    L285:
        if (r221 < 0) goto L286;
        r144 = r221;
        r90 = r90;
        goto L255
    L286:
        List r107 = r145;
    L289:
        if (r107 != null) goto L291;
        r107 = CollectionsKt.emptyList();
    L291:
        List r151 = r107;
        int[] r108 = r90;
        int r109 = r44;
        List<LazyStaggeredGridMeasuredItem> r152 = calculateVisibleItems(r0, r412, r108, r99, r37, r109);
        int r153 = r108[0];
        LazyStaggeredGridMeasuredItem r154 = (LazyStaggeredGridMeasuredItem) CollectionsKt.lastOrNull(r152);
        if (r154 == null) goto L294;
        int r155 = r154.getIndex();
    L296:
        if (r215.isLookingAhead() == true) goto L298;
    L359:
        List<LazyStaggeredGridMeasuredItem> r414 = r152;
        r132 = r132;
        r89 = r89;
        ArrayList r156 = null;
    L360:
        List<Integer> r157 = r0.getPinnedItems();
        int r158 = r157.size();
        int r159 = 0;
        ArrayList r222 = null;
    L361:
        if (r159 >= r158) goto L408;
        int r160 = r157.get(r159).intValue();
        int r161 = r127;
        if (r160 < r161) goto L366;
        ArrayList r314 = r156;
        List<Integer> r223 = r157;
    L365:
        boolean r162 = false;
    L401:
        if (r162 == false) goto L407;
        long r163 = r0.m1337getSpanRangelOCCd4c(r0.getItemProvider(), r160, 0);
        if (r222 != null) goto L405;
        r222 = new ArrayList();
    L405:
        List r164 = r222;
        LazyStaggeredGridMeasuredItem r165 = r0.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r160, r163);
        r165.position(r153, 0, r99);
        r153 = r153 + r165.getMainAxisSizeWithSpacings();
        r164.add(r165);
        r222 = r164;
    L407:
        r159 = r159 + 1;
        r157 = r223;
        r158 = r158;
        r156 = r314;
        r127 = r161;
        goto L361
    L366:
        if (r156 == null) goto L380;
        int r166 = r156.size();
        r223 = r157;
        int r167 = 0;
    L368:
        if (r167 >= r166) goto L376;
        r314 = r156;
        if (((LazyStaggeredGridMeasuredItem) r156.get(r167)).getIndex() != r160) goto L372;
        boolean r168 = true;
    L373:
        if (r168 == true) goto L374;
        r167 = r167 + 1;
        r156 = r314;
        goto L368
    L374:
        boolean r169 = true;
    L378:
        if (r169 != true) goto L381;
        boolean r170 = true;
    L382:
        if (r170 == true) goto L365;
        int r171 = r0.getLaneInfo().getLane(r160);
        if (r171 == (-2)) goto L392;
        if (r171 == (-1)) goto L392;
        if (r41[r171] >= r160) goto L365;
    L390:
        r162 = true;
    L392:
        int r172 = r41.length;
        int r173 = 0;
    L393:
        if (r173 >= r172) goto L390;
        if (r41[r173] >= r160) goto L397;
        boolean r174 = true;
    L398:
        if (r174 == false) goto L365;
        r173 = r173 + 1;
        goto L393
    L397:
        r174 = false;
    L381:
        r170 = false;
        goto L382
    L372:
        r168 = false;
        goto L373
    L376:
        r314 = r156;
        r169 = false;
        goto L378
    L380:
        r314 = r156;
        r223 = r157;
        goto L381
    L408:
        int r175 = r127;
        ArrayList r315 = r156;
        if (r222 != null) goto L411;
        r222 = CollectionsKt.emptyList();
    L411:
        final ArrayList r176 = new ArrayList();
        r176.addAll(r151);
        r176.addAll(r414);
        if (r315 == null) goto L414;
        r176.addAll(r315);
    L414:
        r176.addAll(r222);
        LazyLayoutKeyIndexMap r316 = r0.getMeasuredItemProvider().getKeyIndexMap();
        LazyStaggeredGridMeasureProvider r177 = r0.getMeasuredItemProvider();
        LazyStaggeredGridMeasureProvider r317 = r177;
        r0.getState().getItemAnimator$foundation_release().onMeasured((int) r134, r312, r313, r176, r316, r317, r0.isVertical(), r215.isLookingAhead(), r0.getLaneCount(), r0.isInLookaheadScope(), ArraysKt.minOrThrow(r85), ArraysKt.maxOrThrow(r119) + r142, r0.getCoroutineScope(), r0.getGraphicsContext());
        if (r215.isLookingAhead() == true) goto L431;
        long r178 = r0.getState().getItemAnimator$foundation_release().m1250getMinSizeToFitDisappearingItemsYbymL2g();
        if (IntSize.equals-impl0(r178, IntSize.Companion.getZero-YbymL2g()) == true) goto L431;
        if (r0.isVertical() == false) goto L421;
        int r179 = r313;
    L422:
        int r318 = ConstraintsKt.constrainWidth-K40F9xA(r0.m1334getConstraintsmsEJaDk(), Math.max(r312, (int) (r178 >> r18)));
        int r319 = ConstraintsKt.constrainHeight-K40F9xA(r0.m1334getConstraintsmsEJaDk(), Math.max(r313, (int) (r178 & 4294967295L)));
        if (r0.isVertical() == false) goto L425;
        int r180 = r319;
    L426:
        if (r180 == r179) goto L430;
        int r181 = r176.size();
        int r182 = 0;
    L428:
        if (r182 >= r181) goto L430;
        ((LazyStaggeredGridMeasuredItem) r176.get(r182)).updateMainAxisLayoutSize(r180);
        r182 = r182 + 1;
    L430:
        int r320 = r318;
        int r321 = r319;
    L432:
        int r183 = r220;
        int r184 = 0;
    L433:
        if (r184 >= r183) goto L441;
        if (r119[r184] <= r0.getMainAxisAvailableSize()) goto L437;
        boolean r185 = true;
    L438:
        if (r185 == true) goto L439;
        r184 = r184 + 1;
        goto L433
    L439:
        boolean r186 = true;
    L442:
        if (r186 == true) goto L456;
        int r187 = r41.length;
        int r188 = 0;
    L444:
        if (r188 >= r187) goto L452;
        if (r41[r188] >= (r175 - 1)) goto L448;
        boolean r189 = true;
    L449:
        if (r189 == false) goto L450;
        r188 = r188 + 1;
        goto L444
    L450:
        boolean r190 = false;
    L453:
        if (r190 == true) goto L456;
        boolean r191 = false;
    L457:
        final LazyLayoutMeasureScope r192 = r215;
        MeasureResult r193 = MeasureScope.layout$default(r215, r320, r321, null, new LazyStaggeredGridMeasureKt$$ExternalSyntheticLambda2(r0, r176, r192), 4, null);
        boolean r194 = r0.isVertical();
        long r224 = IntSize.constructor-impl((((long) r321) & 4294967295L) | (((long) r320) << r18));
        return new LazyStaggeredGridMeasureResult(r132, r85, r134, r193, r89, r191, r194, r411, r0.getResolvedSlots(), r0.getItemProvider().getSpanProvider(), (Density) r192, r175, r414, r224, r37, r109, r0.getBeforeContentPadding(), r0.getAfterContentPadding(), r0.getMainAxisSpacing(), r0.getCoroutineScope(), null);
    L448:
        r189 = false;
        goto L449
    L452:
        r190 = true;
    L456:
        r191 = true;
        goto L457
    L437:
        r185 = false;
        goto L438
    L441:
        r186 = false;
        goto L442
    L425:
        r180 = r318;
        goto L426
    L421:
        r179 = r312;
    L431:
        r320 = r312;
        r321 = r313;
        goto L432
    L298:
        if (r0.getApproachLayoutInfo() == null) goto L359;
        if (r0.getApproachLayoutInfo().getVisibleItemsInfo().isEmpty() == true) goto L359;
        List<LazyStaggeredGridItemInfo> r195 = r0.getApproachLayoutInfo().getVisibleItemsInfo();
        int r196 = r195.size() - 1;
    L303:
        if ((-1) >= r196) goto L311;
        if (r195.get(r196).getIndex() <= r155) goto L310;
        if (r196 == 0) goto L309;
        if (r195.get(r196 - 1).getIndex() > r155) goto L310;
    L309:
        LazyStaggeredGridItemInfo r197 = r195.get(r196);
    L312:
        LazyStaggeredGridItemInfo r198 = (LazyStaggeredGridItemInfo) CollectionsKt.last(r0.getApproachLayoutInfo().getVisibleItemsInfo());
        if (r197 == null) goto L359;
        int r199 = r197.getIndex();
        int r200 = Math.min(r198.getIndex(), r127 - 1);
        if (r199 > r200) goto L359;
        int r1100 = r199;
        int r201 = r153;
        ArrayList r202 = null;
    L317:
        if (r202 == null) goto L331;
        int r1101 = r202.size();
        r414 = r152;
        int r203 = 0;
    L319:
        if (r203 >= r1101) goto L327;
        int r225 = r203;
        if (((LazyStaggeredGridMeasuredItem) r202.get(r203)).getIndex() != r1100) goto L323;
        boolean r204 = true;
    L324:
        if (r204 == true) goto L325;
        r203 = r225 + 1;
        goto L319
    L325:
        boolean r205 = true;
    L329:
        if (r205 != true) goto L332;
        boolean r206 = true;
    L333:
        if (r206 == true) goto L356;
        if (r202 != null) goto L336;
        r202 = new ArrayList();
    L336:
        List<LazyStaggeredGridItemInfo> r207 = r0.getApproachLayoutInfo().getVisibleItemsInfo();
        int r1102 = r207.size();
        int r208 = 0;
    L337:
        if (r208 >= r1102) goto L345;
        LazyStaggeredGridItemInfo r226 = r207.get(r208);
        List<LazyStaggeredGridItemInfo> r227 = r207;
        if (r226.getIndex() != r1100) goto L341;
        boolean r209 = true;
    L342:
        if (r209 == true) goto L343;
        r208 = r208 + 1;
        r207 = r227;
        goto L337
    L343:
        LazyStaggeredGridItemInfo r228 = r226;
    L346:
        LazyStaggeredGridItemInfo r229 = r228;
        if (r229 == null) goto L349;
        int r230 = r229.getLane();
    L350:
        LazyStaggeredGridMeasuredItem r231 = r0.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r1100, r0.m1337getSpanRangelOCCd4c(r0.getItemProvider(), r1100, r230));
        r202.add(r231);
        int[] r232 = r0.getResolvedSlots().getPositions();
        if (r232.length <= r230) goto L353;
        int r233 = r232[r230];
    L354:
        r231.position(r201, r233, r99);
        r201 = r201 + r231.getMainAxisSizeWithSpacings();
        goto L356
    L353:
        r233 = 0;
        goto L354
    L349:
        r230 = 0;
        goto L350
    L341:
        r209 = false;
        goto L342
    L345:
        r228 = null;
    L356:
        if (r1100 == r200) goto L358;
        r1100 = r1100 + 1;
        r152 = r414;
        r132 = r132;
        r89 = r89;
        goto L317
    L358:
        r156 = r202;
        r153 = r201;
    L332:
        r206 = false;
        goto L333
    L323:
        r204 = false;
        goto L324
    L327:
        r205 = false;
        goto L329
    L331:
        r414 = r152;
    L310:
        r196 = r196 - 1;
        goto L303
    L311:
        r197 = null;
        goto L312
    L294:
        r155 = -1;
        goto L296
    L284:
        r100 = r510;
        goto L285
    L274:
        r150 = false;
        goto L275
    L271:
        r149 = -1;
    L278:
        r103 = true;
        goto L279
    L258:
        if (r147 == (-1)) goto L266;
        LazyStaggeredGridMeasuredItem r234 = (LazyStaggeredGridMeasuredItem) r412[r147].firstOrNull();
        if (r234 == null) goto L262;
        int r235 = r234.getIndex();
    L263:
        if (r235 <= r146) goto L265;
    L262:
        r235 = -1;
        goto L263
    L288:
        r90 = r90;
        r107 = null;
        goto L289
    L251:
        r98 = r312;
        goto L252
    L247:
        r97 = Constraints.getMaxHeight-impl(r0.m1334getConstraintsmsEJaDk());
        goto L248
    L243:
        r96 = ConstraintsKt.constrainWidth-K40F9xA(r0.m1334getConstraintsmsEJaDk(), ArraysKt.maxOrThrow(r119) + r142);
        goto L244
    L211:
        if (Math.abs(Math.round(r86)) < Math.abs(r84)) goto L213;
        r134 = r84;
        goto L214
    L141:
        int r236 = r0.getMainAxisAvailableSize() - r119[indexOfMaxValue(r119)];
        r85 = r218;
        offsetBy(r85, -r236);
        offsetBy(r119, r236);
        boolean r237 = false;
    L142:
        int r238 = r85.length;
        int r239 = 0;
    L143:
        if (r239 >= r238) goto L199;
        if (r85[r239] >= r0.getBeforeContentPadding()) goto L147;
        boolean r1103 = true;
    L148:
        if (r1103 == true) goto L149;
        r239 = r239 + 1;
        r118 = r118;
        r217 = r217;
        r216 = r216;
        goto L143
    L149:
        int r240 = indexOfMinValue$default(r85, 0, 1, null);
        int r241 = indexOfMaxValue(r217);
        if (r240 != r241) goto L152;
    L155:
        int r242 = r217[r240];
        if (r242 != (-1)) goto L158;
        r242 = r127;
    L158:
        int r243 = findPreviousItemIndex(r0, r242, r240);
        if (r243 < 0) goto L160;
        int r1104 = r216;
        int[] r1105 = r217;
        boolean r244 = r237;
        int r245 = r236;
        long r246 = r0.m1337getSpanRangelOCCd4c(r0.getItemProvider(), r243, r240);
        LazyStaggeredGridLaneInfo r247 = r0.getLaneInfo();
        int r322 = r127;
        int r248 = r118;
        int r1106 = (int) (r246 & 4294967295L);
        int r249 = r44;
        String r1107 = r8;
        int r250 = (int) (r246 >> r18);
        int r251 = r1106 - r250;
        if (r251 == 1) goto L177;
        boolean r252 = true;
    L178:
        if (r252 == false) goto L180;
        int r1108 = -2;
    L181:
        r247.setLane(r243, r1108);
        LazyStaggeredGridMeasuredItem r253 = r0.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r243, r246);
        int r254 = m1341maxInRangejy6DScQ(r85, r246);
        if (r251 == 1) goto L184;
        boolean r255 = true;
    L185:
        if (r255 == false) goto L187;
        int[] r256 = r0.getLaneInfo().getGaps(r243);
    L188:
        if (r250 >= r1106) goto L197;
        if (r85[r250] == r254) goto L192;
        r244 = true;
    L192:
        r412[r250].addFirst(r253);
        r1105[r250] = r243;
        if (r256 != null) goto L195;
        int r257 = 0;
    L196:
        r85[r250] = (r254 + r253.getMainAxisSizeWithSpacings()) + r257;
        r250 = r250 + 1;
        goto L188
    L195:
        r257 = r256[r250];
        goto L196
    L197:
        r8 = r1107;
        r236 = r245;
        r237 = r244;
        r118 = r248;
        r44 = r249;
        r127 = r322;
        r217 = r1105;
        r216 = r1104;
        goto L142
    L187:
        r256 = null;
        goto L188
    L184:
        r255 = false;
        goto L185
    L180:
        r1108 = r250;
        goto L181
    L177:
        r252 = false;
        goto L178
    L160:
        r132 = r217;
        if (r237 == false) goto L163;
    L164:
        if (r50 == false) goto L200;
        r0.getLaneInfo().reset();
        int r258 = r132.length;
        int[] r259 = new int[r258];
        int r260 = 0;
    L166:
        if (r260 >= r258) goto L168;
        r259[r260] = -1;
        r260 = r260 + 1;
        goto L166
    L168:
        int r261 = r85.length;
        int[] r262 = new int[r261];
        int r263 = 0;
    L169:
        if (r263 >= r261) goto L172;
        r262[r263] = r85[r240];
        r263 = r263 + 1;
        goto L169
    L172:
        return measure(r0, r216, r259, r262, false);
    L200:
        r220 = r118;
        r133 = r8;
        if (r237 == false) goto L205;
        if (r50 == false) goto L205;
        r0.getLaneInfo().reset();
        return measure(r0, r216, r132, r85, false);
    L205:
        r84 = r216 + r236;
        int r264 = r85[indexOfMinValue$default(r85, 0, 1, null)];
        if (r264 >= 0) goto L208;
        r84 = r84 + r264;
        offsetBy(r119, r264);
        offsetBy(r85, -r264);
        goto L208
    L163:
        if (measure$lambda$49$misalignedStart(r132, r0, r85, r240) == false) goto L200;
    L152:
        if (r85[r240] != r85[r241]) goto L154;
        r240 = r241;
        goto L155
    L154:
        r237 = true;
        goto L155
    L147:
        r1103 = false;
        goto L148
    L199:
        r132 = r217;
        goto L200
    L100:
        int r265 = 0;
    L101:
        if (r265 >= r9) goto L99;
        if (r412[r265].isEmpty() == false) goto L104;
        r265 = r265 + 1;
        goto L101
    L104:
        r127 = r311;
        r126 = 1;
        goto L108
    L53:
        if (measure$lambda$49$misalignedStart(r10, r0, r11, r17) == false) goto L63;
        if (r50 == false) goto L63;
        r0.getLaneInfo().reset();
        int r266 = r10.length;
        int[] r267 = new int[r266];
        int r268 = 0;
    L56:
        if (r268 >= r266) goto L58;
        r267[r268] = r40;
        r268 = r268 + 1;
        r40 = -1;
        goto L56
    L58:
        int r269 = r11.length;
        int[] r270 = new int[r269];
        int r271 = 0;
    L59:
        if (r271 >= r269) goto L62;
        r270[r271] = r11[r17];
        r271 = r271 + 1;
        goto L59
    L62:
        return measure(r0, r39, r267, r270, false);
    L47:
        r39 = r47;
        goto L48
    L43:
        r18 = ' ';
        r27 = 0;
        r17 = -1;
        goto L44
    }

    private static final Unit measure$lambda$49$lambda$4(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    private static final boolean measure$lambda$49$hasSpaceBeforeFirst(int[] r6, int[] r7, LazyStaggeredGridMeasureContext r8) {
        int r0 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L10;
        int r3 = r6[r2];
        if (r7[r2] >= Math.max(-r8.getMainAxisSpacing(), 0)) goto L9;
        if (r3 <= 0) goto L9;
        return true;
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        return false;
    }

    private static final boolean measure$lambda$49$misalignedStart(int[] r7, LazyStaggeredGridMeasureContext r8, int[] r9, int r10) {
        int r0 = r7.length;
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L11;
        if (findPreviousItemIndex(r8, r7[r2], r2) != (-1)) goto L10;
        if (r9[r2] == r9[r10]) goto L10;
        return true;
    L10:
        r2 = r2 + 1;
        goto L4
    L11:
        int r1 = r7.length;
        int r3 = 0;
    L12:
        if (r3 >= r1) goto L19;
        if (findPreviousItemIndex(r8, r7[r3], r3) == (-1)) goto L18;
        if (r9[r3] < r9[r10]) goto L18;
        return true;
    L18:
        r3 = r3 + 1;
        goto L12
    L19:
        int r11 = r8.getLaneInfo().getLane(0);
        if (r11 == 0) goto L25;
        if (r11 == (-1)) goto L25;
        if (r11 == (-2)) goto L25;
        return true;
    L25:
        return false;
    }

    private static final CharSequence measure$lambda$49$lambda$34$lambda$33(LazyStaggeredGridMeasuredItem r0) {
        return String.valueOf(r0.getIndex());
    }

    private static final CharSequence measure$lambda$49$lambda$41$lambda$40(LazyStaggeredGridMeasuredItem r0) {
        return String.valueOf(r0.getIndex());
    }

    private static final Unit measure$lambda$49$lambda$48(final LazyStaggeredGridMeasureContext r1, final List r2, final LazyLayoutMeasureScope r3, Placeable.PlacementScope r4) {
        r4.withMotionFrameOfReferencePlacement(new LazyStaggeredGridMeasureKt$$ExternalSyntheticLambda0(r2, r1, r3));
        ObservableScopeInvalidator.m1296attachToScopeimpl(r1.getState().m1351getPlacementScopeInvalidatorzYiylxw$foundation_release());
        return Unit.INSTANCE;
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateVisibleItems(LazyStaggeredGridMeasureContext r9, ArrayDeque<LazyStaggeredGridMeasuredItem>[] r10, int[] r11, int r12, int r13, int r14) {
        int r0 = r10.length;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r3 = r3 + r10[r2].size();
        r2 = r2 + 1;
        goto L3
    L5:
        ArrayList r1 = new ArrayList(r3);
    L6:
        int r4 = r10.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L31;
        if (((Collection) r10[r5]).isEmpty() == false) goto L10;
        r5 = r5 + 1;
        goto L7
    L10:
        int r6 = r10.length;
        int r7 = -1;
        int r8 = 0;
        int r15 = Integer.MAX_VALUE;
    L11:
        if (r8 >= r6) goto L19;
        LazyStaggeredGridMeasuredItem r16 = (LazyStaggeredGridMeasuredItem) r10[r8].firstOrNull();
        if (r16 == null) goto L15;
        int r17 = r16.getIndex();
    L16:
        if (r15 <= r17) goto L18;
        r7 = r8;
        r15 = r17;
    L18:
        r8 = r8 + 1;
        goto L11
    L15:
        r17 = Integer.MAX_VALUE;
        goto L16
    L19:
        LazyStaggeredGridMeasuredItem r18 = (LazyStaggeredGridMeasuredItem) r10[r7].removeFirst();
        if (r18.getLane() != r7) goto L6;
        long r19 = SpanRange.m1354constructorimpl(r18.getLane(), r18.getSpan());
        int r20 = m1341maxInRangejy6DScQ(r11, r19);
        int r21 = r9.getResolvedSlots().getPositions()[r7];
        if ((r18.getMainAxisSize() + r20) < r13) goto L26;
        if (r20 > r14) goto L26;
        r18.position(r20, r21, r12);
        r1.add(r18);
    L26:
        int r22 = (int) (r19 >> 32);
        int r23 = (int) (r19 & 4294967295L);
    L27:
        if (r22 >= r23) goto L6;
        r11[r22] = r18.getMainAxisSizeWithSpacings() + r20;
        r22 = r22 + 1;
        goto L27
    L31:
        return r1;
    }

    private static final List<LazyStaggeredGridMeasuredItem> itemsRetainedForLookahead(LazyStaggeredGridMeasureContext r7, int r8, int r9, boolean r10, Function2<? super LazyStaggeredGridMeasuredItem, ? super Integer, Unit> r11) {
        if (r10 == true) goto L5;
    L52:
        return null;
    L5:
        if (r7.getApproachLayoutInfo() == null) goto L52;
        if (r7.getApproachLayoutInfo().getVisibleItemsInfo().isEmpty() == true) goto L52;
        List<LazyStaggeredGridItemInfo> r12 = r7.getApproachLayoutInfo().getVisibleItemsInfo();
        int r1 = r12.size();
    L9:
        r1 = r1 - 1;
        if ((-1) >= r1) goto L18;
        if (r12.get(r1).getIndex() <= r8) goto L9;
        if (r1 == 0) goto L16;
        if (r12.get(r1 - 1).getIndex() > r8) goto L9;
    L16:
        LazyStaggeredGridItemInfo r13 = r12.get(r1);
    L19:
        LazyStaggeredGridItemInfo r14 = (LazyStaggeredGridItemInfo) CollectionsKt.last(r7.getApproachLayoutInfo().getVisibleItemsInfo());
        if (r13 == null) goto L52;
        int r15 = r13.getIndex();
        int r16 = Math.min(r14.getIndex(), r9 - 1);
        if (r15 > r16) goto L52;
        ArrayList r17 = null;
    L24:
        int r2 = 0;
        if (r17 == null) goto L32;
        int r3 = r17.size();
        int r4 = 0;
    L27:
        if (r4 >= r3) goto L32;
        if (r17.get(r4).getIndex() == r15) goto L49;
        r4 = r4 + 1;
    L49:
        if (r15 == r16) goto L51;
        r15 = r15 + 1;
        goto L24
    L51:
        return r17;
    L32:
        if (r17 != null) goto L34;
        r17 = new ArrayList();
    L34:
        List<LazyStaggeredGridItemInfo> r5 = r7.getApproachLayoutInfo().getVisibleItemsInfo();
        int r6 = r5.size();
        int r18 = 0;
    L35:
        if (r18 >= r6) goto L40;
        LazyStaggeredGridItemInfo r19 = r5.get(r18);
        if (r19.getIndex() == r15) goto L41;
        r18 = r18 + 1;
    L41:
        LazyStaggeredGridItemInfo r20 = r19;
        if (r20 == null) goto L44;
        int r21 = r20.getLane();
    L45:
        LazyStaggeredGridMeasuredItem r22 = r7.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r15, r7.m1337getSpanRangelOCCd4c(r7.getItemProvider(), r15, r21));
        r17.add(r22);
        int[] r23 = r7.getResolvedSlots().getPositions();
        if (r23.length <= r21) goto L48;
        r2 = r23[r21];
    L48:
        r11.invoke(r22, Integer.valueOf(r2));
        goto L49
    L44:
        r21 = 0;
        goto L45
    L40:
        r19 = null;
        goto L41
    L18:
        r13 = null;
        goto L19
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateExtraItems(LazyStaggeredGridMeasureContext r8, Function1<? super LazyStaggeredGridMeasuredItem, Unit> r9, Function1<? super Integer, Boolean> r10, boolean r11) {
        List<Integer> r0 = r8.getPinnedItems();
        ArrayList r2 = null;
        if (r11 == false) goto L15;
        int r12 = r0.size() - 1;
        if (r12 < 0) goto L24;
    L6:
        int r3 = r12 - 1;
        int r13 = r0.get(r12).intValue();
        if (((Boolean) r10.invoke(Integer.valueOf(r13))).booleanValue() == false) goto L12;
        long r4 = r8.m1337getSpanRangelOCCd4c(r8.getItemProvider(), r13, 0);
        if (r2 != null) goto L11;
        r2 = new ArrayList();
    L11:
        LazyStaggeredGridMeasuredItem r14 = r8.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r13, r4);
        r9.invoke(r14);
        r2.add(r14);
    L12:
        if (r3 < 0) goto L24;
        r12 = r3;
    L24:
        if (r2 == null) goto L26;
        return r2;
    L26:
        return CollectionsKt.emptyList();
    L15:
        int r15 = r0.size();
        int r5 = 0;
    L16:
        if (r5 >= r15) goto L24;
        int r6 = r0.get(r5).intValue();
        if (((Boolean) r10.invoke(Integer.valueOf(r6))).booleanValue() == false) goto L23;
        long r7 = r8.m1337getSpanRangelOCCd4c(r8.getItemProvider(), r6, 0);
        if (r2 != null) goto L22;
        r2 = new ArrayList();
    L22:
        LazyStaggeredGridMeasuredItem r16 = r8.getMeasuredItemProvider().m1345getAndMeasurejy6DScQ(r6, r7);
        r9.invoke(r16);
        r2.add(r16);
    L23:
        r5 = r5 + 1;
        goto L16
    }

    /* JADX INFO: renamed from: forEach-nIS5qE8, reason: not valid java name */
    private static final void m1340forEachnIS5qE8(long r3, Function1<? super Integer, Unit> r5) {
        int r0 = (int) (r3 >> 32);
        int r4 = (int) (r3 & 4294967295L);
    L3:
        if (r0 >= r4) goto L5;
        r5.invoke(Integer.valueOf(r0));
        r0 = r0 + 1;
        goto L3
    }

    private static final void offsetBy(int[] r3, int r4) {
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r3[r1] = r3[r1] + r4;
        r1 = r1 + 1;
        goto L3
    }

    /* JADX INFO: renamed from: maxInRange-jy6DScQ, reason: not valid java name */
    private static final int m1341maxInRangejy6DScQ(int[] r3, long r4) {
        int r0 = (int) (r4 >> 32);
        int r5 = (int) (r4 & 4294967295L);
        int r6 = Integer.MIN_VALUE;
    L3:
        if (r0 >= r5) goto L5;
        r6 = Math.max(r6, r3[r0]);
        r0 = r0 + 1;
        goto L3
    L5:
        return r6;
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = Integer.MIN_VALUE;
    L6:
        return indexOfMinValue(r0, r1);
    }

    public static final int indexOfMinValue(int[] r6, int r7) {
        int r0 = r6.length;
        int r1 = -1;
        int r2 = Integer.MAX_VALUE;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L9;
        int r4 = r7 + 1;
        int r5 = r6[r3];
        if (r4 > r5) goto L8;
        if (r5 >= r2) goto L8;
        r1 = r3;
        r2 = r5;
    L8:
        r3 = r3 + 1;
        goto L3
    L9:
        return r1;
    }

    private static final <T> int indexOfMinBy(T[] r5, Function1<? super T, Integer> r6) {
        int r0 = r5.length;
        int r1 = -1;
        int r2 = Integer.MAX_VALUE;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L8;
        int r4 = ((Number) r6.invoke(r5[r3])).intValue();
        if (r2 <= r4) goto L7;
        r1 = r3;
        r2 = r4;
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r1;
    }

    private static final int indexOfMaxValue(int[] r5) {
        int r0 = r5.length;
        int r1 = -1;
        int r2 = Integer.MIN_VALUE;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L8;
        int r4 = r5[r3];
        if (r2 >= r4) goto L7;
        r1 = r3;
        r2 = r4;
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r1;
    }

    private static final int[] transform(int[] r3, Function1<? super Integer, Integer> r4) {
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r3[r1] = ((Number) r4.invoke(Integer.valueOf(r3[r1]))).intValue();
        r1 = r1 + 1;
        goto L3
    L5:
        return r3;
    }

    private static final void ensureIndicesInRange(LazyStaggeredGridMeasureContext r4, int[] r5, int r6) {
        int r0 = r5.length - 1;
        if (r0 < 0) goto L19;
    L4:
        int r1 = r0 - 1;
    L6:
        if (r5[r0] >= r6) goto L18;
        if (r4.getLaneInfo().assignedToLane(r5[r0], r0) == false) goto L18;
        if (r5[r0] >= 0) goto L13;
    L15:
        if (r1 < 0) goto L24;
        r0 = r1;
        goto L4
    L24:
        return;
    L13:
        if (r4.isFullSpan(r4.getItemProvider(), r5[r0]) == true) goto L15;
        r4.getLaneInfo().setLane(r5[r0], r0);
    L18:
        r5[r0] = findPreviousItemIndex(r4, r5[r0], r0);
        goto L6
    }

    private static final int findPreviousItemIndex(LazyStaggeredGridMeasureContext r0, int r1, int r2) {
        return r0.getLaneInfo().findPreviousItemIndex(r1, r2);
    }

    private static final <T> void fastForEach(List<? extends T> r2, boolean r3, Function1<? super T, Unit> r4) {
        if (r3 == false) goto L9;
        int r5 = r2.size() - 1;
        if (r5 < 0) goto L12;
    L5:
        int r0 = r5 - 1;
        r4.invoke(r2.get(r5));
        if (r0 < 0) goto L15;
        r5 = r0;
        goto L5
    L15:
        return;
    L12:
        return;
    L9:
        int r6 = r2.size();
        int r1 = 0;
    L10:
        if (r1 >= r6) goto L16;
        r4.invoke(r2.get(r1));
        r1 = r1 + 1;
        goto L10
    }

    static /* synthetic */ void fastForEach$default(List r0, boolean r1, Function1 r2, int r3, Object r4) {
        int r5 = 0;
        if ((r3 & 1) == 0) goto L5;
        r1 = false;
    L5:
        if (r1 == false) goto L12;
        int r6 = r0.size() - 1;
        if (r6 < 0) goto L15;
    L8:
        int r7 = r6 - 1;
        r2.invoke(r0.get(r6));
        if (r7 < 0) goto L18;
        r6 = r7;
        goto L8
    L18:
        return;
    L15:
        return;
    L12:
        int r8 = r0.size();
    L13:
        if (r5 >= r8) goto L19;
        r2.invoke(r0.get(r5));
        r5 = r5 + 1;
        goto L13
    }

    private static final Unit measure$lambda$49$lambda$48$lambda$47(List r4, LazyStaggeredGridMeasureContext r5, LazyLayoutMeasureScope r6, Placeable.PlacementScope r7) {
        int r0 = r4.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        ((LazyStaggeredGridMeasuredItem) r4.get(r1)).place(r7, r5, r6.isLookingAhead());
        r1 = r1 + 1;
        goto L3
    L6:
        return Unit.INSTANCE;
    }
}
