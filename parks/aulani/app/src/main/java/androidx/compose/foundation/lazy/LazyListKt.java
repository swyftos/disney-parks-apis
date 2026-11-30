package androidx.compose.foundation.lazy;

import android.os.Trace;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollingContainerKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyList.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a¢\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010\u001b¢\u0006\u0002\b\u001dH\u0001¢\u0006\u0002\u0010\u001e\u001a\u0085\u0001\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0003¢\u0006\u0002\u0010*\u001a\"\u0010+\u001a\u00020\u0001*\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00100\u001a\u000201H\u0002¨\u00062"}, d2 = {"LazyList", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "isVertical", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "beyondBoundsItemCount", "", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;ILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "rememberLazyListMeasurePolicy", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasurePolicy;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "stickyItemsPlacement", "Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/foundation/lazy/layout/StickyItemsPlacement;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasurePolicy;", "keepAroundItems", "Landroidx/compose/foundation/lazy/layout/CacheWindowLogic;", "visibleItemsList", "", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyListKt {
    public static /* synthetic */ Unit $r8$lambda$H_2A9DKoDMHALVpJ0jcFwwN6_q4(Modifier r0, LazyListState r1, PaddingValues r2, boolean r3, boolean r4, FlingBehavior r5, boolean r6, OverscrollEffect r7, int r8, Alignment.Horizontal r9, Arrangement.Vertical r10, Alignment.Vertical r11, Arrangement.Horizontal r12, Function1 r13, int r14, int r15, int r16, Composer r17, int r18) {
        return LazyList$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }

    private static final Unit LazyList$lambda$0(Modifier r19, LazyListState r20, PaddingValues r21, boolean r22, boolean r23, FlingBehavior r24, boolean r25, OverscrollEffect r26, int r27, Alignment.Horizontal r28, Arrangement.Vertical r29, Alignment.Vertical r30, Arrangement.Horizontal r31, Function1 r32, int r33, int r34, int r35, Composer r36, int r37) {
        LazyList(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r36, RecomposeScopeImplKt.updateChangedFlags(r33 | 1), RecomposeScopeImplKt.updateChangedFlags(r34), r35);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$keepAroundItems(CacheWindowLogic r0, List r1, LazyListMeasuredItemProvider r2) {
        keepAroundItems(r0, r1, r2);
    }

    public static final void LazyList(final Modifier r28, LazyListState r29, final PaddingValues r30, final boolean r31, final boolean r32, final FlingBehavior r33, final boolean r34, final OverscrollEffect r35, int r36, Alignment.Horizontal r37, Arrangement.Vertical r38, Alignment.Vertical r39, Arrangement.Horizontal r40, final Function1<? super LazyListScope, Unit> r41, Composer r42, final int r43, final int r44, final int r45) {
        Composer r15 = r42.startRestartGroup(924924659);
        ComposerKt.sourceInformation(r15, "C(LazyList)N(modifier,state,contentPadding,reverseLayout,isVertical,flingBehavior,userScrollEnabled,overscrollEffect,beyondBoundsItemCount,horizontalAlignment,verticalArrangement,verticalAlignment,horizontalArrangement,content)86@4193L50,88@4269L48,89@4343L24,90@4415L7,91@4484L7,94@4525L484,133@5813L302,128@5644L1176:LazyList.kt#428nma");
        if ((r45 & 1) == 0) goto L6;
        int r10 = r43 | 6;
    L13:
        int r16 = 16;
        if ((r45 & 2) == 0) goto L17;
        r10 = r10 | 48;
    L23:
        int r17 = 128;
        if ((r45 & 4) == 0) goto L27;
        r10 = r10 | 384;
    L33:
        PaddingValues r13 = r30;
    L34:
        int r20 = 2048;
        if ((r45 & 8) == 0) goto L38;
        r10 = r10 | 3072;
    L45:
        if ((r45 & 16) == 0) goto L48;
        r10 = r10 | 24576;
    L55:
        if ((r45 & 32) == 0) goto L58;
        r10 = r10 | 196608;
    L66:
        if ((r45 & 64) == 0) goto L69;
        r10 = r10 | 1572864;
    L76:
        if ((r45 & 128) == 0) goto L79;
        r10 = r10 | 12582912;
    L87:
        if ((r43 & 100663296) == 0) goto L89;
        int r14 = r36;
    L97:
        int r9 = r45 & 512;
        if (r9 == 0) goto L101;
        r10 = r10 | 805306368;
    L107:
        int r0 = r45 & 1024;
        if (r0 == 0) goto L111;
        int r19 = r44 | 6;
    L118:
        int r1 = r45 & 2048;
        if (r1 == 0) goto L122;
        r19 = r19 | 48;
    L128:
        int r2 = r19;
        int r4 = r45 & 4096;
        if (r4 == 0) goto L131;
        int r3 = r2 | 384;
    L140:
        if ((r45 & 8192) == 0) goto L143;
        r3 = r3 | 3072;
    L150:
        if ((306783379 & r10) == 306783378) goto L152;
    L155:
        boolean r5 = true;
    L157:
        if (r15.shouldExecute(r5, r10 & 1) == false) goto L205;
        r15.startDefaults();
        ComposerKt.sourceInformation(r15, "74@3490L38");
        if ((r43 & 1) == 0) goto L169;
        if (r15.getDefaultsInvalid() == true) goto L169;
        r15.skipToGroupEnd();
        if ((r45 & 256) == 0) goto L166;
        r10 = r10 & (-234881025);
    L166:
        Alignment.Horizontal r8 = r37;
        Arrangement.Vertical r11 = r38;
        Alignment.Vertical r12 = r39;
        int r6 = r10;
    L167:
        Arrangement.Horizontal r18 = r40;
    L183:
        r15.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L186;
        ComposerKt.traceEventStart(924924659, r6, r3, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
    L186:
        int r110 = (r6 >> 3) & 14;
        Function0<LazyListItemProvider> r7 = LazyListItemProviderKt.rememberLazyListItemProviderLambda(r29, r41, r15, r110 | ((r3 >> 6) & 112));
        int r21 = r6 >> 9;
        int r111 = r3;
        LazyLayoutSemanticState r22 = LazyListSemanticsKt.rememberLazyListSemanticState(r29, r32, r15, r110 | (r21 & 112));
        ComposerKt.sourceInformationMarkerStart(r15, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r15, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r23 = r15.rememberedValue();
        if (r23 != Composer.Companion.getEmpty()) goto L189;
        r23 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r15);
        r15.updateRememberedValue(r23);
    L189:
        CoroutineScope r24 = (CoroutineScope) r23;
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        CompositionLocal r25 = CompositionLocalsKt.getLocalGraphicsContext();
        ComposerKt.sourceInformationMarkerStart(r15, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r26 = r15.consume(r25);
        ComposerKt.sourceInformationMarkerEnd(r15);
        GraphicsContext r27 = (GraphicsContext) r26;
        CompositionLocal r46 = CompositionLocalsKt.getLocalScrollCaptureInProgress();
        ComposerKt.sourceInformationMarkerStart(r15, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r47 = r15.consume(r46);
        ComposerKt.sourceInformationMarkerEnd(r15);
        if (((Boolean) r47).booleanValue() == true) goto L192;
        StickyItemsPlacement r48 = StickyItemsPlacement.Companion.getStickToTopPlacement();
    L193:
        int r49 = r111 << 18;
        int r112 = (((((65520 & r6) | (458752 & r21)) | (3670016 & r21)) | (29360128 & r49)) | (r49 & 234881024)) | ((r111 << 27) & 1879048192);
        int r50 = r14;
        StickyItemsPlacement r113 = r48;
        int r51 = r6;
        LazyLayoutMeasurePolicy r114 = rememberLazyListMeasurePolicy(r7, r29, r13, r31, r32, r50, r8, r12, r18, r11, r24, r27, r113, r15, r112, 0);
        Alignment.Horizontal r115 = r8;
        Alignment.Vertical r116 = r12;
        Arrangement.Horizontal r117 = r18;
        Arrangement.Vertical r210 = r11;
        LazyListState r118 = r29;
        if (r32 == false) goto L196;
        Orientation r52 = Orientation.Vertical;
    L197:
        Orientation r53 = r52;
        if (r34 == false) goto L200;
        r15.startReplaceGroup(-2077085864);
        ComposerKt.sourceInformation(r15, "116@5260L166");
        Modifier r54 = LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(Modifier.Companion, LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(r118, r50, r15, r110 | ((r51 >> 21) & 112)), r118.getBeyondBoundsInfo$foundation_release(), r31, r53);
        r15.endReplaceGroup();
    L201:
        Composer r55 = r15;
        LazyLayoutKt.LazyLayout(r7, ScrollingContainerKt.scrollingContainer$default(LazyLayoutSemanticsKt.lazyLayoutSemantics(r28.then(r118.getRemeasurementModifier$foundation_release()).then(r118.getAwaitLayoutModifier$foundation_release()), r7, r22, r53, r34, r31, r15, ((r51 >> 6) & 57344) | ((r51 << 6) & 458752)).then(r54).then(r118.getItemAnimator$foundation_release().getModifier()), r118, r53, r34, r31, r33, r118.getInternalInteractionSource$foundation_release(), false, r35, null, 256, null), r118.getPrefetchState$foundation_release(), r114, r55, 0, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L204;
        ComposerKt.traceEventEnd();
    L204:
        final int r56 = r50;
        final Alignment.Horizontal r119 = r115;
        final Alignment.Vertical r120 = r116;
        final Arrangement.Horizontal r121 = r117;
        final Arrangement.Vertical r122 = r210;
    L206:
        ScopeUpdateScope r57 = r55.endRestartGroup();
        if (r57 == null) goto L210;
        final LazyListState r58 = r118;
        r57.updateScope(new LazyListKt$$ExternalSyntheticLambda0(r28, r58, r30, r31, r32, r33, r34, r35, r56, r119, r122, r120, r121, r41, r43, r44, r45));
        return;
    L210:
        return;
    L200:
        r15.startReplaceGroup(-2076657041);
        r15.endReplaceGroup();
        r54 = Modifier.Companion;
        goto L201
    L196:
        r52 = Orientation.Horizontal;
        goto L197
    L192:
        r48 = null;
    L169:
        if ((r45 & 256) == 0) goto L171;
        r10 = r10 & (-234881025);
        r14 = LazyList_androidKt.defaultLazyListBeyondBoundsItemCount(r15, 0);
    L171:
        if (r9 == 0) goto L173;
        Alignment.Horizontal r59 = null;
    L174:
        if (r0 == 0) goto L176;
        Arrangement.Vertical r60 = null;
    L177:
        if (r1 == 0) goto L179;
        Alignment.Vertical r123 = null;
    L180:
        r8 = r59;
        r11 = r60;
        r6 = r10;
        r12 = r123;
        if (r4 == 0) goto L167;
        r18 = null;
        goto L183
    L179:
        r123 = r39;
        goto L180
    L176:
        r60 = r38;
        goto L177
    L173:
        r59 = r37;
        goto L174
    L205:
        r55 = r15;
        r118 = r29;
        r55.skipToGroupEnd();
        r119 = r37;
        r122 = r38;
        r120 = r39;
        r121 = r40;
        r56 = r14;
        goto L206
    L152:
        if ((r3 & 1171) != 1170) goto L155;
        r5 = false;
        goto L157
    L143:
        if ((r44 & 3072) != 0) goto L150;
        if (r15.changedInstance(r41) == true) goto L148;
        r20 = 1024;
    L148:
        r3 = r3 | r20;
        goto L150
    L131:
        int r124 = r2;
        if ((r44 & 384) != 0) goto L138;
        if (r15.changed(r40) == false) goto L136;
        r17 = 256;
    L136:
        r124 = r124 | r17;
    L138:
        r3 = r124;
        goto L140
    L122:
        if ((r44 & 48) != 0) goto L128;
        if (r15.changed(r39) == false) goto L126;
        r16 = 32;
    L126:
        r19 = r19 | r16;
        goto L128
    L111:
        if ((r44 & 6) == 0) goto L113;
        r19 = r44;
        goto L118
    L113:
        if (r15.changed(r38) == false) goto L115;
        int r125 = 4;
    L116:
        r19 = r44 | r125;
        goto L118
    L115:
        r125 = 2;
        goto L116
    L101:
        if ((r43 & 805306368) != 0) goto L107;
        if (r15.changed(r37) == false) goto L105;
        int r211 = 536870912;
    L106:
        r10 = r10 | r211;
        goto L107
    L105:
        r211 = 268435456;
        goto L106
    L89:
        if ((r45 & 256) != 0) goto L93;
        r14 = r36;
        if (r15.changed(r14) == false) goto L94;
        int r212 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L95:
        r10 = r10 | r212;
    L94:
        r212 = 33554432;
        goto L95
    L93:
        r14 = r36;
        goto L94
    L79:
        if ((r43 & 12582912) != 0) goto L87;
        if (r15.changed(r35) == false) goto L83;
        int r213 = 8388608;
    L84:
        r10 = r10 | r213;
        goto L87
    L83:
        r213 = 4194304;
        goto L84
    L69:
        if ((r43 & 1572864) != 0) goto L76;
        if (r15.changed(r34) == false) goto L73;
        int r126 = 1048576;
    L74:
        r10 = r10 | r126;
        goto L76
    L73:
        r126 = 524288;
        goto L74
    L58:
        if ((r43 & 196608) != 0) goto L66;
        if (r15.changed(r33) == false) goto L62;
        int r127 = 131072;
    L63:
        r10 = r10 | r127;
        goto L66
    L62:
        r127 = 65536;
        goto L63
    L48:
        if ((r43 & 24576) != 0) goto L55;
        if (r15.changed(r32) == false) goto L52;
        int r128 = 16384;
    L53:
        r10 = r10 | r128;
        goto L55
    L52:
        r128 = 8192;
        goto L53
    L38:
        if ((r43 & 3072) != 0) goto L45;
        if (r15.changed(r31) == false) goto L42;
        int r129 = 2048;
    L43:
        r10 = r10 | r129;
        goto L45
    L42:
        r129 = 1024;
        goto L43
    L27:
        if ((r43 & 384) != 0) goto L33;
        r13 = r30;
        if (r15.changed(r13) == false) goto L31;
        int r130 = 256;
    L32:
        r10 = r10 | r130;
        goto L34
    L31:
        r130 = 128;
        goto L32
    L17:
        if ((r43 & 48) != 0) goto L23;
        if (r15.changed(r29) == false) goto L21;
        int r131 = 32;
    L22:
        r10 = r10 | r131;
        goto L23
    L21:
        r131 = 16;
        goto L22
    L6:
        if ((r43 & 6) == 0) goto L8;
        r10 = r43;
        goto L13
    L8:
        if (r15.changed(r28) == false) goto L10;
        int r132 = 4;
    L11:
        r10 = r132 | r43;
        goto L13
    L10:
        r132 = 2;
        goto L11
    }

    private static final LazyLayoutMeasurePolicy rememberLazyListMeasurePolicy(Function0<? extends LazyListItemProvider> r21, LazyListState r22, PaddingValues r23, boolean r24, boolean r25, int r26, Alignment.Horizontal r27, Alignment.Vertical r28, Arrangement.Horizontal r29, Arrangement.Vertical r30, CoroutineScope r31, GraphicsContext r32, StickyItemsPlacement r33, Composer r34, int r35, int r36) {
        ComposerKt.sourceInformationMarkerStart(r34, 406165748, "C(rememberLazyListMeasurePolicy)N(itemProviderLambda,state,contentPadding,reverseLayout,isVertical,beyondBoundsItemCount,horizontalAlignment,verticalAlignment,horizontalArrangement,verticalArrangement,coroutineScope,graphicsContext,stickyItemsPlacement)188@8087L9831:LazyList.kt#428nma");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(406165748, r35, r36, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:188)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r34, -516689861, "CC(remember):LazyList.kt#9igjgp");
        if (((r35 & 112) ^ 48) <= 32) goto L10;
        if (r34.changed(r22) == false) goto L10;
    L11:
        boolean r3 = true;
    L14:
        if (((r35 & 896) ^ 384) <= 256) goto L18;
        if (r34.changed(r23) == false) goto L18;
    L19:
        boolean r4 = true;
    L21:
        boolean r5 = r3 | r4;
        if (((r35 & 7168) ^ 3072) <= 2048) goto L26;
        if (r34.changed(r24) == false) goto L26;
    L27:
        boolean r6 = true;
    L29:
        boolean r7 = r5 | r6;
        if (((57344 & r35) ^ 24576) <= 16384) goto L34;
        boolean r8 = r25;
        if (r34.changed(r8) == false) goto L36;
    L37:
        boolean r9 = true;
    L39:
        boolean r10 = r7 | r9;
        if (((458752 & r35) ^ 196608) <= 131072) goto L44;
        if (r34.changed(r26) == false) goto L44;
    L45:
        boolean r11 = true;
    L47:
        boolean r12 = r10 | r11;
        if (((3670016 & r35) ^ 1572864) <= 1048576) goto L52;
        Alignment.Horizontal r13 = r27;
        if (r34.changed(r13) == false) goto L54;
    L55:
        boolean r14 = true;
    L57:
        boolean r15 = r12 | r14;
        if (((29360128 & r35) ^ 12582912) <= 8388608) goto L62;
        Alignment.Vertical r16 = r28;
        if (r34.changed(r16) == false) goto L64;
    L65:
        boolean r17 = true;
    L67:
        boolean r18 = r15 | r17;
        if (((234881024 & r35) ^ 100663296) <= 67108864) goto L72;
        Arrangement.Horizontal r19 = r29;
        if (r34.changed(r19) == false) goto L74;
    L75:
        boolean r20 = true;
    L77:
        boolean r37 = r18 | r20;
        if (((1879048192 & r35) ^ 805306368) <= 536870912) goto L82;
        Arrangement.Vertical r38 = r30;
        if (r34.changed(r38) == false) goto L84;
    L85:
        boolean r1 = true;
    L87:
        boolean r2 = (r1 | r37) | r34.changed(r32);
        if (((r36 & 896) ^ 384) <= 256) goto L92;
        StickyItemsPlacement r39 = r33;
        if (r34.changed(r39) == false) goto L94;
    L95:
        boolean r110 = true;
    L97:
        boolean r40 = r2 | r110;
        LazyListKt$rememberLazyListMeasurePolicy$1$1 r41 = r34.rememberedValue();
        if (r40 == false) goto L100;
    L101:
        Arrangement.Horizontal r111 = r19;
        boolean r42 = r8;
        Arrangement.Vertical r112 = r38;
        r41 = new LazyListKt$rememberLazyListMeasurePolicy$1$1(r22, r42, r23, r24, r21, r112, r111, r26, r31, r32, r39, r13, r16);
        r34.updateRememberedValue(r41);
    L102:
        LazyLayoutMeasurePolicy r43 = (LazyLayoutMeasurePolicy) r41;
        ComposerKt.sourceInformationMarkerEnd(r34);
        if (ComposerKt.isTraceInProgress() == false) goto L105;
        ComposerKt.traceEventEnd();
    L105:
        ComposerKt.sourceInformationMarkerEnd(r34);
        return r43;
    L100:
        if (r41 != Composer.Companion.getEmpty()) goto L102;
    L94:
        if ((r36 & 384) == 256) goto L95;
        r110 = false;
        goto L97
    L92:
        r39 = r33;
    L84:
        if ((r35 & 805306368) == 536870912) goto L85;
        r1 = false;
        goto L87
    L82:
        r38 = r30;
    L74:
        if ((100663296 & r35) == 67108864) goto L75;
        r20 = false;
        goto L77
    L72:
        r19 = r29;
    L64:
        if ((12582912 & r35) == 8388608) goto L65;
        r17 = false;
        goto L67
    L62:
        r16 = r28;
    L54:
        if ((1572864 & r35) == 1048576) goto L55;
        r14 = false;
        goto L57
    L52:
        r13 = r27;
    L44:
        if ((r35 & 196608) == 131072) goto L45;
        r11 = false;
    L36:
        if ((r35 & 24576) == 16384) goto L37;
        r9 = false;
        goto L39
    L34:
        r8 = r25;
    L26:
        if ((r35 & 3072) == 2048) goto L27;
        r6 = false;
    L18:
        if ((r35 & 384) == 256) goto L19;
        r4 = false;
    L10:
        if ((r35 & 48) == 32) goto L11;
        r3 = false;
        goto L14
    }

    private static final void keepAroundItems(CacheWindowLogic r2, List<LazyListMeasuredItem> r3, LazyListMeasuredItemProvider r4) {
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
    L18:
        th = move-exception;
        Trace.endSection();
        throw th;
    L4:
        if (r2.hasValidBounds() == true) goto L6;
    L15:
        Unit r5 = Unit.INSTANCE;     // Catch: Throwable -> L18
        Trace.endSection();
        return;
    L6:
        if (r3.isEmpty() == true) goto L15;
        int r0 = ((LazyListMeasuredItem) CollectionsKt.first(r3)).getIndex();     // Catch: Throwable -> L18
        int r6 = ((LazyListMeasuredItem) CollectionsKt.last(r3)).getIndex();     // Catch: Throwable -> L18
        int r1 = r2.getPrefetchWindowStartLine$foundation_release();     // Catch: Throwable -> L18
    L8:
        if (r1 >= r0) goto L10;
        r4.keepAround(r1);     // Catch: Throwable -> L18
        r1 = r1 + 1;     // Catch: Throwable -> L18
        goto L8
    L10:
        int r7 = r6 + 1;     // Catch: Throwable -> L18
        int r8 = r2.getPrefetchWindowEndLine$foundation_release();     // Catch: Throwable -> L18
        if (r7 > r8) goto L15;
    L12:
        r4.keepAround(r7);     // Catch: Throwable -> L18
        if (r7 == r8) goto L15;
        r7 = r7 + 1;     // Catch: Throwable -> L18
        goto L12
    }
}
