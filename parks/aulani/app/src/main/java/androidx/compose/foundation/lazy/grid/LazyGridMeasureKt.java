package androidx.compose.foundation.lazy.grid;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyGridMeasure.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0002\u001aü\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u00032\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*23\u0010+\u001a/\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0011000 0,2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\u00030,2\b\u00103\u001a\u0004\u0018\u0001042/\u00105\u001a+\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080,¢\u0006\u0002\b9\u0012\u0004\u0012\u00020:06H\u0000¢\u0006\u0004\b;\u0010<\u001aA\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001d0 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130,H\u0082\b\u001aF\u0010?\u001a\b\u0012\u0004\u0012\u00020@0 2\u0006\u0010A\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00132\f\u0010B\u001a\b\u0012\u0004\u0012\u00020@0 2\b\u0010C\u001a\u0004\u0018\u00010$H\u0002\u001a\u008c\u0001\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001d0E2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020@0 2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001d0 2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001d0 2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u00032\u0006\u0010L\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\u001a+\u0010N\u001a\u000208\"\u0004\b\u0000\u0010O*\b\u0012\u0004\u0012\u0002HO0E2\f\u0010P\u001a\b\u0012\u0004\u0012\u0002HO0QH\u0002¢\u0006\u0002\u0010R¨\u0006S"}, d2 = {"measureLazyGrid", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "itemsCount", "", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "scrollToBeConsumed", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "slotsPerLine", "pinnedItems", "", "isInLookaheadScope", "isLookingAhead", "approachLayoutInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "prefetchInfoRetriever", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "line", "Lkotlin/Pair;", "lineIndexProvider", "itemIndex", "stickyItemsScrollBehavior", "Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;", "layout", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyGrid-t1x4au0", "(ILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;IIIIIIFJZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "calculateExtraItems", "filter", "linesRetainedForLookahead", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "lastVisibleItemIndex", "visibleLines", "lastApproachLayoutInfo", "calculateItemsOffsets", "", "lines", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "addAllFromArray", "T", "arr", "", "(Ljava/util/List;[Ljava/lang/Object;)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyGridMeasureKt {
    /* JADX INFO: renamed from: $r8$lambda$9EiJd7PrVinyatIX3sib8vFu2-I, reason: not valid java name */
    public static /* synthetic */ Unit m1213$r8$lambda$9EiJd7PrVinyatIX3sib8vFu2I(List r0, List r1, boolean r2, Placeable.PlacementScope r3) {
        return measureLazyGrid_t1x4au0$lambda$13$lambda$12(r0, r1, r2, r3);
    }

    public static /* synthetic */ LazyGridMeasuredItem $r8$lambda$ecz2Cr7P5Wnei9GfN2aXhreVBps(LazyGridMeasuredLineProvider r0, LazyGridMeasuredItemProvider r1, int r2) {
        return measureLazyGrid_t1x4au0$lambda$9(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$g18vqpMCVHaIh_5KDC1Ahgr6Whc(MutableState r0, List r1, List r2, boolean r3, Placeable.PlacementScope r4) {
        return measureLazyGrid_t1x4au0$lambda$13(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$mOjHVeZPP0A4F30dzeoKfoomqaw(Placeable.PlacementScope r0) {
        return measureLazyGrid_t1x4au0$lambda$2(r0);
    }

    private static final int calculateItemsOffsets$reverseAware(int r0, boolean r1, int r2) {
        if (r1 == true) goto L5;
        return r0;
    L5:
        return (r2 - r0) - 1;
    }

    /* JADX WARN: Failed to calculate best type for var: r3v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v22 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r31v0 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    /* JADX INFO: renamed from: measureLazyGrid-t1x4au0, reason: not valid java name */
    public static final androidx.compose.foundation.lazy.grid.LazyGridMeasureResult m1214measureLazyGridt1x4au0(int r56, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider r57, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider r58, int r59, int r60, int r61, int r62, int r63, int r64, float r65, long r66, boolean r68, androidx.compose.foundation.layout.Arrangement.Vertical r69, androidx.compose.foundation.layout.Arrangement.Horizontal r70, boolean r71, androidx.compose.ui.unit.Density r72, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r73, int r74, java.util.List<java.lang.Integer> r75, boolean r76, boolean r77, androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r78, kotlinx.coroutines.CoroutineScope r79, androidx.compose.runtime.MutableState<kotlin.Unit> r80, androidx.compose.ui.graphics.GraphicsContext r81, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.util.List<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>>> r82, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r83, androidx.compose.foundation.lazy.layout.StickyItemsPlacement r84, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>, ? extends androidx.compose.ui.layout.MeasureResult> r85) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000e: CONST (r31v0 ?? I:??[boolean, int, float, short, byte, char]) = (1 ??[boolean, int, float, short, byte, char]) A[DECLARE_VAR] in method: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.measureLazyGrid-t1x4au0(int, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider, int, int, int, int, int, int, float, long, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, boolean, androidx.compose.ui.unit.Density, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem>, int, java.util.List<java.lang.Integer>, boolean, boolean, androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo, kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MutableState<kotlin.Unit>, androidx.compose.ui.graphics.GraphicsContext, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.util.List<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>>>, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer>, androidx.compose.foundation.lazy.layout.StickyItemsPlacement, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable$PlacementScope, kotlin.Unit>, ? extends androidx.compose.ui.layout.MeasureResult>):androidx.compose.foundation.lazy.grid.LazyGridMeasureResult, file: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 11 more
            */
        /*
            Method dump skipped, instruction units count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.m1214measureLazyGridt1x4au0(int, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider, int, int, int, int, int, int, float, long, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, boolean, androidx.compose.ui.unit.Density, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator, int, java.util.List, boolean, boolean, androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo, kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MutableState, androidx.compose.ui.graphics.GraphicsContext, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.foundation.lazy.layout.StickyItemsPlacement, kotlin.jvm.functions.Function3):androidx.compose.foundation.lazy.grid.LazyGridMeasureResult");
    }

    private static final Unit measureLazyGrid_t1x4au0$lambda$2(Placeable.PlacementScope r0) {
        return Unit.INSTANCE;
    }

    private static final LazyGridMeasuredItem measureLazyGrid_t1x4au0$lambda$9(LazyGridMeasuredLineProvider r6, LazyGridMeasuredItemProvider r7, int r8) {
        int r3 = r6.spanOf(r8);
        return r7.mo1176getAndMeasurehBUhpc(r8, 0, r3, r6.m1218childConstraintsJhjzzOo$foundation_release(0, r3));
    }

    private static final Unit measureLazyGrid_t1x4au0$lambda$13(MutableState r1, final List r2, final List r3, final boolean r4, Placeable.PlacementScope r5) {
        r5.withMotionFrameOfReferencePlacement(new LazyGridMeasureKt$$ExternalSyntheticLambda3(r2, r3, r4));
        ObservableScopeInvalidator.m1296attachToScopeimpl(r1);
        return Unit.INSTANCE;
    }

    private static final List<LazyGridMeasuredLine> linesRetainedForLookahead(int r6, int r7, LazyGridMeasuredLineProvider r8, boolean r9, List<LazyGridMeasuredLine> r10, LazyGridLayoutInfo r11) {
        ArrayList r0 = null;
        if (r9 == false) goto L40;
        if (r11 == null) goto L40;
        if (r11.getVisibleItemsInfo().isEmpty() == true) goto L40;
        List<LazyGridItemInfo> r12 = r11.getVisibleItemsInfo();
        int r1 = r12.size();
    L8:
        r1 = r1 - 1;
        if ((-1) >= r1) goto L17;
        if (r12.get(r1).getIndex() <= r6) goto L8;
        if (r1 == 0) goto L15;
        if (r12.get(r1 - 1).getIndex() > r6) goto L8;
    L15:
        LazyGridItemInfo r13 = r12.get(r1);
    L18:
        LazyGridItemInfo r14 = (LazyGridItemInfo) CollectionsKt.last(r11.getVisibleItemsInfo());
        LazyGridMeasuredLine r15 = (LazyGridMeasuredLine) CollectionsKt.lastOrNull(r10);
        if (r15 == null) goto L21;
        int r16 = r15.getIndex() + 1;
    L22:
        if (r13 == null) goto L40;
        int r17 = r13.getIndex();
        int r18 = Math.min(r14.getIndex(), r7 - 1);
        if (r17 > r18) goto L40;
    L25:
        if (r0 == null) goto L35;
        int r19 = r0.size();
        int r2 = 0;
    L27:
        if (r2 >= r19) goto L35;
        LazyGridMeasuredItem[] r3 = r0.get(r2).getItems();
        int r4 = r3.length;
        int r5 = 0;
    L29:
        if (r5 >= r4) goto L34;
        if (r3[r5].getIndex() == r17) goto L38;
        r5 = r5 + 1;
    L38:
        if (r17 == r18) goto L40;
        r17 = r17 + 1;
        goto L25
    L34:
        r2 = r2 + 1;
    L35:
        if (r0 != null) goto L37;
        r0 = new ArrayList();
    L37:
        LazyGridMeasuredLine r20 = r8.getAndMeasure(r16);
        r16 = r16 + 1;
        r0.add(r20);
        goto L38
    L21:
        r16 = 0;
        goto L22
    L17:
        r13 = null;
    L40:
        if (r0 == null) goto L42;
        return r0;
    L42:
        return CollectionsKt.emptyList();
    }

    private static final List<LazyGridMeasuredItem> calculateItemsOffsets(List<LazyGridMeasuredLine> r16, List<LazyGridMeasuredItem> r17, List<LazyGridMeasuredItem> r18, int r19, int r20, int r21, int r22, int r23, boolean r24, Arrangement.Vertical r25, Arrangement.Horizontal r26, boolean r27, Density r28) {
        if (r24 == false) goto L5;
        int r9 = r20;
    L6:
        boolean r8 = true;
        if (r21 >= Math.min(r9, r22)) goto L9;
        boolean r7 = true;
    L10:
        if (r7 == false) goto L16;
        if (r23 != 0) goto L13;
        boolean r11 = true;
    L14:
        if (r11 == true) goto L16;
        InlineClassHelperKt.throwIllegalStateException("non-zero firstLineScrollOffset");
        goto L16
    L13:
        r11 = false;
    L16:
        List<LazyGridMeasuredLine> r12 = r16;
        int r13 = r12.size();
        int r14 = 0;
        int r15 = 0;
    L17:
        if (r14 >= r13) goto L19;
        r15 = r15 + r16.get(r14).getItems().length;
        r14 = r14 + 1;
        goto L17
    L19:
        ArrayList r110 = new ArrayList(r15);
        if (r7 == true) goto L22;
        int r5 = r17.size() - 1;
        if (r5 < 0) goto L64;
        int r6 = r23;
    L60:
        int r10 = r5 - 1;
        LazyGridMeasuredItem r29 = r17.get(r5);
        r6 = r6 - r29.getMainAxisSizeWithSpacings();
        r29.position(r6, 0, r19, r20);
        r110.add(r29);
        if (r10 < 0) goto L64;
        r5 = r10;
    L64:
        int r1 = r12.size();
        int r30 = r23;
        int r31 = 0;
    L65:
        if (r31 >= r1) goto L67;
        LazyGridMeasuredLine r32 = r16.get(r31);
        addAllFromArray(r110, r32.position(r30, r19, r20));
        r30 = r30 + r32.getMainAxisSizeWithSpacings();
        r31 = r31 + 1;
        goto L65
    L67:
        int r0 = r18.size();
        int r2 = 0;
    L68:
        if (r2 >= r0) goto L71;
        LazyGridMeasuredItem r33 = r18.get(r2);
        r33.position(r30, 0, r19, r20);
        r110.add(r33);
        r30 = r30 + r33.getMainAxisSizeWithSpacings();
        r2 = r2 + 1;
    L71:
        return r110;
    L22:
        if (r17.isEmpty() == true) goto L24;
    L26:
        r8 = false;
    L27:
        if (r8 == true) goto L29;
        InlineClassHelperKt.throwIllegalArgumentException("no items");
    L29:
        int r3 = r16.size();
        int r34 = 0;
        int[] r111 = new int[r3];
    L30:
        if (r34 >= r3) goto L32;
        r111[r34] = r16.get(calculateItemsOffsets$reverseAware(r34, r27, r3)).getMainAxisSize();
        r34 = r34 + 1;
        goto L30
    L32:
        int[] r112 = new int[r3];
        if (r24 == false) goto L39;
        if (r25 == null) goto L36;
        r25.arrange(r28, r9, r111, r112);
    L41:
        IntProgression r4 = ArraysKt.getIndices(r112);
        if (r27 == false) goto L44;
        r4 = RangesKt.reversed(r4);
    L44:
        int r35 = r4.getFirst();
        int r36 = r4.getLast();
        int r37 = r4.getStep();
        if (r37 <= 0) goto L47;
        if (r35 > r36) goto L47;
    L49:
        int r38 = r112[r35];
        LazyGridMeasuredLine r113 = r16.get(calculateItemsOffsets$reverseAware(r35, r27, r3));
        if (r27 == false) goto L52;
        r38 = (r9 - r38) - r113.getMainAxisSize();
    L52:
        addAllFromArray(r110, r113.position(r38, r19, r20));
        if (r35 == r36) goto L71;
        r35 = r35 + r37;
    L47:
        if (r37 >= 0) goto L71;
        if (r36 > r35) goto L71;
    L36:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null verticalArrangement");
        throw new KotlinNothingValueException();
    L39:
        if (r26 == null) goto L55;
        r26.arrange(r28, r9, r111, LayoutDirection.Ltr, r112);
        goto L41
    L55:
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null horizontalArrangement");
        throw new KotlinNothingValueException();
    L24:
        if (r18.isEmpty() == false) goto L26;
    L9:
        r7 = false;
        goto L10
    L5:
        r9 = r19;
        goto L6
    }

    private static final <T> void addAllFromArray(List<T> r3, T[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r3.add(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    private static final List<LazyGridMeasuredItem> calculateExtraItems(List<Integer> r11, LazyGridMeasuredItemProvider r12, LazyGridMeasuredLineProvider r13, Function1<? super Integer, Boolean> r14) {
        int r0 = r11.size();
        ArrayList r1 = null;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L12;
        int r6 = r11.get(r3).intValue();
        if (((Boolean) r14.invoke(Integer.valueOf(r6))).booleanValue() == false) goto L10;
        int r8 = r13.spanOf(r6);
        LazyGridMeasuredItemProvider r5 = r12;
        LazyGridMeasuredItem r15 = r5.mo1176getAndMeasurehBUhpc(r6, 0, r8, r13.m1218childConstraintsJhjzzOo$foundation_release(0, r8));
        if (r1 != null) goto L9;
        r1 = new ArrayList();
    L9:
        r1.add(r15);
    L11:
        r3 = r3 + 1;
        r12 = r5;
        goto L3
    L10:
        r5 = r12;
        goto L11
    L12:
        if (r1 == null) goto L14;
        return r1;
    L14:
        return CollectionsKt.emptyList();
    }

    private static final Unit measureLazyGrid_t1x4au0$lambda$13$lambda$12(List r4, List r5, boolean r6, Placeable.PlacementScope r7) {
        int r0 = r4.size();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        ((LazyGridMeasuredItem) r4.get(r2)).place(r7, r6);
        r2 = r2 + 1;
        goto L3
    L5:
        int r8 = r5.size();
    L6:
        if (r1 >= r8) goto L9;
        ((LazyGridMeasuredItem) r5.get(r1)).place(r7, r6);
        r1 = r1 + 1;
        goto L6
    L9:
        return Unit.INSTANCE;
    }
}
