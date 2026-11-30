package androidx.compose.foundation.pager;

import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.gestures.snapping.SnapPositionKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PagerMeasure.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u0082\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2/\u0010#\u001a+\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(\u0012\u0004\u0012\u00020)0$2\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u001c0+H\u0000¢\u0006\u0004\b-\u0010.\u001aH\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001c2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000%H\u0002\u001a@\u00104\u001a\b\u0012\u0004\u0012\u0002000\u001c2\u0006\u00105\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000%H\u0002\u001aH\u00106\u001a\u0004\u0018\u0001002\u0006\u00107\u001a\u00020\u00042\f\u00108\u001a\b\u0012\u0004\u0012\u0002000\u001c2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a{\u00103\u001a\u000200*\u00020\u00022\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010<\u001a\u00020=2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u001c0+H\u0002¢\u0006\u0004\b>\u0010?\u001a\u008c\u0001\u0010@\u001a\b\u0012\u0004\u0012\u0002000A*\u00020\u00022\f\u0010B\u001a\b\u0012\u0004\u0012\u0002000\u001c2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002000\u001c2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002000\u001c2\u0006\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010J\u001a\u00020K2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002\u001a\u0017\u0010O\u001a\u00020'2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020R0QH\u0082\b\"\u000e\u0010L\u001a\u00020MX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010N\u001a\u00020MX\u0080T¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"measurePager", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "pageCount", "", "pagerItemProvider", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenPages", "currentPage", "currentPageOffset", "constraints", "Landroidx/compose/ui/unit/Constraints;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "reverseLayout", "", "visualPageOffset", "Landroidx/compose/ui/unit/IntOffset;", "pageAvailableSize", "beyondViewportPageCount", "pinnedPages", "", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "layout", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "placeablesCache", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/compose/ui/layout/Placeable;", "measurePager-BiYVr7A", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;ILandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;IIIIIIJLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Horizontal;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Landroidx/compose/runtime/MutableState;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function3;Landroidx/collection/MutableIntObjectMap;)Landroidx/compose/foundation/pager/PagerMeasureResult;", "createPagesAfterList", "Landroidx/compose/foundation/pager/MeasuredPage;", "currentLastPage", "pagesCount", "getAndMeasure", "createPagesBeforeList", "currentFirstPage", "calculateNewCurrentPage", "viewportSize", "visiblePagesInfo", "itemSize", "index", "childConstraints", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getAndMeasure-G5IdpRk", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJLandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;JLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZILandroidx/collection/MutableIntObjectMap;)Landroidx/compose/foundation/pager/MeasuredPage;", "calculatePagesOffsets", "", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "density", "Landroidx/compose/ui/unit/Density;", "MinPageOffset", "", "MaxPageOffset", "debugLog", "generateMsg", "Lkotlin/Function0;", "", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PagerMeasureKt {
    public static final float MaxPageOffset = 0.5f;
    public static final float MinPageOffset = -0.5f;

    public static /* synthetic */ Unit $r8$lambda$44ywEW9zYoRg4t7TChBu58IEoGg(List r0, Placeable.PlacementScope r1) {
        return measurePager_BiYVr7A$lambda$20$lambda$19(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$Ka8-MMM2qhVSFQ_qmlBt4f5tdc0, reason: not valid java name */
    public static /* synthetic */ MeasuredPage m1385$r8$lambda$Ka8MMM2qhVSFQ_qmlBt4f5tdc0(LazyLayoutMeasureScope r0, long r1, PagerLazyLayoutItemProvider r3, long r4, Orientation r6, Alignment.Horizontal r7, Alignment.Vertical r8, boolean r9, int r10, MutableIntObjectMap r11, int r12) {
        return measurePager_BiYVr7A$lambda$10(r0, r1, r3, r4, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ MeasuredPage $r8$lambda$LMXmyE9hyUAgFIU1tDnZtgTWBsU(LazyLayoutMeasureScope r0, long r1, PagerLazyLayoutItemProvider r3, long r4, Orientation r6, Alignment.Horizontal r7, Alignment.Vertical r8, boolean r9, int r10, MutableIntObjectMap r11, int r12) {
        return measurePager_BiYVr7A$lambda$12(r0, r1, r3, r4, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$LnHYgqvY3KxOw_v9llDGTI5AuyA(MutableState r0, List r1, Placeable.PlacementScope r2) {
        return measurePager_BiYVr7A$lambda$20(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$xo2G_uhVvMYhnvoTLo00MC9bPIk(Placeable.PlacementScope r0) {
        return measurePager_BiYVr7A$lambda$3(r0);
    }

    private static final int calculatePagesOffsets$reverseAware(int r0, boolean r1, int r2) {
        if (r1 == true) goto L5;
        return r0;
    L5:
        return (r2 - r0) - 1;
    }

    private static final void debugLog(Function0<String> r0) {
    }

    /* JADX INFO: renamed from: measurePager-BiYVr7A, reason: not valid java name */
    public static final PagerMeasureResult m1387measurePagerBiYVr7A(final LazyLayoutMeasureScope r33, int r34, final PagerLazyLayoutItemProvider r35, int r36, int r37, int r38, int r39, int r40, int r41, long r42, final Orientation r44, final Alignment.Vertical r45, final Alignment.Horizontal r46, final boolean r47, final long r48, final int r50, int r51, List<Integer> r52, SnapPosition r53, final MutableState<Unit> r54, CoroutineScope r55, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> r56, final MutableIntObjectMap<List<Placeable>> r57) {
        if (r37 < 0) goto L5;
        boolean r7 = true;
    L6:
        if (r7 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("negative beforeContentPadding");
    L8:
        if (r38 < 0) goto L10;
        boolean r8 = true;
    L11:
        if (r8 == true) goto L13;
        InlineClassHelperKt.throwIllegalArgumentException("negative afterContentPadding");
    L13:
        int r9 = RangesKt.coerceAtLeast(r50 + r39, 0);
        int r10 = RangesKt.coerceAtMost(r51, r34);
        if (r34 <= 0) goto L16;
        Orientation r0 = r44;
        if (r0 != Orientation.Vertical) goto L20;
        int r16 = Constraints.getMaxWidth-impl(r42);
    L22:
        if (r0 == Orientation.Vertical) goto L24;
        int r18 = Constraints.getMaxHeight-impl(r42);
    L25:
        final long r17 = ConstraintsKt.Constraints$default(0, r16, 0, r18, 5, null);
        int r11 = r40;
        int r12 = r41;
    L26:
        if (r11 <= 0) goto L29;
        if (r12 <= 0) goto L29;
        r11 = r11 - 1;
        r12 = r12 - r9;
    L29:
        int r13 = r12 * (-1);
        if (r11 < r34) goto L32;
        r11 = r34 - 1;
        r13 = 0;
    L32:
        List r14 = new ArrayDeque();
        int r15 = -r37;
        if (r39 >= 0) goto L35;
        int r19 = r39;
    L36:
        int r110 = r19 + r15;
        int r20 = r13 + r110;
        int r30 = 0;
    L37:
        if (r20 >= 0) goto L40;
        if (r11 <= 0) goto L40;
        int r111 = r11 - 1;
        Orientation r22 = r0;
        int r1 = r110;
        MeasuredPage r21 = m1386getAndMeasureG5IdpRk(r33, r111, r17, r35, r48, r22, r46, r45, r33.getLayoutDirection(), r47, r50, r57);
        r14.add(0, r21);
        r30 = Math.max(r30, r21.getCrossAxisSize());
        r20 = r20 + r9;
        r110 = r1;
        r11 = r111;
        r0 = r44;
    L40:
        int r2 = r110;
        int r112 = r30;
        if (r20 >= r2) goto L43;
        r20 = r2;
    L43:
        int r23 = r20 - r2;
        int r4 = r36 + r38;
        int r43 = r11;
        int r24 = RangesKt.coerceAtLeast(r4, 0);
        int r5 = -r23;
        int r113 = r43;
        int r6 = 0;
        boolean r114 = false;
    L45:
        if (r6 >= r14.size()) goto L49;
        if (r5 >= r24) goto L47;
        r113 = r113 + 1;
        r5 = r5 + r9;
        Integer.valueOf(r6);
        r6 = r6 + 1;
        goto L45
    L47:
        r14.remove(r6);
        Unit r25 = Unit.INSTANCE;
        r114 = true;
        goto L45
    L49:
        int r26 = r23;
        int r27 = r112;
        int r115 = r113;
        boolean r31 = r114;
    L50:
        if (r115 >= r34) goto L65;
        if (r5 < r24) goto L55;
        if (r5 <= 0) goto L55;
        if (r14.isEmpty() == false) goto L65;
    L55:
        int r58 = r24;
        int r116 = r115;
        MeasuredPage r28 = m1386getAndMeasureG5IdpRk(r33, r116, r17, r35, r48, r44, r46, r45, r33.getLayoutDirection(), r47, r50, r57);
        int r117 = r26;
        int r29 = r34 - 1;
        if (r116 != r29) goto L58;
        int r118 = r50;
    L59:
        r5 = r5 + r118;
        if (r5 > r2) goto L63;
        if (r116 == r29) goto L63;
        int r32 = r116 + 1;
        r26 = r117 - r9;
        Unit r119 = Unit.INSTANCE;
        r31 = true;
    L64:
        r115 = r116 + 1;
        r43 = r32;
        r24 = r58;
    L63:
        r27 = Math.max(r27, r28.getCrossAxisSize());
        Boolean.valueOf(r14.add(r28));
        r32 = r43;
        r26 = r117;
        goto L64
    L58:
        r118 = r9;
    L65:
        int r120 = r26;
        if (r5 >= r36) goto L74;
        int r3 = r36 - r5;
        int r49 = r120 - r3;
        r5 = r5 + r3;
        int r59 = r27;
        int r60 = r43;
    L68:
        if (r49 >= r37) goto L71;
        if (r60 <= 0) goto L71;
        int r121 = r60 - 1;
        MeasuredPage r61 = m1386getAndMeasureG5IdpRk(r33, r121, r17, r35, r48, r44, r46, r45, r33.getLayoutDirection(), r47, r50, r57);
        r14.add(0, r61);
        r59 = Math.max(r59, r61.getCrossAxisSize());
        r49 = r49 + r9;
        r115 = r115;
        r60 = r121;
    L71:
        int r62 = r115;
        boolean r122 = false;
        if (r49 >= 0) goto L75;
        r5 = r5 + r49;
        r49 = 0;
    L75:
        if (r49 < 0) goto L77;
        boolean r123 = true;
    L78:
        if (r123 == true) goto L80;
        InlineClassHelperKt.throwIllegalArgumentException("invalid currentFirstPageScrollOffset");
    L80:
        int r410 = r59;
        int r63 = -r49;
        MeasuredPage r124 = (MeasuredPage) r14.first();
        if (r37 > 0) goto L86;
        if (r39 < 0) goto L86;
        int r210 = r63;
    L85:
        int r310 = r49;
        MeasuredPage r64 = r124;
        List<MeasuredPage> r65 = createPagesBeforeList(r60, r10, r52, new PagerMeasureKt$$ExternalSyntheticLambda1(r33, r17, r35, r48, r44, r46, r45, r47, r50, r57));
        int r66 = r65.size();
        int r67 = r410;
        int r125 = 0;
    L94:
        if (r125 >= r66) goto L96;
        r67 = Math.max(r67, r65.get(r125).getCrossAxisSize());
        r125 = r125 + 1;
        r66 = r66;
        goto L94
    L96:
        List<MeasuredPage> r68 = createPagesAfterList(((MeasuredPage) r14.last()).getIndex(), r34, r10, r52, new PagerMeasureKt$$ExternalSyntheticLambda2(r33, r17, r35, r48, r44, r46, r45, r47, r50, r57));
        int r69 = r68.size();
        int r70 = r67;
        int r71 = 0;
    L97:
        if (r71 >= r69) goto L100;
        r70 = Math.max(r70, r68.get(r71).getCrossAxisSize());
        r71 = r71 + 1;
        goto L97
    L100:
        if (Intrinsics.areEqual(r64, r14.first()) == true) goto L102;
    L106:
        boolean r72 = false;
    L108:
        if (r44 != Orientation.Vertical) goto L110;
        int r73 = r70;
    L111:
        int r74 = ConstraintsKt.constrainWidth-K40F9xA(r42, r73);
        if (r44 != Orientation.Vertical) goto L114;
        r70 = r5;
    L114:
        int r75 = ConstraintsKt.constrainHeight-K40F9xA(r42, r70);
        int r126 = r62;
        int r127 = r5;
        int r76 = r9;
        final List<MeasuredPage> r77 = calculatePagesOffsets(r33, r14, r65, r68, r74, r75, r127, r36, r210, r44, r47, (Density) r33, r39, r50);
        if (r72 == false) goto L117;
        int r311 = r76;
        ArrayList r78 = r77;
    L127:
        if (r65.isEmpty() == false) goto L130;
        ArrayList r79 = CollectionsKt.emptyList();
    L129:
        List r128 = r79;
        if (r68.isEmpty() == false) goto L141;
        ArrayList r80 = CollectionsKt.emptyList();
    L140:
        List r129 = r80;
        int r81 = (r36 + r37) + r38;
        int r82 = r311;
        MeasuredPage r130 = calculateNewCurrentPage(r81, r78, r37, r38, r50, r53, r34);
        List<MeasuredPage> r131 = r78;
        if (r130 == null) goto L151;
        int r83 = r130.getIndex();
    L152:
        int r84 = r53.position(r81, r50, r37, r38, r83, r34);
        if (r130 == null) goto L155;
        int r85 = r130.getOffset();
    L156:
        if (r82 != 0) goto L158;
        float r86 = 0.0f;
    L159:
        MeasureResult r132 = (MeasureResult) r56.invoke(Integer.valueOf(r74), Integer.valueOf(r75), new PagerMeasureKt$$ExternalSyntheticLambda3(r54, r77));
        if (r126 < r34) goto L164;
        if (r127 > r36) goto L164;
        boolean r133 = false;
    L166:
        return new PagerMeasureResult(r131, r50, r39, r38, r44, r15, r4, r47, r10, r64, r130, r86, r310, r133, r53, r132, r31, r128, r129, r55);
    L164:
        r133 = true;
        goto L166
    L158:
        r86 = RangesKt.coerceIn((r84 - r85) / r82, -0.5f, 0.5f);
        goto L159
    L155:
        r85 = 0;
        goto L156
    L151:
        r83 = 0;
        goto L152
    L141:
        ArrayList r87 = new ArrayList(r77.size());
        int r88 = r77.size();
        int r134 = 0;
    L142:
        if (r134 >= r88) goto L147;
        MeasuredPage r89 = r77.get(r134);
        if (r89.getIndex() <= ((MeasuredPage) r14.last()).getIndex()) goto L146;
        r87.add(r89);
    L146:
        r134 = r134 + 1;
        goto L142
    L147:
        r80 = r87;
        goto L140
    L130:
        ArrayList r90 = new ArrayList(r77.size());
        int r91 = r77.size();
        int r135 = 0;
    L131:
        if (r135 >= r91) goto L136;
        MeasuredPage r92 = r77.get(r135);
        if (r92.getIndex() >= ((MeasuredPage) r14.first()).getIndex()) goto L135;
        r90.add(r92);
    L135:
        r135 = r135 + 1;
        goto L131
    L136:
        r79 = r90;
        goto L129
    L117:
        ArrayList r93 = new ArrayList(r77.size());
        int r94 = r77.size();
        int r136 = 0;
    L118:
        if (r136 >= r94) goto L125;
        MeasuredPage r95 = r77.get(r136);
        MeasuredPage r96 = r95;
        int r312 = r76;
        ArrayList r313 = r93;
        if (r96.getIndex() < ((MeasuredPage) r14.first()).getIndex()) goto L124;
        if (r96.getIndex() > ((MeasuredPage) r14.last()).getIndex()) goto L124;
        r313.add(r95);
    L124:
        r136 = r136 + 1;
        r93 = r313;
        r76 = r312;
        goto L118
    L125:
        r311 = r76;
        r78 = r93;
        goto L127
    L110:
        r73 = r5;
        goto L111
    L102:
        if (r65.isEmpty() == false) goto L106;
        if (r68.isEmpty() == false) goto L106;
        r72 = true;
    L86:
        int r137 = r14.size();
        r210 = r63;
        int r97 = 0;
    L87:
        if (r97 >= r137) goto L85;
        if (r49 == 0) goto L85;
        if (r9 > r49) goto L85;
        if (r97 == CollectionsKt.getLastIndex(r14)) goto L85;
        r49 = r49 - r9;
        r97 = r97 + 1;
        r124 = (MeasuredPage) r14.get(r97);
        goto L87
    L77:
        r123 = r122;
        goto L78
    L74:
        r62 = r115;
        r122 = false;
        r59 = r27;
        r49 = r120;
        r60 = r43;
        goto L75
    L35:
        r19 = 0;
        goto L36
    L24:
        r18 = r50;
        goto L25
    L20:
        r16 = r50;
        goto L22
    L16:
        return new PagerMeasureResult(CollectionsKt.emptyList(), r50, r39, r38, r44, -r37, r36 + r38, false, r10, null, null, 0.0f, 0, false, r53, (MeasureResult) r56.invoke(Integer.valueOf(Constraints.getMinWidth-impl(r42)), Integer.valueOf(Constraints.getMinHeight-impl(r42)), new PagerMeasureKt$$ExternalSyntheticLambda0()), false, null, null, r55, 393216, null);
    L10:
        r8 = false;
        goto L11
    L5:
        r7 = false;
        goto L6
    }

    private static final Unit measurePager_BiYVr7A$lambda$3(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    private static final MeasuredPage measurePager_BiYVr7A$lambda$10(LazyLayoutMeasureScope r14, long r15, PagerLazyLayoutItemProvider r17, long r18, Orientation r20, Alignment.Horizontal r21, Alignment.Vertical r22, boolean r23, int r24, MutableIntObjectMap r25, int r26) {
        return m1386getAndMeasureG5IdpRk(r14, r26, r15, r17, r18, r20, r21, r22, r14.getLayoutDirection(), r23, r24, r25);
    }

    private static final MeasuredPage measurePager_BiYVr7A$lambda$12(LazyLayoutMeasureScope r14, long r15, PagerLazyLayoutItemProvider r17, long r18, Orientation r20, Alignment.Horizontal r21, Alignment.Vertical r22, boolean r23, int r24, MutableIntObjectMap r25, int r26) {
        return m1386getAndMeasureG5IdpRk(r14, r26, r15, r17, r18, r20, r21, r22, r14.getLayoutDirection(), r23, r24, r25);
    }

    private static final Unit measurePager_BiYVr7A$lambda$20(MutableState r1, final List r2, Placeable.PlacementScope r3) {
        r3.withMotionFrameOfReferencePlacement(new PagerMeasureKt$$ExternalSyntheticLambda4(r2));
        ObservableScopeInvalidator.m1296attachToScopeimpl(r1);
        return Unit.INSTANCE;
    }

    private static final List<MeasuredPage> createPagesAfterList(int r4, int r5, int r6, List<Integer> r7, Function1<? super Integer, MeasuredPage> r8) {
        int r9 = Math.min(r6, (r5 - r4) - 1) + r4;
        int r10 = r4 + 1;
        ArrayList r0 = null;
        if (r10 > r9) goto L9;
    L4:
        if (r0 != null) goto L6;
        r0 = new ArrayList();
    L6:
        r0.add(r8.invoke(Integer.valueOf(r10)));
        if (r10 == r9) goto L9;
        r10 = r10 + 1;
    L9:
        int r11 = r7.size();
        int r1 = 0;
    L10:
        if (r1 >= r11) goto L18;
        int r2 = r7.get(r1).intValue();
        if ((r9 + 1) > r2) goto L17;
        if (r2 >= r5) goto L17;
        if (r0 != null) goto L16;
        r0 = new ArrayList();
    L16:
        r0.add(r8.invoke(Integer.valueOf(r2)));
    L17:
        r1 = r1 + 1;
        goto L10
    L18:
        if (r0 == null) goto L20;
        return r0;
    L20:
        return CollectionsKt.emptyList();
    }

    private static final List<MeasuredPage> createPagesBeforeList(int r3, int r4, List<Integer> r5, Function1<? super Integer, MeasuredPage> r6) {
        int r0 = 0;
        int r7 = Math.max(0, r3 - r4);
        int r8 = r3 - 1;
        ArrayList r1 = null;
        if (r7 > r8) goto L9;
    L4:
        if (r1 != null) goto L6;
        r1 = new ArrayList();
    L6:
        r1.add(r6.invoke(Integer.valueOf(r8)));
        if (r8 == r7) goto L9;
        r8 = r8 - 1;
    L9:
        int r9 = r5.size();
    L10:
        if (r0 >= r9) goto L17;
        int r2 = r5.get(r0).intValue();
        if (r2 >= r7) goto L16;
        if (r1 != null) goto L15;
        r1 = new ArrayList();
    L15:
        r1.add(r6.invoke(Integer.valueOf(r2)));
    L16:
        r0 = r0 + 1;
        goto L10
    L17:
        if (r1 == null) goto L19;
        return r1;
    L19:
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: renamed from: getAndMeasure-G5IdpRk, reason: not valid java name */
    private static final MeasuredPage m1386getAndMeasureG5IdpRk(LazyLayoutMeasureScope r13, int r14, long r15, PagerLazyLayoutItemProvider r17, long r18, Orientation r20, Alignment.Horizontal r21, Alignment.Vertical r22, LayoutDirection r23, boolean r24, int r25, MutableIntObjectMap<List<Placeable>> r26) {
        Object r6 = r17.getKey(r14);
        ArrayList r0 = r26.get(r14);
        if (r0 != null) goto L10;
        List<Measurable> r16 = r13.compose(r14);
        int r1 = r16.size();
        ArrayList r2 = new ArrayList(r1);
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L8;
        r2.add(r16.get(r3).measure-BRTryo0(r15));
        r3 = r3 + 1;
        goto L6
    L8:
        r0 = r2;
        r26.set(r14, r0);
    L10:
        return new MeasuredPage(r14, r25, r0, r18, r6, r20, r21, r22, r23, r24, null);
    }

    private static final List<MeasuredPage> calculatePagesOffsets(LazyLayoutMeasureScope r17, List<MeasuredPage> r18, List<MeasuredPage> r19, List<MeasuredPage> r20, int r21, int r22, int r23, int r24, int r25, Orientation r26, boolean r27, Density r28, int r29, int r30) {
        int r5 = r25;
        int r9 = r30 + r29;
        if (r26 != Orientation.Vertical) goto L5;
        int r12 = r22;
    L6:
        boolean r11 = true;
        if (r23 >= Math.min(r12, r24)) goto L9;
        boolean r10 = true;
    L10:
        if (r10 == false) goto L16;
        if (r5 != 0) goto L13;
        boolean r14 = true;
    L14:
        if (r14 == true) goto L16;
        InlineClassHelperKt.throwIllegalStateException("non-zero pagesScrollOffset=" + r5);
        goto L16
    L13:
        r14 = false;
    L16:
        ArrayList r15 = new ArrayList((r18.size() + r19.size()) + r20.size());
        if (r10 == true) goto L19;
        ArrayList r6 = r15;
        int r7 = r19.size();
        int r13 = r5;
        int r8 = 0;
    L49:
        if (r8 >= r7) goto L51;
        MeasuredPage r16 = r19.get(r8);
        r13 = r13 - r9;
        r16.position(r13, r21, r22);
        r6.add(r16);
        r8 = r8 + 1;
        goto L49
    L51:
        int r1 = r18.size();
        int r31 = 0;
    L52:
        if (r31 >= r1) goto L54;
        MeasuredPage r32 = r18.get(r31);
        r32.position(r5, r21, r22);
        r6.add(r32);
        r5 = r5 + r9;
        r31 = r31 + 1;
        goto L52
    L54:
        int r0 = r20.size();
        int r110 = 0;
    L55:
        if (r110 >= r0) goto L58;
        MeasuredPage r2 = r20.get(r110);
        r2.position(r5, r21, r22);
        r6.add(r2);
        r5 = r5 + r9;
        r110 = r110 + 1;
    L58:
        return r6;
    L19:
        if (r19.isEmpty() == true) goto L21;
    L23:
        r11 = false;
    L24:
        if (r11 == true) goto L26;
        InlineClassHelperKt.throwIllegalArgumentException("No extra pages");
    L26:
        int r3 = r18.size();
        int r111 = 0;
        int[] r112 = new int[r3];
    L27:
        if (r111 >= r3) goto L29;
        r112[r111] = r30;
        r111 = r111 + 1;
        goto L27
    L29:
        int[] r113 = new int[r3];
        Arrangement.HorizontalOrVertical r114 = Arrangement.Absolute.INSTANCE.m857spacedBy0680j_4(r17.toDp-u2uoSUM(r29));
        if (r26 != Orientation.Vertical) goto L32;
        r114.arrange(r28, r12, r112, r113);
        r6 = r15;
    L33:
        IntProgression r4 = ArraysKt.getIndices(r113);
        if (r27 == false) goto L37;
        r4 = RangesKt.reversed(r4);
    L37:
        int r33 = r4.getFirst();
        int r34 = r4.getLast();
        int r35 = r4.getStep();
        if (r35 <= 0) goto L40;
        if (r33 > r34) goto L40;
    L42:
        int r36 = r113[r33];
        MeasuredPage r115 = r18.get(calculatePagesOffsets$reverseAware(r33, r27, r3));
        if (r27 == false) goto L45;
        r36 = (r12 - r36) - r115.getSize();
    L45:
        r115.position(r36, r21, r22);
        r6.add(r115);
        if (r33 == r34) goto L58;
        r33 = r33 + r35;
    L40:
        if (r35 >= 0) goto L58;
        if (r34 > r33) goto L58;
    L32:
        r6 = r15;
        r114.arrange(r28, r12, r112, LayoutDirection.Ltr, r113);
        goto L33
    L21:
        if (r20.isEmpty() == false) goto L23;
    L9:
        r10 = false;
        goto L10
    L5:
        r12 = r21;
        goto L6
    }

    private static final MeasuredPage calculateNewCurrentPage(int r13, List<MeasuredPage> r14, int r15, int r16, int r17, SnapPosition r18, int r19) {
        if (r14.isEmpty() == false) goto L5;
        MeasuredPage r110 = null;
    L15:
        return r110;
    L5:
        MeasuredPage r0 = r14.get(0);
        MeasuredPage r1 = r0;
        float r2 = -Math.abs(SnapPositionKt.calculateDistanceToDesiredSnapPosition(r13, r15, r16, r17, r1.getOffset(), r1.getIndex(), r18, r19));
        int r10 = CollectionsKt.getLastIndex(r14);
        if (1 > r10) goto L13;
        int r11 = 1;
    L8:
        MeasuredPage r12 = r14.get(r11);
        MeasuredPage r3 = r12;
        float r4 = -Math.abs(SnapPositionKt.calculateDistanceToDesiredSnapPosition(r13, r15, r16, r17, r3.getOffset(), r3.getIndex(), r18, r19));
        if (Float.compare(r2, r4) >= 0) goto L11;
        r2 = r4;
        r0 = r12;
    L11:
        if (r11 == r10) goto L13;
        r11 = r11 + 1;
    L13:
        r110 = r0;
        goto L15
    }

    private static final Unit measurePager_BiYVr7A$lambda$20$lambda$19(List r3, Placeable.PlacementScope r4) {
        int r0 = r3.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        ((MeasuredPage) r3.get(r1)).place(r4);
        r1 = r1 + 1;
        goto L3
    L6:
        return Unit.INSTANCE;
    }
}
