package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PagerMeasurePolicy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0087\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"rememberPagerMeasurePolicy", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasurePolicy;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "state", "Landroidx/compose/foundation/pager/PagerState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "beyondViewportPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "pageCount", "rememberPagerMeasurePolicy-8u0NR3k", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;IFLandroidx/compose/foundation/pager/PageSize;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasurePolicy;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PagerMeasurePolicyKt {
    /* JADX INFO: renamed from: rememberPagerMeasurePolicy-8u0NR3k, reason: not valid java name */
    public static final LazyLayoutMeasurePolicy m1388rememberPagerMeasurePolicy8u0NR3k(Function0<PagerLazyLayoutItemProvider> r21, PagerState r22, PaddingValues r23, boolean r24, Orientation r25, int r26, float r27, PageSize r28, Alignment.Horizontal r29, Alignment.Vertical r30, SnapPosition r31, CoroutineScope r32, Function0<Integer> r33, Composer r34, int r35, int r36) {
        ComposerKt.sourceInformationMarkerStart(r34, -1294131537, "C(rememberPagerMeasurePolicy)N(itemProviderLambda,state,contentPadding,reverseLayout,orientation,beyondViewportPageCount,pageSpacing:c#ui.unit.Dp,pageSize,horizontalAlignment,verticalAlignment,snapPosition,coroutineScope,pageCount)58@2351L7519:PagerMeasurePolicy.kt#g6yjnt");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1294131537, r35, r36, "androidx.compose.foundation.pager.rememberPagerMeasurePolicy (PagerMeasurePolicy.kt:58)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r34, 1880133646, "CC(remember):PagerMeasurePolicy.kt#9igjgp");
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
        if (r34.changed(r25.ordinal()) == false) goto L34;
    L35:
        boolean r8 = true;
    L37:
        boolean r9 = r7 | r8;
        if (((234881024 & r35) ^ 100663296) <= 67108864) goto L42;
        Alignment.Horizontal r10 = r29;
        if (r34.changed(r10) == false) goto L44;
    L45:
        boolean r11 = true;
    L47:
        boolean r12 = r9 | r11;
        if (((1879048192 & r35) ^ 805306368) <= 536870912) goto L52;
        Alignment.Vertical r13 = r30;
        if (r34.changed(r13) == false) goto L54;
    L55:
        boolean r14 = true;
    L57:
        boolean r15 = r12 | r14;
        if (((3670016 & r35) ^ 1572864) <= 1048576) goto L62;
        float r16 = r27;
        if (r34.changed(r16) == false) goto L64;
    L65:
        boolean r17 = true;
    L67:
        boolean r18 = r15 | r17;
        if (((29360128 & r35) ^ 12582912) <= 8388608) goto L72;
        PageSize r19 = r28;
        if (r34.changed(r19) == false) goto L74;
    L75:
        boolean r110 = true;
    L77:
        boolean r20 = r18 | r110;
        if (((r36 & 14) ^ 6) <= 4) goto L82;
        SnapPosition r111 = r31;
        if (r34.changed(r111) == false) goto L84;
    L85:
        boolean r37 = true;
    L87:
        boolean r38 = r20 | r37;
        if (((r36 & 896) ^ 384) <= 256) goto L92;
        if (r34.changed(r33) == false) goto L92;
    L93:
        boolean r2 = true;
    L95:
        boolean r39 = r2 | r38;
        if (((458752 & r35) ^ 196608) <= 131072) goto L100;
        int r40 = r26;
        if (r34.changed(r40) == false) goto L102;
    L103:
        boolean r41 = true;
    L105:
        boolean r1 = (r39 | r41) | r34.changed(r32);
        PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 r42 = r34.rememberedValue();
        if (r1 == false) goto L108;
    L109:
        Alignment.Vertical r112 = r13;
        r42 = new PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1(r22, r25, r23, r24, r16, r19, r21, r33, r112, r10, r40, r111, r32);
        r34.updateRememberedValue(r42);
    L110:
        LazyLayoutMeasurePolicy r43 = (LazyLayoutMeasurePolicy) r42;
        ComposerKt.sourceInformationMarkerEnd(r34);
        if (ComposerKt.isTraceInProgress() == false) goto L113;
        ComposerKt.traceEventEnd();
    L113:
        ComposerKt.sourceInformationMarkerEnd(r34);
        return r43;
    L108:
        if (r42 != Composer.Companion.getEmpty()) goto L110;
    L102:
        if ((r35 & 196608) == 131072) goto L103;
        r41 = false;
        goto L105
    L100:
        r40 = r26;
    L92:
        if ((r36 & 384) == 256) goto L93;
        r2 = false;
    L84:
        if ((r36 & 6) == 4) goto L85;
        r37 = false;
        goto L87
    L82:
        r111 = r31;
    L74:
        if ((12582912 & r35) == 8388608) goto L75;
        r110 = false;
        goto L77
    L72:
        r19 = r28;
    L64:
        if ((1572864 & r35) == 1048576) goto L65;
        r17 = false;
        goto L67
    L62:
        r16 = r27;
    L54:
        if ((805306368 & r35) == 536870912) goto L55;
        r14 = false;
        goto L57
    L52:
        r13 = r30;
    L44:
        if ((100663296 & r35) == 67108864) goto L45;
        r11 = false;
        goto L47
    L42:
        r10 = r29;
    L34:
        if ((r35 & 24576) == 16384) goto L35;
        r8 = false;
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
}
