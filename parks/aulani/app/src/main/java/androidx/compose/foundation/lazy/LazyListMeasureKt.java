package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutStickyItemsKt;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.foundation.lazy.layout.StickyItemsPlacement;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyListMeasure.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u000e\u001a\u009c\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2/\u0010+\u001a+\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-¢\u0006\u0002\b0\u0012\u0004\u0012\u0002010,H\u0000¢\u0006\u0004\b2\u00103\u001a\\\u00104\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001b062\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u00107\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u00010\"H\u0002\u001a4\u00109\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0002\u001a\u008c\u0001\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b062\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¨\u0006D"}, d2 = {"measureLazyList", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "itemsCount", "", "measuredItemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "scrollToBeConsumed", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "beyondBoundsItemCount", "pinnedItems", "", "hasLookaheadOccurred", "isLookingAhead", "approachLayoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "stickyItemsPlacement", "Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;", "layout", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyList-LCrQqZ4", "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IIIIIIFJZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/LazyListLayoutInfo;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "createItemsAfterList", "visibleItems", "", "consumedScroll", "lastApproachLayoutInfo", "createItemsBeforeList", "currentFirstItemIndex", "calculateItemsOffsets", "items", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyListMeasureKt {
    public static /* synthetic */ Unit $r8$lambda$NAXmwlDqhKsSXBzUSE45L81oHlE(Placeable.PlacementScope r0) {
        return measureLazyList_LCrQqZ4$lambda$2(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$NtGZ3ATZhPUlJym95MUJ7_hRlM8(List r0, List r1, boolean r2, Placeable.PlacementScope r3) {
        return measureLazyList_LCrQqZ4$lambda$11$lambda$10(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$_1ThAcrxd3FtyMeRTzqiIx-ujsg, reason: not valid java name */
    public static /* synthetic */ LazyListMeasuredItem m1167$r8$lambda$_1ThAcrxd3FtyMeRTzqiIxujsg(LazyListMeasuredItemProvider r0, int r1) {
        return measureLazyList_LCrQqZ4$lambda$7(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$gpcFLbCjhqgxmBeM7-gm3W1kI98, reason: not valid java name */
    public static /* synthetic */ Unit m1168$r8$lambda$gpcFLbCjhqgxmBeM7gm3W1kI98(MutableState r0, List r1, List r2, boolean r3, Placeable.PlacementScope r4) {
        return measureLazyList_LCrQqZ4$lambda$11(r0, r1, r2, r3, r4);
    }

    private static final int calculateItemsOffsets$reverseAware(int r0, boolean r1, int r2) {
        if (r1 == true) goto L5;
        return r0;
    L5:
        return (r2 - r0) - 1;
    }

    /* JADX INFO: renamed from: measureLazyList-LCrQqZ4, reason: not valid java name */
    public static final LazyListMeasureResult m1169measureLazyListLCrQqZ4(int r54, final LazyListMeasuredItemProvider r55, int r56, int r57, int r58, int r59, int r60, int r61, float r62, long r63, boolean r65, Arrangement.Vertical r66, Arrangement.Horizontal r67, boolean r68, Density r69, LazyLayoutItemAnimator<LazyListMeasuredItem> r70, int r71, List<Integer> r72, boolean r73, final boolean r74, LazyListLayoutInfo r75, CoroutineScope r76, final MutableState<Unit> r77, GraphicsContext r78, StickyItemsPlacement r79, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> r80) {
        int r13 = r57;
        boolean r29 = true;
        if (r13 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("invalid beforeContentPadding");
    L8:
        if (r58 < 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == true) goto L14;
        InlineClassHelperKt.throwIllegalArgumentException("invalid afterContentPadding");
    L14:
        if (r54 > 0) goto L26;
        int r16 = Constraints.getMinWidth-impl(r63);
        int r17 = Constraints.getMinHeight-impl(r63);
        r70.onMeasured(0, r16, r17, new ArrayList(), r55.getKeyIndexMap(), r55, r65, r74, 1, r73, 0, 0, r76, r78);
        if (r74 == true) goto L20;
        long r2 = r70.m1250getMinSizeToFitDisappearingItemsYbymL2g();
        if (IntSize.equals-impl0(r2, IntSize.Companion.getZero-YbymL2g()) == true) goto L20;
        r16 = ConstraintsKt.constrainWidth-K40F9xA(r63, (int) (r2 >> 32));
        r17 = ConstraintsKt.constrainHeight-K40F9xA(r63, (int) (r2 & 4294967295L));
    L20:
        MeasureResult r38 = (MeasureResult) r80.invoke(Integer.valueOf(r16), Integer.valueOf(r17), new LazyListMeasureKt$$ExternalSyntheticLambda0());
        List r45 = CollectionsKt.emptyList();
        int r3 = -r13;
        int r47 = r56 + r58;
        if (r65 == false) goto L23;
        Orientation r4 = Orientation.Vertical;
    L25:
        return new LazyListMeasureResult(null, 0, false, 0.0f, r38, 0.0f, false, r76, r69, r55.m1178getChildConstraintsmsEJaDk(), r45, r3, r47, 0, r68, r4, r58, r59, null);
    L23:
        r4 = Orientation.Horizontal;
        goto L25
    L26:
        int r5 = r60;
        if (r5 < r54) goto L29;
        r5 = r54 - 1;
        int r6 = 0;
    L30:
        int r7 = Math.round(r62);
        int r8 = r6 - r7;
        if (r5 != 0) goto L34;
        if (r8 >= 0) goto L34;
        r7 = r7 + r8;
        r8 = 0;
    L34:
        int r9 = r7;
        List r12 = new ArrayDeque();
        int r10 = -r13;
        if (r59 >= 0) goto L37;
        int r11 = r59;
    L38:
        int r14 = r11 + r10;
        int r15 = r8 + r14;
        int r18 = 0;
    L39:
        if (r15 >= 0) goto L42;
        if (r5 <= 0) goto L42;
        int r19 = r5 - 1;
        int r110 = r14;
        LazyListMeasuredItem r20 = LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r55, r19, 0, 2, null);
        r12.add(0, r20);
        r18 = Math.max(r18, r20.getCrossAxisSize());
        r15 = r20.getMainAxisSizeWithSpacings() + r15;
        r5 = r19;
        r14 = r110;
        r10 = r10;
        r9 = r9;
    L42:
        int r111 = r15;
        int r64 = r9;
        int r112 = r10;
        int r21 = r14;
        int r22 = r18;
        if (r111 >= r21) goto L45;
        int r113 = r64 - (r21 - r111);
        int r23 = r21;
    L46:
        int r24 = r23 - r21;
        int r25 = r56 + r58;
        int r26 = RangesKt.coerceAtLeast(r25, 0);
        int r27 = -r24;
        int r114 = r5;
        int r28 = 0;
        boolean r115 = false;
    L48:
        if (r28 >= r12.size()) goto L52;
        if (r27 >= r26) goto L50;
        r114 = r114 + 1;
        r27 = r27 + ((LazyListMeasuredItem) r12.get(r28)).getMainAxisSizeWithSpacings();
        Integer.valueOf(r28);
        r28 = r28 + 1;
        goto L48
    L50:
        r12.remove(r28);
        Unit r116 = Unit.INSTANCE;
        r115 = true;
        goto L48
    L52:
        int r30 = r5;
        int r31 = r22;
        int r117 = r24;
        int r32 = r27;
        boolean r33 = r115;
        int r34 = r25;
        int r35 = r114;
    L53:
        if (r35 >= r54) goto L65;
        if (r32 < r26) goto L58;
        if (r32 <= 0) goto L58;
        if (r12.isEmpty() == false) goto L65;
    L58:
        int r36 = r34;
        int r210 = r32;
        int r118 = r26;
        int r610 = r30;
        int r611 = r117;
        int r37 = r31;
        LazyListMeasuredItem r39 = LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r55, r35, 0, 2, null);
        int r40 = r35;
        int r41 = r39.getMainAxisSizeWithSpacings() + r210;
        if (r41 <= r21) goto L61;
    L63:
        int r42 = Math.max(r37, r39.getCrossAxisSize());
        Boolean.valueOf(r12.add(r39));
        r117 = r611;
        r37 = r42;
        int r43 = r610;
    L64:
        r32 = r41;
        r34 = r36;
        r35 = r40 + 1;
        r31 = r37;
        r30 = r43;
        r26 = r118;
        goto L53
    L61:
        if (r40 == (r54 - 1)) goto L63;
        r43 = r40 + 1;
        r117 = r611 - r39.getMainAxisSizeWithSpacings();
        Unit r44 = Unit.INSTANCE;
        r33 = true;
    L65:
        int r310 = r34;
        int r612 = r30;
        int r613 = r117;
        int r46 = r31;
        int r48 = r35;
        int r119 = r32;
        if (r119 >= r56) goto L75;
        int r49 = r56 - r119;
        int r120 = r119 + r49;
        int r50 = r613 - r49;
        int r51 = r612;
    L68:
        if (r50 >= r13) goto L71;
        if (r51 <= 0) goto L71;
        r51 = r51 - 1;
        int r121 = r50;
        LazyListMeasuredItem r52 = LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r55, r51, 0, 2, null);
        r12.add(0, r52);
        r46 = Math.max(r46, r52.getCrossAxisSize());
        r50 = r121 + r52.getMainAxisSizeWithSpacings();
        r48 = r48;
        r13 = r57;
    L71:
        int r122 = r48;
        int r123 = r50;
        int r53 = 0;
        LazyListMeasuredItemProvider r81 = r55;
        int r82 = r49 + r113;
        if (r123 >= 0) goto L74;
        r82 = r82 + r123;
        int r211 = r120 + r123;
        int r124 = 0;
    L77:
        if (MathKt.getSign(Math.round(r62)) == MathKt.getSign(r82)) goto L79;
    L81:
        float r83 = r62;
    L82:
        float r84 = r62 - r83;
        float r85 = 0.0f;
        if (r74 == false) goto L88;
        if (r82 <= r113) goto L88;
        if (r84 > 0.0f) goto L88;
        r85 = (r82 - r113) + r84;
    L88:
        float r311 = r85;
        if (r124 < 0) goto L91;
        int r86 = 1;
    L92:
        if (r86 != 0) goto L94;
        InlineClassHelperKt.throwIllegalArgumentException("negative currentFirstItemScrollOffset");
    L94:
        int r125 = -r124;
        LazyListMeasuredItem r87 = (LazyListMeasuredItem) r12.first();
        if (r57 > 0) goto L100;
        if (r59 < 0) goto L100;
        int r212 = r124;
        LazyListMeasuredItem r126 = r87;
    L110:
        List<LazyListMeasuredItem> r88 = createItemsBeforeList(r51, r81, r71, r72);
        int r89 = r88.size();
        int r90 = r46;
        int r91 = 0;
    L111:
        if (r91 >= r89) goto L113;
        r90 = Math.max(r90, r88.get(r91).getCrossAxisSize());
        r91 = r91 + 1;
        goto L111
    L113:
        List r92 = r12;
        List<LazyListMeasuredItem> r93 = createItemsAfterList(r92, r55, r54, r71, r72, r83, r74, r75);
        int r94 = r93.size();
        int r95 = r90;
        int r96 = 0;
    L114:
        if (r96 >= r94) goto L117;
        r95 = Math.max(r95, r93.get(r96).getCrossAxisSize());
        r96 = r96 + 1;
        goto L114
    L117:
        if (Intrinsics.areEqual(r126, r12.first()) == true) goto L119;
    L123:
        boolean r312 = false;
    L124:
        if (r65 == false) goto L126;
        int r97 = r95;
    L127:
        int r98 = ConstraintsKt.constrainWidth-K40F9xA(r63, r97);
        if (r65 == false) goto L130;
        r95 = r211;
    L130:
        int r127 = ConstraintsKt.constrainHeight-K40F9xA(r63, r95);
        float r128 = r83;
        final List<LazyListMeasuredItem> r129 = calculateItemsOffsets(r92, r88, r93, r98, r127, r211, r56, r125, r65, r66, r67, r68, r69);
        LazyListMeasuredItem r410 = r126;
        r70.onMeasured((int) r128, r98, r127, r129, r55.getKeyIndexMap(), r55, r65, r74, 1, r73, r212, r211, r76, r78);
        int r99 = r98;
        int r130 = r211;
        if (r74 == true) goto L146;
        long r100 = r70.m1250getMinSizeToFitDisappearingItemsYbymL2g();
        if (IntSize.equals-impl0(r100, IntSize.Companion.getZero-YbymL2g()) == true) goto L146;
        if (r65 == false) goto L136;
        int r101 = r127;
    L137:
        r99 = ConstraintsKt.constrainWidth-K40F9xA(r63, Math.max(r99, (int) (r100 >> 32)));
        int r131 = ConstraintsKt.constrainHeight-K40F9xA(r63, Math.max(r127, (int) (r100 & 4294967295L)));
        if (r65 == false) goto L140;
        int r102 = r131;
    L141:
        if (r102 == r101) goto L145;
        int r103 = r129.size();
        int r104 = 0;
    L143:
        if (r104 >= r103) goto L145;
        r129.get(r104).updateMainAxisLayoutSize(r102);
        r104 = r104 + 1;
    L145:
        int r105 = r131;
    L147:
        int r106 = r99;
        LazyListMeasuredItem r107 = (LazyListMeasuredItem) r12.firstOrNull();
        if (r107 == null) goto L150;
        int r108 = r107.getIndex();
    L151:
        LazyListMeasuredItem r109 = (LazyListMeasuredItem) r12.lastOrNull();
        if (r109 == null) goto L154;
        int r132 = r109.getIndex();
    L155:
        final List r133 = LazyLayoutStickyItemsKt.applyStickyItems(r79, r108, r132, r129, r55.getHeaderIndexes(), r57, r58, r106, r105, new LazyListMeasureKt$$ExternalSyntheticLambda1(r55));
        Integer r134 = null;
        if (r312 == false) goto L160;
        LazyListMeasuredItem r135 = (LazyListMeasuredItem) CollectionsKt.firstOrNull(r129);
        if (r135 == null) goto L163;
        Integer r136 = Integer.valueOf(r135.getIndex());
    L164:
        if (r312 == false) goto L168;
        LazyListMeasuredItem r137 = (LazyListMeasuredItem) CollectionsKt.lastOrNull(r129);
        if (r137 == null) goto L171;
        r134 = Integer.valueOf(r137.getIndex());
    L171:
        if (r122 < r54) goto L175;
        if (r130 > r56) goto L175;
        r29 = false;
    L175:
        MeasureResult r138 = (MeasureResult) r80.invoke(Integer.valueOf(r106), Integer.valueOf(r105), new LazyListMeasureKt$$ExternalSyntheticLambda2(r77, r129, r133, r74));
        if (r136 == null) goto L178;
        int r139 = r136.intValue();
    L179:
        if (r134 == null) goto L181;
        int r140 = r134.intValue();
    L182:
        List r141 = LazyLayoutMeasuredItemKt.updatedVisibleItems(r139, r140, r129, r133);
        if (r65 == false) goto L185;
        Orientation r142 = Orientation.Vertical;
    L187:
        return new LazyListMeasureResult(r410, r212, r29, r128, r138, r311, r33, r76, r69, r55.m1178getChildConstraintsmsEJaDk(), r141, r112, r310, r54, r68, r142, r58, r59, null);
    L185:
        r142 = Orientation.Horizontal;
        goto L187
    L181:
        r140 = 0;
        goto L182
    L178:
        r139 = 0;
        goto L179
    L168:
        LazyListMeasuredItem r143 = (LazyListMeasuredItem) r12.lastOrNull();
        if (r143 == null) goto L171;
        r134 = Integer.valueOf(r143.getIndex());
    L163:
        r136 = null;
        goto L164
    L160:
        LazyListMeasuredItem r144 = (LazyListMeasuredItem) r12.firstOrNull();
        if (r144 == null) goto L163;
        r136 = Integer.valueOf(r144.getIndex());
        goto L164
    L154:
        r132 = 0;
        goto L155
    L150:
        r108 = 0;
        goto L151
    L140:
        r102 = r99;
        goto L141
    L136:
        r101 = r99;
    L146:
        r105 = r127;
        goto L147
    L126:
        r97 = r211;
        goto L127
    L119:
        if (r88.isEmpty() == false) goto L123;
        if (r93.isEmpty() == false) goto L123;
        r312 = true;
    L100:
        int r145 = r12.size();
        int r146 = r53;
    L101:
        if (r146 >= r145) goto L109;
        int r147 = ((LazyListMeasuredItem) r12.get(r146)).getMainAxisSizeWithSpacings();
        if (r124 == 0) goto L109;
        if (r147 > r124) goto L109;
        if (r146 == CollectionsKt.getLastIndex(r12)) goto L109;
        r124 = r124 - r147;
        r146 = r146 + 1;
        r87 = (LazyListMeasuredItem) r12.get(r146);
    L109:
        r212 = r124;
        r126 = r87;
        goto L110
    L91:
        r86 = r53;
        goto L92
    L79:
        if (Math.abs(Math.round(r62)) < Math.abs(r82)) goto L81;
        r83 = r82;
        goto L82
    L74:
        r211 = r120;
        r124 = r123;
        goto L77
    L75:
        r122 = r48;
        r53 = 0;
        r81 = r55;
        r51 = r612;
        r82 = r113;
        r211 = r119;
        r124 = r613;
        goto L77
    L45:
        r23 = r111;
        r113 = r64;
        goto L46
    L37:
        r11 = 0;
        goto L38
    L29:
        r6 = r61;
        goto L30
    L10:
        r1 = false;
        goto L11
    L5:
        r0 = false;
        goto L6
    }

    private static final Unit measureLazyList_LCrQqZ4$lambda$2(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    private static final LazyListMeasuredItem measureLazyList_LCrQqZ4$lambda$7(LazyListMeasuredItemProvider r6, int r7) {
        return LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r6, r7, 0, 2, null);
    }

    private static final Unit measureLazyList_LCrQqZ4$lambda$11(MutableState r1, final List r2, final List r3, final boolean r4, Placeable.PlacementScope r5) {
        r5.withMotionFrameOfReferencePlacement(new LazyListMeasureKt$$ExternalSyntheticLambda3(r2, r3, r4));
        ObservableScopeInvalidator.m1296attachToScopeimpl(r1);
        return Unit.INSTANCE;
    }

    private static final List<LazyListMeasuredItem> createItemsAfterList(List<LazyListMeasuredItem> r16, LazyListMeasuredItemProvider r17, int r18, int r19, List<Integer> r20, float r21, boolean r22, LazyListLayoutInfo r23) {
        int r4 = r18 - 1;
        int r3 = Math.min(((LazyListMeasuredItem) CollectionsKt.last(r16)).getIndex() + r19, r4);
        int r5 = ((LazyListMeasuredItem) CollectionsKt.last(r16)).getIndex() + 1;
        if (r5 > r3) goto L10;
        int r8 = r5;
        ArrayList r6 = null;
    L5:
        if (r6 != null) goto L7;
        r6 = new ArrayList();
    L7:
        r6.add(LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r17, r8, 0, 2, null));
        if (r8 == r3) goto L11;
        r8 = r8 + 1;
    L11:
        int r7 = 0;
        if (r22 == false) goto L79;
        if (r23 == null) goto L79;
        if (r23.getVisibleItemsInfo().isEmpty() == true) goto L79;
        List<LazyListItemInfo> r9 = r23.getVisibleItemsInfo();
        int r10 = r9.size();
    L17:
        r10 = r10 - 1;
        if ((-1) >= r10) goto L26;
        if (r9.get(r10).getIndex() <= r3) goto L17;
        if (r10 == 0) goto L24;
        if (r9.get(r10 - 1).getIndex() > r3) goto L17;
    L24:
        LazyListItemInfo r11 = r9.get(r10);
    L27:
        LazyListItemInfo r12 = (LazyListItemInfo) CollectionsKt.last(r23.getVisibleItemsInfo());
        if (r11 == null) goto L48;
        int r13 = r11.getIndex();
        int r14 = Math.min(r12.getIndex(), r4);
        if (r13 > r14) goto L48;
        int r15 = r13;
    L32:
        if (r6 == null) goto L41;
        int r24 = r6.size();
        int r110 = 0;
    L34:
        if (r110 >= r24) goto L39;
        LazyListMeasuredItem r111 = r6.get(r110);
        if (r111.getIndex() == r15) goto L40;
        r110 = r110 + 1;
    L40:
        LazyListMeasuredItem r112 = r111;
    L42:
        if (r112 != null) goto L46;
        if (r6 != null) goto L45;
        r6 = new ArrayList();
    L45:
        r6.add(LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r17, r15, 0, 2, null));
    L46:
        if (r15 == r14) goto L48;
        r15 = r15 + 1;
        goto L32
    L39:
        r111 = null;
        goto L40
    L41:
        r112 = null;
    L48:
        float r25 = ((r23.getViewportEndOffset() - r12.getOffset()) - r12.getSize()) - r21;
        if (r25 <= 0.0f) goto L79;
        int r113 = r12.getIndex() + 1;
        int r26 = 0;
    L51:
        if (r113 >= r18) goto L79;
        if (r26 >= r25) goto L79;
        if (r113 > r3) goto L63;
        int r27 = r16.size();
        int r114 = 0;
    L56:
        if (r114 >= r27) goto L61;
        LazyListMeasuredItem r115 = r16.get(r114);
        if (r115.getIndex() == r113) goto L62;
        r114 = r114 + 1;
    L62:
        LazyListMeasuredItem r116 = r115;
    L73:
        if (r116 == null) goto L76;
        r113 = r113 + 1;
        int r28 = r116.getMainAxisSizeWithSpacings();
    L75:
        r26 = r26 + r28;
        goto L51
    L76:
        if (r6 != null) goto L78;
        r6 = new ArrayList();
    L78:
        r6.add(LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r17, r113, 0, 2, null));
        r113 = r113 + 1;
        r28 = ((LazyListMeasuredItem) CollectionsKt.last(r6)).getMainAxisSizeWithSpacings();
        goto L75
    L61:
        r115 = null;
        goto L62
    L63:
        if (r6 == null) goto L72;
        int r29 = r6.size();
        int r117 = 0;
    L65:
        if (r117 >= r29) goto L70;
        LazyListMeasuredItem r118 = r6.get(r117);
        if (r118.getIndex() == r113) goto L71;
        r117 = r117 + 1;
    L71:
        r116 = r118;
        goto L73
    L70:
        r118 = null;
        goto L71
    L72:
        r116 = null;
        goto L73
    L26:
        r11 = null;
    L79:
        if (r6 != null) goto L81;
    L83:
        int r0 = r20.size();
    L84:
        if (r7 >= r0) goto L91;
        int r119 = r20.get(r7).intValue();
        if (r119 <= r3) goto L90;
        if (r6 != null) goto L89;
        r6 = new ArrayList();
    L89:
        r6.add(LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r17, r119, 0, 2, null));
    L90:
        r7 = r7 + 1;
        goto L84
    L91:
        if (r6 == null) goto L93;
        return r6;
    L93:
        return CollectionsKt.emptyList();
    L81:
        if (((LazyListMeasuredItem) CollectionsKt.last(r6)).getIndex() <= r3) goto L83;
        r3 = ((LazyListMeasuredItem) CollectionsKt.last(r6)).getIndex();
        goto L83
    L10:
        r6 = null;
        goto L11
    }

    private static final List<LazyListMeasuredItem> createItemsBeforeList(int r9, LazyListMeasuredItemProvider r10, int r11, List<Integer> r12) {
        int r13 = Math.max(0, r9 - r11);
        int r14 = r9 - 1;
        ArrayList r0 = null;
        if (r13 > r14) goto L10;
        int r2 = r14;
    L5:
        if (r0 != null) goto L7;
        r0 = new ArrayList();
    L7:
        LazyListMeasuredItemProvider r1 = r10;
        r0.add(LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r1, r2, 0, 2, null));
        if (r2 == r13) goto L11;
        r2 = r2 - 1;
        r10 = r1;
    L11:
        int r15 = r12.size() - 1;
        if (r15 < 0) goto L21;
    L13:
        int r16 = r15 - 1;
        int r4 = r12.get(r15).intValue();
        if (r4 >= r13) goto L18;
        if (r0 != null) goto L17;
        r0 = new ArrayList();
    L17:
        r0.add(LazyListMeasuredItemProvider.m1175getAndMeasure0kLqBqw$default(r1, r4, 0, 2, null));
    L18:
        if (r16 < 0) goto L21;
        r15 = r16;
    L21:
        if (r0 == null) goto L23;
        return r0;
    L23:
        return CollectionsKt.emptyList();
    L10:
        r1 = r10;
        goto L11
    }

    private static final List<LazyListMeasuredItem> calculateItemsOffsets(List<LazyListMeasuredItem> r11, List<LazyListMeasuredItem> r12, List<LazyListMeasuredItem> r13, int r14, int r15, int r16, int r17, int r18, boolean r19, Arrangement.Vertical r20, Arrangement.Horizontal r21, boolean r22, Density r23) {
        if (r19 == false) goto L5;
        int r6 = r15;
    L6:
        boolean r5 = true;
        if (r16 >= Math.min(r6, r17)) goto L9;
        boolean r4 = true;
    L10:
        if (r4 == false) goto L16;
        if (r18 != 0) goto L13;
        boolean r8 = true;
    L14:
        if (r8 == true) goto L16;
        InlineClassHelperKt.throwIllegalStateException("non-zero itemsScrollOffset");
        goto L16
    L13:
        r8 = false;
    L16:
        ArrayList r10 = new ArrayList((r11.size() + r12.size()) + r13.size());
        if (r4 == true) goto L19;
        int r2 = r12.size();
        int r7 = r18;
        int r3 = 0;
    L56:
        if (r3 >= r2) goto L58;
        LazyListMeasuredItem r9 = r12.get(r3);
        r7 = r7 - r9.getMainAxisSizeWithSpacings();
        r9.position(r7, r14, r15);
        r10.add(r9);
        r3 = r3 + 1;
        goto L56
    L58:
        int r110 = r11.size();
        int r24 = r18;
        int r25 = 0;
    L59:
        if (r25 >= r110) goto L61;
        LazyListMeasuredItem r26 = r11.get(r25);
        r26.position(r24, r14, r15);
        r10.add(r26);
        r24 = r24 + r26.getMainAxisSizeWithSpacings();
        r25 = r25 + 1;
        goto L59
    L61:
        int r111 = r13.size();
        int r27 = 0;
    L62:
        if (r27 >= r111) goto L65;
        LazyListMeasuredItem r112 = r13.get(r27);
        r112.position(r24, r14, r15);
        r10.add(r112);
        r24 = r24 + r112.getMainAxisSizeWithSpacings();
        r27 = r27 + 1;
    L65:
        return r10;
    L19:
        if (r12.isEmpty() == true) goto L21;
    L23:
        r5 = false;
    L24:
        if (r5 == true) goto L26;
        InlineClassHelperKt.throwIllegalArgumentException("no extra items");
    L26:
        int r113 = r11.size();
        int r28 = 0;
        int[] r29 = new int[r113];
    L27:
        if (r28 >= r113) goto L29;
        r29[r28] = r11.get(calculateItemsOffsets$reverseAware(r28, r22, r113)).getSize();
        r28 = r28 + 1;
        goto L27
    L29:
        int[] r30 = new int[r113];
        if (r19 == false) goto L36;
        if (r20 == null) goto L33;
        r20.arrange(r23, r6, r29, r30);
    L38:
        IntProgression r0 = ArraysKt.getIndices(r30);
        if (r22 == false) goto L42;
        r0 = RangesKt.reversed(r0);
    L42:
        int r31 = r0.getFirst();
        int r32 = r0.getLast();
        int r1 = r0.getStep();
        if (r1 <= 0) goto L45;
        if (r31 > r32) goto L45;
    L47:
        int r33 = r30[r31];
        LazyListMeasuredItem r34 = r11.get(calculateItemsOffsets$reverseAware(r31, r22, r113));
        if (r22 == false) goto L50;
        r33 = (r6 - r33) - r34.getSize();
    L50:
        r34.position(r33, r14, r15);
        r10.add(r34);
        if (r31 == r32) goto L65;
        r31 = r31 + r1;
    L45:
        if (r1 >= 0) goto L65;
        if (r32 > r31) goto L65;
    L33:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null verticalArrangement when isVertical == true");
        throw new KotlinNothingValueException();
    L36:
        if (r21 == null) goto L53;
        r21.arrange(r23, r6, r29, LayoutDirection.Ltr, r30);
        goto L38
    L53:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null horizontalArrangement when isVertical == false");
        throw new KotlinNothingValueException();
    L21:
        if (r13.isEmpty() == false) goto L23;
    L9:
        r4 = false;
        goto L10
    L5:
        r6 = r14;
        goto L6
    }

    private static final Unit measureLazyList_LCrQqZ4$lambda$11$lambda$10(List r4, List r5, boolean r6, Placeable.PlacementScope r7) {
        int r0 = r4.size();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        ((LazyListMeasuredItem) r4.get(r2)).place(r7, r6);
        r2 = r2 + 1;
        goto L3
    L5:
        int r8 = r5.size();
    L6:
        if (r1 >= r8) goto L9;
        ((LazyListMeasuredItem) r5.get(r1)).place(r7, r6);
        r1 = r1 + 1;
        goto L6
    L9:
        return Unit.INSTANCE;
    }
}
