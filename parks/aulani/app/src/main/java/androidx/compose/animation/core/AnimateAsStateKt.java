package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: AnimateAsState.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aW\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\u000e\u001aO\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0005\u001a\u00020\u00102\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aO\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\u0006\u0010\u0005\u001a\u00020\u00152\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00150\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aO\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\u0006\u0010\u0005\u001a\u00020\u001a2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001b\u0010\u0017\u001aM\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\u0006\u0010\u0005\u001a\u00020\u001e2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\u001f\u001aM\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00042\u0006\u0010\u0005\u001a\u00020\"2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\"0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0002\u0010#\u001aO\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00042\u0006\u0010\u0005\u001a\u00020&2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020&0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b'\u0010\u0017\u001aO\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00042\u0006\u0010\u0005\u001a\u00020*2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020*0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b+\u0010\u0017\u001a}\u0010-\u001a\b\u0012\u0004\u0012\u0002H.0\u0004\"\u0004\b\u0000\u0010.\"\b\b\u0001\u0010/*\u0002002\u0006\u0010\u0005\u001a\u0002H.2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u0002H.\u0012\u0004\u0012\u0002H/022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H.0\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u0001H.2\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u0002H.\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0002\u00103\u001aM\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00022\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0002\u00104\u001aE\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0005\u001a\u00020\u00102\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b5\u00106\u001aE\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\u0006\u0010\u0005\u001a\u00020\u00152\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00150\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b7\u00108\u001aE\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\u0006\u0010\u0005\u001a\u00020\u001a2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b9\u00108\u001aC\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\u0006\u0010\u0005\u001a\u00020\u001e2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0002\u0010:\u001aC\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00042\u0006\u0010\u0005\u001a\u00020\"2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\"0\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0002\u0010;\u001aE\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00042\u0006\u0010\u0005\u001a\u00020&2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020&0\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b<\u00108\u001aE\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00042\u0006\u0010\u0005\u001a\u00020*2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020*0\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b=\u00108\u001as\u0010-\u001a\b\u0012\u0004\u0012\u0002H.0\u0004\"\u0004\b\u0000\u0010.\"\b\b\u0001\u0010/*\u0002002\u0006\u0010\u0005\u001a\u0002H.2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u0002H.\u0012\u0004\u0012\u0002H/022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H.0\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u0001H.2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u0002H.\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0002\u0010>\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?²\u0006\u001e\u0010@\u001a\u0010\u0012\u0004\u0012\u0002H.\u0012\u0004\u0012\u00020\r\u0018\u00010\f\"\u0004\b\u0000\u0010.X\u008a\u0084\u0002²\u0006\u0016\u0010A\u001a\b\u0012\u0004\u0012\u0002H.0\u0007\"\u0004\b\u0000\u0010.X\u008a\u0084\u0002"}, d2 = {"defaultAnimation", "Landroidx/compose/animation/core/SpringSpec;", "", "animateFloatAsState", "Landroidx/compose/runtime/State;", "targetValue", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "visibilityThreshold", "label", "", "finishedListener", "Lkotlin/Function1;", "", "(FLandroidx/compose/animation/core/AnimationSpec;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateDpAsState", "Landroidx/compose/ui/unit/Dp;", "animateDpAsState-AjpBEmI", "(FLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "dpDefaultSpring", "animateSizeAsState", "Landroidx/compose/ui/geometry/Size;", "animateSizeAsState-YLp_XPw", "(JLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "sizeDefaultSpring", "animateOffsetAsState", "Landroidx/compose/ui/geometry/Offset;", "animateOffsetAsState-7362WCg", "offsetDefaultSpring", "animateRectAsState", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "rectDefaultSpring", "animateIntAsState", "", "(ILandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "intDefaultSpring", "animateIntOffsetAsState", "Landroidx/compose/ui/unit/IntOffset;", "animateIntOffsetAsState-HyPO7BM", "intOffsetDefaultSpring", "animateIntSizeAsState", "Landroidx/compose/ui/unit/IntSize;", "animateIntSizeAsState-4goxYXU", "intSizeDefaultSpring", "animateValueAsState", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "(FLandroidx/compose/animation/core/AnimationSpec;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateDpAsState-Kz89ssw", "(FLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateSizeAsState-LjSzlW0", "(JLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateOffsetAsState-N6fFfp4", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "(ILandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateIntOffsetAsState-8f6pmRE", "animateIntSizeAsState-zTRF_AQ", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animation-core", "listener", "animSpec"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnimateAsStateKt {
    private static final SpringSpec<Float> defaultAnimation = null;
    private static final SpringSpec<Dp> dpDefaultSpring = null;
    private static final SpringSpec<Integer> intDefaultSpring = null;
    private static final SpringSpec<IntOffset> intOffsetDefaultSpring = null;
    private static final SpringSpec<IntSize> intSizeDefaultSpring = null;
    private static final SpringSpec<Offset> offsetDefaultSpring = null;
    private static final SpringSpec<Rect> rectDefaultSpring = null;
    private static final SpringSpec<Size> sizeDefaultSpring = null;

    public static /* synthetic */ Unit $r8$lambda$B0Q2UnbzA7OsNrGUFwFT2kqJtV0(Channel r0, Object r1) {
        return animateValueAsState$lambda$9$lambda$8(r0, r1);
    }

    public static final /* synthetic */ Function1 access$animateValueAsState$lambda$4(State r0) {
        return animateValueAsState$lambda$4(r0);
    }

    public static final /* synthetic */ AnimationSpec access$animateValueAsState$lambda$6(State r0) {
        return animateValueAsState$lambda$6(r0);
    }

    static {
        defaultAnimation = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        dpDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, Dp.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(Dp.Companion)), 3, null);
        sizeDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, Size.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(Size.Companion)), 3, null);
        offsetDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, Offset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(Offset.Companion)), 3, null);
        rectDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, VisibilityThresholdsKt.getVisibilityThreshold(Rect.Companion), 3, null);
        intDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, Integer.valueOf(VisibilityThresholdsKt.getVisibilityThreshold(IntCompanionObject.INSTANCE)), 3, null);
        intOffsetDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 3, null);
        intSizeDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, IntSize.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 3, null);
    }

    public static final State<Float> animateFloatAsState(float r9, SpringSpec r10, float r11, String r12, Function1<? super Float, Unit> r13, Composer r14, int r15, int r16) {
        ComposerKt.sourceInformationMarkerStart(r14, 668842840, "C(animateFloatAsState)N(targetValue,animationSpec,visibilityThreshold,label,finishedListener)74@3329L174:AnimateAsState.kt#pdpnli");
        if ((r16 & 2) == 0) goto L6;
        r10 = defaultAnimation;
    L6:
        if ((r16 & 4) == 0) goto L9;
        r11 = 0.01f;
    L9:
        if ((r16 & 8) == 0) goto L11;
        r12 = "FloatAnimation";
    L11:
        String r4 = r12;
        if ((r16 & 16) == 0) goto L14;
        Function1<? super Float, Unit> r5 = null;
    L16:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(668842840, r15, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:67)");
    L19:
        if (r10 != defaultAnimation) goto L34;
        r14.startReplaceGroup(1144108831);
        ComposerKt.sourceInformation(r14, "70@3181L83");
        ComposerKt.sourceInformationMarkerStart(r14, -1487113493, "CC(remember):AnimateAsState.kt#9igjgp");
        if (((r15 & 896) ^ 384) <= 256) goto L25;
        if (r14.changed(r11) == false) goto L25;
    L26:
        boolean r17 = true;
    L28:
        Object r18 = r14.rememberedValue();
        if (r17 == false) goto L31;
    L32:
        r18 = AnimationSpecKt.spring$default(0.0f, 0.0f, Float.valueOf(r11), 3, null);
        r14.updateRememberedValue(r18);
    L33:
        ComposerKt.sourceInformationMarkerEnd(r14);
        r14.endReplaceGroup();
        r10 = (SpringSpec) r18;
    L35:
        Float r19 = Float.valueOf(r9);
        TwoWayConverter<Float, AnimationVector1D> r1 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        Float r3 = Float.valueOf(r11);
        int r110 = r15 << 3;
        State<Float> r20 = animateValueAsState(r19, r1, r10, r3, r4, r5, r14, (((r15 & 14) | (r110 & 7168)) | (57344 & r110)) | (r110 & 458752), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L38;
        ComposerKt.traceEventEnd();
    L38:
        ComposerKt.sourceInformationMarkerEnd(r14);
        return r20;
    L31:
        if (r18 != Composer.Companion.getEmpty()) goto L33;
    L25:
        if ((r15 & 384) == 256) goto L26;
        r17 = false;
        goto L28
    L34:
        r14.startReplaceGroup(1144218757);
        r14.endReplaceGroup();
        goto L35
    L14:
        r5 = r13;
        goto L16
    }

    /* JADX INFO: renamed from: animateDpAsState-AjpBEmI, reason: not valid java name */
    public static final State<Dp> m230animateDpAsStateAjpBEmI(float r12, SpringSpec<Dp> r13, String r14, Function1<? super Dp, Unit> r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, -1407150062, "C(animateDpAsState)N(targetValue:c#ui.unit.Dp,animationSpec,label,finishedListener)112@5031L166:AnimateAsState.kt#pdpnli");
        if ((r18 & 2) == 0) goto L5;
        r13 = dpDefaultSpring;
    L5:
        AnimationSpec<Dp> r5 = r13;
        if ((r18 & 4) == 0) goto L8;
        r14 = "DpAnimation";
    L8:
        String r7 = r14;
        if ((r18 & 8) == 0) goto L11;
        r15 = null;
    L11:
        Function1<? super Dp, Unit> r8 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(-1407150062, r17, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:111)");
    L14:
        Dp r3 = Dp.box-impl(r12);
        TwoWayConverter<Dp, AnimationVector1D> r4 = VectorConvertersKt.getVectorConverter(Dp.Companion);
        int r19 = (r17 & 14) | ((r17 << 3) & 896);
        int r110 = r17 << 6;
        State<Dp> r111 = animateValueAsState(r3, r4, r5, null, r7, r8, r16, (r19 | (57344 & r110)) | (r110 & 458752), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r111;
    }

    /* JADX INFO: renamed from: animateSizeAsState-YLp_XPw, reason: not valid java name */
    public static final State<Size> m239animateSizeAsStateYLp_XPw(long r12, SpringSpec<Size> r14, String r15, Function1<? super Size, Unit> r16, Composer r17, int r18, int r19) {
        ComposerKt.sourceInformationMarkerStart(r17, 1374633148, "C(animateSizeAsState)N(targetValue:c#ui.geometry.Size,animationSpec,label,finishedListener)153@6870L168:AnimateAsState.kt#pdpnli");
        if ((r19 & 2) == 0) goto L5;
        r14 = sizeDefaultSpring;
    L5:
        AnimationSpec<Size> r5 = r14;
        if ((r19 & 4) == 0) goto L8;
        r15 = "SizeAnimation";
    L8:
        String r7 = r15;
        if ((r19 & 8) == 0) goto L11;
        Function1<? super Size, Unit> r8 = null;
    L13:
        if (ComposerKt.isTraceInProgress() == false) goto L15;
        ComposerKt.traceEventStart(1374633148, r18, -1, "androidx.compose.animation.core.animateSizeAsState (AnimateAsState.kt:152)");
    L15:
        int r13 = r18 << 6;
        State<Size> r110 = animateValueAsState(Size.box-impl(r12), VectorConvertersKt.getVectorConverter(Size.Companion), r5, null, r7, r8, r17, (((r18 & 14) | ((r18 << 3) & 896)) | (57344 & r13)) | (r13 & 458752), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L18;
        ComposerKt.traceEventEnd();
    L18:
        ComposerKt.sourceInformationMarkerEnd(r17);
        return r110;
    L11:
        r8 = r16;
        goto L13
    }

    /* JADX INFO: renamed from: animateOffsetAsState-7362WCg, reason: not valid java name */
    public static final State<Offset> m236animateOffsetAsState7362WCg(long r12, SpringSpec<Offset> r14, String r15, Function1<? super Offset, Unit> r16, Composer r17, int r18, int r19) {
        ComposerKt.sourceInformationMarkerStart(r17, 357896800, "C(animateOffsetAsState)N(targetValue:c#ui.geometry.Offset,animationSpec,label,finishedListener)192@8692L170:AnimateAsState.kt#pdpnli");
        if ((r19 & 2) == 0) goto L5;
        r14 = offsetDefaultSpring;
    L5:
        AnimationSpec<Offset> r5 = r14;
        if ((r19 & 4) == 0) goto L8;
        r15 = "OffsetAnimation";
    L8:
        String r7 = r15;
        if ((r19 & 8) == 0) goto L11;
        Function1<? super Offset, Unit> r8 = null;
    L13:
        if (ComposerKt.isTraceInProgress() == false) goto L15;
        ComposerKt.traceEventStart(357896800, r18, -1, "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:191)");
    L15:
        int r13 = r18 << 6;
        State<Offset> r110 = animateValueAsState(Offset.box-impl(r12), VectorConvertersKt.getVectorConverter(Offset.Companion), r5, null, r7, r8, r17, (((r18 & 14) | ((r18 << 3) & 896)) | (57344 & r13)) | (r13 & 458752), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L18;
        ComposerKt.traceEventEnd();
    L18:
        ComposerKt.sourceInformationMarkerEnd(r17);
        return r110;
    L11:
        r8 = r16;
        goto L13
    }

    public static final State<Rect> animateRectAsState(Rect r12, SpringSpec<Rect> r13, String r14, Function1<? super Rect, Unit> r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, 536062978, "C(animateRectAsState)N(targetValue,animationSpec,label,finishedListener)233@10546L168:AnimateAsState.kt#pdpnli");
        if ((r18 & 2) == 0) goto L5;
        r13 = rectDefaultSpring;
    L5:
        AnimationSpec<Rect> r5 = r13;
        if ((r18 & 4) == 0) goto L8;
        r14 = "RectAnimation";
    L8:
        String r7 = r14;
        if ((r18 & 8) == 0) goto L11;
        r15 = null;
    L11:
        Function1<? super Rect, Unit> r8 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(536062978, r17, -1, "androidx.compose.animation.core.animateRectAsState (AnimateAsState.kt:232)");
    L14:
        TwoWayConverter<Rect, AnimationVector4D> r4 = VectorConvertersKt.getVectorConverter(Rect.Companion);
        int r19 = (r17 & 14) | ((r17 << 3) & 896);
        int r110 = r17 << 6;
        State<Rect> r111 = animateValueAsState(r12, r4, r5, null, r7, r8, r16, (r19 | (57344 & r110)) | (r110 & 458752), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r111;
    }

    public static final State<Integer> animateIntAsState(int r12, SpringSpec<Integer> r13, String r14, Function1<? super Integer, Unit> r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, 428074472, "C(animateIntAsState)N(targetValue,animationSpec,label,finishedListener)271@12268L167:AnimateAsState.kt#pdpnli");
        if ((r18 & 2) == 0) goto L5;
        r13 = intDefaultSpring;
    L5:
        AnimationSpec<Integer> r5 = r13;
        if ((r18 & 4) == 0) goto L8;
        r14 = "IntAnimation";
    L8:
        String r7 = r14;
        if ((r18 & 8) == 0) goto L11;
        r15 = null;
    L11:
        Function1<? super Integer, Unit> r8 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(428074472, r17, -1, "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:270)");
    L14:
        Integer r3 = Integer.valueOf(r12);
        TwoWayConverter<Integer, AnimationVector1D> r4 = VectorConvertersKt.getVectorConverter(IntCompanionObject.INSTANCE);
        int r19 = (r17 & 14) | ((r17 << 3) & 896);
        int r110 = r17 << 6;
        State<Integer> r111 = animateValueAsState(r3, r4, r5, null, r7, r8, r16, (r19 | (57344 & r110)) | (r110 & 458752), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r111;
    }

    /* JADX INFO: renamed from: animateIntOffsetAsState-HyPO7BM, reason: not valid java name */
    public static final State<IntOffset> m233animateIntOffsetAsStateHyPO7BM(long r12, SpringSpec<IntOffset> r14, String r15, Function1<? super IntOffset, Unit> r16, Composer r17, int r18, int r19) {
        ComposerKt.sourceInformationMarkerStart(r17, -696782904, "C(animateIntOffsetAsState)N(targetValue:c#ui.unit.IntOffset,animationSpec,label,finishedListener)310@14118L173:AnimateAsState.kt#pdpnli");
        if ((r19 & 2) == 0) goto L5;
        r14 = intOffsetDefaultSpring;
    L5:
        AnimationSpec<IntOffset> r5 = r14;
        if ((r19 & 4) == 0) goto L8;
        r15 = "IntOffsetAnimation";
    L8:
        String r7 = r15;
        if ((r19 & 8) == 0) goto L11;
        Function1<? super IntOffset, Unit> r8 = null;
    L13:
        if (ComposerKt.isTraceInProgress() == false) goto L15;
        ComposerKt.traceEventStart(-696782904, r18, -1, "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:309)");
    L15:
        int r13 = r18 << 6;
        State<IntOffset> r110 = animateValueAsState(IntOffset.box-impl(r12), VectorConvertersKt.getVectorConverter(IntOffset.Companion), r5, null, r7, r8, r17, (((r18 & 14) | ((r18 << 3) & 896)) | (57344 & r13)) | (r13 & 458752), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L18;
        ComposerKt.traceEventEnd();
    L18:
        ComposerKt.sourceInformationMarkerEnd(r17);
        return r110;
    L11:
        r8 = r16;
        goto L13
    }

    /* JADX INFO: renamed from: animateIntSizeAsState-4goxYXU, reason: not valid java name */
    public static final State<IntSize> m234animateIntSizeAsState4goxYXU(long r12, SpringSpec<IntSize> r14, String r15, Function1<? super IntSize, Unit> r16, Composer r17, int r18, int r19) {
        ComposerKt.sourceInformationMarkerStart(r17, 582576328, "C(animateIntSizeAsState)N(targetValue:c#ui.unit.IntSize,animationSpec,label,finishedListener)348@15895L171:AnimateAsState.kt#pdpnli");
        if ((r19 & 2) == 0) goto L5;
        r14 = intSizeDefaultSpring;
    L5:
        AnimationSpec<IntSize> r5 = r14;
        if ((r19 & 4) == 0) goto L8;
        r15 = "IntSizeAnimation";
    L8:
        String r7 = r15;
        if ((r19 & 8) == 0) goto L11;
        Function1<? super IntSize, Unit> r8 = null;
    L13:
        if (ComposerKt.isTraceInProgress() == false) goto L15;
        ComposerKt.traceEventStart(582576328, r18, -1, "androidx.compose.animation.core.animateIntSizeAsState (AnimateAsState.kt:347)");
    L15:
        int r13 = r18 << 6;
        State<IntSize> r110 = animateValueAsState(IntSize.box-impl(r12), VectorConvertersKt.getVectorConverter(IntSize.Companion), r5, null, r7, r8, r17, (((r18 & 14) | ((r18 << 3) & 896)) | (57344 & r13)) | (r13 & 458752), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L18;
        ComposerKt.traceEventEnd();
    L18:
        ComposerKt.sourceInformationMarkerEnd(r17);
        return r110;
    L11:
        r8 = r16;
        goto L13
    }

    public static final <T, V extends AnimationVector> State<T> animateValueAsState(final T r12, TwoWayConverter<T, V> r13, AnimationSpec<T> r14, T r15, String r16, Function1<? super T, Unit> r17, Composer r18, int r19, int r20) {
        ComposerKt.sourceInformationMarkerStart(r18, -1994373980, "C(animateValueAsState)N(targetValue,typeConverter,animationSpec,visibilityThreshold,label,finishedListener)391@17999L21,397@18182L44,398@18248L79,399@18348L38,401@18433L428,414@18880L42,415@18938L32,415@18927L43,416@18999L697,416@18975L721:AnimateAsState.kt#pdpnli");
        if ((r20 & 4) == 0) goto L8;
        ComposerKt.sourceInformationMarkerStart(r18, -1037975335, "CC(remember):AnimateAsState.kt#9igjgp");
        Object r2 = r18.rememberedValue();
        if (r2 != Composer.Companion.getEmpty()) goto L7;
        r2 = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        r18.updateRememberedValue(r2);
    L7:
        ComposerKt.sourceInformationMarkerEnd(r18);
        SpringSpec r3 = (SpringSpec) r2;
    L10:
        if ((r20 & 8) == 0) goto L12;
        T r6 = null;
    L14:
        if ((r20 & 16) == 0) goto L16;
        String r7 = "ValueAnimation";
    L18:
        if ((r20 & 32) == 0) goto L20;
        Function1<? super T, Unit> r8 = null;
    L22:
        if (ComposerKt.isTraceInProgress() == false) goto L24;
        ComposerKt.traceEventStart(-1994373980, r19, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:395)");
    L24:
        ComposerKt.sourceInformationMarkerStart(r18, -1037969456, "CC(remember):AnimateAsState.kt#9igjgp");
        Object r4 = r18.rememberedValue();
        if (r4 != Composer.Companion.getEmpty()) goto L27;
        r4 = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        r18.updateRememberedValue(r4);
    L27:
        MutableState r5 = (MutableState) r4;
        ComposerKt.sourceInformationMarkerEnd(r18);
        ComposerKt.sourceInformationMarkerStart(r18, -1037967309, "CC(remember):AnimateAsState.kt#9igjgp");
        Object r9 = r18.rememberedValue();
        if (r9 != Composer.Companion.getEmpty()) goto L30;
        r9 = new Animatable(r12, r13, r6, r7);
        r18.updateRememberedValue(r9);
    L30:
        Animatable r10 = (Animatable) r9;
        ComposerKt.sourceInformationMarkerEnd(r18);
        State r110 = SnapshotStateKt.rememberUpdatedState(r8, r18, (r19 >> 15) & 14);
        if (r6 != null) goto L33;
    L37:
        State r11 = SnapshotStateKt.rememberUpdatedState(r3, r18, 0);
        ComposerKt.sourceInformationMarkerStart(r18, -1037947122, "CC(remember):AnimateAsState.kt#9igjgp");
        Object r21 = r18.rememberedValue();
        if (r21 != Composer.Companion.getEmpty()) goto L40;
        r21 = ChannelKt.Channel$default(-1, null, null, 6, null);
        r18.updateRememberedValue(r21);
    L40:
        final Channel r22 = (Channel) r21;
        ComposerKt.sourceInformationMarkerEnd(r18);
        ComposerKt.sourceInformationMarkerStart(r18, -1037945276, "CC(remember):AnimateAsState.kt#9igjgp");
        boolean r23 = r18.changedInstance(r22);
        if (((r19 & 14) ^ 6) <= 4) goto L45;
        if (r18.changedInstance(r12) == false) goto L45;
    L46:
        boolean r1 = true;
    L48:
        boolean r24 = r1 | r23;
        Object r25 = r18.rememberedValue();
        if (r24 == false) goto L51;
    L52:
        r25 = new AnimateAsStateKt$$ExternalSyntheticLambda0(r22, r12);
        r18.updateRememberedValue(r25);
    L53:
        ComposerKt.sourceInformationMarkerEnd(r18);
        EffectsKt.SideEffect((Function0) r25, r18, 0);
        ComposerKt.sourceInformationMarkerStart(r18, -1037942659, "CC(remember):AnimateAsState.kt#9igjgp");
        boolean r111 = ((r18.changedInstance(r22) | r18.changedInstance(r10)) | r18.changed(r11)) | r18.changed(r110);
        AnimateAsStateKt$animateValueAsState$3$1 r26 = r18.rememberedValue();
        if (r111 == false) goto L56;
    L59:
        Channel r112 = r22;
        r26 = new AnimateAsStateKt$animateValueAsState$3$1(r112, r10, r11, r110, null);
        r18.updateRememberedValue(r26);
    L60:
        ComposerKt.sourceInformationMarkerEnd(r18);
        EffectsKt.LaunchedEffect(r112, (Function2) r26, r18, 0);
        State<T> r113 = (State) r5.getValue();
        if (r113 != null) goto L64;
        r113 = r10.asState();
    L64:
        if (ComposerKt.isTraceInProgress() == false) goto L66;
        ComposerKt.traceEventEnd();
    L66:
        ComposerKt.sourceInformationMarkerEnd(r18);
        return r113;
    L56:
        if (r26 == Composer.Companion.getEmpty()) goto L59;
        r112 = r22;
        goto L60
    L51:
        if (r25 != Composer.Companion.getEmpty()) goto L53;
    L45:
        if ((r19 & 6) == 4) goto L46;
        r1 = false;
        goto L48
    L33:
        if ((r3 instanceof SpringSpec) == false) goto L37;
        SpringSpec r27 = (SpringSpec) r3;
        if (Intrinsics.areEqual(r27.getVisibilityThreshold(), r6) == true) goto L37;
        r3 = AnimationSpecKt.spring(r27.getDampingRatio(), r27.getStiffness(), r6);
        goto L37
    L20:
        r8 = r17;
        goto L22
    L16:
        r7 = r16;
        goto L18
    L12:
        r6 = r15;
        goto L14
    L8:
        r3 = r14;
        goto L10
    }

    private static final Unit animateValueAsState$lambda$9$lambda$8(Channel r0, Object r1) {
        r0.trySend-JP2dKIU(r1);
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    public static final /* synthetic */ State animateFloatAsState(float r11, SpringSpec<Float> r12, float r13, Function1 r14, Composer r15, int r16, int r17) {
        ComposerKt.sourceInformationMarkerStart(r15, 1091643291, "C(animateFloatAsState)N(targetValue,animationSpec,visibilityThreshold,finishedListener)446@20114L144:AnimateAsState.kt#pdpnli");
        if ((r17 & 2) == 0) goto L5;
        r12 = defaultAnimation;
    L5:
        AnimationSpec r4 = r12;
        if ((r17 & 4) == 0) goto L8;
        r13 = 0.01f;
    L8:
        float r5 = r13;
        if ((r17 & 8) == 0) goto L11;
        r14 = null;
    L11:
        Function1 r7 = r14;
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(1091643291, r16, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:446)");
    L14:
        State<Float> r18 = animateFloatAsState(r11, r4, r5, null, r7, r15, (r16 & 1022) | ((r16 << 3) & 57344), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        ComposerKt.sourceInformationMarkerEnd(r15);
        return r18;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* JADX INFO: renamed from: animateDpAsState-Kz89ssw, reason: not valid java name */
    public static final /* synthetic */ State m231animateDpAsStateKz89ssw(float r12, SpringSpec<Dp> r13, Function1 r14, Composer r15, int r16, int r17) {
        ComposerKt.sourceInformationMarkerStart(r15, 704104481, "C(animateDpAsState)N(targetValue:c#ui.unit.Dp,animationSpec,finishedListener)463@20568L143:AnimateAsState.kt#pdpnli");
        if ((r17 & 2) == 0) goto L5;
        r13 = dpDefaultSpring;
    L5:
        AnimationSpec r5 = r13;
        if ((r17 & 4) == 0) goto L8;
        r14 = null;
    L8:
        Function1 r8 = r14;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(704104481, r16, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:462)");
    L11:
        State r18 = animateValueAsState(Dp.box-impl(r12), VectorConvertersKt.getVectorConverter(Dp.Companion), r5, null, null, r8, r15, ((r16 & 14) | ((r16 << 3) & 896)) | ((r16 << 9) & 458752), 24);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r15);
        return r18;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* JADX INFO: renamed from: animateSizeAsState-LjSzlW0, reason: not valid java name */
    public static final /* synthetic */ State m238animateSizeAsStateLjSzlW0(long r12, SpringSpec<Size> r14, Function1 r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, 875212471, "C(animateSizeAsState)N(targetValue:c#ui.geometry.Size,animationSpec,finishedListener)481@21035L145:AnimateAsState.kt#pdpnli");
        if ((r18 & 2) == 0) goto L5;
        r14 = sizeDefaultSpring;
    L5:
        AnimationSpec r5 = r14;
        if ((r18 & 4) == 0) goto L8;
        r15 = null;
    L8:
        Function1 r8 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(875212471, r17, -1, "androidx.compose.animation.core.animateSizeAsState (AnimateAsState.kt:480)");
    L11:
        State r13 = animateValueAsState(Size.box-impl(r12), VectorConvertersKt.getVectorConverter(Size.Companion), r5, null, null, r8, r16, ((r17 & 14) | ((r17 << 3) & 896)) | ((r17 << 9) & 458752), 24);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r13;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* JADX INFO: renamed from: animateOffsetAsState-N6fFfp4, reason: not valid java name */
    public static final /* synthetic */ State m237animateOffsetAsStateN6fFfp4(long r12, SpringSpec<Offset> r14, Function1 r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, -456513133, "C(animateOffsetAsState)N(targetValue:c#ui.geometry.Offset,animationSpec,finishedListener)499@21516L147:AnimateAsState.kt#pdpnli");
        if ((r18 & 2) == 0) goto L5;
        r14 = offsetDefaultSpring;
    L5:
        AnimationSpec r5 = r14;
        if ((r18 & 4) == 0) goto L8;
        r15 = null;
    L8:
        Function1 r8 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-456513133, r17, -1, "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:498)");
    L11:
        State r13 = animateValueAsState(Offset.box-impl(r12), VectorConvertersKt.getVectorConverter(Offset.Companion), r5, null, null, r8, r16, ((r17 & 14) | ((r17 << 3) & 896)) | ((r17 << 9) & 458752), 24);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r13;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    public static final /* synthetic */ State animateRectAsState(Rect r12, SpringSpec<Rect> r13, Function1 r14, Composer r15, int r16, int r17) {
        ComposerKt.sourceInformationMarkerStart(r15, -782613967, "C(animateRectAsState)N(targetValue,animationSpec,finishedListener)517@21987L145:AnimateAsState.kt#pdpnli");
        if ((r17 & 2) == 0) goto L5;
        r13 = rectDefaultSpring;
    L5:
        AnimationSpec r5 = r13;
        if ((r17 & 4) == 0) goto L8;
        r14 = null;
    L8:
        Function1 r8 = r14;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-782613967, r16, -1, "androidx.compose.animation.core.animateRectAsState (AnimateAsState.kt:516)");
    L11:
        State r18 = animateValueAsState(r12, VectorConvertersKt.getVectorConverter(Rect.Companion), r5, null, null, r8, r15, ((r16 & 14) | ((r16 << 3) & 896)) | ((r16 << 9) & 458752), 24);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r15);
        return r18;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    public static final /* synthetic */ State animateIntAsState(int r12, SpringSpec<Integer> r13, Function1 r14, Composer r15, int r16, int r17) {
        ComposerKt.sourceInformationMarkerStart(r15, -842612981, "C(animateIntAsState)N(targetValue,animationSpec,finishedListener)535@22450L144:AnimateAsState.kt#pdpnli");
        if ((r17 & 2) == 0) goto L5;
        r13 = intDefaultSpring;
    L5:
        AnimationSpec r5 = r13;
        if ((r17 & 4) == 0) goto L8;
        r14 = null;
    L8:
        Function1 r8 = r14;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-842612981, r16, -1, "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:534)");
    L11:
        State r18 = animateValueAsState(Integer.valueOf(r12), VectorConvertersKt.getVectorConverter(IntCompanionObject.INSTANCE), r5, null, null, r8, r15, ((r16 & 14) | ((r16 << 3) & 896)) | ((r16 << 9) & 458752), 24);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r15);
        return r18;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* JADX INFO: renamed from: animateIntOffsetAsState-8f6pmRE, reason: not valid java name */
    public static final /* synthetic */ State m232animateIntOffsetAsState8f6pmRE(long r12, SpringSpec<IntOffset> r14, Function1 r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, 1010307371, "C(animateIntOffsetAsState)N(targetValue:c#ui.unit.IntOffset,animationSpec,finishedListener)553@22948L150:AnimateAsState.kt#pdpnli");
        if ((r18 & 2) == 0) goto L5;
        r14 = intOffsetDefaultSpring;
    L5:
        AnimationSpec r5 = r14;
        if ((r18 & 4) == 0) goto L8;
        r15 = null;
    L8:
        Function1 r8 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(1010307371, r17, -1, "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:552)");
    L11:
        State r13 = animateValueAsState(IntOffset.box-impl(r12), VectorConvertersKt.getVectorConverter(IntOffset.Companion), r5, null, null, r8, r16, ((r17 & 14) | ((r17 << 3) & 896)) | ((r17 << 9) & 458752), 24);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r13;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* JADX INFO: renamed from: animateIntSizeAsState-zTRF_AQ, reason: not valid java name */
    public static final /* synthetic */ State m235animateIntSizeAsStatezTRF_AQ(long r12, SpringSpec<IntSize> r14, Function1 r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, -1749239765, "C(animateIntSizeAsState)N(targetValue:c#ui.unit.IntSize,animationSpec,finishedListener)571@23440L148:AnimateAsState.kt#pdpnli");
        if ((r18 & 2) == 0) goto L5;
        r14 = intSizeDefaultSpring;
    L5:
        AnimationSpec r5 = r14;
        if ((r18 & 4) == 0) goto L8;
        r15 = null;
    L8:
        Function1 r8 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-1749239765, r17, -1, "androidx.compose.animation.core.animateIntSizeAsState (AnimateAsState.kt:570)");
    L11:
        State r13 = animateValueAsState(IntSize.box-impl(r12), VectorConvertersKt.getVectorConverter(IntSize.Companion), r5, null, null, r8, r16, ((r17 & 14) | ((r17 << 3) & 896)) | ((r17 << 9) & 458752), 24);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r13;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    public static final /* synthetic */ State animateValueAsState(Object r9, TwoWayConverter r10, AnimationSpec r11, Object r12, Function1 r13, Composer r14, int r15, int r16) {
        ComposerKt.sourceInformationMarkerStart(r14, -846382129, "C(animateValueAsState)N(targetValue,typeConverter,animationSpec,visibilityThreshold,finishedListener)587@23879L21,591@24001L269:AnimateAsState.kt#pdpnli");
        if ((r16 & 4) == 0) goto L8;
        ComposerKt.sourceInformationMarkerStart(r14, -1624397820, "CC(remember):AnimateAsState.kt#9igjgp");
        Object r1 = r14.rememberedValue();
        if (r1 != Composer.Companion.getEmpty()) goto L7;
        r1 = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        r14.updateRememberedValue(r1);
    L7:
        ComposerKt.sourceInformationMarkerEnd(r14);
        SpringSpec r2 = (SpringSpec) r1;
    L10:
        if ((r16 & 8) == 0) goto L12;
        Object r4 = null;
    L14:
        if ((r16 & 16) == 0) goto L16;
        Function1 r5 = null;
    L18:
        if (ComposerKt.isTraceInProgress() == false) goto L20;
        ComposerKt.traceEventStart(-846382129, r15, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:591)");
    L20:
        int r3 = r15 & 8;
        int r7 = (((r3 << 9) | ((((r3 | 24576) | (r15 & 14)) | (r15 & 112)) | (r15 & 896))) | (r15 & 7168)) | ((r15 << 3) & 458752);
        State r0 = animateValueAsState(r9, r10, r2, r4, "ValueAnimation", r5, r14, r7, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L23;
        ComposerKt.traceEventEnd();
    L23:
        ComposerKt.sourceInformationMarkerEnd(r14);
        return r0;
    L16:
        r5 = r13;
        goto L18
    L12:
        r4 = r12;
        goto L14
    L8:
        r2 = r11;
        goto L10
    }

    private static final <T> Function1<T, Unit> animateValueAsState$lambda$4(State<? extends Function1<? super T, Unit>> r0) {
        return (Function1) r0.getValue();
    }

    private static final <T> AnimationSpec<T> animateValueAsState$lambda$6(State<? extends AnimationSpec<T>> r0) {
        return (AnimationSpec) r0.getValue();
    }
}
