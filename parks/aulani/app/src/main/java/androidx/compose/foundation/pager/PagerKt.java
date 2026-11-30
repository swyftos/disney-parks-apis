package androidx.compose.foundation.pager;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001aë\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 21\u0010!\u001a-\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010\"¢\u0006\u0002\b%¢\u0006\u0002\b&H\u0007¢\u0006\u0004\b'\u0010(\u001aß\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e21\u0010!\u001a-\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010\"¢\u0006\u0002\b%¢\u0006\u0002\b&H\u0007¢\u0006\u0004\b)\u0010*\u001aë\u0001\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 21\u0010!\u001a-\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010\"¢\u0006\u0002\b%¢\u0006\u0002\b&H\u0007¢\u0006\u0004\b.\u0010/\u001aß\u0001\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e21\u0010!\u001a-\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010\"¢\u0006\u0002\b%¢\u0006\u0002\b&H\u0007¢\u0006\u0004\b0\u00101\u001aL\u00102\u001a\u00020\u000b*\u00020\u001e2\u0006\u00103\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u000bH\u0000\u001a,\u0010;\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00132\u0006\u0010=\u001a\u00020>2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a\u0017\u0010?\u001a\u00020\u00012\f\u0010@\u001a\b\u0012\u0004\u0012\u00020B0AH\u0082\b¨\u0006C"}, d2 = {"HorizontalPager", "", "state", "Landroidx/compose/foundation/pager/PagerState;", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "beyondViewportPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "flingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "userScrollEnabled", "", "reverseLayout", "key", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "index", "", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "page", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "HorizontalPager--8jOkeI", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Landroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "HorizontalPager-oI3XNZo", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "VerticalPager", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "VerticalPager--8jOkeI", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Landroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "VerticalPager-oI3XNZo", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "currentPageOffset", "layoutSize", "spaceBetweenPages", "beforeContentPadding", "afterContentPadding", "currentPage", "currentPageOffsetFraction", "", "pageCount", "pagerSemantics", "isVertical", "scope", "Lkotlinx/coroutines/CoroutineScope;", "debugLog", "generateMsg", "Lkotlin/Function0;", "", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PagerKt {
    /* JADX INFO: renamed from: $r8$lambda$-4DeAGzo4izWM2cUJk4PRrsBllo, reason: not valid java name */
    public static /* synthetic */ boolean m1376$r8$lambda$4DeAGzo4izWM2cUJk4PRrsBllo(PagerState r0, CoroutineScope r1) {
        return pagerSemantics$lambda$8$lambda$6(r0, r1);
    }

    public static /* synthetic */ boolean $r8$lambda$IiBpngZIR4DDIzmkCT2RIHEa8Wg(PagerState r0, CoroutineScope r1) {
        return pagerSemantics$lambda$8$lambda$7(r0, r1);
    }

    public static /* synthetic */ boolean $r8$lambda$QX2UIArKvA4qSWK30S7vwsY_ftg(PagerState r0, CoroutineScope r1) {
        return pagerSemantics$lambda$8$lambda$5(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$U5AQq1ZmuDSyb8nFoyd_SWiC7LU(PagerState r0, Modifier r1, PaddingValues r2, PageSize r3, int r4, float r5, Alignment.Horizontal r6, TargetedFlingBehavior r7, boolean r8, boolean r9, Function1 r10, NestedScrollConnection r11, SnapPosition r12, Function4 r13, int r14, int r15, int r16, Composer r17, int r18) {
        return VerticalPager_oI3XNZo$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }

    public static /* synthetic */ Unit $r8$lambda$UVhcRBJQmaWGD5iiG60Rxj6nGa4(PagerState r0, Modifier r1, PaddingValues r2, PageSize r3, int r4, float r5, Alignment.Vertical r6, TargetedFlingBehavior r7, boolean r8, boolean r9, Function1 r10, NestedScrollConnection r11, SnapPosition r12, Function4 r13, int r14, int r15, int r16, Composer r17, int r18) {
        return HorizontalPager_oI3XNZo$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }

    public static /* synthetic */ Unit $r8$lambda$Vu01RgxyY5sB_zuOosbXaChtcxY(PagerState r0, Modifier r1, PaddingValues r2, PageSize r3, int r4, float r5, Alignment.Vertical r6, TargetedFlingBehavior r7, boolean r8, boolean r9, Function1 r10, NestedScrollConnection r11, SnapPosition r12, OverscrollEffect r13, Function4 r14, int r15, int r16, int r17, Composer r18, int r19) {
        return HorizontalPager__8jOkeI$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    /* JADX INFO: renamed from: $r8$lambda$jKBkT2yqv4m9kri-1VIbRX01P4U, reason: not valid java name */
    public static /* synthetic */ Unit m1377$r8$lambda$jKBkT2yqv4m9kri1VIbRX01P4U(boolean r0, PagerState r1, CoroutineScope r2, SemanticsPropertyReceiver r3) {
        return pagerSemantics$lambda$8(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$oJRFzNfC1dr-ycM823lO6SAFhmM, reason: not valid java name */
    public static /* synthetic */ boolean m1378$r8$lambda$oJRFzNfC1drycM823lO6SAFhmM(PagerState r0, CoroutineScope r1) {
        return pagerSemantics$lambda$8$lambda$4(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$vgXW-NDCWIRWBKuclBRkQ7IAh-I, reason: not valid java name */
    public static /* synthetic */ Unit m1379$r8$lambda$vgXWNDCWIRWBKuclBRkQ7IAhI(PagerState r0, Modifier r1, PaddingValues r2, PageSize r3, int r4, float r5, Alignment.Horizontal r6, TargetedFlingBehavior r7, boolean r8, boolean r9, Function1 r10, NestedScrollConnection r11, SnapPosition r12, OverscrollEffect r13, Function4 r14, int r15, int r16, int r17, Composer r18, int r19) {
        return VerticalPager__8jOkeI$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    private static final Unit HorizontalPager__8jOkeI$lambda$0(PagerState r20, Modifier r21, PaddingValues r22, PageSize r23, int r24, float r25, Alignment.Vertical r26, TargetedFlingBehavior r27, boolean r28, boolean r29, Function1 r30, NestedScrollConnection r31, SnapPosition r32, OverscrollEffect r33, Function4 r34, int r35, int r36, int r37, Composer r38, int r39) {
        m1380HorizontalPager8jOkeI(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    private static final Unit HorizontalPager_oI3XNZo$lambda$1(PagerState r19, Modifier r20, PaddingValues r21, PageSize r22, int r23, float r24, Alignment.Vertical r25, TargetedFlingBehavior r26, boolean r27, boolean r28, Function1 r29, NestedScrollConnection r30, SnapPosition r31, Function4 r32, int r33, int r34, int r35, Composer r36, int r37) {
        m1381HorizontalPageroI3XNZo(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r36, RecomposeScopeImplKt.updateChangedFlags(r33 | 1), RecomposeScopeImplKt.updateChangedFlags(r34), r35);
        return Unit.INSTANCE;
    }

    private static final Unit VerticalPager__8jOkeI$lambda$2(PagerState r20, Modifier r21, PaddingValues r22, PageSize r23, int r24, float r25, Alignment.Horizontal r26, TargetedFlingBehavior r27, boolean r28, boolean r29, Function1 r30, NestedScrollConnection r31, SnapPosition r32, OverscrollEffect r33, Function4 r34, int r35, int r36, int r37, Composer r38, int r39) {
        m1382VerticalPager8jOkeI(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    private static final Unit VerticalPager_oI3XNZo$lambda$3(PagerState r19, Modifier r20, PaddingValues r21, PageSize r22, int r23, float r24, Alignment.Horizontal r25, TargetedFlingBehavior r26, boolean r27, boolean r28, Function1 r29, NestedScrollConnection r30, SnapPosition r31, Function4 r32, int r33, int r34, int r35, Composer r36, int r37) {
        m1383VerticalPageroI3XNZo(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r36, RecomposeScopeImplKt.updateChangedFlags(r33 | 1), RecomposeScopeImplKt.updateChangedFlags(r34), r35);
        return Unit.INSTANCE;
    }

    private static final void debugLog(Function0<String> r0) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: HorizontalPager--8jOkeI, reason: not valid java name */
    public static final void m1380HorizontalPager8jOkeI(final PagerState r36, Modifier r37, PaddingValues r38, PageSize r39, int r40, float r41, Alignment.Vertical r42, TargetedFlingBehavior r43, boolean r44, boolean r45, Function1<? super Integer, ? extends Object> r46, NestedScrollConnection r47, SnapPosition r48, OverscrollEffect r49, final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> r50, Composer r51, final int r52, final int r53, final int r54) {
        Composer r6 = r51.startRestartGroup(1860873769);
        ComposerKt.sourceInformation(r6, "C(HorizontalPager)N(state,modifier,contentPadding,pageSize,beyondViewportPageCount,pageSpacing:c#ui.unit.Dp,verticalAlignment,flingBehavior,userScrollEnabled,reverseLayout,key,pageNestedScrollConnection,snapPosition,overscrollEffect,pageContent)130@7468L707:Pager.kt#g6yjnt");
        if ((r54 & 1) == 0) goto L6;
        int r0 = r52 | 6;
    L13:
        int r4 = r54 & 2;
        if (r4 == 0) goto L17;
        r0 = r0 | 48;
    L23:
        Modifier r8 = r37;
    L24:
        int r13 = r54 & 4;
        if (r13 == 0) goto L28;
        r0 = r0 | 384;
    L35:
        int r16 = r54 & 8;
        int r17 = 1024;
        if (r16 == 0) goto L39;
        r0 = r0 | 3072;
    L46:
        int r20 = r54 & 16;
        int r21 = 16384;
        if (r20 == 0) goto L50;
        r0 = r0 | 24576;
    L56:
        final int r5 = r40;
    L57:
        int r24 = r54 & 32;
        if (r24 == 0) goto L60;
        r0 = r0 | 196608;
        float r7 = r41;
    L67:
        int r27 = r54 & 64;
        if (r27 == 0) goto L70;
        r0 = r0 | 1572864;
        Alignment.Vertical r14 = r42;
    L78:
        if ((r52 & 12582912) == 0) goto L80;
        TargetedFlingBehavior r15 = r43;
    L88:
        int r12 = r54 & 256;
        if (r12 == 0) goto L92;
        r0 = r0 | 100663296;
    L98:
        int r2 = r54 & 512;
        if (r2 == 0) goto L102;
        int r32 = r0 | 805306368;
        r2 = r2;
    L110:
        int r1 = r54 & 1024;
        if (r1 == 0) goto L114;
        int r19 = r53 | 6;
    L122:
        if ((r53 & 48) != 0) goto L132;
        if ((r54 & 2048) != 0) goto L129;
        if (r6.changedInstance(r47) == false) goto L129;
        int r23 = 32;
    L130:
        r19 = r19 | r23;
    L129:
        r23 = 16;
    L132:
        int r3 = r19;
        int r9 = r54 & 4096;
        if (r9 == 0) goto L135;
        int r110 = r3 | 384;
    L144:
        if ((r53 & 3072) != 0) goto L153;
        if ((r54 & 8192) != 0) goto L151;
        if (r6.changed(r49) == false) goto L151;
        r17 = 2048;
    L151:
        r110 = r110 | r17;
    L153:
        int r10 = r110;
        if ((r54 & 16384) == 0) goto L157;
        r10 = r10 | 24576;
    L164:
        boolean r18 = true;
        if ((r32 & 306783379) == 306783378) goto L167;
    L170:
        boolean r11 = true;
    L172:
        if (r6.shouldExecute(r11, r32 & 1) == false) goto L236;
        r6.startDefaults();
        ComposerKt.sourceInformation(r6, "120@6993L28,125@7217L57,127@7371L26");
        if ((r52 & 1) != 0) goto L176;
    L188:
        if (r4 == 0) goto L190;
        Modifier r111 = (Modifier) Modifier.Companion;
    L191:
        if (r13 == 0) goto L193;
        PaddingValues r112 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L194:
        if (r16 == 0) goto L196;
        PageSize r113 = PageSize.Fill.INSTANCE;
    L197:
        if (r20 == 0) goto L199;
        int r22 = 0;
    L200:
        if (r24 == 0) goto L202;
        float r25 = Dp.constructor-impl(0);
    L203:
        if (r27 == 0) goto L206;
        r14 = Alignment.Companion.getCenterVertically();
    L206:
        if ((r54 & 128) == 0) goto L208;
        int r114 = r10;
        PagerState r26 = r36;
        TargetedFlingBehavior r28 = PagerDefaults.INSTANCE.flingBehavior(r26, null, null, null, 0.0f, r6, (r32 & 14) | 196608, 30);
        r32 = r32 & (-29360129);
        int r29 = 0;
        r15 = r28;
    L209:
        if (r12 != 0) goto L212;
        r18 = r44;
    L212:
        if (r2 == 0) goto L214;
        ?? r30 = r29;
    L215:
        if (r1 == 0) goto L217;
        Function1<? super Integer, ? extends Object> r31 = null;
    L219:
        if ((r54 & 2048) == 0) goto L221;
        NestedScrollConnection r33 = PagerDefaults.INSTANCE.pageNestedScrollConnection(r26, Orientation.Horizontal, r6, (r32 & 14) | 432);
        int r34 = r114 & (-113);
    L222:
        if (r9 == 0) goto L224;
        SnapPosition.Start r35 = SnapPosition.Start.INSTANCE;
    L226:
        if ((r54 & 8192) == 0) goto L228;
        SnapPosition r55 = r35;
        OverscrollEffect r56 = OverscrollKt.rememberOverscrollEffect(r6, r29);
        int r57 = r34 & (-7169);
        TargetedFlingBehavior r58 = r15;
        SnapPosition r115 = r55;
        Function1<? super Integer, ? extends Object> r116 = r31;
        NestedScrollConnection r117 = r33;
        PaddingValues r59 = r112;
        PageSize r118 = r113;
        boolean r60 = r18;
        int r61 = r22;
        float r62 = r25;
        int r119 = r32;
        ?? r63 = r30;
        Modifier r64 = r111;
    L229:
        r6.endDefaults();
        Modifier r310 = r64;
        if (ComposerKt.isTraceInProgress() == false) goto L232;
        ComposerKt.traceEventStart(1860873769, r119, r57, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:129)");
    L232:
        int r65 = r57;
        int r120 = r119 >> 6;
        int r121 = r119 << 12;
        int r122 = ((((((((((r119 >> 3) & 14) | 24576) | ((r119 << 3) & 112)) | (r119 & 896)) | ((r119 >> 18) & 7168)) | (r120 & 458752)) | (r120 & 3670016)) | ((r65 << 12) & 29360128)) | (r121 & 234881024)) | (r121 & 1879048192);
        int r66 = (((r119 >> 9) & 14) | 3072) | (r65 & 112);
        int r123 = r65 << 6;
        LazyLayoutPagerKt.m1372PagereLwUrMk(r310, r36, r59, r63, Orientation.Horizontal, r58, r60, r56, r61, r62, r118, r117, r116, Alignment.Companion.getCenterHorizontally(), r14, r115, r50, r6, r122, (((r66 | (r123 & 896)) | (r120 & 57344)) | ((r65 << 9) & 458752)) | (r123 & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L235;
        ComposerKt.traceEventEnd();
    L235:
        int r67 = r61;
        final TargetedFlingBehavior r68 = r58;
        r5 = r67;
        float r69 = r62;
        final boolean r70 = r60;
        final float r71 = r69;
        Alignment.Vertical r72 = r14;
        final OverscrollEffect r124 = r56;
        final Alignment.Vertical r73 = r72;
        Function1<? super Integer, ? extends Object> r74 = r116;
        final NestedScrollConnection r125 = r117;
        final Function1<? super Integer, ? extends Object> r126 = r74;
        final PageSize r75 = r118;
        final SnapPosition r127 = r115;
        final ?? r128 = r63;
        final PaddingValues r76 = r59;
        final Modifier r77 = r310;
    L237:
        ScopeUpdateScope r78 = r6.endRestartGroup();
        if (r78 == null) goto L241;
        r78.updateScope(new PagerKt$$ExternalSyntheticLambda8(r36, r77, r76, r75, r5, r71, r73, r68, r70, r128, r126, r125, r127, r124, r50, r52, r53, r54));
        return;
    L241:
        return;
    L228:
        r116 = r31;
        r117 = r33;
        r57 = r34;
        r59 = r112;
        r58 = r15;
        r118 = r113;
        r60 = r18;
        r61 = r22;
        r62 = r25;
        r119 = r32;
        r63 = r30;
        r115 = r35;
        r64 = r111;
        r56 = r49;
        goto L229
    L224:
        r35 = r48;
        goto L226
    L221:
        r33 = r47;
        r34 = r114;
        goto L222
    L217:
        r31 = r46;
        goto L219
    L214:
        r30 = r45;
        goto L215
    L208:
        r26 = r36;
        r29 = 0;
        r114 = r10;
        goto L209
    L202:
        r25 = r7;
        goto L203
    L199:
        r22 = r5;
        goto L200
    L196:
        r113 = r39;
        goto L197
    L193:
        r112 = r38;
        goto L194
    L190:
        r111 = r8;
        goto L191
    L176:
        if (r6.getDefaultsInvalid() == true) goto L188;
        r6.skipToGroupEnd();
        if ((r54 & 128) == 0) goto L182;
        r32 = r32 & (-29360129);
    L182:
        if ((r54 & 2048) == 0) goto L185;
        r10 = r10 & (-113);
    L185:
        if ((r54 & 8192) == 0) goto L187;
        r10 = r10 & (-7169);
    L187:
        r59 = r38;
        r118 = r39;
        r63 = r45;
        r116 = r46;
        r117 = r47;
        r57 = r10;
        r62 = r7;
        r64 = r8;
        r119 = r32;
        r60 = r44;
        r56 = r49;
        r61 = r5;
        r58 = r15;
        r115 = r48;
        goto L229
    L236:
        r6 = r6;
        r6.skipToGroupEnd();
        r76 = r38;
        r75 = r39;
        r70 = r44;
        r128 = r45;
        r126 = r46;
        r125 = r47;
        r127 = r48;
        r71 = r7;
        r77 = r8;
        r73 = r14;
        r68 = r15;
        r124 = r49;
        goto L237
    L167:
        if ((r10 & 9363) != 9362) goto L170;
        r11 = false;
        goto L172
    L157:
        if ((r53 & 24576) != 0) goto L164;
        if (r6.changedInstance(r50) == true) goto L162;
        r21 = 8192;
    L162:
        r10 = r10 | r21;
        goto L164
    L135:
        r110 = r3;
        if ((r53 & 384) != 0) goto L144;
        if (r6.changed(r48) == false) goto L140;
        int r210 = 256;
    L141:
        r110 = r110 | r210;
        goto L144
    L140:
        r210 = 128;
        goto L141
    L114:
        if ((r53 & 6) == 0) goto L116;
        r19 = r53;
        goto L122
    L116:
        if (r6.changedInstance(r46) == false) goto L118;
        int r129 = 4;
    L119:
        r19 = r53 | r129;
        goto L122
    L118:
        r129 = 2;
        goto L119
    L102:
        if ((r52 & 805306368) != 0) goto L109;
        if (r6.changed(r45) == false) goto L106;
        int r311 = 536870912;
    L107:
        r0 = r0 | r311;
        goto L109
    L106:
        r311 = 268435456;
    L109:
        r32 = r0;
        goto L110
    L92:
        if ((r52 & 100663296) != 0) goto L98;
        if (r6.changed(r44) == false) goto L96;
        int r312 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r0 = r0 | r312;
        goto L98
    L96:
        r312 = 33554432;
        goto L97
    L80:
        if ((r54 & 128) != 0) goto L84;
        r15 = r43;
        if (r6.changed(r15) == false) goto L85;
        int r313 = 8388608;
    L86:
        r0 = r0 | r313;
    L85:
        r313 = 4194304;
        goto L86
    L84:
        r15 = r43;
        goto L85
    L70:
        r14 = r42;
        if ((r52 & 1572864) != 0) goto L78;
        if (r6.changed(r14) == false) goto L75;
        int r211 = 1048576;
    L76:
        r0 = r0 | r211;
        goto L78
    L75:
        r211 = 524288;
        goto L76
    L60:
        r7 = r41;
        if ((r52 & 196608) != 0) goto L67;
        if (r6.changed(r7) == false) goto L65;
        int r212 = 131072;
    L66:
        r0 = r0 | r212;
        goto L67
    L65:
        r212 = 65536;
        goto L66
    L50:
        if ((r52 & 24576) != 0) goto L56;
        r5 = r40;
        if (r6.changed(r5) == false) goto L54;
        int r213 = 16384;
    L55:
        r0 = r0 | r213;
        goto L57
    L54:
        r213 = 8192;
        goto L55
    L39:
        if ((r52 & 3072) != 0) goto L46;
        if (r6.changed(r39) == false) goto L43;
        int r214 = 2048;
    L44:
        r0 = r0 | r214;
        goto L46
    L43:
        r214 = 1024;
        goto L44
    L28:
        if ((r52 & 384) != 0) goto L35;
        if (r6.changed(r38) == false) goto L32;
        int r130 = 256;
    L33:
        r0 = r0 | r130;
        goto L35
    L32:
        r130 = 128;
        goto L33
    L17:
        if ((r52 & 48) != 0) goto L23;
        r8 = r37;
        if (r6.changed(r8) == false) goto L21;
        int r131 = 32;
    L22:
        r0 = r0 | r131;
        goto L24
    L21:
        r131 = 16;
        goto L22
    L6:
        if ((r52 & 6) == 0) goto L8;
        r0 = r52;
        goto L13
    L8:
        if (r6.changed(r36) == false) goto L10;
        int r79 = 4;
    L11:
        r0 = r79 | r52;
        goto L13
    L10:
        r79 = 2;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    /* JADX INFO: renamed from: HorizontalPager-oI3XNZo, reason: not valid java name */
    public static final /* synthetic */ void m1381HorizontalPageroI3XNZo(final PagerState r34, Modifier r35, PaddingValues r36, PageSize r37, int r38, float r39, Alignment.Vertical r40, TargetedFlingBehavior r41, boolean r42, boolean r43, Function1 r44, NestedScrollConnection r45, SnapPosition r46, final Function4 r47, Composer r48, final int r49, final int r50, final int r51) {
        Composer r15 = r48.startRestartGroup(1163833967);
        ComposerKt.sourceInformation(r15, "C(HorizontalPager)N(state,modifier,contentPadding,pageSize,beyondViewportPageCount,pageSpacing:c#ui.unit.Dp,verticalAlignment,flingBehavior,userScrollEnabled,reverseLayout,key,pageNestedScrollConnection,snapPosition,pageContent)184@9636L26,170@9083L621:Pager.kt#g6yjnt");
        if ((r51 & 1) == 0) goto L6;
        int r0 = r49 | 6;
    L13:
        int r4 = r51 & 2;
        if (r4 == 0) goto L17;
        r0 = r0 | 48;
    L23:
        Modifier r7 = r35;
    L24:
        int r8 = r51 & 4;
        if (r8 == 0) goto L28;
        r0 = r0 | 384;
    L35:
        int r16 = r51 & 8;
        int r17 = 1024;
        if (r16 == 0) goto L39;
        r0 = r0 | 3072;
    L46:
        int r20 = r51 & 16;
        if (r20 == 0) goto L50;
        r0 = r0 | 24576;
    L56:
        final int r5 = r38;
    L57:
        int r22 = r51 & 32;
        if (r22 == 0) goto L60;
        r0 = r0 | 196608;
        final float r6 = r39;
    L67:
        int r25 = r51 & 64;
        if (r25 == 0) goto L70;
        r0 = r0 | 1572864;
        Alignment.Vertical r13 = r40;
    L78:
        if ((r49 & 12582912) == 0) goto L80;
        TargetedFlingBehavior r14 = r41;
    L88:
        int r12 = r51 & 256;
        if (r12 == 0) goto L92;
        r0 = r0 | 100663296;
    L98:
        int r2 = r51 & 512;
        if (r2 == 0) goto L102;
        int r30 = r0 | 805306368;
        r2 = r2;
    L110:
        int r1 = r51 & 1024;
        if (r1 == 0) goto L114;
        int r19 = r50 | 6;
    L122:
        if ((r50 & 48) != 0) goto L132;
        if ((r51 & 2048) != 0) goto L129;
        if (r15.changedInstance(r45) == false) goto L129;
        int r21 = 32;
    L130:
        r19 = r19 | r21;
    L129:
        r21 = 16;
    L132:
        int r3 = r19;
        int r9 = r51 & 4096;
        if (r9 == 0) goto L135;
        int r10 = r3 | 384;
    L145:
        if ((r51 & 8192) == 0) goto L148;
        r10 = r10 | 3072;
    L154:
        boolean r18 = true;
        if ((r30 & 306783379) == 306783378) goto L157;
    L160:
        boolean r11 = true;
    L162:
        if (r15.shouldExecute(r11, r30 & 1) == false) goto L220;
        r15.startDefaults();
        ComposerKt.sourceInformation(r15, "161@8678L28,166@8902L57");
        if ((r49 & 1) != 0) goto L166;
    L175:
        if (r4 == 0) goto L177;
        Modifier r23 = (Modifier) Modifier.Companion;
    L178:
        if (r8 == 0) goto L180;
        PaddingValues r24 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L181:
        if (r16 == 0) goto L183;
        PageSize r110 = PageSize.Fill.INSTANCE;
    L184:
        if (r20 == 0) goto L186;
        int r26 = 0;
    L187:
        if (r22 == 0) goto L189;
        float r27 = Dp.constructor-impl(0);
    L190:
        if (r25 == 0) goto L193;
        r13 = Alignment.Companion.getCenterVertically();
    L193:
        if ((r51 & 128) == 0) goto L195;
        Composer r28 = r15;
        int r111 = r10;
        PagerState r29 = r34;
        TargetedFlingBehavior r31 = PagerDefaults.INSTANCE.flingBehavior(r29, null, null, null, 0.0f, r28, (r30 & 14) | 196608, 30);
        r30 = r30 & (-29360129);
        int r32 = 0;
        r14 = r31;
    L196:
        if (r12 != 0) goto L199;
        r18 = r42;
    L199:
        if (r2 == 0) goto L201;
        ?? r33 = r32;
    L202:
        if (r1 == 0) goto L204;
        Function1 r52 = null;
    L206:
        if ((r51 & 2048) == 0) goto L208;
        NestedScrollConnection r53 = PagerDefaults.INSTANCE.pageNestedScrollConnection(r29, Orientation.Horizontal, r28, (r30 & 14) | 432);
        r111 = r111 & (-113);
    L209:
        if (r9 == 0) goto L211;
        SnapPosition r112 = SnapPosition.Start.INSTANCE;
    L212:
        TargetedFlingBehavior r54 = r14;
        r10 = r111;
        PageSize r55 = r110;
        boolean r56 = r18;
        float r57 = r27;
        PaddingValues r58 = r24;
        int r113 = r30;
        ?? r59 = r33;
    L213:
        r28.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L216;
        ComposerKt.traceEventStart(1163833967, r113, r10, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:169)");
        r32 = 0;
    L216:
        int r114 = (r10 & 1022) | ((r10 << 3) & 57344);
        PagerState r60 = r29;
        r15 = r28;
        Alignment.Vertical r61 = r13;
        Modifier r62 = r23;
        int r63 = r26;
        m1380HorizontalPager8jOkeI(r60, r62, r58, r55, r63, r57, r61, r54, r56, r59, r52, r53, r112, OverscrollKt.rememberOverscrollEffect(r28, r32), r47, r15, r113 & 2147483646, r114, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L219;
        ComposerKt.traceEventEnd();
    L219:
        final SnapPosition r115 = r112;
        final NestedScrollConnection r116 = r53;
        final Function1 r117 = r52;
        final ?? r118 = r59;
        final boolean r64 = r56;
        final TargetedFlingBehavior r65 = r54;
        final Alignment.Vertical r66 = r61;
        r6 = r57;
        r5 = r63;
        final PageSize r67 = r55;
        final PaddingValues r68 = r58;
        final Modifier r69 = r62;
    L221:
        ScopeUpdateScope r70 = r15.endRestartGroup();
        if (r70 == null) goto L225;
        r70.updateScope(new PagerKt$$ExternalSyntheticLambda7(r34, r69, r68, r67, r5, r6, r66, r65, r64, r118, r117, r116, r115, r47, r49, r50, r51));
        return;
    L225:
        return;
    L211:
        r112 = r46;
        goto L212
    L208:
        r53 = r45;
        goto L209
    L204:
        r52 = r44;
        goto L206
    L201:
        r33 = r43;
        goto L202
    L195:
        r29 = r34;
        r32 = 0;
        r28 = r15;
        r111 = r10;
        goto L196
    L189:
        r27 = r6;
        goto L190
    L186:
        r26 = r5;
        goto L187
    L183:
        r110 = r37;
        goto L184
    L180:
        r24 = r36;
        goto L181
    L177:
        r23 = r7;
        goto L178
    L166:
        if (r15.getDefaultsInvalid() == true) goto L175;
        r15.skipToGroupEnd();
        if ((r51 & 128) == 0) goto L172;
        r30 = r30 & (-29360129);
    L172:
        if ((r51 & 2048) == 0) goto L174;
        r10 = r10 & (-113);
    L174:
        r29 = r34;
        r58 = r36;
        r56 = r42;
        r59 = r43;
        r52 = r44;
        r53 = r45;
        r112 = r46;
        r32 = 0;
        r26 = r5;
        r57 = r6;
        r23 = r7;
        r54 = r14;
        r28 = r15;
        r113 = r30;
        r55 = r37;
        goto L213
    L220:
        r15.skipToGroupEnd();
        r68 = r36;
        r67 = r37;
        r64 = r42;
        r118 = r43;
        r117 = r44;
        r116 = r45;
        r69 = r7;
        r66 = r13;
        r65 = r14;
        r115 = r46;
        goto L221
    L157:
        if ((r10 & 1171) != 1170) goto L160;
        r11 = false;
        goto L162
    L148:
        if ((r50 & 3072) != 0) goto L154;
        if (r15.changedInstance(r47) == false) goto L152;
        r17 = 2048;
    L152:
        r10 = r10 | r17;
        goto L154
    L135:
        int r119 = r3;
        if ((r50 & 384) != 0) goto L143;
        if (r15.changed(r46) == false) goto L140;
        int r210 = 256;
    L141:
        r119 = r119 | r210;
        goto L143
    L140:
        r210 = 128;
    L143:
        r10 = r119;
        goto L145
    L114:
        if ((r50 & 6) == 0) goto L116;
        r19 = r50;
        goto L122
    L116:
        if (r15.changedInstance(r44) == false) goto L118;
        int r120 = 4;
    L119:
        r19 = r50 | r120;
        goto L122
    L118:
        r120 = 2;
        goto L119
    L102:
        if ((r49 & 805306368) != 0) goto L109;
        if (r15.changed(r43) == false) goto L106;
        int r310 = 536870912;
    L107:
        r0 = r0 | r310;
        goto L109
    L106:
        r310 = 268435456;
    L109:
        r30 = r0;
        goto L110
    L92:
        if ((r49 & 100663296) != 0) goto L98;
        if (r15.changed(r42) == false) goto L96;
        int r211 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r0 = r0 | r211;
        goto L98
    L96:
        r211 = 33554432;
        goto L97
    L80:
        if ((r51 & 128) != 0) goto L84;
        r14 = r41;
        if (r15.changed(r14) == false) goto L85;
        int r212 = 8388608;
    L86:
        r0 = r0 | r212;
    L85:
        r212 = 4194304;
        goto L86
    L84:
        r14 = r41;
        goto L85
    L70:
        r13 = r40;
        if ((r49 & 1572864) != 0) goto L78;
        if (r15.changed(r13) == false) goto L75;
        int r213 = 1048576;
    L76:
        r0 = r0 | r213;
        goto L78
    L75:
        r213 = 524288;
        goto L76
    L60:
        r6 = r39;
        if ((r49 & 196608) != 0) goto L67;
        if (r15.changed(r6) == false) goto L65;
        int r214 = 131072;
    L66:
        r0 = r0 | r214;
        goto L67
    L65:
        r214 = 65536;
        goto L66
    L50:
        if ((r49 & 24576) != 0) goto L56;
        r5 = r38;
        if (r15.changed(r5) == false) goto L54;
        int r215 = 16384;
    L55:
        r0 = r0 | r215;
        goto L57
    L54:
        r215 = 8192;
        goto L55
    L39:
        if ((r49 & 3072) != 0) goto L46;
        if (r15.changed(r37) == false) goto L43;
        int r216 = 2048;
    L44:
        r0 = r0 | r216;
        goto L46
    L43:
        r216 = 1024;
        goto L44
    L28:
        if ((r49 & 384) != 0) goto L35;
        if (r15.changed(r36) == false) goto L32;
        int r121 = 256;
    L33:
        r0 = r0 | r121;
        goto L35
    L32:
        r121 = 128;
        goto L33
    L17:
        if ((r49 & 48) != 0) goto L23;
        r7 = r35;
        if (r15.changed(r7) == false) goto L21;
        int r71 = 32;
    L22:
        r0 = r0 | r71;
        goto L24
    L21:
        r71 = 16;
        goto L22
    L6:
        if ((r49 & 6) == 0) goto L8;
        r0 = r49;
        goto L13
    L8:
        if (r15.changed(r34) == false) goto L10;
        int r72 = 4;
    L11:
        r0 = r72 | r49;
        goto L13
    L10:
        r72 = 2;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: VerticalPager--8jOkeI, reason: not valid java name */
    public static final void m1382VerticalPager8jOkeI(final PagerState r36, Modifier r37, PaddingValues r38, PageSize r39, int r40, float r41, Alignment.Horizontal r42, TargetedFlingBehavior r43, boolean r44, boolean r45, Function1<? super Integer, ? extends Object> r46, NestedScrollConnection r47, SnapPosition r48, OverscrollEffect r49, final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> r50, Composer r51, final int r52, final int r53, final int r54) {
        Composer r6 = r51.startRestartGroup(-1590376023);
        ComposerKt.sourceInformation(r6, "C(VerticalPager)N(state,modifier,contentPadding,pageSize,beyondViewportPageCount,pageSpacing:c#ui.unit.Dp,horizontalAlignment,flingBehavior,userScrollEnabled,reverseLayout,key,pageNestedScrollConnection,snapPosition,overscrollEffect,pageContent)260@14397L705:Pager.kt#g6yjnt");
        if ((r54 & 1) == 0) goto L6;
        int r0 = r52 | 6;
    L13:
        int r4 = r54 & 2;
        if (r4 == 0) goto L17;
        r0 = r0 | 48;
    L23:
        Modifier r8 = r37;
    L24:
        int r13 = r54 & 4;
        if (r13 == 0) goto L28;
        r0 = r0 | 384;
    L35:
        int r16 = r54 & 8;
        int r17 = 1024;
        if (r16 == 0) goto L39;
        r0 = r0 | 3072;
    L46:
        int r20 = r54 & 16;
        int r21 = 16384;
        if (r20 == 0) goto L50;
        r0 = r0 | 24576;
    L56:
        final int r5 = r40;
    L57:
        int r24 = r54 & 32;
        if (r24 == 0) goto L60;
        r0 = r0 | 196608;
        float r7 = r41;
    L67:
        int r27 = r54 & 64;
        if (r27 == 0) goto L70;
        r0 = r0 | 1572864;
        Alignment.Horizontal r14 = r42;
    L78:
        if ((r52 & 12582912) == 0) goto L80;
        TargetedFlingBehavior r15 = r43;
    L88:
        int r12 = r54 & 256;
        if (r12 == 0) goto L92;
        r0 = r0 | 100663296;
    L98:
        int r2 = r54 & 512;
        if (r2 == 0) goto L102;
        int r32 = r0 | 805306368;
        r2 = r2;
    L110:
        int r1 = r54 & 1024;
        if (r1 == 0) goto L114;
        int r19 = r53 | 6;
    L122:
        if ((r53 & 48) != 0) goto L132;
        if ((r54 & 2048) != 0) goto L129;
        if (r6.changedInstance(r47) == false) goto L129;
        int r23 = 32;
    L130:
        r19 = r19 | r23;
    L129:
        r23 = 16;
    L132:
        int r3 = r19;
        int r9 = r54 & 4096;
        if (r9 == 0) goto L135;
        int r110 = r3 | 384;
    L144:
        if ((r53 & 3072) != 0) goto L153;
        if ((r54 & 8192) != 0) goto L151;
        if (r6.changed(r49) == false) goto L151;
        r17 = 2048;
    L151:
        r110 = r110 | r17;
    L153:
        int r10 = r110;
        if ((r54 & 16384) == 0) goto L157;
        r10 = r10 | 24576;
    L164:
        boolean r18 = true;
        if ((r32 & 306783379) == 306783378) goto L167;
    L170:
        boolean r11 = true;
    L172:
        if (r6.shouldExecute(r11, r32 & 1) == false) goto L236;
        r6.startDefaults();
        ComposerKt.sourceInformation(r6, "250@13924L28,255@14148L55,257@14300L26");
        if ((r52 & 1) != 0) goto L176;
    L188:
        if (r4 == 0) goto L190;
        Modifier r111 = (Modifier) Modifier.Companion;
    L191:
        if (r13 == 0) goto L193;
        PaddingValues r112 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L194:
        if (r16 == 0) goto L196;
        PageSize r113 = PageSize.Fill.INSTANCE;
    L197:
        if (r20 == 0) goto L199;
        int r22 = 0;
    L200:
        if (r24 == 0) goto L202;
        float r25 = Dp.constructor-impl(0);
    L203:
        if (r27 == 0) goto L206;
        r14 = Alignment.Companion.getCenterHorizontally();
    L206:
        if ((r54 & 128) == 0) goto L208;
        int r114 = r10;
        PagerState r26 = r36;
        TargetedFlingBehavior r28 = PagerDefaults.INSTANCE.flingBehavior(r26, null, null, null, 0.0f, r6, (r32 & 14) | 196608, 30);
        r32 = r32 & (-29360129);
        int r29 = 0;
        r15 = r28;
    L209:
        if (r12 != 0) goto L212;
        r18 = r44;
    L212:
        if (r2 == 0) goto L214;
        ?? r30 = r29;
    L215:
        if (r1 == 0) goto L217;
        Function1<? super Integer, ? extends Object> r31 = null;
    L219:
        if ((r54 & 2048) == 0) goto L221;
        NestedScrollConnection r33 = PagerDefaults.INSTANCE.pageNestedScrollConnection(r26, Orientation.Vertical, r6, (r32 & 14) | 432);
        int r34 = r114 & (-113);
    L222:
        if (r9 == 0) goto L224;
        SnapPosition.Start r35 = SnapPosition.Start.INSTANCE;
    L226:
        if ((r54 & 8192) == 0) goto L228;
        SnapPosition r55 = r35;
        OverscrollEffect r56 = OverscrollKt.rememberOverscrollEffect(r6, r29);
        int r57 = r34 & (-7169);
        TargetedFlingBehavior r58 = r15;
        SnapPosition r115 = r55;
        Function1<? super Integer, ? extends Object> r116 = r31;
        NestedScrollConnection r117 = r33;
        PaddingValues r59 = r112;
        Alignment.Horizontal r118 = r14;
        PageSize r119 = r113;
        boolean r60 = r18;
        int r61 = r22;
        float r62 = r25;
        int r120 = r32;
        ?? r63 = r30;
        Modifier r64 = r111;
    L229:
        r6.endDefaults();
        Modifier r310 = r64;
        if (ComposerKt.isTraceInProgress() == false) goto L232;
        ComposerKt.traceEventStart(-1590376023, r120, r57, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:259)");
    L232:
        int r65 = r57;
        int r121 = r120 >> 6;
        int r66 = ((((((((r120 >> 3) & 14) | 24576) | ((r120 << 3) & 112)) | (r120 & 896)) | ((r120 >> 18) & 7168)) | (r121 & 458752)) | (r121 & 3670016)) | ((r65 << 12) & 29360128);
        int r122 = r120 << 12;
        int r123 = (r66 | (r122 & 234881024)) | (r122 & 1879048192);
        int r67 = r120 >> 9;
        int r68 = r65 << 6;
        PaddingValues r410 = r59;
        LazyLayoutPagerKt.m1372PagereLwUrMk(r310, r36, r410, r63, Orientation.Vertical, r58, r60, r56, r61, r62, r119, r117, r116, r118, Alignment.Companion.getCenterVertically(), r115, r50, r6, r123, (((r67 & 7168) | ((r68 & 896) | (((r67 & 14) | 24576) | (r65 & 112)))) | ((r65 << 9) & 458752)) | (r68 & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L235;
        ComposerKt.traceEventEnd();
    L235:
        int r69 = r61;
        final TargetedFlingBehavior r70 = r58;
        r5 = r69;
        float r71 = r62;
        final boolean r72 = r60;
        final float r73 = r71;
        Function1<? super Integer, ? extends Object> r74 = r116;
        final NestedScrollConnection r124 = r117;
        final Function1<? super Integer, ? extends Object> r125 = r74;
        final OverscrollEffect r126 = r56;
        final PageSize r75 = r119;
        final Alignment.Horizontal r76 = r118;
        final SnapPosition r127 = r115;
        final ?? r128 = r63;
        final PaddingValues r77 = r410;
        final Modifier r78 = r310;
    L237:
        ScopeUpdateScope r79 = r6.endRestartGroup();
        if (r79 == null) goto L241;
        r79.updateScope(new PagerKt$$ExternalSyntheticLambda6(r36, r78, r77, r75, r5, r73, r76, r70, r72, r128, r125, r124, r127, r126, r50, r52, r53, r54));
        return;
    L241:
        return;
    L228:
        r116 = r31;
        r117 = r33;
        r57 = r34;
        r59 = r112;
        r118 = r14;
        r58 = r15;
        r119 = r113;
        r60 = r18;
        r61 = r22;
        r62 = r25;
        r120 = r32;
        r63 = r30;
        r115 = r35;
        r64 = r111;
        r56 = r49;
        goto L229
    L224:
        r35 = r48;
        goto L226
    L221:
        r33 = r47;
        r34 = r114;
        goto L222
    L217:
        r31 = r46;
        goto L219
    L214:
        r30 = r45;
        goto L215
    L208:
        r26 = r36;
        r29 = 0;
        r114 = r10;
        goto L209
    L202:
        r25 = r7;
        goto L203
    L199:
        r22 = r5;
        goto L200
    L196:
        r113 = r39;
        goto L197
    L193:
        r112 = r38;
        goto L194
    L190:
        r111 = r8;
        goto L191
    L176:
        if (r6.getDefaultsInvalid() == true) goto L188;
        r6.skipToGroupEnd();
        if ((r54 & 128) == 0) goto L182;
        r32 = r32 & (-29360129);
    L182:
        if ((r54 & 2048) == 0) goto L185;
        r10 = r10 & (-113);
    L185:
        if ((r54 & 8192) == 0) goto L187;
        r10 = r10 & (-7169);
    L187:
        r59 = r38;
        r119 = r39;
        r63 = r45;
        r116 = r46;
        r117 = r47;
        r57 = r10;
        r62 = r7;
        r64 = r8;
        r118 = r14;
        r120 = r32;
        r60 = r44;
        r56 = r49;
        r61 = r5;
        r58 = r15;
        r115 = r48;
        goto L229
    L236:
        r6 = r6;
        r6.skipToGroupEnd();
        r77 = r38;
        r75 = r39;
        r72 = r44;
        r128 = r45;
        r125 = r46;
        r124 = r47;
        r127 = r48;
        r73 = r7;
        r78 = r8;
        r76 = r14;
        r70 = r15;
        r126 = r49;
        goto L237
    L167:
        if ((r10 & 9363) != 9362) goto L170;
        r11 = false;
        goto L172
    L157:
        if ((r53 & 24576) != 0) goto L164;
        if (r6.changedInstance(r50) == true) goto L162;
        r21 = 8192;
    L162:
        r10 = r10 | r21;
        goto L164
    L135:
        r110 = r3;
        if ((r53 & 384) != 0) goto L144;
        if (r6.changed(r48) == false) goto L140;
        int r210 = 256;
    L141:
        r110 = r110 | r210;
        goto L144
    L140:
        r210 = 128;
        goto L141
    L114:
        if ((r53 & 6) == 0) goto L116;
        r19 = r53;
        goto L122
    L116:
        if (r6.changedInstance(r46) == false) goto L118;
        int r129 = 4;
    L119:
        r19 = r53 | r129;
        goto L122
    L118:
        r129 = 2;
        goto L119
    L102:
        if ((r52 & 805306368) != 0) goto L109;
        if (r6.changed(r45) == false) goto L106;
        int r311 = 536870912;
    L107:
        r0 = r0 | r311;
        goto L109
    L106:
        r311 = 268435456;
    L109:
        r32 = r0;
        goto L110
    L92:
        if ((r52 & 100663296) != 0) goto L98;
        if (r6.changed(r44) == false) goto L96;
        int r312 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r0 = r0 | r312;
        goto L98
    L96:
        r312 = 33554432;
        goto L97
    L80:
        if ((r54 & 128) != 0) goto L84;
        r15 = r43;
        if (r6.changed(r15) == false) goto L85;
        int r313 = 8388608;
    L86:
        r0 = r0 | r313;
    L85:
        r313 = 4194304;
        goto L86
    L84:
        r15 = r43;
        goto L85
    L70:
        r14 = r42;
        if ((r52 & 1572864) != 0) goto L78;
        if (r6.changed(r14) == false) goto L75;
        int r211 = 1048576;
    L76:
        r0 = r0 | r211;
        goto L78
    L75:
        r211 = 524288;
        goto L76
    L60:
        r7 = r41;
        if ((r52 & 196608) != 0) goto L67;
        if (r6.changed(r7) == false) goto L65;
        int r212 = 131072;
    L66:
        r0 = r0 | r212;
        goto L67
    L65:
        r212 = 65536;
        goto L66
    L50:
        if ((r52 & 24576) != 0) goto L56;
        r5 = r40;
        if (r6.changed(r5) == false) goto L54;
        int r213 = 16384;
    L55:
        r0 = r0 | r213;
        goto L57
    L54:
        r213 = 8192;
        goto L55
    L39:
        if ((r52 & 3072) != 0) goto L46;
        if (r6.changed(r39) == false) goto L43;
        int r214 = 2048;
    L44:
        r0 = r0 | r214;
        goto L46
    L43:
        r214 = 1024;
        goto L44
    L28:
        if ((r52 & 384) != 0) goto L35;
        if (r6.changed(r38) == false) goto L32;
        int r130 = 256;
    L33:
        r0 = r0 | r130;
        goto L35
    L32:
        r130 = 128;
        goto L33
    L17:
        if ((r52 & 48) != 0) goto L23;
        r8 = r37;
        if (r6.changed(r8) == false) goto L21;
        int r131 = 32;
    L22:
        r0 = r0 | r131;
        goto L24
    L21:
        r131 = 16;
        goto L22
    L6:
        if ((r52 & 6) == 0) goto L8;
        r0 = r52;
        goto L13
    L8:
        if (r6.changed(r36) == false) goto L10;
        int r80 = 4;
    L11:
        r0 = r80 | r52;
        goto L13
    L10:
        r80 = 2;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    /* JADX INFO: renamed from: VerticalPager-oI3XNZo, reason: not valid java name */
    public static final /* synthetic */ void m1383VerticalPageroI3XNZo(final PagerState r34, Modifier r35, PaddingValues r36, PageSize r37, int r38, float r39, Alignment.Horizontal r40, TargetedFlingBehavior r41, boolean r42, boolean r43, Function1 r44, NestedScrollConnection r45, SnapPosition r46, final Function4 r47, Composer r48, final int r49, final int r50, final int r51) {
        Composer r15 = r48.startRestartGroup(-1474550033);
        ComposerKt.sourceInformation(r15, "C(VerticalPager)N(state,modifier,contentPadding,pageSize,beyondViewportPageCount,pageSpacing:c#ui.unit.Dp,horizontalAlignment,flingBehavior,userScrollEnabled,reverseLayout,key,pageNestedScrollConnection,snapPosition,pageContent)314@16567L26,300@16012L623:Pager.kt#g6yjnt");
        if ((r51 & 1) == 0) goto L6;
        int r0 = r49 | 6;
    L13:
        int r4 = r51 & 2;
        if (r4 == 0) goto L17;
        r0 = r0 | 48;
    L23:
        Modifier r7 = r35;
    L24:
        int r8 = r51 & 4;
        if (r8 == 0) goto L28;
        r0 = r0 | 384;
    L35:
        int r16 = r51 & 8;
        int r17 = 1024;
        if (r16 == 0) goto L39;
        r0 = r0 | 3072;
    L46:
        int r20 = r51 & 16;
        if (r20 == 0) goto L50;
        r0 = r0 | 24576;
    L56:
        final int r5 = r38;
    L57:
        int r22 = r51 & 32;
        if (r22 == 0) goto L60;
        r0 = r0 | 196608;
        final float r6 = r39;
    L67:
        int r25 = r51 & 64;
        if (r25 == 0) goto L70;
        r0 = r0 | 1572864;
        Alignment.Horizontal r13 = r40;
    L78:
        if ((r49 & 12582912) == 0) goto L80;
        TargetedFlingBehavior r14 = r41;
    L88:
        int r12 = r51 & 256;
        if (r12 == 0) goto L92;
        r0 = r0 | 100663296;
    L98:
        int r2 = r51 & 512;
        if (r2 == 0) goto L102;
        int r30 = r0 | 805306368;
        r2 = r2;
    L110:
        int r1 = r51 & 1024;
        if (r1 == 0) goto L114;
        int r19 = r50 | 6;
    L122:
        if ((r50 & 48) != 0) goto L132;
        if ((r51 & 2048) != 0) goto L129;
        if (r15.changedInstance(r45) == false) goto L129;
        int r21 = 32;
    L130:
        r19 = r19 | r21;
    L129:
        r21 = 16;
    L132:
        int r3 = r19;
        int r9 = r51 & 4096;
        if (r9 == 0) goto L135;
        int r10 = r3 | 384;
    L145:
        if ((r51 & 8192) == 0) goto L148;
        r10 = r10 | 3072;
    L154:
        boolean r18 = true;
        if ((r30 & 306783379) == 306783378) goto L157;
    L160:
        boolean r11 = true;
    L162:
        if (r15.shouldExecute(r11, r30 & 1) == false) goto L220;
        r15.startDefaults();
        ComposerKt.sourceInformation(r15, "291@15609L28,296@15833L55");
        if ((r49 & 1) != 0) goto L166;
    L175:
        if (r4 == 0) goto L177;
        Modifier r23 = (Modifier) Modifier.Companion;
    L178:
        if (r8 == 0) goto L180;
        PaddingValues r24 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L181:
        if (r16 == 0) goto L183;
        PageSize r110 = PageSize.Fill.INSTANCE;
    L184:
        if (r20 == 0) goto L186;
        int r26 = 0;
    L187:
        if (r22 == 0) goto L189;
        float r27 = Dp.constructor-impl(0);
    L190:
        if (r25 == 0) goto L193;
        r13 = Alignment.Companion.getCenterHorizontally();
    L193:
        if ((r51 & 128) == 0) goto L195;
        Composer r28 = r15;
        int r111 = r10;
        PagerState r29 = r34;
        TargetedFlingBehavior r31 = PagerDefaults.INSTANCE.flingBehavior(r29, null, null, null, 0.0f, r28, (r30 & 14) | 196608, 30);
        r30 = r30 & (-29360129);
        int r32 = 0;
        r14 = r31;
    L196:
        if (r12 != 0) goto L199;
        r18 = r42;
    L199:
        if (r2 == 0) goto L201;
        ?? r33 = r32;
    L202:
        if (r1 == 0) goto L204;
        Function1 r52 = null;
    L206:
        if ((r51 & 2048) == 0) goto L208;
        NestedScrollConnection r53 = PagerDefaults.INSTANCE.pageNestedScrollConnection(r29, Orientation.Vertical, r28, (r30 & 14) | 432);
        r111 = r111 & (-113);
    L209:
        if (r9 == 0) goto L211;
        SnapPosition r112 = SnapPosition.Start.INSTANCE;
    L212:
        TargetedFlingBehavior r54 = r14;
        r10 = r111;
        PageSize r55 = r110;
        boolean r56 = r18;
        float r57 = r27;
        PaddingValues r58 = r24;
        int r113 = r30;
        ?? r59 = r33;
    L213:
        r28.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L216;
        ComposerKt.traceEventStart(-1474550033, r113, r10, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:299)");
        r32 = 0;
    L216:
        int r114 = (r10 & 1022) | ((r10 << 3) & 57344);
        PagerState r60 = r29;
        r15 = r28;
        Alignment.Horizontal r61 = r13;
        Modifier r62 = r23;
        int r63 = r26;
        m1382VerticalPager8jOkeI(r60, r62, r58, r55, r63, r57, r61, r54, r56, r59, r52, r53, r112, OverscrollKt.rememberOverscrollEffect(r28, r32), r47, r15, r113 & 2147483646, r114, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L219;
        ComposerKt.traceEventEnd();
    L219:
        final SnapPosition r115 = r112;
        final NestedScrollConnection r116 = r53;
        final Function1 r117 = r52;
        final ?? r118 = r59;
        final boolean r64 = r56;
        final TargetedFlingBehavior r65 = r54;
        final Alignment.Horizontal r66 = r61;
        r6 = r57;
        r5 = r63;
        final PageSize r67 = r55;
        final PaddingValues r68 = r58;
        final Modifier r69 = r62;
    L221:
        ScopeUpdateScope r70 = r15.endRestartGroup();
        if (r70 == null) goto L225;
        r70.updateScope(new PagerKt$$ExternalSyntheticLambda1(r34, r69, r68, r67, r5, r6, r66, r65, r64, r118, r117, r116, r115, r47, r49, r50, r51));
        return;
    L225:
        return;
    L211:
        r112 = r46;
        goto L212
    L208:
        r53 = r45;
        goto L209
    L204:
        r52 = r44;
        goto L206
    L201:
        r33 = r43;
        goto L202
    L195:
        r29 = r34;
        r32 = 0;
        r28 = r15;
        r111 = r10;
        goto L196
    L189:
        r27 = r6;
        goto L190
    L186:
        r26 = r5;
        goto L187
    L183:
        r110 = r37;
        goto L184
    L180:
        r24 = r36;
        goto L181
    L177:
        r23 = r7;
        goto L178
    L166:
        if (r15.getDefaultsInvalid() == true) goto L175;
        r15.skipToGroupEnd();
        if ((r51 & 128) == 0) goto L172;
        r30 = r30 & (-29360129);
    L172:
        if ((r51 & 2048) == 0) goto L174;
        r10 = r10 & (-113);
    L174:
        r29 = r34;
        r58 = r36;
        r56 = r42;
        r59 = r43;
        r52 = r44;
        r53 = r45;
        r112 = r46;
        r32 = 0;
        r26 = r5;
        r57 = r6;
        r23 = r7;
        r54 = r14;
        r28 = r15;
        r113 = r30;
        r55 = r37;
        goto L213
    L220:
        r15.skipToGroupEnd();
        r68 = r36;
        r67 = r37;
        r64 = r42;
        r118 = r43;
        r117 = r44;
        r116 = r45;
        r69 = r7;
        r66 = r13;
        r65 = r14;
        r115 = r46;
        goto L221
    L157:
        if ((r10 & 1171) != 1170) goto L160;
        r11 = false;
        goto L162
    L148:
        if ((r50 & 3072) != 0) goto L154;
        if (r15.changedInstance(r47) == false) goto L152;
        r17 = 2048;
    L152:
        r10 = r10 | r17;
        goto L154
    L135:
        int r119 = r3;
        if ((r50 & 384) != 0) goto L143;
        if (r15.changed(r46) == false) goto L140;
        int r210 = 256;
    L141:
        r119 = r119 | r210;
        goto L143
    L140:
        r210 = 128;
    L143:
        r10 = r119;
        goto L145
    L114:
        if ((r50 & 6) == 0) goto L116;
        r19 = r50;
        goto L122
    L116:
        if (r15.changedInstance(r44) == false) goto L118;
        int r120 = 4;
    L119:
        r19 = r50 | r120;
        goto L122
    L118:
        r120 = 2;
        goto L119
    L102:
        if ((r49 & 805306368) != 0) goto L109;
        if (r15.changed(r43) == false) goto L106;
        int r310 = 536870912;
    L107:
        r0 = r0 | r310;
        goto L109
    L106:
        r310 = 268435456;
    L109:
        r30 = r0;
        goto L110
    L92:
        if ((r49 & 100663296) != 0) goto L98;
        if (r15.changed(r42) == false) goto L96;
        int r211 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r0 = r0 | r211;
        goto L98
    L96:
        r211 = 33554432;
        goto L97
    L80:
        if ((r51 & 128) != 0) goto L84;
        r14 = r41;
        if (r15.changed(r14) == false) goto L85;
        int r212 = 8388608;
    L86:
        r0 = r0 | r212;
    L85:
        r212 = 4194304;
        goto L86
    L84:
        r14 = r41;
        goto L85
    L70:
        r13 = r40;
        if ((r49 & 1572864) != 0) goto L78;
        if (r15.changed(r13) == false) goto L75;
        int r213 = 1048576;
    L76:
        r0 = r0 | r213;
        goto L78
    L75:
        r213 = 524288;
        goto L76
    L60:
        r6 = r39;
        if ((r49 & 196608) != 0) goto L67;
        if (r15.changed(r6) == false) goto L65;
        int r214 = 131072;
    L66:
        r0 = r0 | r214;
        goto L67
    L65:
        r214 = 65536;
        goto L66
    L50:
        if ((r49 & 24576) != 0) goto L56;
        r5 = r38;
        if (r15.changed(r5) == false) goto L54;
        int r215 = 16384;
    L55:
        r0 = r0 | r215;
        goto L57
    L54:
        r215 = 8192;
        goto L55
    L39:
        if ((r49 & 3072) != 0) goto L46;
        if (r15.changed(r37) == false) goto L43;
        int r216 = 2048;
    L44:
        r0 = r0 | r216;
        goto L46
    L43:
        r216 = 1024;
        goto L44
    L28:
        if ((r49 & 384) != 0) goto L35;
        if (r15.changed(r36) == false) goto L32;
        int r121 = 256;
    L33:
        r0 = r0 | r121;
        goto L35
    L32:
        r121 = 128;
        goto L33
    L17:
        if ((r49 & 48) != 0) goto L23;
        r7 = r35;
        if (r15.changed(r7) == false) goto L21;
        int r71 = 32;
    L22:
        r0 = r0 | r71;
        goto L24
    L21:
        r71 = 16;
        goto L22
    L6:
        if ((r49 & 6) == 0) goto L8;
        r0 = r49;
        goto L13
    L8:
        if (r15.changed(r34) == false) goto L10;
        int r72 = 4;
    L11:
        r0 = r72 | r49;
        goto L13
    L10:
        r72 = 2;
        goto L11
    }

    public static final int currentPageOffset(SnapPosition r7, int r8, int r9, int r10, int r11, int r12, int r13, float r14, int r15) {
        return MathKt.roundToInt(r7.position(r8, r9, r11, r12, r13, r15) - (r14 * (r9 + r10)));
    }

    private static final boolean pagerSemantics$performForwardPaging(PagerState r8, CoroutineScope r9) {
        if (r8.getCanScrollForward() == false) goto L6;
        BuildersKt.launch$default(r9, null, null, new PagerKt$pagerSemantics$performForwardPaging$1(r8, null), 3, null);
        return true;
    L6:
        return false;
    }

    private static final boolean pagerSemantics$performBackwardPaging(PagerState r8, CoroutineScope r9) {
        if (r8.getCanScrollBackward() == false) goto L6;
        BuildersKt.launch$default(r9, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1(r8, null), 3, null);
        return true;
    L6:
        return false;
    }

    public static final Modifier pagerSemantics(Modifier r1, final PagerState r2, final boolean r3, final CoroutineScope r4, boolean r5) {
        if (r5 == false) goto L6;
        return r1.then(SemanticsModifierKt.semantics$default(Modifier.Companion, false, new PagerKt$$ExternalSyntheticLambda0(r3, r2, r4), 1, null));
    L6:
        return r1.then(Modifier.Companion);
    }

    private static final Unit pagerSemantics$lambda$8(boolean r2, final PagerState r3, final CoroutineScope r4, SemanticsPropertyReceiver r5) {
        if (r2 == false) goto L5;
        SemanticsPropertiesKt.pageUp$default(r5, null, new PagerKt$$ExternalSyntheticLambda2(r3, r4), 1, null);
        SemanticsPropertiesKt.pageDown$default(r5, null, new PagerKt$$ExternalSyntheticLambda3(r3, r4), 1, null);
    L7:
        return Unit.INSTANCE;
    L5:
        SemanticsPropertiesKt.pageLeft$default(r5, null, new PagerKt$$ExternalSyntheticLambda4(r3, r4), 1, null);
        SemanticsPropertiesKt.pageRight$default(r5, null, new PagerKt$$ExternalSyntheticLambda5(r3, r4), 1, null);
        goto L7
    }

    private static final boolean pagerSemantics$lambda$8$lambda$4(PagerState r0, CoroutineScope r1) {
        return pagerSemantics$performBackwardPaging(r0, r1);
    }

    private static final boolean pagerSemantics$lambda$8$lambda$5(PagerState r0, CoroutineScope r1) {
        return pagerSemantics$performForwardPaging(r0, r1);
    }

    private static final boolean pagerSemantics$lambda$8$lambda$6(PagerState r0, CoroutineScope r1) {
        return pagerSemantics$performBackwardPaging(r0, r1);
    }

    private static final boolean pagerSemantics$lambda$8$lambda$7(PagerState r0, CoroutineScope r1) {
        return pagerSemantics$performForwardPaging(r0, r1);
    }
}
