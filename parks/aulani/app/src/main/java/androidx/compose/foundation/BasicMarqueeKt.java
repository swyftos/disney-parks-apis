package androidx.compose.foundation;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.StartOffset;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: compiled from: BasicMarquee.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001aE\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0003H\u0002\u001a\u0015\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"basicMarquee", "Landroidx/compose/ui/Modifier;", "iterations", "", "animationMode", "Landroidx/compose/foundation/MarqueeAnimationMode;", "repeatDelayMillis", "initialDelayMillis", "spacing", "Landroidx/compose/foundation/MarqueeSpacing;", "velocity", "Landroidx/compose/ui/unit/Dp;", "basicMarquee-1Mj1MLw", "(Landroidx/compose/ui/Modifier;IIIILandroidx/compose/foundation/MarqueeSpacing;F)Landroidx/compose/ui/Modifier;", "createMarqueeAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "targetValue", "delayMillis", "density", "Landroidx/compose/ui/unit/Density;", "createMarqueeAnimationSpec-Z4HSEVQ", "(IFIIFLandroidx/compose/ui/unit/Density;)Landroidx/compose/animation/core/AnimationSpec;", "velocityBasedTween", "Landroidx/compose/animation/core/TweenSpec;", "MarqueeSpacing", "MarqueeSpacing-0680j_4", "(F)Landroidx/compose/foundation/MarqueeSpacing;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicMarqueeKt {
    public static /* synthetic */ int $r8$lambda$KcvXG22a4rRt6CKr32crVmFegXs(float r0, Density r1, int r2, int r3) {
        return MarqueeSpacing_0680j_4$lambda$1(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: access$createMarqueeAnimationSpec-Z4HSEVQ, reason: not valid java name */
    public static final /* synthetic */ AnimationSpec m353access$createMarqueeAnimationSpecZ4HSEVQ(int r0, float r1, int r2, int r3, float r4, Density r5) {
        return m356createMarqueeAnimationSpecZ4HSEVQ(r0, r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: basicMarquee-1Mj1MLw$default, reason: not valid java name */
    public static /* synthetic */ Modifier m355basicMarquee1Mj1MLw$default(Modifier r0, int r1, int r2, int r3, int r4, MarqueeSpacing r5, float r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r1 = MarqueeDefaults.INSTANCE.getIterations();
    L6:
        if ((r7 & 2) == 0) goto L9;
        r2 = MarqueeAnimationMode.Companion.m451getImmediatelyZbEOnfQ();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r3 = MarqueeDefaults.INSTANCE.getRepeatDelayMillis();
    L12:
        if ((r7 & 8) == 0) goto L18;
        if (MarqueeAnimationMode.m447equalsimpl0(r2, MarqueeAnimationMode.Companion.m451getImmediatelyZbEOnfQ()) == false) goto L16;
        r4 = r3;
        goto L18
    L16:
        r4 = 0;
    L18:
        if ((r7 & 16) == 0) goto L21;
        r5 = MarqueeDefaults.INSTANCE.getSpacing();
    L21:
        if ((r7 & 32) == 0) goto L23;
        r6 = MarqueeDefaults.INSTANCE.m453getVelocityD9Ej5fM();
    L23:
        MarqueeSpacing r9 = r5;
        float r10 = r6;
        int r11 = r3;
        int r12 = r4;
        return m354basicMarquee1Mj1MLw(r0, r1, r2, r11, r12, r9, r10);
    }

    /* JADX INFO: renamed from: basicMarquee-1Mj1MLw, reason: not valid java name */
    public static final Modifier m354basicMarquee1Mj1MLw(Modifier r8, int r9, int r10, int r11, int r12, MarqueeSpacing r13, float r14) {
        return r8.then(new MarqueeModifierElement(r9, r10, r11, r12, r13, r14, null));
    }

    /* JADX INFO: renamed from: createMarqueeAnimationSpec-Z4HSEVQ, reason: not valid java name */
    private static final AnimationSpec<Float> m356createMarqueeAnimationSpecZ4HSEVQ(int r7, float r8, int r9, int r10, float r11, Density r12) {
        TweenSpec<Float> r13 = velocityBasedTween(Math.abs(r12.toPx-0680j_4(r11)), r8, r10);
        long r2 = StartOffset.m276constructorimpl$default((-r10) + r9, 0, 2, null);
        if (r7 != Integer.MAX_VALUE) goto L7;
        return AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(r13, null, r2, 2, null);
    L7:
        return AnimationSpecKt.m243repeatable91I0pcU$default(r7, r13, null, r2, 4, null);
    }

    private static final TweenSpec<Float> velocityBasedTween(float r1, float r2, int r3) {
        return AnimationSpecKt.tween((int) Math.ceil(r2 / (r1 / 1000.0f)), r3, EasingKt.getLinearEasing());
    }

    /* JADX INFO: renamed from: MarqueeSpacing-0680j_4, reason: not valid java name */
    public static final MarqueeSpacing m352MarqueeSpacing0680j_4(final float r1) {
        return new BasicMarqueeKt$$ExternalSyntheticLambda0(r1);
    }

    private static final int MarqueeSpacing_0680j_4$lambda$1(float r0, Density r1, int r2, int r3) {
        return r1.roundToPx-0680j_4(r0);
    }
}
