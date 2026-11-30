package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollingContainerKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyStaggeredGrid.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0090\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0019H\u0001¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LazyStaggeredGrid", "", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacing", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "Lkotlin/ExtensionFunctionType;", "LazyStaggeredGrid-w41Enmo", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;FFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyStaggeredGridKt {
    public static /* synthetic */ Unit $r8$lambda$5LgLtyeZCTZs7pKUdTR7VAkxrjU(LazyStaggeredGridState r0, Orientation r1, LazyGridStaggeredGridSlotsProvider r2, Modifier r3, PaddingValues r4, boolean r5, FlingBehavior r6, boolean r7, OverscrollEffect r8, float r9, float r10, Function1 r11, int r12, int r13, int r14, Composer r15, int r16) {
        return LazyStaggeredGrid_w41Enmo$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    }

    private static final Unit LazyStaggeredGrid_w41Enmo$lambda$0(LazyStaggeredGridState r17, Orientation r18, LazyGridStaggeredGridSlotsProvider r19, Modifier r20, PaddingValues r21, boolean r22, FlingBehavior r23, boolean r24, OverscrollEffect r25, float r26, float r27, Function1 r28, int r29, int r30, int r31, Composer r32, int r33) {
        m1330LazyStaggeredGridw41Enmo(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r32, RecomposeScopeImplKt.updateChangedFlags(r29 | 1), RecomposeScopeImplKt.updateChangedFlags(r30), r31);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LazyStaggeredGrid-w41Enmo, reason: not valid java name */
    public static final void m1330LazyStaggeredGridw41Enmo(final LazyStaggeredGridState r25, final Orientation r26, final LazyGridStaggeredGridSlotsProvider r27, Modifier r28, PaddingValues r29, boolean r30, FlingBehavior r31, boolean r32, final OverscrollEffect r33, float r34, float r35, final Function1<? super LazyStaggeredGridScope, Unit> r36, Composer r37, final int r38, final int r39, final int r40) {
        Composer r6 = r37.startRestartGroup(-1904835166);
        ComposerKt.sourceInformation(r6, "C(LazyStaggeredGrid)N(state,orientation,slots,modifier,contentPadding,reverseLayout,flingBehavior,userScrollEnabled,overscrollEffect,mainAxisSpacing:c#ui.unit.Dp,crossAxisSpacing:c#ui.unit.Dp,content)63@2872L55,64@2953L24,65@3025L7,67@3065L311,79@3401L60,98@4048L302,93@3879L1175:LazyStaggeredGrid.kt#fzvcnm");
        if ((r40 & 1) == 0) goto L6;
        int r2 = r38 | 6;
    L14:
        if ((r40 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L24:
        if ((r40 & 4) == 0) goto L27;
        r2 = r2 | 384;
    L36:
        int r7 = r40 & 8;
        if (r7 == 0) goto L40;
        r2 = r2 | 3072;
    L46:
        Modifier r10 = r28;
    L47:
        int r11 = r40 & 16;
        if (r11 == 0) goto L51;
        r2 = r2 | 24576;
    L57:
        PaddingValues r14 = r29;
    L58:
        int r16 = r40 & 32;
        if (r16 == 0) goto L61;
        r2 = r2 | 196608;
        boolean r4 = r30;
    L69:
        if ((r38 & 1572864) != 0) goto L77;
        FlingBehavior r5 = r31;
        if ((r40 & 64) == 0) goto L73;
    L75:
        int r18 = 524288;
    L76:
        r2 = r2 | r18;
    L78:
        int r8 = r40 & 128;
        if (r8 == 0) goto L81;
        r2 = r2 | 12582912;
        boolean r9 = r32;
    L89:
        if ((r40 & 256) == 0) goto L92;
        r2 = r2 | 100663296;
    L99:
        int r1 = r40 & 512;
        if (r1 == 0) goto L103;
        r2 = r2 | 805306368;
    L110:
        int r3 = r40 & 1024;
        if (r3 == 0) goto L114;
        int r17 = r39 | 6;
    L122:
        if ((r40 & 2048) == 0) goto L125;
        r17 = r17 | 48;
    L131:
        int r12 = r17;
        int r310 = r2;
        r9 = true;
        if ((r310 & 306783379) == 306783378) goto L134;
    L137:
        boolean r13 = true;
    L139:
        if (r6.shouldExecute(r13, r310 & 1) == false) goto L187;
        r6.startDefaults();
        ComposerKt.sourceInformation(r6, "51@2365L15");
        if ((r38 & 1) != 0) goto L143;
    L150:
        if (r7 == 0) goto L152;
        Modifier r15 = (Modifier) Modifier.Companion;
    L153:
        if (r11 == 0) goto L155;
        PaddingValues r19 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L156:
        if (r16 == 0) goto L159;
        r4 = false;
    L159:
        if ((r40 & 64) == 0) goto L161;
        r5 = ScrollableDefaults.INSTANCE.flingBehavior(r6, 6);
        int r20 = r310 & (-3670017);
    L162:
        if (r8 != 0) goto L166;
        r9 = r9;
    L166:
        if (r1 == 0) goto L168;
        float r21 = Dp.constructor-impl(0);
    L169:
        if (r3 == 0) goto L171;
        r35 = Dp.constructor-impl(0);
    L172:
        Modifier r110 = r15;
        r14 = r19;
        r4 = r4;
        r5 = r5;
        int r22 = r20;
        r34 = r21;
    L173:
        r6.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L176;
        ComposerKt.traceEventStart(-1904835166, r22, r12, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:62)");
    L176:
        int r23 = r22 & 14;
        Function0<LazyStaggeredGridItemProvider> r24 = LazyStaggeredGridItemProviderKt.rememberStaggeredGridItemProviderLambda(r25, r36, r6, (r12 & 112) | r23);
        ComposerKt.sourceInformationMarkerStart(r6, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r6, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r111 = r6.rememberedValue();
        if (r111 != Composer.Companion.getEmpty()) goto L179;
        r111 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r6);
        r6.updateRememberedValue(r111);
    L179:
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        CompositionLocal r112 = CompositionLocalsKt.getLocalGraphicsContext();
        ComposerKt.sourceInformationMarkerStart(r6, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r0 = r6.consume(r112);
        ComposerKt.sourceInformationMarkerEnd(r6);
        int r41 = r22 >> 6;
        int r113 = r22 >> 12;
        int r114 = r22;
        float r42 = r35;
        LazyLayoutMeasurePolicy r210 = LazyStaggeredGridMeasurePolicyKt.m1343rememberStaggeredGridMeasurePolicyqKj4JfE(r25, r24, r14, r4, r26, r34, r42, (CoroutineScope) r111, r27, (GraphicsContext) r0, r6, ((r22 << 18) & 234881024) | (((((r41 & 7168) | ((r41 & 896) | r23)) | ((r22 << 9) & 57344)) | (r113 & 458752)) | ((r12 << 18) & 3670016)));
        PaddingValues r211 = r14;
        float r212 = r34;
        LazyLayoutSemanticState r43 = LazyStaggeredGridSemanticsKt.rememberLazyStaggeredGridSemanticState(r25, r4, r6, (r113 & 112) | r23);
        if (r9 == false) goto L182;
        r6.startReplaceGroup(-1834534838);
        ComposerKt.sourceInformation(r6, "84@3604L57");
        Modifier r44 = LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(Modifier.Companion, LazyStaggeredGridBeyondBoundsModifierKt.rememberLazyStaggeredGridBeyondBoundsState(r25, r6, r23), r25.getBeyondBoundsInfo$foundation_release(), r4, r26);
        r6.endReplaceGroup();
    L183:
        int r45 = (r114 & 458752) | (((r114 << 6) & 7168) | ((r114 >> 9) & 57344));
        boolean r46 = r4;
        boolean r47 = r9;
        FlingBehavior r48 = r5;
        LazyLayoutKt.LazyLayout(r24, ScrollingContainerKt.scrollingContainer$default(LazyLayoutSemanticsKt.lazyLayoutSemantics(r110.then(r25.getRemeasurementModifier$foundation_release()).then(r25.getAwaitLayoutModifier$foundation_release()), r24, r43, r26, r47, r46, r6, r45).then(r44).then(r25.getItemAnimator$foundation_release().getModifier()), r25, r26, r47, r46, r48, r25.getMutableInteractionSource$foundation_release(), false, r33, null, 256, null), r25.getPrefetchState$foundation_release(), r210, r6, 0, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L186;
        ComposerKt.traceEventEnd();
    L186:
        Composer r115 = r6;
        final FlingBehavior r49 = r48;
        final Modifier r50 = r110;
        final boolean r51 = r47;
        final PaddingValues r52 = r211;
        final float r116 = r212;
        final float r117 = r42;
        final boolean r53 = r46;
    L188:
        ScopeUpdateScope r54 = r115.endRestartGroup();
        if (r54 == null) goto L192;
        r54.updateScope(new LazyStaggeredGridKt$$ExternalSyntheticLambda0(r25, r26, r27, r50, r52, r53, r49, r51, r33, r116, r117, r36, r38, r39, r40));
        return;
    L192:
        return;
    L182:
        r6.startReplaceGroup(-1834229984);
        r6.endReplaceGroup();
        r44 = Modifier.Companion;
        goto L183
    L171:
        r35 = r35;
        goto L172
    L168:
        r21 = r34;
        goto L169
    L161:
        r20 = r310;
        goto L162
    L155:
        r19 = r14;
        goto L156
    L152:
        r15 = r10;
        goto L153
    L143:
        if (r6.getDefaultsInvalid() == true) goto L150;
        r6.skipToGroupEnd();
        if ((r40 & 64) == 0) goto L148;
        r22 = r310 & (-3670017);
    L149:
        r110 = r10;
        goto L173
    L148:
        r22 = r310;
        goto L149
    L187:
        r6.skipToGroupEnd();
        r117 = r35;
        r49 = r5;
        r115 = r6;
        r51 = r9;
        r52 = r14;
        r53 = r4;
        r50 = r10;
        r116 = r34;
        goto L188
    L134:
        if ((r12 & 19) != 18) goto L137;
        r13 = false;
        goto L139
    L125:
        if ((r39 & 48) != 0) goto L131;
        if (r6.changedInstance(r36) == false) goto L129;
        int r118 = 32;
    L130:
        r17 = r17 | r118;
        goto L131
    L129:
        r118 = 16;
        goto L130
    L114:
        if ((r39 & 6) == 0) goto L116;
        r17 = r39;
        goto L122
    L116:
        if (r6.changed(r35) == false) goto L118;
        int r119 = 4;
    L119:
        r17 = r39 | r119;
        goto L122
    L118:
        r119 = 2;
        goto L119
    L103:
        if ((r38 & 805306368) != 0) goto L110;
        if (r6.changed(r34) == false) goto L107;
        int r213 = 536870912;
    L108:
        r2 = r2 | r213;
        goto L110
    L107:
        r213 = 268435456;
        goto L108
    L92:
        if ((r38 & 100663296) != 0) goto L99;
        if (r6.changed(r33) == false) goto L96;
        int r214 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r2 = r2 | r214;
        goto L99
    L96:
        r214 = 33554432;
        goto L97
    L81:
        r9 = r32;
        if ((r38 & 12582912) != 0) goto L89;
        if (r6.changed(r9) == false) goto L86;
        int r215 = 8388608;
    L87:
        r2 = r2 | r215;
        goto L89
    L86:
        r215 = 4194304;
        goto L87
    L73:
        if (r6.changed(r5) == false) goto L75;
        r18 = 1048576;
        goto L76
    L77:
        r5 = r31;
        goto L78
    L61:
        r4 = r30;
        if ((r38 & 196608) != 0) goto L69;
        if (r6.changed(r4) == false) goto L66;
        int r120 = 131072;
    L67:
        r2 = r2 | r120;
        goto L69
    L66:
        r120 = 65536;
        goto L67
    L51:
        if ((r38 & 24576) != 0) goto L57;
        r14 = r29;
        if (r6.changed(r14) == false) goto L55;
        int r121 = 16384;
    L56:
        r2 = r2 | r121;
        goto L58
    L55:
        r121 = 8192;
        goto L56
    L40:
        if ((r38 & 3072) != 0) goto L46;
        r10 = r28;
        if (r6.changed(r10) == false) goto L44;
        int r122 = 2048;
    L45:
        r2 = r2 | r122;
        goto L47
    L44:
        r122 = 1024;
        goto L45
    L27:
        if ((r38 & 384) != 0) goto L36;
        if ((r38 & 512) != 0) goto L31;
        boolean r55 = r6.changed(r27);
    L32:
        if (r55 == false) goto L34;
        int r56 = 256;
    L35:
        r2 = r2 | r56;
        goto L36
    L34:
        r56 = 128;
        goto L35
    L31:
        r55 = r6.changedInstance(r27);
        goto L32
    L17:
        if ((r38 & 48) != 0) goto L24;
        if (r6.changed(r26.ordinal()) == false) goto L21;
        int r57 = 32;
    L22:
        r2 = r2 | r57;
        goto L24
    L21:
        r57 = 16;
        goto L22
    L6:
        if ((r38 & 6) == 0) goto L8;
        r2 = r38;
        goto L14
    L8:
        if (r6.changed(r25) == false) goto L10;
        int r58 = 4;
    L11:
        r2 = r58 | r38;
        goto L14
    L10:
        r58 = 2;
        goto L11
    }
}
