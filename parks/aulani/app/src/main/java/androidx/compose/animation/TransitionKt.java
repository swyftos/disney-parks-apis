package androidx.compose.animation;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0082\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042*\b\n\u0010\u0005\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2&\u0010\r\u001a\"\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\b\tH\u0087\b¢\u0006\u0002\u0010\u0011\u001aA\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"animateColor", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "S", "Landroidx/compose/animation/core/Transition;", "transitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "label", "", "targetValueByState", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "state", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/InfiniteTransition;", "initialValue", "targetValue", "animationSpec", "Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "animateColor-DTcfvLk", "(Landroidx/compose/animation/core/InfiniteTransition;JJLandroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateColor-RIQooxk", "(Landroidx/compose/animation/core/InfiniteTransition;JJLandroidx/compose/animation/core/InfiniteRepeatableSpec;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TransitionKt {
    public static final <S> State<Color> animateColor(final Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Color>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, Color> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, -64433887, "CC(animateColor)P(2)67@3230L31,68@3297L58,70@3368L70:Transition.kt#xbi5r1");
        if ((r22 & 1) == 0) goto L5;
        AnonymousClass1 r2 = AnonymousClass1.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "ColorAnimation";
    L10:
        ColorSpace r3 = Color.getColorSpace-impl(((Color) r19.invoke(r16.getTargetState(), r20, Integer.valueOf((r21 >> 6) & 112))).unbox-impl());
        ComposerKt.sourceInformationMarkerStart(r20, -1791410757, "CC(remember):Transition.kt#9igjgp");
        boolean r4 = r20.changed(r3);
        Object r8 = r20.rememberedValue();
        if (r4 == false) goto L13;
    L14:
        r8 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(r3);
        r20.updateRememberedValue(r8);
    L15:
        TwoWayConverter r6 = (TwoWayConverter) r8;
        ComposerKt.sourceInformationMarkerEnd(r20);
        int r9 = r21 << 3;
        int r7 = (((r21 & 14) | (r9 & 896)) | (r9 & 7168)) | (r9 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L40;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r7 & 14) ^ 6) <= 4) goto L22;
        if (r20.changed(r16) == false) goto L22;
    L23:
        boolean r10 = true;
    L25:
        Object r12 = r20.rememberedValue();
        if (r10 == false) goto L28;
    L29:
        Snapshot.Companion r11 = Snapshot.Companion;
        Snapshot r13 = r11.getCurrentThreadSnapshot();
        if (r13 == null) goto L32;
        Function1 r14 = r13.getReadObserver();
    L33:
        Snapshot r15 = r11.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L37
        r11.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L36:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L41:
        int r23 = (r7 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r23));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r7 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L46;
        if (r20.changed(r16) == false) goto L46;
    L47:
        boolean r114 = true;
    L49:
        Object r24 = r20.rememberedValue();
        if (r114 == false) goto L52;
    L53:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateColor$$inlined$animateValue$1(r16));
        r20.updateRememberedValue(r24);
    L54:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r24).getValue(), r20, Integer.valueOf(r23));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L59;
        if (r20.changed(r16) == false) goto L59;
    L60:
        boolean r25 = true;
    L62:
        Object r26 = r20.rememberedValue();
        if (r25 == false) goto L65;
    L66:
        r26 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateColor$$inlined$animateValue$2(r16));
        r20.updateRememberedValue(r26);
    L67:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<Color> r0 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r26).getValue(), r20, Integer.valueOf((r7 >> 3) & 112)), r6, r5, r20, r112 | ((r7 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L65:
        if (r26 != Composer.Companion.getEmpty()) goto L67;
    L59:
        if ((r7 & 6) == 4) goto L60;
        r25 = false;
        goto L62
    L52:
        if (r24 != Composer.Companion.getEmpty()) goto L54;
    L46:
        if ((r7 & 6) == 4) goto L47;
        r114 = false;
    L37:
        th = move-exception;
        r11.restoreNonObservable(r13, r15, r14);
        throw th;
    L32:
        r14 = null;
        goto L33
    L28:
        if (r12 != Composer.Companion.getEmpty()) goto L36;
    L22:
        if ((r7 & 6) == 4) goto L23;
        r10 = false;
        goto L25
    L40:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L41
    L13:
        if (r8 != Composer.Companion.getEmpty()) goto L15;
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    /* JADX INFO: renamed from: animateColor-DTcfvLk, reason: not valid java name */
    public static final State<Color> m227animateColorDTcfvLk(InfiniteTransition r9, long r10, long r12, InfiniteRepeatableSpec<Color> r14, String r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, 1901963533, "C(animateColor)P(1:c#ui.graphics.Color,3:c#ui.graphics.Color)98@4599L60,99@4671L72:Transition.kt#xbi5r1");
        if ((r18 & 8) == 0) goto L5;
        r15 = "ColorAnimation";
    L5:
        String r5 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventStart(1901963533, r17, -1, "androidx.compose.animation.animateColor (Transition.kt:97)");
    L8:
        ComposerKt.sourceInformationMarkerStart(r16, -1869105431, "CC(remember):Transition.kt#9igjgp");
        Object r19 = r16.rememberedValue();
        if (r19 != Composer.Companion.getEmpty()) goto L11;
        r19 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(Color.getColorSpace-impl(r12));
        r16.updateRememberedValue(r19);
    L11:
        ComposerKt.sourceInformationMarkerEnd(r16);
        Color r1 = Color.box-impl(r10);
        Color r2 = Color.box-impl(r12);
        int r11 = (((InfiniteTransition.$stable | (r17 & 14)) | (r17 & 112)) | (r17 & 896)) | (InfiniteRepeatableSpec.$stable << 12);
        int r13 = r17 << 3;
        State<Color> r20 = InfiniteTransitionKt.animateValue(r9, r1, r2, (TwoWayConverter) r19, r14, r5, r16, (r11 | (57344 & r13)) | (r13 & 458752), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r20;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animateColor APIs now have a new label parameter added.")
    /* JADX INFO: renamed from: animateColor-RIQooxk, reason: not valid java name */
    public static final /* synthetic */ State m228animateColorRIQooxk(InfiniteTransition r13, long r14, long r16, InfiniteRepeatableSpec r18, Composer r19, int r20) {
        ComposerKt.sourceInformationMarkerStart(r19, 1400583834, "C(animateColor)P(1:c#ui.graphics.Color,2:c#ui.graphics.Color)112@5044L164:Transition.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1400583834, r20, -1, "androidx.compose.animation.animateColor (Transition.kt:112)");
    L5:
        State<Color> r15 = m227animateColorDTcfvLk(r13, r14, r16, r18, "ColorAnimation", r19, (((((InfiniteTransition.$stable | 24576) | (r20 & 14)) | (r20 & 112)) | (r20 & 896)) | (InfiniteRepeatableSpec.$stable << 9)) | (r20 & 7168), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r19);
        return r15;
    }
}
