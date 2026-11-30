package androidx.compose.foundation.pager;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollingContainerKt;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.reflect.KProperty0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aå\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182#\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$21\u0010%\u001a-\u0012\u0004\u0012\u00020'\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00010&¢\u0006\u0002\b)¢\u0006\u0002\b*H\u0001¢\u0006\u0004\b+\u0010,\u001a\u0081\u0001\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010\u0004\u001a\u00020\u000521\u0010%\u001a-\u0012\u0004\u0012\u00020'\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00010&¢\u0006\u0002\b)¢\u0006\u0002\b*2#\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00120.H\u0003¢\u0006\u0002\u00101\u001a\u0014\u00102\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u00063"}, d2 = {"Pager", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/pager/PagerState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "flingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "userScrollEnabled", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "beyondViewportPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "key", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "index", "", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "page", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "Pager-eLwUrMk", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;IFLandroidx/compose/foundation/pager/PageSize;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "rememberPagerItemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "pageCount", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "dragDirectionDetector", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyLayoutPagerKt {
    public static /* synthetic */ int $r8$lambda$3sE1bBUCEX7W1Z8E1Pyww1QKcx8(PagerState r0) {
        return Pager_eLwUrMk$lambda$4$lambda$3(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$TvxKxmLEMLCf1mjMmR-zal1OZ6Q, reason: not valid java name */
    public static /* synthetic */ PagerLazyLayoutItemProvider m1369$r8$lambda$TvxKxmLEMLCf1mjMmRzal1OZ6Q(State r0, PagerState r1) {
        return rememberPagerItemProviderLambda$lambda$10$lambda$9(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$mSblVNYby2SvphfmN-JwK0Ln7tg, reason: not valid java name */
    public static /* synthetic */ PagerLayoutIntervalContent m1370$r8$lambda$mSblVNYby2SvphfmNJwK0Ln7tg(State r0, State r1, Function0 r2) {
        return rememberPagerItemProviderLambda$lambda$10$lambda$8(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$uBykRjQ3hvY0PKtN13OHz5Momhw(Modifier r0, PagerState r1, PaddingValues r2, boolean r3, Orientation r4, TargetedFlingBehavior r5, boolean r6, OverscrollEffect r7, int r8, float r9, PageSize r10, NestedScrollConnection r11, Function1 r12, Alignment.Horizontal r13, Alignment.Vertical r14, SnapPosition r15, Function4 r16, int r17, int r18, int r19, Composer r20, int r21) {
        return Pager_eLwUrMk$lambda$7(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    /* JADX INFO: renamed from: $r8$lambda$zxRXB3PHqXStpQXb8M2a-8D3lyo, reason: not valid java name */
    public static /* synthetic */ int m1371$r8$lambda$zxRXB3PHqXStpQXb8M2a8D3lyo(PagerState r0) {
        return Pager_eLwUrMk$lambda$2$lambda$1(r0);
    }

    private static final Unit Pager_eLwUrMk$lambda$7(Modifier r22, PagerState r23, PaddingValues r24, boolean r25, Orientation r26, TargetedFlingBehavior r27, boolean r28, OverscrollEffect r29, int r30, float r31, PageSize r32, NestedScrollConnection r33, Function1 r34, Alignment.Horizontal r35, Alignment.Vertical r36, SnapPosition r37, Function4 r38, int r39, int r40, int r41, Composer r42, int r43) {
        m1372PagereLwUrMk(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r42, RecomposeScopeImplKt.updateChangedFlags(r39 | 1), RecomposeScopeImplKt.updateChangedFlags(r40), r41);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Pager-eLwUrMk, reason: not valid java name */
    public static final void m1372PagereLwUrMk(final Modifier r31, final PagerState r32, final PaddingValues r33, final boolean r34, final Orientation r35, final TargetedFlingBehavior r36, final boolean r37, final OverscrollEffect r38, int r39, float r40, final PageSize r41, NestedScrollConnection r42, final Function1<? super Integer, ? extends Object> r43, final Alignment.Horizontal r44, final Alignment.Vertical r45, final SnapPosition r46, final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> r47, Composer r48, final int r49, final int r50, final int r51) {
        Composer r15 = r48.startRestartGroup(-572816025);
        ComposerKt.sourceInformation(r15, "C(Pager)N(modifier,state,contentPadding,reverseLayout,orientation,flingBehavior,userScrollEnabled,overscrollEffect,beyondViewportPageCount,pageSpacing:c#ui.unit.Dp,pageSize,pageNestedScrollConnection,key,horizontalAlignment,verticalAlignment,snapPosition,pageContent)109@5366L39,109@5281L124,113@5432L24,129@6075L19,116@5490L615,132@6131L70,135@6243L82,137@6385L7,139@6434L121,164@7272L301,159@7103L1509:LazyLayoutPager.kt#g6yjnt");
        if ((r51 & 1) == 0) goto L6;
        int r3 = r49 | 6;
    L14:
        if ((r51 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        int r16 = 256;
        if ((r51 & 4) == 0) goto L27;
        r3 = r3 | 384;
    L34:
        int r19 = 2048;
        if ((r51 & 8) == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        int r18 = 16384;
        if ((r51 & 16) == 0) goto L48;
        r3 = r3 | 24576;
    L55:
        if ((r51 & 32) == 0) goto L58;
        r3 = r3 | 196608;
    L65:
        if ((r51 & 64) == 0) goto L68;
        r3 = r3 | 1572864;
    L75:
        if ((r51 & 128) == 0) goto L78;
        r3 = r3 | 12582912;
    L85:
        int r6 = r51 & 256;
        if (r6 == 0) goto L88;
        r3 = r3 | 100663296;
        int r7 = r39;
    L95:
        int r14 = r51 & 512;
        if (r14 == 0) goto L99;
        r3 = r3 | 805306368;
    L106:
        if ((r51 & 1024) == 0) goto L109;
        int r28 = r50 | 6;
    L117:
        if ((r51 & 2048) == 0) goto L120;
        r28 = r28 | 48;
    L126:
        int r0 = r28;
        if ((r51 & 4096) == 0) goto L130;
        r0 = r0 | 384;
    L138:
        if ((r51 & 8192) == 0) goto L141;
        r0 = r0 | 3072;
    L149:
        if ((r51 & 16384) == 0) goto L152;
        r0 = r0 | 24576;
    L160:
        if ((r51 & 32768) == 0) goto L162;
        int r17 = r0 | 196608;
    L171:
        if ((r51 & 65536) == 0) goto L174;
        r17 = r17 | 1572864;
    L180:
        int r1 = r17;
        if ((r3 & 306783379) == 306783378) goto L183;
    L186:
        boolean r4 = true;
    L188:
        if (r15.shouldExecute(r4, r3 & 1) == false) goto L264;
        if (r6 == 0) goto L191;
        int r5 = 0;
    L192:
        if (r14 == 0) goto L194;
        float r8 = Dp.constructor-impl(0);
    L196:
        if (ComposerKt.isTraceInProgress() == false) goto L198;
        ComposerKt.traceEventStart(-572816025, r3, r1, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
    L198:
        if (r5 < 0) goto L200;
        boolean r9 = true;
    L201:
        if (r9 == true) goto L203;
        InlineClassHelperKt.throwIllegalArgumentException("beyondViewportPageCount should be greater than or equal to 0, you selected " + r5);
    L203:
        ComposerKt.sourceInformationMarkerStart(r15, -720317842, "CC(remember):LazyLayoutPager.kt#9igjgp");
        int r10 = r3 & 112;
        if (r10 != 32) goto L206;
        boolean r11 = true;
    L207:
        Object r2 = r15.rememberedValue();
        if (r11 == false) goto L210;
    L211:
        r2 = new LazyLayoutPagerKt$$ExternalSyntheticLambda0(r32);
        r15.updateRememberedValue(r2);
    L212:
        Function0 r12 = (Function0) r2;
        ComposerKt.sourceInformationMarkerEnd(r15);
        int r13 = r3 >> 3;
        int r20 = r13 & 14;
        int r110 = r1 >> 15;
        int r111 = r3;
        int r112 = r5;
        Function0<PagerLazyLayoutItemProvider> r21 = rememberPagerItemProviderLambda(r32, r47, r43, r12, r15, (r20 | (r110 & 112)) | (r1 & 896));
        ComposerKt.sourceInformationMarkerStart(r15, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r15, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r22 = r15.rememberedValue();
        if (r22 != Composer.Companion.getEmpty()) goto L215;
        r22 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r15);
        r15.updateRememberedValue(r22);
    L215:
        CoroutineScope r23 = (CoroutineScope) r22;
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerStart(r15, -720295174, "CC(remember):LazyLayoutPager.kt#9igjgp");
        if (r10 != 32) goto L218;
        boolean r24 = true;
    L219:
        Object r25 = r15.rememberedValue();
        if (r24 == false) goto L222;
    L223:
        r25 = new LazyLayoutPagerKt$$ExternalSyntheticLambda1(r32);
        r15.updateRememberedValue(r25);
    L224:
        ComposerKt.sourceInformationMarkerEnd(r15);
        int r26 = r111 >> 9;
        int r113 = r1 << 15;
        LazyLayoutMeasurePolicy r114 = PagerMeasurePolicyKt.m1388rememberPagerMeasurePolicy8u0NR3k(r21, r32, r33, r34, r35, r112, r8, r41, r44, r45, r46, r23, (Function0) r25, r15, (((((r111 & 65520) | (r26 & 458752)) | (r26 & 3670016)) | ((r1 << 21) & 29360128)) | (r113 & 234881024)) | (r113 & 1879048192), r110 & 14);
        PagerState r115 = r32;
        float r116 = r8;
        if (r35 != Orientation.Vertical) goto L227;
        boolean r27 = true;
    L228:
        LazyLayoutSemanticState r29 = PagerSemanticsKt.rememberPagerSemanticState(r115, r27, r15, r20);
        ComposerKt.sourceInformationMarkerStart(r15, -720289735, "CC(remember):LazyLayoutPager.kt#9igjgp");
        if (r10 != 32) goto L231;
        boolean r30 = true;
    L233:
        if ((r111 & 458752) != 131072) goto L235;
        boolean r52 = true;
    L236:
        boolean r53 = r30 | r52;
        Object r54 = r15.rememberedValue();
        if (r53 == false) goto L239;
    L242:
        r54 = new PagerWrapperFlingBehavior(r36, r115);
        r15.updateRememberedValue(r54);
    L243:
        PagerWrapperFlingBehavior r117 = (PagerWrapperFlingBehavior) r54;
        ComposerKt.sourceInformationMarkerEnd(r15);
        CompositionLocal r55 = BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec();
        ComposerKt.sourceInformationMarkerStart(r15, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r56 = r15.consume(r55);
        ComposerKt.sourceInformationMarkerEnd(r15);
        BringIntoViewSpec r57 = (BringIntoViewSpec) r56;
        ComposerKt.sourceInformationMarkerStart(r15, -720283584, "CC(remember):LazyLayoutPager.kt#9igjgp");
        if (r10 != 32) goto L246;
        boolean r58 = true;
    L247:
        boolean r59 = r58 | r15.changed(r57);
        Object r60 = r15.rememberedValue();
        if (r59 == false) goto L250;
    L251:
        r60 = new PagerBringIntoViewSpec(r115, r57);
        r15.updateRememberedValue(r60);
    L252:
        PagerBringIntoViewSpec r61 = (PagerBringIntoViewSpec) r60;
        ComposerKt.sourceInformationMarkerEnd(r15);
        if (r37 == false) goto L255;
        r15.startReplaceGroup(-853761213);
        ComposerKt.sourceInformation(r15, "147@6718L167");
        Modifier r62 = LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(Modifier.Companion, PagerBeyondBoundsModifierKt.rememberPagerBeyondBoundsState(r115, r112, r15, ((r111 >> 21) & 112) | r20), r115.getBeyondBoundsInfo$foundation_release(), r34, r35);
        r15.endReplaceGroup();
    L256:
        Modifier r63 = LazyLayoutSemanticsKt.lazyLayoutSemantics(r31.then(r115.getRemeasurementModifier$foundation_release()).then(r115.getAwaitLayoutModifier$foundation_release()), r21, r29, r35, r37, r34, r15, ((r111 << 6) & 458752) | ((r13 & 7168) | ((r111 >> 6) & 57344)));
        if (r35 != Orientation.Vertical) goto L259;
        boolean r64 = true;
    L260:
        Modifier r65 = dragDirectionDetector(ScrollingContainerKt.scrollingContainer(PagerKt.pagerSemantics(r63, r115, r64, r23, r37).then(r62), r115, r35, r37, r34, r117, r115.getInternalInteractionSource$foundation_release(), false, r38, r61), r115);
        NestedScrollConnection r66 = r42;
        LazyLayoutKt.LazyLayout(r21, NestedScrollModifierKt.nestedScroll$default(r65, r66, null, 2, null), r115.getPrefetchState$foundation_release(), r114, r15, 0, 0);
        Composer r67 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L263;
        ComposerKt.traceEventEnd();
    L263:
        final int r68 = r112;
        final float r118 = r116;
    L265:
        ScopeUpdateScope r69 = r67.endRestartGroup();
        if (r69 == null) goto L269;
        final PagerState r70 = r115;
        final NestedScrollConnection r119 = r66;
        r69.updateScope(new LazyLayoutPagerKt$$ExternalSyntheticLambda2(r31, r70, r33, r34, r35, r36, r37, r38, r68, r118, r41, r119, r43, r44, r45, r46, r47, r49, r50, r51));
        return;
    L269:
        return;
    L259:
        r64 = false;
        goto L260
    L255:
        r15.startReplaceGroup(-853331429);
        r15.endReplaceGroup();
        r62 = Modifier.Companion;
        goto L256
    L250:
        if (r60 != Composer.Companion.getEmpty()) goto L252;
    L246:
        r58 = false;
        goto L247
    L239:
        if (r54 != Composer.Companion.getEmpty()) goto L243;
    L235:
        r52 = false;
        goto L236
    L231:
        r30 = false;
        goto L233
    L227:
        r27 = false;
        goto L228
    L222:
        if (r25 != Composer.Companion.getEmpty()) goto L224;
    L218:
        r24 = false;
        goto L219
    L210:
        if (r2 != Composer.Companion.getEmpty()) goto L212;
    L206:
        r11 = false;
        goto L207
    L200:
        r9 = false;
        goto L201
    L194:
        r8 = r40;
        goto L196
    L191:
        r5 = r7;
        goto L192
    L264:
        r115 = r32;
        r66 = r42;
        r67 = r15;
        r67.skipToGroupEnd();
        r118 = r40;
        r68 = r7;
        goto L265
    L183:
        if ((599187 & r1) != 599186) goto L186;
        r4 = false;
        goto L188
    L174:
        if ((r50 & 1572864) != 0) goto L180;
        if (r15.changedInstance(r47) == false) goto L178;
        int r120 = 1048576;
    L179:
        r17 = r17 | r120;
        goto L180
    L178:
        r120 = 524288;
        goto L179
    L162:
        int r410 = r0;
        if ((r50 & 196608) == 0) goto L165;
        r17 = r410;
        goto L171
    L165:
        if (r15.changed(r46) == false) goto L167;
        int r121 = 131072;
    L168:
        r17 = r410 | r121;
        goto L171
    L167:
        r121 = 65536;
        goto L168
    L152:
        if ((r50 & 24576) != 0) goto L160;
        if (r15.changed(r45) == true) goto L157;
        r18 = 8192;
    L157:
        r0 = r0 | r18;
        goto L160
    L141:
        if ((r50 & 3072) != 0) goto L149;
        if (r15.changed(r44) == true) goto L146;
        r19 = 1024;
    L146:
        r0 = r0 | r19;
        goto L149
    L130:
        if ((r50 & 384) != 0) goto L138;
        if (r15.changedInstance(r43) == true) goto L135;
        r16 = 128;
    L135:
        r0 = r0 | r16;
        goto L138
    L120:
        if ((r50 & 48) != 0) goto L126;
        if (r15.changedInstance(r42) == false) goto L124;
        int r210 = 32;
    L125:
        r28 = r28 | r210;
        goto L126
    L124:
        r210 = 16;
        goto L125
    L109:
        if ((r50 & 6) == 0) goto L111;
        r28 = r50;
        goto L117
    L111:
        if (r15.changed(r41) == false) goto L113;
        int r211 = 4;
    L114:
        r28 = r50 | r211;
        goto L117
    L113:
        r211 = 2;
        goto L114
    L99:
        if ((r49 & 805306368) != 0) goto L106;
        if (r15.changed(r40) == false) goto L103;
        int r212 = 536870912;
    L104:
        r3 = r3 | r212;
        goto L106
    L103:
        r212 = 268435456;
        goto L104
    L88:
        r7 = r39;
        if ((r49 & 100663296) != 0) goto L95;
        if (r15.changed(r7) == false) goto L93;
        int r213 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L94:
        r3 = r3 | r213;
        goto L95
    L93:
        r213 = 33554432;
        goto L94
    L78:
        if ((12582912 & r49) != 0) goto L85;
        if (r15.changed(r38) == false) goto L82;
        int r214 = 8388608;
    L83:
        r3 = r3 | r214;
        goto L85
    L82:
        r214 = 4194304;
        goto L83
    L68:
        if ((r49 & 1572864) != 0) goto L75;
        if (r15.changed(r37) == false) goto L72;
        int r71 = 1048576;
    L73:
        r3 = r3 | r71;
        goto L75
    L72:
        r71 = 524288;
        goto L73
    L58:
        if ((r49 & 196608) != 0) goto L65;
        if (r15.changed(r36) == false) goto L62;
        int r72 = 131072;
    L63:
        r3 = r3 | r72;
        goto L65
    L62:
        r72 = 65536;
        goto L63
    L48:
        if ((r49 & 24576) != 0) goto L55;
        if (r15.changed(r35.ordinal()) == false) goto L52;
        int r73 = 16384;
    L53:
        r3 = r3 | r73;
        goto L55
    L52:
        r73 = 8192;
        goto L53
    L38:
        if ((r49 & 3072) != 0) goto L44;
        if (r15.changed(r34) == false) goto L42;
        int r74 = 2048;
    L43:
        r3 = r3 | r74;
        goto L44
    L42:
        r74 = 1024;
        goto L43
    L27:
        if ((r49 & 384) != 0) goto L34;
        if (r15.changed(r33) == false) goto L31;
        int r122 = 256;
    L32:
        r3 = r3 | r122;
        goto L34
    L31:
        r122 = 128;
        goto L32
    L17:
        if ((r49 & 48) != 0) goto L23;
        if (r15.changed(r32) == false) goto L21;
        int r75 = 32;
    L22:
        r3 = r3 | r75;
        goto L23
    L21:
        r75 = 16;
        goto L22
    L6:
        if ((r49 & 6) == 0) goto L8;
        r3 = r49;
        goto L14
    L8:
        if (r15.changed(r31) == false) goto L10;
        int r76 = 4;
    L11:
        r3 = r76 | r49;
        goto L14
    L10:
        r76 = 2;
        goto L11
    }

    private static final int Pager_eLwUrMk$lambda$2$lambda$1(PagerState r0) {
        return r0.getPageCount();
    }

    private static final int Pager_eLwUrMk$lambda$4$lambda$3(PagerState r0) {
        return r0.getPageCount();
    }

    private static final Function0<PagerLazyLayoutItemProvider> rememberPagerItemProviderLambda(final PagerState r5, Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> r6, Function1<? super Integer, ? extends Object> r7, final Function0<Integer> r8, Composer r9, int r10) {
        ComposerKt.sourceInformationMarkerStart(r9, 1052364153, "C(rememberPagerItemProviderLambda)N(state,pageContent,key,pageCount)259@10826L33,260@10880L25,261@10917L742:LazyLayoutPager.kt#g6yjnt");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1052364153, r10, -1, "androidx.compose.foundation.pager.rememberPagerItemProviderLambda (LazyLayoutPager.kt:258)");
    L5:
        final State r11 = SnapshotStateKt.rememberUpdatedState(r6, r9, (r10 >> 3) & 14);
        final State r12 = SnapshotStateKt.rememberUpdatedState(r7, r9, (r10 >> 6) & 14);
        ComposerKt.sourceInformationMarkerStart(r9, 2004648543, "CC(remember):LazyLayoutPager.kt#9igjgp");
        boolean r1 = false;
        if (((r10 & 14) ^ 6) <= 4) goto L10;
        if (r9.changed(r5) == false) goto L10;
    L11:
        boolean r0 = true;
    L13:
        boolean r2 = (r0 | r9.changed(r11)) | r9.changed(r12);
        if (((r10 & 7168) ^ 3072) <= 2048) goto L18;
        if (r9.changed(r8) == false) goto L18;
    L19:
        r1 = true;
    L20:
        boolean r13 = r2 | r1;
        Object r3 = r9.rememberedValue();
        if (r13 == false) goto L23;
    L24:
        final State r14 = SnapshotStateKt.derivedStateOf(SnapshotStateKt.referentialEqualityPolicy(), new LazyLayoutPagerKt$$ExternalSyntheticLambda3(r11, r12, r8));
        final State r15 = SnapshotStateKt.derivedStateOf(SnapshotStateKt.referentialEqualityPolicy(), new LazyLayoutPagerKt$$ExternalSyntheticLambda4(r14, r5));
        r3 = (KProperty0) new LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$1(r15);
        r9.updateRememberedValue(r3);
    L25:
        Function0<PagerLazyLayoutItemProvider> r4 = (KProperty0) r3;
        ComposerKt.sourceInformationMarkerEnd(r9);
        if (ComposerKt.isTraceInProgress() == false) goto L28;
        ComposerKt.traceEventEnd();
    L28:
        ComposerKt.sourceInformationMarkerEnd(r9);
        return r4;
    L23:
        if (r3 != Composer.Companion.getEmpty()) goto L25;
    L18:
        if ((r10 & 3072) != 2048) goto L20;
    L10:
        if ((r10 & 6) == 4) goto L11;
        r0 = false;
        goto L13
    }

    private static final PagerLayoutIntervalContent rememberPagerItemProviderLambda$lambda$10$lambda$8(State r1, State r2, Function0 r3) {
        return new PagerLayoutIntervalContent((Function4) r1.getValue(), (Function1) r2.getValue(), ((Number) r3.invoke()).intValue());
    }

    private static final PagerLazyLayoutItemProvider rememberPagerItemProviderLambda$lambda$10$lambda$9(State r2, PagerState r3) {
        PagerLayoutIntervalContent r4 = (PagerLayoutIntervalContent) r2.getValue();
        PagerLayoutIntervalContent r5 = r4;
        return new PagerLazyLayoutItemProvider(r3, r5, new NearestRangeKeyIndexMap(r3.getNearestRange$foundation_release(), r5));
    }

    private static final Modifier dragDirectionDetector(Modifier r2, final PagerState r3) {
        return r2.then(SuspendingPointerInputFilterKt.pointerInput(Modifier.Companion, r3, new AnonymousClass1(r3)));
    }
}
