package androidx.compose.foundation.lazy.grid;

import android.os.Trace;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollingContainerKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.CacheWindowLogic;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.foundation.lazy.layout.StickyItemsPlacement;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyGrid.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0088\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0019H\u0001¢\u0006\u0002\u0010\u001a\u001aq\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0002\u0010&\u001a*\u0010'\u001a\u00020\u0001*\u00020(2\u0006\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010.\u001a\u00020/H\u0002¨\u00060"}, d2 = {"LazyGrid", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "slots", "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "isVertical", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "rememberLazyGridMeasurePolicy", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasurePolicy;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "stickyItemsScrollBehavior", "Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasurePolicy;", "keepAroundItems", "Landroidx/compose/foundation/lazy/layout/CacheWindowLogic;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "visibleItemsList", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyGridKt {
    /* JADX INFO: renamed from: $r8$lambda$fYRAlaNJ91jQy-dg3UmHP5ZefhM, reason: not valid java name */
    public static /* synthetic */ Unit m1209$r8$lambda$fYRAlaNJ91jQydg3UmHP5ZefhM(Modifier r0, LazyGridState r1, LazyGridSlotsProvider r2, PaddingValues r3, boolean r4, boolean r5, FlingBehavior r6, boolean r7, OverscrollEffect r8, Arrangement.Vertical r9, Arrangement.Horizontal r10, Function1 r11, int r12, int r13, int r14, Composer r15, int r16) {
        return LazyGrid$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    }

    private static final Unit LazyGrid$lambda$0(Modifier r17, LazyGridState r18, LazyGridSlotsProvider r19, PaddingValues r20, boolean r21, boolean r22, FlingBehavior r23, boolean r24, OverscrollEffect r25, Arrangement.Vertical r26, Arrangement.Horizontal r27, Function1 r28, int r29, int r30, int r31, Composer r32, int r33) {
        LazyGrid(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r32, RecomposeScopeImplKt.updateChangedFlags(r29 | 1), RecomposeScopeImplKt.updateChangedFlags(r30), r31);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$keepAroundItems(CacheWindowLogic r0, Orientation r1, List r2, LazyGridMeasuredLineProvider r3) {
        keepAroundItems(r0, r1, r2, r3);
    }

    public static final void LazyGrid(Modifier r23, final LazyGridState r24, final LazyGridSlotsProvider r25, PaddingValues r26, boolean r27, final boolean r28, FlingBehavior r29, final boolean r30, final OverscrollEffect r31, final Arrangement.Vertical r32, final Arrangement.Horizontal r33, final Function1<? super LazyGridScope, Unit> r34, Composer r35, final int r36, final int r37, final int r38) {
        Composer r6 = r35.startRestartGroup(708740370);
        ComposerKt.sourceInformation(r6, "C(LazyGrid)N(modifier,state,slots,contentPadding,reverseLayout,isVertical,flingBehavior,userScrollEnabled,overscrollEffect,verticalArrangement,horizontalArrangement,content)84@4019L50,86@4095L51,88@4173L24,89@4245L7,90@4314L7,93@4355L404,126@5425L302,121@5256L1176:LazyGrid.kt#7791vq");
        int r7 = r38 & 1;
        if (r7 == 0) goto L6;
        int r11 = r36 | 6;
        Modifier r10 = r23;
    L13:
        int r16 = 16;
        if ((r38 & 2) == 0) goto L17;
        r11 = r11 | 48;
    L24:
        if ((r38 & 4) == 0) goto L27;
        r11 = r11 | 384;
    L36:
        int r12 = r38 & 8;
        if (r12 == 0) goto L40;
        r11 = r11 | 3072;
    L46:
        PaddingValues r8 = r26;
    L47:
        int r17 = r38 & 16;
        if (r17 == 0) goto L51;
        r11 = r11 | 24576;
    L57:
        boolean r9 = r27;
    L59:
        if ((r38 & 32) == 0) goto L62;
        r11 = r11 | 196608;
    L69:
        if ((r36 & 1572864) != 0) goto L77;
        FlingBehavior r13 = r29;
        if ((r38 & 64) == 0) goto L73;
    L75:
        int r20 = 524288;
    L76:
        r11 = r11 | r20;
    L79:
        if ((r38 & 128) == 0) goto L82;
        r11 = r11 | 12582912;
    L89:
        if ((r38 & 256) == 0) goto L92;
        r11 = r11 | 100663296;
    L100:
        if ((r38 & 512) == 0) goto L103;
        r11 = r11 | 805306368;
    L111:
        if ((r38 & 1024) == 0) goto L114;
        int r18 = r37 | 6;
    L122:
        if ((r38 & 2048) == 0) goto L125;
        r18 = r18 | 48;
    L130:
        int r0 = r18;
        boolean r4 = false;
        if ((r11 & 306783379) == 306783378) goto L133;
    L136:
        boolean r2 = true;
    L138:
        if (r6.shouldExecute(r2, r11 & 1) == false) goto L183;
        r6.startDefaults();
        ComposerKt.sourceInformation(r6, "72@3487L15");
        if ((r36 & 1) != 0) goto L142;
    L149:
        if (r7 == 0) goto L151;
        Modifier r3 = (Modifier) Modifier.Companion;
    L152:
        if (r12 == 0) goto L154;
        PaddingValues r5 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L155:
        if (r17 != 0) goto L159;
        r4 = r9;
    L159:
        if ((r38 & 64) != 0) goto L160;
    L148:
        int r14 = r11;
        FlingBehavior r19 = r13;
    L161:
        r6.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L164;
        ComposerKt.traceEventStart(708740370, r14, r0, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
    L164:
        int r15 = (r14 >> 3) & 14;
        Function0<LazyGridItemProvider> r21 = LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(r24, r34, r6, (r0 & 112) | r15);
        int r110 = r14 >> 9;
        LazyLayoutSemanticState r111 = LazySemanticsKt.rememberLazyGridSemanticState(r24, r4, r6, (r110 & 112) | r15);
        ComposerKt.sourceInformationMarkerStart(r6, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r6, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r112 = r6.rememberedValue();
        if (r112 != Composer.Companion.getEmpty()) goto L167;
        r112 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r6);
        r6.updateRememberedValue(r112);
    L167:
        CoroutineScope r113 = (CoroutineScope) r112;
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        CompositionLocal r114 = CompositionLocalsKt.getLocalGraphicsContext();
        ComposerKt.sourceInformationMarkerStart(r6, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r115 = r6.consume(r114);
        ComposerKt.sourceInformationMarkerEnd(r6);
        GraphicsContext r116 = (GraphicsContext) r115;
        CompositionLocal r117 = CompositionLocalsKt.getLocalScrollCaptureInProgress();
        ComposerKt.sourceInformationMarkerStart(r6, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r1 = r6.consume(r117);
        ComposerKt.sourceInformationMarkerEnd(r6);
        if (((Boolean) r1).booleanValue() == true) goto L170;
        StickyItemsPlacement r22 = StickyItemsPlacement.Companion.getStickToTopPlacement();
    L171:
        Modifier r118 = r3;
        int r119 = r14;
        LazyLayoutMeasurePolicy r120 = rememberLazyGridMeasurePolicy(r21, r24, r25, r5, r4, r28, r33, r32, r113, r116, r22, r6, ((524272 & r14) | ((r0 << 18) & 3670016)) | ((r14 >> 6) & 29360128), 0);
        PaddingValues r210 = r5;
        if (r28 == false) goto L174;
        Orientation r39 = Orientation.Vertical;
    L175:
        Orientation r40 = r39;
        if (r30 == false) goto L178;
        r6.startReplaceGroup(27343139);
        ComposerKt.sourceInformation(r6, "112@4990L48");
        Modifier r41 = LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(Modifier.Companion, LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(r24, r6, r15), r24.getBeyondBoundsInfo$foundation_release(), r4, r40);
        r6.endReplaceGroup();
    L179:
        boolean r42 = r4;
        FlingBehavior r43 = r19;
        LazyLayoutKt.LazyLayout(r21, ScrollingContainerKt.scrollingContainer$default(LazyLayoutSemanticsKt.lazyLayoutSemantics(r118.then(r24.getRemeasurementModifier$foundation_release()).then(r24.getAwaitLayoutModifier$foundation_release()), r21, r111, r40, r30, r42, r6, (r110 & 57344) | ((r119 << 3) & 458752)).then(r41).then(r24.getItemAnimator$foundation_release().getModifier()), r24, r40, r30, r42, r43, r24.getInternalInteractionSource$foundation_release(), false, r31, null, 256, null), r24.getPrefetchState$foundation_release(), r120, r6, 0, 0);
        r6 = r6;
        if (ComposerKt.isTraceInProgress() == false) goto L182;
        ComposerKt.traceEventEnd();
    L182:
        final FlingBehavior r44 = r43;
        final boolean r45 = r42;
        final Modifier r46 = r118;
        final PaddingValues r47 = r210;
    L184:
        ScopeUpdateScope r48 = r6.endRestartGroup();
        if (r48 == null) goto L188;
        r48.updateScope(new LazyGridKt$$ExternalSyntheticLambda0(r46, r24, r25, r47, r45, r28, r44, r30, r31, r32, r33, r34, r36, r37, r38));
        return;
    L188:
        return;
    L178:
        r6.startReplaceGroup(27639344);
        r6.endReplaceGroup();
        r41 = Modifier.Companion;
        goto L179
    L174:
        r39 = Orientation.Horizontal;
        goto L175
    L170:
        r22 = null;
        goto L171
    L160:
        r19 = ScrollableDefaults.INSTANCE.flingBehavior(r6, 6);
        r14 = r11 & (-3670017);
        goto L161
    L154:
        r5 = r8;
        goto L155
    L151:
        r3 = r10;
        goto L152
    L142:
        if (r6.getDefaultsInvalid() == true) goto L149;
        r6.skipToGroupEnd();
        if ((r38 & 64) == 0) goto L147;
        r11 = r11 & (-3670017);
    L147:
        r5 = r8;
        r4 = r9;
        r3 = r10;
        goto L148
    L183:
        r6.skipToGroupEnd();
        r47 = r8;
        r45 = r9;
        r46 = r10;
        r44 = r13;
        goto L184
    L133:
        if ((r0 & 19) != 18) goto L136;
        r2 = false;
        goto L138
    L125:
        if ((r37 & 48) != 0) goto L130;
        if (r6.changedInstance(r34) == false) goto L129;
        r16 = 32;
    L129:
        r18 = r18 | r16;
        goto L130
    L114:
        if ((r37 & 6) == 0) goto L116;
        r18 = r37;
        goto L122
    L116:
        if (r6.changed(r33) == false) goto L118;
        int r121 = 4;
    L119:
        r18 = r37 | r121;
        goto L122
    L118:
        r121 = 2;
        goto L119
    L103:
        if ((r36 & 805306368) != 0) goto L111;
        if (r6.changed(r32) == false) goto L107;
        int r211 = 536870912;
    L108:
        r11 = r11 | r211;
        goto L111
    L107:
        r211 = 268435456;
        goto L108
    L92:
        if ((r36 & 100663296) != 0) goto L100;
        if (r6.changed(r31) == false) goto L96;
        int r212 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r11 = r11 | r212;
        goto L100
    L96:
        r212 = 33554432;
        goto L97
    L82:
        if ((r36 & 12582912) != 0) goto L89;
        if (r6.changed(r30) == false) goto L86;
        int r49 = 8388608;
    L87:
        r11 = r11 | r49;
        goto L89
    L86:
        r49 = 4194304;
        goto L87
    L73:
        if (r6.changed(r13) == false) goto L75;
        r20 = 1048576;
        goto L76
    L77:
        r13 = r29;
        goto L79
    L62:
        if ((r36 & 196608) != 0) goto L69;
        if (r6.changed(r28) == false) goto L66;
        int r122 = 131072;
    L67:
        r11 = r11 | r122;
        goto L69
    L66:
        r122 = 65536;
        goto L67
    L51:
        if ((r36 & 24576) != 0) goto L57;
        r9 = r27;
        if (r6.changed(r9) == false) goto L55;
        int r123 = 16384;
    L56:
        r11 = r11 | r123;
        goto L59
    L55:
        r123 = 8192;
        goto L56
    L40:
        if ((r36 & 3072) != 0) goto L46;
        r8 = r26;
        if (r6.changed(r8) == false) goto L44;
        int r124 = 2048;
    L45:
        r11 = r11 | r124;
        goto L47
    L44:
        r124 = 1024;
        goto L45
    L27:
        if ((r36 & 384) != 0) goto L36;
        if ((r36 & 512) != 0) goto L31;
        boolean r125 = r6.changed(r25);
    L32:
        if (r125 == false) goto L34;
        int r126 = 256;
    L35:
        r11 = r11 | r126;
        goto L36
    L34:
        r126 = 128;
        goto L35
    L31:
        r125 = r6.changedInstance(r25);
        goto L32
    L17:
        if ((r36 & 48) != 0) goto L24;
        if (r6.changed(r24) == false) goto L21;
        int r127 = 32;
    L22:
        r11 = r11 | r127;
        goto L24
    L21:
        r127 = 16;
        goto L22
    L6:
        if ((r36 & 6) != 0) goto L12;
        r10 = r23;
        if (r6.changed(r10) == false) goto L10;
        int r128 = 4;
    L11:
        r11 = r128 | r36;
        goto L13
    L10:
        r128 = 2;
        goto L11
    L12:
        r10 = r23;
        r11 = r36;
        goto L13
    }

    private static final LazyLayoutMeasurePolicy rememberLazyGridMeasurePolicy(Function0<? extends LazyGridItemProvider> r18, LazyGridState r19, LazyGridSlotsProvider r20, PaddingValues r21, boolean r22, boolean r23, Arrangement.Horizontal r24, Arrangement.Vertical r25, CoroutineScope r26, GraphicsContext r27, StickyItemsPlacement r28, Composer r29, int r30, int r31) {
        ComposerKt.sourceInformationMarkerStart(r29, -1030995717, "C(rememberLazyGridMeasurePolicy)N(itemProviderLambda,state,slots,contentPadding,reverseLayout,isVertical,horizontalArrangement,verticalArrangement,coroutineScope,graphicsContext,stickyItemsScrollBehavior)180@7653L12074:LazyGrid.kt#7791vq");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1030995717, r30, r31, "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:180)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r29, 1350608741, "CC(remember):LazyGrid.kt#9igjgp");
        boolean r4 = false;
        if (((r30 & 112) ^ 48) <= 32) goto L10;
        if (r29.changed(r19) == false) goto L10;
    L11:
        boolean r2 = true;
    L14:
        if (((r30 & 896) ^ 384) <= 256) goto L18;
        if (r29.changed(r20) == false) goto L18;
    L19:
        boolean r3 = true;
    L21:
        boolean r5 = r2 | r3;
        if (((r30 & 7168) ^ 3072) <= 2048) goto L26;
        if (r29.changed(r21) == false) goto L26;
    L27:
        boolean r6 = true;
    L29:
        boolean r7 = r5 | r6;
        if (((57344 & r30) ^ 24576) <= 16384) goto L34;
        if (r29.changed(r22) == false) goto L34;
    L35:
        boolean r8 = true;
    L37:
        boolean r9 = r7 | r8;
        if (((458752 & r30) ^ 196608) <= 131072) goto L42;
        boolean r10 = r23;
        if (r29.changed(r10) == false) goto L44;
    L45:
        boolean r11 = true;
    L47:
        boolean r12 = r9 | r11;
        if (((3670016 & r30) ^ 1572864) <= 1048576) goto L52;
        if (r29.changed(r24) == false) goto L52;
    L53:
        boolean r13 = true;
    L55:
        boolean r14 = r12 | r13;
        if (((29360128 & r30) ^ 12582912) <= 8388608) goto L60;
        if (r29.changed(r25) == false) goto L60;
    L61:
        r4 = true;
    L62:
        boolean r1 = (r14 | r4) | r29.changed(r27);
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1 r15 = r29.rememberedValue();
        if (r1 == false) goto L65;
    L66:
        r15 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1(r19, r10, r21, r22, r18, r20, r25, r24, r26, r27, r28);
        r29.updateRememberedValue(r15);
    L67:
        LazyLayoutMeasurePolicy r16 = (LazyLayoutMeasurePolicy) r15;
        ComposerKt.sourceInformationMarkerEnd(r29);
        if (ComposerKt.isTraceInProgress() == false) goto L70;
        ComposerKt.traceEventEnd();
    L70:
        ComposerKt.sourceInformationMarkerEnd(r29);
        return r16;
    L65:
        if (r15 != Composer.Companion.getEmpty()) goto L67;
    L60:
        if ((r30 & 12582912) != 8388608) goto L62;
    L52:
        if ((r30 & 1572864) == 1048576) goto L53;
        r13 = false;
    L44:
        if ((196608 & r30) == 131072) goto L45;
        r11 = false;
        goto L47
    L42:
        r10 = r23;
    L34:
        if ((r30 & 24576) == 16384) goto L35;
        r8 = false;
    L26:
        if ((r30 & 3072) == 2048) goto L27;
        r6 = false;
    L18:
        if ((r30 & 384) == 256) goto L19;
        r3 = false;
    L10:
        if ((r30 & 48) == 32) goto L11;
        r2 = false;
        goto L14
    }

    private static final void keepAroundItems(CacheWindowLogic r1, Orientation r2, List<LazyGridMeasuredItem> r3, LazyGridMeasuredLineProvider r4) {
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
    L18:
        th = move-exception;
        Trace.endSection();
        throw th;
    L4:
        if (r1.hasValidBounds() == true) goto L6;
    L15:
        Unit r5 = Unit.INSTANCE;     // Catch: Throwable -> L18
        Trace.endSection();
        return;
    L6:
        if (r3.isEmpty() == true) goto L15;
        int r0 = LazyGridItemInfoKt.lineIndex((LazyGridItemInfo) CollectionsKt.first(r3), r2);     // Catch: Throwable -> L18
        int r6 = LazyGridItemInfoKt.lineIndex((LazyGridItemInfo) CollectionsKt.last(r3), r2);     // Catch: Throwable -> L18
        int r7 = r1.getPrefetchWindowStartLine$foundation_release();     // Catch: Throwable -> L18
    L8:
        if (r7 >= r0) goto L10;
        r4.keepAround(r7);     // Catch: Throwable -> L18
        r7 = r7 + 1;     // Catch: Throwable -> L18
        goto L8
    L10:
        int r8 = r6 + 1;     // Catch: Throwable -> L18
        int r9 = r1.getPrefetchWindowEndLine$foundation_release();     // Catch: Throwable -> L18
        if (r8 > r9) goto L15;
    L12:
        r4.keepAround(r8);     // Catch: Throwable -> L18
        if (r8 == r9) goto L15;
        r8 = r8 + 1;     // Catch: Throwable -> L18
        goto L12
    }
}
