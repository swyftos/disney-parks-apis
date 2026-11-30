package androidx.compose.foundation.pager;

import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/pager/PagerDefaults;", "", "<init>", "()V", "flingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "state", "Landroidx/compose/foundation/pager/PagerState;", "pagerSnapDistance", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "snapPositionalThreshold", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/pager/PagerSnapDistance;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;FLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "BeyondViewportPageCount", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PagerDefaults {
    public static final int $stable = 0;
    public static final int BeyondViewportPageCount = 0;
    public static final PagerDefaults INSTANCE = null;

    public static /* synthetic */ float $r8$lambda$Booc6kEDFmPEFJXAY5aiyoiG1a8(PagerState r0, LayoutDirection r1, float r2, float r3, float r4, float r5) {
        return flingBehavior$lambda$2$lambda$1(r0, r1, r2, r3, r4, r5);
    }

    static {
        INSTANCE = new PagerDefaults();
    }

    private PagerDefaults() {
    }

    public final TargetedFlingBehavior flingBehavior(final PagerState r6, PagerSnapDistance r7, DecayAnimationSpec<Float> r8, SpringSpec r9, final float r10, Composer r11, int r12, int r13) {
        ComposerKt.sourceInformationMarkerStart(r11, 1559769181, "C(flingBehavior)N(state,pagerSnapDistance,decayAnimationSpec,snapAnimationSpec,snapPositionalThreshold)376@20887L26,388@21487L7,389@21546L7,390@21569L1058:Pager.kt#g6yjnt");
        boolean r1 = true;
        if ((r13 & 2) == 0) goto L6;
        r7 = PagerSnapDistance.Companion.atMost(1);
    L6:
        if ((r13 & 4) == 0) goto L9;
        r8 = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(r11, 0);
    L9:
        if ((r13 & 8) == 0) goto L12;
        r9 = AnimationSpecKt.spring$default(0.0f, 400.0f, Float.valueOf(VisibilityThresholdsKt.getVisibilityThreshold(IntCompanionObject.INSTANCE)), 1, null);
    L12:
        if ((r13 & 16) == 0) goto L15;
        r10 = 0.5f;
    L15:
        if (ComposerKt.isTraceInProgress() == false) goto L18;
        ComposerKt.traceEventStart(1559769181, r12, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:383)");
    L18:
        if (0.0f <= r10) goto L20;
    L22:
        boolean r5 = false;
    L23:
        if (r5 == true) goto L25;
        InlineClassHelperKt.throwIllegalArgumentException("snapPositionalThreshold should be a number between 0 and 1. You've specified " + r10);
    L25:
        CompositionLocal r14 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r11, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r15 = r11.consume(r14);
        ComposerKt.sourceInformationMarkerEnd(r11);
        Density r16 = (Density) r15;
        CompositionLocal r3 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r11, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r17 = r11.consume(r3);
        ComposerKt.sourceInformationMarkerEnd(r11);
        final Enum r18 = (LayoutDirection) r17;
        ComposerKt.sourceInformationMarkerStart(r11, -5374273, "CC(remember):Pager.kt#9igjgp");
        if (((r12 & 14) ^ 6) <= 4) goto L30;
        if (r11.changed(r6) == false) goto L30;
    L31:
        boolean r0 = true;
    L33:
        boolean r2 = (r0 | r11.changed(r8)) | r11.changed(r9);
        if (((r12 & 112) ^ 48) <= 32) goto L38;
        if (r11.changed(r7) == false) goto L38;
    L41:
        boolean r19 = (r11.changed(r16) | (r2 | r1)) | r11.changed(r18.ordinal());
        Object r110 = r11.rememberedValue();
        if (r19 == false) goto L44;
    L45:
        r110 = SnapFlingBehaviorKt.snapFlingBehavior(PagerSnapLayoutInfoProviderKt.SnapLayoutInfoProvider(r6, r7, new PagerDefaults$$ExternalSyntheticLambda0(r6, r18, r10)), r8, r9);
        r11.updateRememberedValue(r110);
    L46:
        TargetedFlingBehavior r111 = (TargetedFlingBehavior) r110;
        ComposerKt.sourceInformationMarkerEnd(r11);
        if (ComposerKt.isTraceInProgress() == false) goto L49;
        ComposerKt.traceEventEnd();
    L49:
        ComposerKt.sourceInformationMarkerEnd(r11);
        return r111;
    L44:
        if (r110 != Composer.Companion.getEmpty()) goto L46;
    L38:
        if ((r12 & 48) == 32) goto L41;
        r1 = false;
    L30:
        if ((r12 & 6) == 4) goto L31;
        r0 = false;
        goto L33
    L20:
        if (r10 > 1.0f) goto L22;
        r5 = true;
        goto L23
    }

    private static final float flingBehavior$lambda$2$lambda$1(PagerState r0, LayoutDirection r1, float r2, float r3, float r4, float r5) {
        return PagerSnapLayoutInfoProviderKt.calculateFinalSnappingBound(r0, r1, r2, r3, r4, r5);
    }

    public final NestedScrollConnection pageNestedScrollConnection(PagerState r5, Orientation r6, Composer r7, int r8) {
        ComposerKt.sourceInformationMarkerStart(r7, 877583120, "C(pageNestedScrollConnection)N(state,orientation)433@23098L107:Pager.kt#g6yjnt");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(877583120, r8, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:432)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r7, 1543793403, "CC(remember):Pager.kt#9igjgp");
        boolean r0 = false;
        if (((r8 & 14) ^ 6) <= 4) goto L10;
        if (r7.changed(r5) == false) goto L10;
    L11:
        boolean r4 = true;
    L14:
        if (((r8 & 112) ^ 48) <= 32) goto L18;
        if (r7.changed(r6.ordinal()) == false) goto L18;
    L19:
        r0 = true;
    L20:
        boolean r9 = r4 | r0;
        Object r10 = r7.rememberedValue();
        if (r9 == false) goto L23;
    L24:
        r10 = new DefaultPagerNestedScrollConnection(r5, r6);
        r7.updateRememberedValue(r10);
    L25:
        DefaultPagerNestedScrollConnection r11 = (DefaultPagerNestedScrollConnection) r10;
        ComposerKt.sourceInformationMarkerEnd(r7);
        if (ComposerKt.isTraceInProgress() == false) goto L28;
        ComposerKt.traceEventEnd();
    L28:
        ComposerKt.sourceInformationMarkerEnd(r7);
        return r11;
    L23:
        if (r10 != Composer.Companion.getEmpty()) goto L25;
    L18:
        if ((r8 & 48) != 32) goto L20;
    L10:
        if ((r8 & 6) == 4) goto L11;
        r4 = false;
        goto L14
    }
}
