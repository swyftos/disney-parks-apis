package androidx.compose.animation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SingleValueAnimation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"animateColorAsState", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "targetValue", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "label", "", "finishedListener", "Lkotlin/Function1;", "", "animateColorAsState-euL9pac", "(JLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateColorAsState-KTwxG1Y", "(JLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "colorDefaultSpring", "Landroidx/compose/animation/core/SpringSpec;", "Animatable", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector4D;", "initialValue", "Animatable-8_81llA", "(J)Landroidx/compose/animation/core/Animatable;", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SingleValueAnimationKt {
    private static final SpringSpec<Color> colorDefaultSpring = null;

    /* JADX INFO: renamed from: animateColorAsState-euL9pac, reason: not valid java name */
    public static final State<Color> m204animateColorAsStateeuL9pac(long r9, AnimationSpec<Color> r11, String r12, Function1<? super Color, Unit> r13, Composer r14, int r15, int r16) {
        ComposerKt.sourceInformationMarkerStart(r14, -451899108, "C(animateColorAsState)P(3:c#ui.graphics.Color!1,2)63@2906L84,64@3002L157:SingleValueAnimation.kt#xbi5r1");
        if ((r16 & 2) == 0) goto L5;
        SpringSpec<Color> r1 = colorDefaultSpring;
    L7:
        if ((r16 & 4) == 0) goto L9;
        String r4 = "ColorAnimation";
    L11:
        if ((r16 & 8) == 0) goto L13;
        Function1<? super Color, Unit> r5 = null;
    L15:
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventStart(-451899108, r15, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)");
    L17:
        ColorSpace r2 = Color.getColorSpace-impl(r9);
        ComposerKt.sourceInformationMarkerStart(r14, -483337392, "CC(remember):SingleValueAnimation.kt#9igjgp");
        boolean r3 = r14.changed(r2);
        Object r6 = r14.rememberedValue();
        if (r3 == false) goto L20;
    L21:
        r6 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(Color.getColorSpace-impl(r9));
        r14.updateRememberedValue(r6);
    L22:
        ComposerKt.sourceInformationMarkerEnd(r14);
        int r0 = r15 << 6;
        State<Color> r7 = AnimateAsStateKt.animateValueAsState(Color.box-impl(r9), (TwoWayConverter) r6, r1, null, r4, r5, r14, (((r15 & 14) | ((r15 << 3) & 896)) | (57344 & r0)) | (r0 & 458752), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L25;
        ComposerKt.traceEventEnd();
    L25:
        ComposerKt.sourceInformationMarkerEnd(r14);
        return r7;
    L20:
        if (r6 != Composer.Companion.getEmpty()) goto L22;
    L13:
        r5 = r13;
        goto L15
    L9:
        r4 = r12;
        goto L11
    L5:
        r1 = r11;
        goto L7
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* JADX INFO: renamed from: animateColorAsState-KTwxG1Y, reason: not valid java name */
    public static final /* synthetic */ State m203animateColorAsStateKTwxG1Y(long r11, SpringSpec<Color> r13, Function1 r14, Composer r15, int r16, int r17) {
        ComposerKt.sourceInformationMarkerStart(r15, -1942442407, "C(animateColorAsState)P(2:c#ui.graphics.Color)83@3489L84:SingleValueAnimation.kt#xbi5r1");
        if ((r17 & 2) == 0) goto L5;
        r13 = colorDefaultSpring;
    L5:
        AnimationSpec r5 = r13;
        if ((r17 & 4) == 0) goto L8;
        r14 = null;
    L8:
        Function1 r7 = r14;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-1942442407, r16, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:82)");
    L11:
        State<Color> r12 = m204animateColorAsStateeuL9pac(r11, r5, null, r7, r15, (r16 & 126) | ((r16 << 3) & 7168), 4);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r15);
        return r12;
    }

    static {
        colorDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
    }

    /* JADX INFO: renamed from: Animatable-8_81llA, reason: not valid java name */
    public static final Animatable<Color, AnimationVector4D> m202Animatable8_81llA(long r7) {
        Object r3 = null;
        String r4 = null;
        return new Animatable(Color.box-impl(r7), (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(Color.getColorSpace-impl(r7)), r3, r4, 12, null);
    }
}
