package androidx.compose.animation.core;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a3\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00152\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0016\u001a3\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00172\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0018\u001aa\u0010\u001f\u001a\u0018\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H!0 R\b\u0012\u0004\u0012\u0002H\"0\u0001\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0002\"\b\b\u0002\u0010!*\u00020#*\b\u0012\u0004\u0012\u0002H\"0\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H!0%2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010&\u001a\\\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\"0\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u0010(\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002H\u00020\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010-\u001aA\u0010.\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\"0\u00012\u0006\u0010/\u001a\u0002H\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\u0006\u00100\u001a\u00020\u0005H\u0001¢\u0006\u0002\u00101\u001a¦\u0001\u00102\u001a\b\u0012\u0004\u0012\u0002H\u000203\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0002\"\b\b\u0002\u0010!*\u00020#*\b\u0012\u0004\u0012\u0002H\"0\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H!0%2*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u0002060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u0002H\u00020\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010:\u001am\u0010;\u001a\b\u0012\u0004\u0012\u0002H\u000203\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0002\"\b\b\u0002\u0010!*\u00020#*\b\u0012\u0004\u0012\u0002H\"0\u00012\u0006\u0010<\u001a\u0002H\u00022\u0006\u0010=\u001a\u0002H\u00022\f\u0010>\u001a\b\u0012\u0004\u0012\u0002H\u0002062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H!0%2\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010?\u001ai\u0010@\u001a\u00020\f\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u0002\"\b\b\u0002\u0010!*\u00020#*\b\u0012\u0004\u0012\u0002H\"0\u00012\u001c\u0010A\u001a\u0018\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H!0BR\b\u0012\u0004\u0012\u0002H\"0\u00012\u0006\u0010<\u001a\u0002H\u00022\u0006\u0010=\u001a\u0002H\u00022\f\u0010>\u001a\b\u0012\u0004\u0012\u0002H\u000206H\u0003¢\u0006\u0002\u0010C\u001a\u0082\u0001\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a03\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00012*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020\u001a0\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010E\u001a\u0082\u0001\u0010F\u001a\b\u0012\u0004\u0012\u00020G03\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00012*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u00020G060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020G0\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010E\u001a\u0082\u0001\u0010H\u001a\b\u0012\u0004\u0012\u00020I03\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00012*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u00020I060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020I0\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010E\u001a\u0082\u0001\u0010J\u001a\b\u0012\u0004\u0012\u00020K03\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00012*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u00020K060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020K0\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010E\u001a\u0082\u0001\u0010L\u001a\b\u0012\u0004\u0012\u00020M03\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00012*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u00020M060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020M0\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010E\u001a\u0082\u0001\u0010N\u001a\b\u0012\u0004\u0012\u00020\b03\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00012*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010E\u001a\u0082\u0001\u0010O\u001a\b\u0012\u0004\u0012\u00020P03\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00012*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u00020P060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020P0\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010E\u001a\u0082\u0001\u0010Q\u001a\b\u0012\u0004\u0012\u00020R03\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u0002H\"0\u00012*\b\n\u00104\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"05\u0012\n\u0012\b\u0012\u0004\u0012\u00020R060\n¢\u0006\u0002\b,¢\u0006\u0002\b72\b\b\u0002\u0010\u0004\u001a\u00020\u00052&\u00108\u001a\"\u0012\u0013\u0012\u0011H\"¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020R0\n¢\u0006\u0002\b,H\u0087\b¢\u0006\u0002\u0010E\"\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u001e\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001b\u0010\r\u001a\u00020\u000e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\"\u000e\u0010\u0019\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"updateTransition", "Landroidx/compose/animation/core/Transition;", "T", "targetState", "label", "", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "AnimationDebugDurationScale", "", "SeekableTransitionStateTotalDurationChanged", "Lkotlin/Function1;", "Landroidx/compose/animation/core/SeekableTransitionState;", "", "SeekableStateObserver", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "getSeekableStateObserver", "()Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "SeekableStateObserver$delegate", "Lkotlin/Lazy;", "rememberTransition", "transitionState", "Landroidx/compose/animation/core/TransitionState;", "(Landroidx/compose/animation/core/TransitionState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/core/MutableTransitionState;", "(Landroidx/compose/animation/core/MutableTransitionState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "NoReset", "", "ResetNoSnap", "ResetAnimationSnap", "ResetAnimationSnapCurrent", "ResetAnimationSnapTarget", "createDeferredAnimation", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "V", "S", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition$DeferredAnimation;", "createChildTransition", "transformToChildState", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "parentState", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/animation/core/Transition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "createChildTransitionInternal", "initialState", "childLabel", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/Transition;", "animateValue", "Landroidx/compose/runtime/State;", "transitionSpec", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "targetValueByState", "state", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "createTransitionAnimation", "initialValue", "targetValue", "animationSpec", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "UpdateInitialAndTargetValues", "transitionAnimation", "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/Transition$TransitionAnimationState;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/runtime/Composer;I)V", "animateFloat", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateDp", "Landroidx/compose/ui/unit/Dp;", "animateOffset", "Landroidx/compose/ui/geometry/Offset;", "animateSize", "Landroidx/compose/ui/geometry/Size;", "animateIntOffset", "Landroidx/compose/ui/unit/IntOffset;", "animateInt", "animateIntSize", "Landroidx/compose/ui/unit/IntSize;", "animateRect", "Landroidx/compose/ui/geometry/Rect;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TransitionKt {
    public static final int AnimationDebugDurationScale = 1;
    private static final float NoReset = -1.0f;
    private static final float ResetAnimationSnap = -3.0f;
    private static final float ResetAnimationSnapCurrent = -4.0f;
    private static final float ResetAnimationSnapTarget = -5.0f;
    private static final float ResetNoSnap = -2.0f;
    private static final Lazy SeekableStateObserver$delegate = null;
    private static final Function1<SeekableTransitionState<?>, Unit> SeekableTransitionStateTotalDurationChanged = null;

    /* JADX INFO: renamed from: $r8$lambda$0Tp-_7A2YRg6bpAY_00tv21Z2Qo, reason: not valid java name */
    public static /* synthetic */ DisposableEffectResult m298$r8$lambda$0Tp_7A2YRg6bpAY_00tv21Z2Qo(Transition r0, Transition.DeferredAnimation r1, DisposableEffectScope r2) {
        return createDeferredAnimation$lambda$17$lambda$16(r0, r1, r2);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$QDA2xgysQdOn4oPCY5D8EjTKMZs(Transition r0, Transition r1, DisposableEffectScope r2) {
        return createChildTransitionInternal$lambda$22$lambda$21(r0, r1, r2);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$TueSWpxj2HfvWKFpCXFrkjYelxI(Transition r0, DisposableEffectScope r1) {
        return updateTransition$lambda$3$lambda$2(r0, r1);
    }

    public static /* synthetic */ SnapshotStateObserver $r8$lambda$_EgW6CoTOYdeGpq43G7zxSfA_Ho() {
        return SeekableStateObserver_delegate$lambda$7();
    }

    /* JADX INFO: renamed from: $r8$lambda$_JEdx1TistzO2UP-hy4IZGDmxFo, reason: not valid java name */
    public static /* synthetic */ DisposableEffectResult m299$r8$lambda$_JEdx1TistzO2UPhy4IZGDmxFo(Transition r0, Transition.TransitionAnimationState r1, DisposableEffectScope r2) {
        return createTransitionAnimation$lambda$31$lambda$30(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$acKl-n71dFuFElySiyrabqhPbTY, reason: not valid java name */
    public static /* synthetic */ Unit m300$r8$lambda$acKln71dFuFElySiyrabqhPbTY(Function0 r0) {
        return SeekableStateObserver_delegate$lambda$7$lambda$5(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$entC-vUzRa6zyJuL248xyt4XRvs, reason: not valid java name */
    public static /* synthetic */ Unit m301$r8$lambda$entCvUzRa6zyJuL248xyt4XRvs(SeekableTransitionState r0) {
        return SeekableTransitionStateTotalDurationChanged$lambda$4(r0);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$f9WuJZfjfpTNEJTdDMNxp1Tg1SM(Transition r0, DisposableEffectScope r1) {
        return rememberTransition$lambda$13$lambda$12(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$g8GGouOHkMb63T6vmXGFopd0iFw(Transition r0, Transition.TransitionAnimationState r1, Object r2, Object r3, FiniteAnimationSpec r4, int r5, Composer r6, int r7) {
        return UpdateInitialAndTargetValues$lambda$32(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    private static final Unit UpdateInitialAndTargetValues$lambda$32(Transition r7, Transition.TransitionAnimationState r8, Object r9, Object r10, FiniteAnimationSpec r11, int r12, Composer r13, int r14) {
        UpdateInitialAndTargetValues(r7, r8, r9, r10, r11, r13, RecomposeScopeImplKt.updateChangedFlags(r12 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Function1 access$getSeekableTransitionStateTotalDurationChanged$p() {
        return SeekableTransitionStateTotalDurationChanged;
    }

    public static final <T> Transition<T> updateTransition(T r2, String r3, Composer r4, int r5, int r6) {
        ComposerKt.sourceInformationMarkerStart(r4, 2029166765, "C(updateTransition)N(targetState,label)88@3890L51,89@3957L22,90@4013L190,90@3984L219:Transition.kt#pdpnli");
        if ((r6 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventStart(2029166765, r5, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:87)");
    L8:
        ComposerKt.sourceInformationMarkerStart(r4, 114112704, "CC(remember):Transition.kt#9igjgp");
        Object r7 = r4.rememberedValue();
        if (r7 != Composer.Companion.getEmpty()) goto L11;
        r7 = new Transition(r2, r3);
        r4.updateRememberedValue(r7);
    L11:
        final Transition<T> r8 = (Transition) r7;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r8.animateTo$animation_core(r2, r4, ((r5 & 8) | 48) | (r5 & 14));
        ComposerKt.sourceInformationMarkerStart(r4, 114116779, "CC(remember):Transition.kt#9igjgp");
        Object r9 = r4.rememberedValue();
        if (r9 != Composer.Companion.getEmpty()) goto L14;
        r9 = new TransitionKt$$ExternalSyntheticLambda7(r8);
        r4.updateRememberedValue(r9);
    L14:
        ComposerKt.sourceInformationMarkerEnd(r4);
        EffectsKt.DisposableEffect(r8, (Function1) r9, r4, 54);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        ComposerKt.sourceInformationMarkerEnd(r4);
        return r8;
    }

    static {
        SeekableTransitionStateTotalDurationChanged = new TransitionKt$$ExternalSyntheticLambda3();
        SeekableStateObserver$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, new TransitionKt$$ExternalSyntheticLambda4());
    }

    private static final Unit SeekableTransitionStateTotalDurationChanged$lambda$4(SeekableTransitionState r0) {
        r0.onTotalDurationChanged$animation_core();
        return Unit.INSTANCE;
    }

    private static final SnapshotStateObserver SeekableStateObserver_delegate$lambda$7() {
        SnapshotStateObserver r0 = new SnapshotStateObserver(new TransitionKt$$ExternalSyntheticLambda6());
        r0.start();
        return r0;
    }

    private static final Unit SeekableStateObserver_delegate$lambda$7$lambda$5(Function0 r0) {
        r0.invoke();
        return Unit.INSTANCE;
    }

    public static final SnapshotStateObserver getSeekableStateObserver() {
        return (SnapshotStateObserver) SeekableStateObserver$delegate.getValue();
    }

    public static final <T> Transition<T> rememberTransition(TransitionState<T> r10, String r11, Composer r12, int r13, int r14) {
        ComposerKt.sourceInformationMarkerStart(r12, 1643203617, "C(rememberTransition)N(transitionState,label)806@34785L472,825@35887L190,825@35858L219:Transition.kt#pdpnli");
        if ((r14 & 2) == 0) goto L6;
        r11 = null;
    L6:
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventStart(1643203617, r13, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:804)");
    L8:
        ComposerKt.sourceInformationMarkerStart(r12, -1429283303, "CC(remember):Transition.kt#9igjgp");
        int r15 = (r13 & 14) ^ 6;
        boolean r2 = true;
        if (r15 <= 4) goto L13;
        if (r12.changed(r10) == false) goto L13;
    L14:
        boolean r5 = true;
    L16:
        Object r6 = r12.rememberedValue();
        if (r5 == false) goto L19;
    L20:
        Snapshot.Companion r7 = Snapshot.Companion;
        Snapshot r8 = r7.getCurrentThreadSnapshot();
        if (r8 == null) goto L23;
        Function1 r9 = r8.getReadObserver();
    L24:
        Snapshot r16 = r7.makeCurrentNonObservable(r8);
        Transition r17 = new Transition(r10, r11);     // Catch: Throwable -> L54
        r7.restoreNonObservable(r8, r16, r9);
        r12.updateRememberedValue(r17);
        r6 = r17;
    L27:
        final Transition<T> r18 = (Transition) r6;
        ComposerKt.sourceInformationMarkerEnd(r12);
        if ((r10 instanceof SeekableTransitionState) == false) goto L43;
        r12.startReplaceGroup(-1357588631);
        ComposerKt.sourceInformation(r12, "814@35394L382,814@35320L456");
        SeekableTransitionState r19 = (SeekableTransitionState) r10;
        Object r20 = r19.getCurrentState();
        Object r110 = r19.getTargetState();
        ComposerKt.sourceInformationMarkerStart(r12, -1429263905, "CC(remember):Transition.kt#9igjgp");
        if (r15 <= 4) goto L34;
        if (r12.changed(r10) == false) goto L34;
    L37:
        TransitionKt$rememberTransition$1$1 r111 = r12.rememberedValue();
        if (r2 == false) goto L40;
    L41:
        r111 = new TransitionKt$rememberTransition$1$1(r10, null);
        r12.updateRememberedValue(r111);
    L42:
        ComposerKt.sourceInformationMarkerEnd(r12);
        EffectsKt.LaunchedEffect(r20, r110, (Function2) r111, r12, 0);
        r12.endReplaceGroup();
    L44:
        ComposerKt.sourceInformationMarkerStart(r12, -1429248321, "CC(remember):Transition.kt#9igjgp");
        boolean r112 = r12.changed(r18);
        Object r113 = r12.rememberedValue();
        if (r112 == false) goto L47;
    L48:
        r113 = new TransitionKt$$ExternalSyntheticLambda0(r18);
        r12.updateRememberedValue(r113);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r12);
        EffectsKt.DisposableEffect(r18, (Function1) r113, r12, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L52;
        ComposerKt.traceEventEnd();
    L52:
        ComposerKt.sourceInformationMarkerEnd(r12);
        return r18;
    L47:
        if (r113 != Composer.Companion.getEmpty()) goto L49;
    L40:
        if (r111 != Composer.Companion.getEmpty()) goto L42;
    L34:
        if ((r13 & 6) == 4) goto L37;
        r2 = false;
        goto L37
    L43:
        r12.startReplaceGroup(-1357127072);
        ComposerKt.sourceInformation(r12, "823@35809L38");
        r18.animateTo$animation_core(r10.getTargetState(), r12, 0);
        r12.endReplaceGroup();
    L54:
        th = move-exception;
        r7.restoreNonObservable(r8, r16, r9);
        throw th;
    L23:
        r9 = null;
        goto L24
    L19:
        if (r6 != Composer.Companion.getEmpty()) goto L27;
    L13:
        if ((r13 & 6) == 4) goto L14;
        r5 = false;
        goto L16
    }

    @Deprecated(message = "Use rememberTransition() instead", replaceWith = @ReplaceWith(expression = "rememberTransition(transitionState, label)", imports = {}))
    public static final <T> Transition<T> updateTransition(MutableTransitionState<T> r2, String r3, Composer r4, int r5, int r6) {
        ComposerKt.sourceInformationMarkerStart(r4, 882913843, "C(updateTransition)N(transitionState,label)865@37546L32:Transition.kt#pdpnli");
        if ((r6 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventStart(882913843, r5, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:863)");
    L8:
        Transition<T> r7 = rememberTransition(r2, r3, r4, r5 & 126, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventEnd();
    L11:
        ComposerKt.sourceInformationMarkerEnd(r4);
        return r7;
    }

    public static final <S, T, V extends AnimationVector> Transition<S>.DeferredAnimation<T, V> createDeferredAnimation(final Transition<S> r6, TwoWayConverter<T, V> r7, String r8, Composer r9, int r10, int r11) {
        ComposerKt.sourceInformationMarkerStart(r9, -1714122528, "C(createDeferredAnimation)N(typeConverter,label)1739@73787L58,1740@73877L43,1740@73850L70:Transition.kt#pdpnli");
        if ((r11 & 2) == 0) goto L6;
        r8 = "DeferredAnimation";
    L6:
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventStart(-1714122528, r10, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1738)");
    L8:
        ComposerKt.sourceInformationMarkerStart(r9, 1995701050, "CC(remember):Transition.kt#9igjgp");
        int r12 = (r10 & 14) ^ 6;
        boolean r1 = true;
        if (r12 <= 4) goto L13;
        if (r9.changed(r6) == false) goto L13;
    L14:
        boolean r4 = true;
    L16:
        Object r5 = r9.rememberedValue();
        if (r4 == false) goto L19;
    L20:
        r5 = new Transition.DeferredAnimation(r6, r7, r8);
        r9.updateRememberedValue(r5);
    L21:
        final Transition<S>.DeferredAnimation<T, V> r13 = (Transition.DeferredAnimation) r5;
        ComposerKt.sourceInformationMarkerEnd(r9);
        ComposerKt.sourceInformationMarkerStart(r9, 1995703915, "CC(remember):Transition.kt#9igjgp");
        if (r12 <= 4) goto L26;
        if (r9.changed(r6) == false) goto L26;
    L29:
        boolean r14 = r9.changedInstance(r13) | r1;
        Object r15 = r9.rememberedValue();
        if (r14 == false) goto L32;
    L33:
        r15 = new TransitionKt$$ExternalSyntheticLambda2(r6, r13);
        r9.updateRememberedValue(r15);
    L34:
        ComposerKt.sourceInformationMarkerEnd(r9);
        EffectsKt.DisposableEffect(r13, (Function1) r15, r9, 0);
        if (r6.isSeeking() == false) goto L38;
        r13.setupSeeking$animation_core();
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventEnd();
    L40:
        ComposerKt.sourceInformationMarkerEnd(r9);
        return r13;
    L32:
        if (r15 != Composer.Companion.getEmpty()) goto L34;
    L26:
        if ((r10 & 6) == 4) goto L29;
        r1 = false;
        goto L29
    L19:
        if (r5 != Composer.Companion.getEmpty()) goto L21;
    L13:
        if ((r10 & 6) == 4) goto L14;
        r4 = false;
        goto L16
    }

    public static final <S, T> Transition<T> createChildTransition(Transition<S> r7, String r8, Function3<? super S, ? super Composer, ? super Integer, ? extends T> r9, Composer r10, int r11, int r12) {
        ComposerKt.sourceInformationMarkerStart(r10, -539313577, "CC(createChildTransition)N(label,transformToChildState)1768@75281L36,1769@75341L74,1770@75438L39,1771@75489L63:Transition.kt#pdpnli");
        boolean r0 = true;
        if ((r12 & 1) == 0) goto L5;
        r8 = "ChildTransition";
    L5:
        String r4 = r8;
        ComposerKt.sourceInformationMarkerStart(r10, 1410703355, "CC(remember):Transition.kt#9igjgp");
        int r13 = r11 & 14;
        if ((r13 ^ 6) <= 4) goto L10;
        if (r10.changed(r7) == false) goto L10;
    L13:
        Object r14 = r10.rememberedValue();
        if (r0 == false) goto L16;
    L17:
        r14 = r7.getCurrentState();
        r10.updateRememberedValue(r14);
    L18:
        ComposerKt.sourceInformationMarkerEnd(r10);
        if (r7.isSeeking() == false) goto L21;
        r14 = r7.getCurrentState();
    L21:
        int r1 = (r11 >> 3) & 112;
        Transition<T> r15 = createChildTransitionInternal(r7, r9.invoke(r14, r10, Integer.valueOf(r1)), r9.invoke(r7.getTargetState(), r10, Integer.valueOf(r1)), r4, r10, r13 | ((r11 << 6) & 7168));
        ComposerKt.sourceInformationMarkerEnd(r10);
        return r15;
    L16:
        if (r14 != Composer.Companion.getEmpty()) goto L18;
    L10:
        if ((r11 & 6) == 4) goto L13;
        r0 = false;
        goto L13
    }

    public static final <S, T> Transition<T> createChildTransitionInternal(final Transition<S> r9, T r10, T r11, String r12, Composer r13, int r14) {
        ComposerKt.sourceInformationMarkerStart(r13, -198307638, "C(createChildTransitionInternal)N(initialState,targetState,childLabel)1782@75760L124,1786@75919L92,1786@75890L121:Transition.kt#pdpnli");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-198307638, r14, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1780)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r13, -1595072442, "CC(remember):Transition.kt#9igjgp");
        int r0 = (r14 & 14) ^ 6;
        boolean r2 = true;
        if (r0 <= 4) goto L10;
        if (r13.changed(r9) == false) goto L10;
    L11:
        boolean r5 = true;
    L13:
        Object r6 = r13.rememberedValue();
        if (r5 == false) goto L16;
    L17:
        r6 = new Transition(new MutableTransitionState(r10), r9, r9.getLabel() + " > " + r12);
        r13.updateRememberedValue(r6);
    L18:
        final Transition<T> r7 = (Transition) r6;
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerStart(r13, -1595067386, "CC(remember):Transition.kt#9igjgp");
        if (r0 <= 4) goto L23;
        if (r13.changed(r9) == false) goto L23;
    L26:
        boolean r15 = r13.changed(r7) | r2;
        Object r16 = r13.rememberedValue();
        if (r15 == false) goto L29;
    L30:
        r16 = new TransitionKt$$ExternalSyntheticLambda1(r9, r7);
        r13.updateRememberedValue(r16);
    L31:
        ComposerKt.sourceInformationMarkerEnd(r13);
        EffectsKt.DisposableEffect(r7, (Function1) r16, r13, 0);
        if (r9.isSeeking() == false) goto L34;
        r7.seek(r10, r11, r9.getLastSeekedTimeNanos$animation_core());
    L36:
        if (ComposerKt.isTraceInProgress() == false) goto L38;
        ComposerKt.traceEventEnd();
    L38:
        ComposerKt.sourceInformationMarkerEnd(r13);
        return r7;
    L34:
        r7.updateTarget$animation_core(r11);
        r7.setSeeking$animation_core(false);
        goto L36
    L29:
        if (r16 != Composer.Companion.getEmpty()) goto L31;
    L23:
        if ((r14 & 6) == 4) goto L26;
        r2 = false;
        goto L26
    L16:
        if (r6 != Composer.Companion.getEmpty()) goto L18;
    L10:
        if ((r14 & 6) == 4) goto L11;
        r5 = false;
        goto L13
    }

    private static final DisposableEffectResult createChildTransitionInternal$lambda$22$lambda$21(final Transition r0, final Transition r1, DisposableEffectScope r2) {
        r0.addTransition$animation_core(r1);
        return new TransitionKt$createChildTransitionInternal$lambda$22$lambda$21$$inlined$onDispose$1(r0, r1);
    }

    public static final <S, T, V extends AnimationVector> State<T> animateValue(Transition<S> r14, TwoWayConverter<T, V> r15, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<T>> r16, String r17, Function3<? super S, ? super Composer, ? super Integer, ? extends T> r18, Composer r19, int r20, int r21) {
        ComposerKt.sourceInformationMarkerStart(r19, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if ((r21 & 2) == 0) goto L5;
        C01011 r1 = C01011.INSTANCE;
    L7:
        if ((r21 & 4) == 0) goto L9;
        String r5 = "ValueAnimation";
    L10:
        boolean r4 = false;
        if (r14.isSeeking() == true) goto L35;
        r19.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r19, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r19, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r20 & 14) ^ 6) <= 4) goto L17;
        if (r19.changed(r14) == false) goto L17;
    L18:
        boolean r3 = true;
    L20:
        Object r9 = r19.rememberedValue();
        if (r3 == false) goto L23;
    L24:
        Snapshot.Companion r6 = Snapshot.Companion;
        Snapshot r10 = r6.getCurrentThreadSnapshot();
        if (r10 == null) goto L27;
        Function1 r11 = r10.getReadObserver();
    L28:
        Snapshot r12 = r6.makeCurrentNonObservable(r10);
        S r13 = r14.getCurrentState();     // Catch: Throwable -> L32
        r6.restoreNonObservable(r10, r12, r11);
        r19.updateRememberedValue(r13);
        r9 = r13;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r19);
        r19.endReplaceGroup();
    L36:
        int r7 = (r20 >> 9) & 112;
        Object r22 = r18.invoke(r9, r19, Integer.valueOf(r7));
        ComposerKt.sourceInformationMarkerStart(r19, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r110 = r20 & 14;
        int r111 = r110 ^ 6;
        if (r111 <= 4) goto L41;
        if (r19.changed(r14) == false) goto L41;
    L42:
        boolean r112 = true;
    L44:
        Object r113 = r19.rememberedValue();
        if (r112 == false) goto L47;
    L48:
        r113 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r14));
        r19.updateRememberedValue(r113);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r19);
        Object r0 = r18.invoke(((State) r113).getValue(), r19, Integer.valueOf(r7));
        ComposerKt.sourceInformationMarkerStart(r19, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r111 <= 4) goto L54;
        if (r19.changed(r14) == false) goto L54;
    L55:
        r4 = true;
    L56:
        Object r2 = r19.rememberedValue();
        if (r4 == false) goto L59;
    L60:
        r2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r14));
        r19.updateRememberedValue(r2);
    L61:
        ComposerKt.sourceInformationMarkerEnd(r19);
        State<T> r114 = createTransitionAnimation(r14, r22, r0, (FiniteAnimationSpec) r1.invoke(((State) r2).getValue(), r19, Integer.valueOf((r20 >> 3) & 112)), r15, r5, r19, ((57344 & (r20 << 9)) | r110) | (458752 & (r20 << 6)));
        ComposerKt.sourceInformationMarkerEnd(r19);
        return r114;
    L59:
        if (r2 != Composer.Companion.getEmpty()) goto L61;
    L54:
        if ((r20 & 6) != 4) goto L56;
    L47:
        if (r113 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r20 & 6) == 4) goto L42;
        r112 = false;
    L32:
        th = move-exception;
        r6.restoreNonObservable(r10, r12, r11);
        throw th;
    L27:
        r11 = null;
        goto L28
    L23:
        if (r9 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r20 & 6) == 4) goto L18;
        r3 = false;
        goto L20
    L35:
        r19.startReplaceGroup(1666853325);
        r19.endReplaceGroup();
        r9 = r14.getCurrentState();
        goto L36
    L9:
        r5 = r17;
        goto L10
    L5:
        r1 = r16;
        goto L7
    }

    public static final <S, T, V extends AnimationVector> State<T> createTransitionAnimation(final Transition<S> r16, T r17, T r18, FiniteAnimationSpec<T> r19, TwoWayConverter<T, V> r20, String r21, Composer r22, int r23) {
        ComposerKt.sourceInformationMarkerStart(r22, -304821198, "C(createTransitionAnimation)N(initialValue,targetValue,animationSpec,typeConverter,label)1871@79670L978,1889@80653L91,1891@80788L108,1891@80750L146:Transition.kt#pdpnli");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-304821198, r23, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1869)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r22, -875384412, "CC(remember):Transition.kt#9igjgp");
        int r9 = r23 & 14;
        int r10 = r9 ^ 6;
        if (r10 <= 4) goto L10;
        if (r22.changed(r16) == false) goto L10;
    L11:
        boolean r1 = true;
    L13:
        Object r2 = r22.rememberedValue();
        if (r1 == false) goto L16;
    L17:
        Snapshot.Companion r14 = Snapshot.Companion;
        Snapshot r15 = r14.getCurrentThreadSnapshot();
        if (r15 == null) goto L20;
        Function1 r3 = r15.getReadObserver();
    L21:
        Snapshot r4 = r14.makeCurrentNonObservable(r15);
        Function1 r11 = r3;
        Snapshot r12 = r4;
        Transition.TransitionAnimationState r0 = new Transition.TransitionAnimationState(r16, r17, AnimationStateKt.createZeroVectorFrom(r20, r18), r20, r21);     // Catch: Throwable -> L44
        r14.restoreNonObservable(r15, r12, r11);
        r22.updateRememberedValue(r0);
        r2 = r0;
    L26:
        final Transition.TransitionAnimationState r5 = (Transition.TransitionAnimationState) r2;
        ComposerKt.sourceInformationMarkerEnd(r22);
        int r6 = (r23 >> 3) & 8;
        int r7 = r23 << 3;
        int r8 = ((r6 << 6) | r9) | (r7 & 896);
        UpdateInitialAndTargetValues(r16, r5, r17, r18, r19, r22, (((r6 << 9) | r8) | (r7 & 7168)) | (57344 & r7));
        ComposerKt.sourceInformationMarkerStart(r22, -875349506, "CC(remember):Transition.kt#9igjgp");
        if (r10 <= 4) goto L31;
        if (r22.changed(r16) == false) goto L31;
    L32:
        boolean r13 = true;
    L34:
        boolean r24 = r22.changed(r5) | r13;
        Object r25 = r22.rememberedValue();
        if (r24 == false) goto L37;
    L38:
        r25 = new TransitionKt$$ExternalSyntheticLambda5(r16, r5);
        r22.updateRememberedValue(r25);
    L39:
        ComposerKt.sourceInformationMarkerEnd(r22);
        EffectsKt.DisposableEffect(r5, (Function1) r25, r22, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L42;
        ComposerKt.traceEventEnd();
    L42:
        ComposerKt.sourceInformationMarkerEnd(r22);
        return r5;
    L37:
        if (r25 != Composer.Companion.getEmpty()) goto L39;
    L31:
        if ((r23 & 6) == 4) goto L32;
        r13 = false;
    L44:
        th = th;
    L48:
        r14.restoreNonObservable(r15, r12, r11);
        throw th;
    L46:
        th = th;
        r11 = r3;
        r12 = r4;
        goto L48
    L20:
        r3 = null;
        goto L21
    L16:
        if (r2 != Composer.Companion.getEmpty()) goto L26;
    L10:
        if ((r23 & 6) == 4) goto L11;
        r1 = false;
        goto L13
    }

    private static final DisposableEffectResult createTransitionAnimation$lambda$31$lambda$30(final Transition r0, final Transition.TransitionAnimationState r1, DisposableEffectScope r2) {
        r0.addAnimation$animation_core(r1);
        return new TransitionKt$createTransitionAnimation$lambda$31$lambda$30$$inlined$onDispose$1(r0, r1);
    }

    private static final <S, T, V extends AnimationVector> void UpdateInitialAndTargetValues(final Transition<S> r7, final Transition<S>.TransitionAnimationState<T, V> r8, final T r9, final T r10, final FiniteAnimationSpec<T> r11, Composer r12, final int r13) {
        Composer r14 = r12.startRestartGroup(867041821);
        ComposerKt.sourceInformation(r14, "C(UpdateInitialAndTargetValues)N(transitionAnimation,initialValue,targetValue,animationSpec):Transition.kt#pdpnli");
        if ((r13 & 6) == 0) goto L5;
        int r1 = r13;
    L11:
        if ((r13 & 48) != 0) goto L18;
        if (r14.changed(r8) == false) goto L15;
        int r2 = 32;
    L16:
        r1 = r1 | r2;
        goto L18
    L15:
        r2 = 16;
    L18:
        if ((r13 & 384) != 0) goto L28;
        if ((r13 & 512) != 0) goto L22;
        boolean r3 = r14.changed(r9);
    L23:
        if (r3 == false) goto L25;
        int r4 = 256;
    L26:
        r1 = r1 | r4;
        goto L28
    L25:
        r4 = 128;
        goto L26
    L22:
        r3 = r14.changedInstance(r9);
    L28:
        if ((r13 & 3072) != 0) goto L38;
        if ((r13 & 4096) != 0) goto L32;
        boolean r5 = r14.changed(r10);
    L33:
        if (r5 == false) goto L35;
        int r6 = 2048;
    L36:
        r1 = r1 | r6;
        goto L38
    L35:
        r6 = 1024;
        goto L36
    L32:
        r5 = r14.changedInstance(r10);
    L38:
        if ((r13 & 24576) != 0) goto L48;
        if ((32768 & r13) != 0) goto L42;
        boolean r15 = r14.changed(r11);
    L43:
        if (r15 == false) goto L45;
        int r16 = 16384;
    L46:
        r1 = r1 | r16;
        goto L48
    L45:
        r16 = 8192;
        goto L46
    L42:
        r15 = r14.changedInstance(r11);
    L48:
        if ((r1 & 9363) == 9362) goto L50;
        boolean r17 = true;
    L52:
        if (r14.shouldExecute(r17, r1 & 1) == true) goto L54;
        r14.skipToGroupEnd();
    L64:
        ScopeUpdateScope r18 = r14.endRestartGroup();
        if (r18 == null) goto L68;
        r18.updateScope(new TransitionKt$$ExternalSyntheticLambda8(r7, r8, r9, r10, r11, r13));
        return;
    L68:
        return;
    L54:
        if (ComposerKt.isTraceInProgress() == false) goto L57;
        ComposerKt.traceEventStart(867041821, r1, -1, "androidx.compose.animation.core.UpdateInitialAndTargetValues (Transition.kt:1907)");
    L57:
        if (r7.isSeeking() == false) goto L59;
        r8.updateInitialAndTargetValue$animation_core(r9, r10, r11);
    L61:
        if (ComposerKt.isTraceInProgress() == false) goto L64;
        ComposerKt.traceEventEnd();
        goto L64
    L59:
        r8.updateTargetValue$animation_core(r10, r11);
        goto L61
    L50:
        r17 = false;
        goto L52
    L5:
        if (r14.changed(r7) == false) goto L7;
        int r19 = 4;
    L8:
        r1 = r19 | r13;
        goto L11
    L7:
        r19 = 2;
        goto L8
    }

    public static final <S> State<Float> animateFloat(Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Float>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, Float> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, 844118987, "CC(animateFloat)N(transitionSpec,label,targetValueByState)1951@83597L78:Transition.kt#pdpnli");
        if ((r22 & 1) == 0) goto L5;
        C00941 r2 = C00941.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "FloatAnimation";
    L10:
        TwoWayConverter<Float, AnimationVector1D> r4 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        int r7 = r21 << 3;
        int r3 = (((r21 & 14) | (r7 & 896)) | (r7 & 7168)) | (r7 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L35;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r3 & 14) ^ 6) <= 4) goto L17;
        if (r20.changed(r16) == false) goto L17;
    L18:
        boolean r8 = true;
    L20:
        Object r12 = r20.rememberedValue();
        if (r8 == false) goto L23;
    L24:
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r13 = r9.getCurrentThreadSnapshot();
        if (r13 == null) goto L27;
        Function1 r14 = r13.getReadObserver();
    L28:
        Snapshot r15 = r9.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L32
        r9.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L36:
        int r10 = (r3 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r3 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L41;
        if (r20.changed(r16) == false) goto L41;
    L42:
        boolean r114 = true;
    L44:
        Object r11 = r20.rememberedValue();
        if (r114 == false) goto L47;
    L48:
        r11 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r16));
        r20.updateRememberedValue(r11);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r11).getValue(), r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L54;
        if (r20.changed(r16) == false) goto L54;
    L55:
        boolean r23 = true;
    L57:
        Object r24 = r20.rememberedValue();
        if (r23 == false) goto L60;
    L61:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r16));
        r20.updateRememberedValue(r24);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<Float> r0 = createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r24).getValue(), r20, Integer.valueOf((r3 >> 3) & 112)), r4, r5, r20, r112 | ((r3 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L60:
        if (r24 != Composer.Companion.getEmpty()) goto L62;
    L54:
        if ((r3 & 6) == 4) goto L55;
        r23 = false;
        goto L57
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r3 & 6) == 4) goto L42;
        r114 = false;
    L32:
        th = move-exception;
        r9.restoreNonObservable(r13, r15, r14);
        throw th;
    L27:
        r14 = null;
        goto L28
    L23:
        if (r12 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r3 & 6) == 4) goto L18;
        r8 = false;
        goto L20
    L35:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L36
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    public static final <S> State<Dp> animateDp(Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Dp>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, Dp> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, -89793049, "CC(animateDp)N(transitionSpec,label,targetValueByState)1981@85315L75:Transition.kt#pdpnli");
        if ((r22 & 1) == 0) goto L5;
        AnonymousClass1 r2 = AnonymousClass1.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "DpAnimation";
    L10:
        TwoWayConverter<Dp, AnimationVector1D> r4 = VectorConvertersKt.getVectorConverter(Dp.Companion);
        int r7 = r21 << 3;
        int r3 = (((r21 & 14) | (r7 & 896)) | (r7 & 7168)) | (r7 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L35;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r3 & 14) ^ 6) <= 4) goto L17;
        if (r20.changed(r16) == false) goto L17;
    L18:
        boolean r8 = true;
    L20:
        Object r12 = r20.rememberedValue();
        if (r8 == false) goto L23;
    L24:
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r13 = r9.getCurrentThreadSnapshot();
        if (r13 == null) goto L27;
        Function1 r14 = r13.getReadObserver();
    L28:
        Snapshot r15 = r9.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L32
        r9.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L36:
        int r10 = (r3 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r3 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L41;
        if (r20.changed(r16) == false) goto L41;
    L42:
        boolean r114 = true;
    L44:
        Object r11 = r20.rememberedValue();
        if (r114 == false) goto L47;
    L48:
        r11 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r16));
        r20.updateRememberedValue(r11);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r11).getValue(), r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L54;
        if (r20.changed(r16) == false) goto L54;
    L55:
        boolean r23 = true;
    L57:
        Object r24 = r20.rememberedValue();
        if (r23 == false) goto L60;
    L61:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r16));
        r20.updateRememberedValue(r24);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<Dp> r0 = createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r24).getValue(), r20, Integer.valueOf((r3 >> 3) & 112)), r4, r5, r20, r112 | ((r3 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L60:
        if (r24 != Composer.Companion.getEmpty()) goto L62;
    L54:
        if ((r3 & 6) == 4) goto L55;
        r23 = false;
        goto L57
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r3 & 6) == 4) goto L42;
        r114 = false;
    L32:
        th = move-exception;
        r9.restoreNonObservable(r13, r15, r14);
        throw th;
    L27:
        r14 = null;
        goto L28
    L23:
        if (r12 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r3 & 6) == 4) goto L18;
        r8 = false;
        goto L20
    L35:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L36
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    public static final <S> State<Offset> animateOffset(Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Offset>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, Offset> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, -787164050, "CC(animateOffset)N(transitionSpec,label,targetValueByState)2011@87059L79:Transition.kt#pdpnli");
        if ((r22 & 1) == 0) goto L5;
        C00981 r2 = C00981.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "OffsetAnimation";
    L10:
        TwoWayConverter<Offset, AnimationVector2D> r4 = VectorConvertersKt.getVectorConverter(Offset.Companion);
        int r7 = r21 << 3;
        int r3 = (((r21 & 14) | (r7 & 896)) | (r7 & 7168)) | (r7 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L35;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r3 & 14) ^ 6) <= 4) goto L17;
        if (r20.changed(r16) == false) goto L17;
    L18:
        boolean r8 = true;
    L20:
        Object r12 = r20.rememberedValue();
        if (r8 == false) goto L23;
    L24:
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r13 = r9.getCurrentThreadSnapshot();
        if (r13 == null) goto L27;
        Function1 r14 = r13.getReadObserver();
    L28:
        Snapshot r15 = r9.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L32
        r9.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L36:
        int r10 = (r3 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r3 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L41;
        if (r20.changed(r16) == false) goto L41;
    L42:
        boolean r114 = true;
    L44:
        Object r11 = r20.rememberedValue();
        if (r114 == false) goto L47;
    L48:
        r11 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r16));
        r20.updateRememberedValue(r11);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r11).getValue(), r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L54;
        if (r20.changed(r16) == false) goto L54;
    L55:
        boolean r23 = true;
    L57:
        Object r24 = r20.rememberedValue();
        if (r23 == false) goto L60;
    L61:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r16));
        r20.updateRememberedValue(r24);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<Offset> r0 = createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r24).getValue(), r20, Integer.valueOf((r3 >> 3) & 112)), r4, r5, r20, r112 | ((r3 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L60:
        if (r24 != Composer.Companion.getEmpty()) goto L62;
    L54:
        if ((r3 & 6) == 4) goto L55;
        r23 = false;
        goto L57
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r3 & 6) == 4) goto L42;
        r114 = false;
    L32:
        th = move-exception;
        r9.restoreNonObservable(r13, r15, r14);
        throw th;
    L27:
        r14 = null;
        goto L28
    L23:
        if (r12 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r3 & 6) == 4) goto L18;
        r8 = false;
        goto L20
    L35:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L36
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    public static final <S> State<Size> animateSize(Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Size>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, Size> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, 967983196, "CC(animateSize)N(transitionSpec,label,targetValueByState)2041@88792L77:Transition.kt#pdpnli");
        if ((r22 & 1) == 0) goto L5;
        C01001 r2 = C01001.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "SizeAnimation";
    L10:
        TwoWayConverter<Size, AnimationVector2D> r4 = VectorConvertersKt.getVectorConverter(Size.Companion);
        int r7 = r21 << 3;
        int r3 = (((r21 & 14) | (r7 & 896)) | (r7 & 7168)) | (r7 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L35;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r3 & 14) ^ 6) <= 4) goto L17;
        if (r20.changed(r16) == false) goto L17;
    L18:
        boolean r8 = true;
    L20:
        Object r12 = r20.rememberedValue();
        if (r8 == false) goto L23;
    L24:
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r13 = r9.getCurrentThreadSnapshot();
        if (r13 == null) goto L27;
        Function1 r14 = r13.getReadObserver();
    L28:
        Snapshot r15 = r9.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L32
        r9.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L36:
        int r10 = (r3 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r3 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L41;
        if (r20.changed(r16) == false) goto L41;
    L42:
        boolean r114 = true;
    L44:
        Object r11 = r20.rememberedValue();
        if (r114 == false) goto L47;
    L48:
        r11 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r16));
        r20.updateRememberedValue(r11);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r11).getValue(), r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L54;
        if (r20.changed(r16) == false) goto L54;
    L55:
        boolean r23 = true;
    L57:
        Object r24 = r20.rememberedValue();
        if (r23 == false) goto L60;
    L61:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r16));
        r20.updateRememberedValue(r24);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<Size> r0 = createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r24).getValue(), r20, Integer.valueOf((r3 >> 3) & 112)), r4, r5, r20, r112 | ((r3 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L60:
        if (r24 != Composer.Companion.getEmpty()) goto L62;
    L54:
        if ((r3 & 6) == 4) goto L55;
        r23 = false;
        goto L57
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r3 & 6) == 4) goto L42;
        r114 = false;
    L32:
        th = move-exception;
        r9.restoreNonObservable(r13, r15, r14);
        throw th;
    L27:
        r14 = null;
        goto L28
    L23:
        if (r12 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r3 & 6) == 4) goto L18;
        r8 = false;
        goto L20
    L35:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L36
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    public static final <S> State<IntOffset> animateIntOffset(Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<IntOffset>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, IntOffset> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, -1335046959, "CC(animateIntOffset)N(transitionSpec,label,targetValueByState)2075@90580L82:Transition.kt#pdpnli");
        if ((r22 & 1) == 0) goto L5;
        C00961 r2 = C00961.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "IntOffsetAnimation";
    L10:
        TwoWayConverter<IntOffset, AnimationVector2D> r4 = VectorConvertersKt.getVectorConverter(IntOffset.Companion);
        int r7 = r21 << 3;
        int r3 = (((r21 & 14) | (r7 & 896)) | (r7 & 7168)) | (r7 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L35;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r3 & 14) ^ 6) <= 4) goto L17;
        if (r20.changed(r16) == false) goto L17;
    L18:
        boolean r8 = true;
    L20:
        Object r12 = r20.rememberedValue();
        if (r8 == false) goto L23;
    L24:
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r13 = r9.getCurrentThreadSnapshot();
        if (r13 == null) goto L27;
        Function1 r14 = r13.getReadObserver();
    L28:
        Snapshot r15 = r9.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L32
        r9.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L36:
        int r10 = (r3 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r3 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L41;
        if (r20.changed(r16) == false) goto L41;
    L42:
        boolean r114 = true;
    L44:
        Object r11 = r20.rememberedValue();
        if (r114 == false) goto L47;
    L48:
        r11 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r16));
        r20.updateRememberedValue(r11);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r11).getValue(), r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L54;
        if (r20.changed(r16) == false) goto L54;
    L55:
        boolean r23 = true;
    L57:
        Object r24 = r20.rememberedValue();
        if (r23 == false) goto L60;
    L61:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r16));
        r20.updateRememberedValue(r24);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<IntOffset> r0 = createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r24).getValue(), r20, Integer.valueOf((r3 >> 3) & 112)), r4, r5, r20, r112 | ((r3 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L60:
        if (r24 != Composer.Companion.getEmpty()) goto L62;
    L54:
        if ((r3 & 6) == 4) goto L55;
        r23 = false;
        goto L57
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r3 & 6) == 4) goto L42;
        r114 = false;
    L32:
        th = move-exception;
        r9.restoreNonObservable(r13, r15, r14);
        throw th;
    L27:
        r14 = null;
        goto L28
    L23:
        if (r12 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r3 & 6) == 4) goto L18;
        r8 = false;
        goto L20
    L35:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L36
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    public static final <S> State<Integer> animateInt(Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Integer>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, Integer> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, -230569122, "CC(animateInt)N(transitionSpec,label,targetValueByState)2105@92287L76:Transition.kt#pdpnli");
        if ((r22 & 1) == 0) goto L5;
        C00951 r2 = C00951.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "IntAnimation";
    L10:
        TwoWayConverter<Integer, AnimationVector1D> r4 = VectorConvertersKt.getVectorConverter(IntCompanionObject.INSTANCE);
        int r7 = r21 << 3;
        int r3 = (((r21 & 14) | (r7 & 896)) | (r7 & 7168)) | (r7 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L35;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r3 & 14) ^ 6) <= 4) goto L17;
        if (r20.changed(r16) == false) goto L17;
    L18:
        boolean r8 = true;
    L20:
        Object r12 = r20.rememberedValue();
        if (r8 == false) goto L23;
    L24:
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r13 = r9.getCurrentThreadSnapshot();
        if (r13 == null) goto L27;
        Function1 r14 = r13.getReadObserver();
    L28:
        Snapshot r15 = r9.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L32
        r9.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L36:
        int r10 = (r3 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r3 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L41;
        if (r20.changed(r16) == false) goto L41;
    L42:
        boolean r114 = true;
    L44:
        Object r11 = r20.rememberedValue();
        if (r114 == false) goto L47;
    L48:
        r11 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r16));
        r20.updateRememberedValue(r11);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r11).getValue(), r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L54;
        if (r20.changed(r16) == false) goto L54;
    L55:
        boolean r23 = true;
    L57:
        Object r24 = r20.rememberedValue();
        if (r23 == false) goto L60;
    L61:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r16));
        r20.updateRememberedValue(r24);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<Integer> r0 = createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r24).getValue(), r20, Integer.valueOf((r3 >> 3) & 112)), r4, r5, r20, r112 | ((r3 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L60:
        if (r24 != Composer.Companion.getEmpty()) goto L62;
    L54:
        if ((r3 & 6) == 4) goto L55;
        r23 = false;
        goto L57
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r3 & 6) == 4) goto L42;
        r114 = false;
    L32:
        th = move-exception;
        r9.restoreNonObservable(r13, r15, r14);
        throw th;
    L27:
        r14 = null;
        goto L28
    L23:
        if (r12 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r3 & 6) == 4) goto L18;
        r8 = false;
        goto L20
    L35:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L36
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    public static final <S> State<IntSize> animateIntSize(Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<IntSize>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, IntSize> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, -2107443841, "CC(animateIntSize)N(transitionSpec,label,targetValueByState)2136@94040L80:Transition.kt#pdpnli");
        if ((r22 & 1) == 0) goto L5;
        C00971 r2 = C00971.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "IntSizeAnimation";
    L10:
        TwoWayConverter<IntSize, AnimationVector2D> r4 = VectorConvertersKt.getVectorConverter(IntSize.Companion);
        int r7 = r21 << 3;
        int r3 = (((r21 & 14) | (r7 & 896)) | (r7 & 7168)) | (r7 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L35;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r3 & 14) ^ 6) <= 4) goto L17;
        if (r20.changed(r16) == false) goto L17;
    L18:
        boolean r8 = true;
    L20:
        Object r12 = r20.rememberedValue();
        if (r8 == false) goto L23;
    L24:
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r13 = r9.getCurrentThreadSnapshot();
        if (r13 == null) goto L27;
        Function1 r14 = r13.getReadObserver();
    L28:
        Snapshot r15 = r9.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L32
        r9.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L36:
        int r10 = (r3 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r3 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L41;
        if (r20.changed(r16) == false) goto L41;
    L42:
        boolean r114 = true;
    L44:
        Object r11 = r20.rememberedValue();
        if (r114 == false) goto L47;
    L48:
        r11 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r16));
        r20.updateRememberedValue(r11);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r11).getValue(), r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L54;
        if (r20.changed(r16) == false) goto L54;
    L55:
        boolean r23 = true;
    L57:
        Object r24 = r20.rememberedValue();
        if (r23 == false) goto L60;
    L61:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r16));
        r20.updateRememberedValue(r24);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<IntSize> r0 = createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r24).getValue(), r20, Integer.valueOf((r3 >> 3) & 112)), r4, r5, r20, r112 | ((r3 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L60:
        if (r24 != Composer.Companion.getEmpty()) goto L62;
    L54:
        if ((r3 & 6) == 4) goto L55;
        r23 = false;
        goto L57
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r3 & 6) == 4) goto L42;
        r114 = false;
    L32:
        th = move-exception;
        r9.restoreNonObservable(r13, r15, r14);
        throw th;
    L27:
        r14 = null;
        goto L28
    L23:
        if (r12 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r3 & 6) == 4) goto L18;
        r8 = false;
        goto L20
    L35:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L36
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    public static final <S> State<Rect> animateRect(Transition<S> r16, Function3<? super Transition.Segment<S>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Rect>> r17, String r18, Function3<? super S, ? super Composer, ? super Integer, Rect> r19, Composer r20, int r21, int r22) {
        ComposerKt.sourceInformationMarkerStart(r20, 1420827071, "CC(animateRect)N(transitionSpec,label,targetValueByState)2166@95774L77:Transition.kt#pdpnli");
        if ((r22 & 1) == 0) goto L5;
        C00991 r2 = C00991.INSTANCE;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r5 = "RectAnimation";
    L10:
        TwoWayConverter<Rect, AnimationVector4D> r4 = VectorConvertersKt.getVectorConverter(Rect.Companion);
        int r7 = r21 << 3;
        int r3 = (((r21 & 14) | (r7 & 896)) | (r7 & 7168)) | (r7 & 57344);
        ComposerKt.sourceInformationMarkerStart(r20, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r16.isSeeking() == true) goto L35;
        r20.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r20, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r20, -1054611820, "CC(remember):Transition.kt#9igjgp");
        if (((r3 & 14) ^ 6) <= 4) goto L17;
        if (r20.changed(r16) == false) goto L17;
    L18:
        boolean r8 = true;
    L20:
        Object r12 = r20.rememberedValue();
        if (r8 == false) goto L23;
    L24:
        Snapshot.Companion r9 = Snapshot.Companion;
        Snapshot r13 = r9.getCurrentThreadSnapshot();
        if (r13 == null) goto L27;
        Function1 r14 = r13.getReadObserver();
    L28:
        Snapshot r15 = r9.makeCurrentNonObservable(r13);
        S r110 = r16.getCurrentState();     // Catch: Throwable -> L32
        r9.restoreNonObservable(r13, r15, r14);
        r20.updateRememberedValue(r110);
        r12 = r110;
    L31:
        ComposerKt.sourceInformationMarkerEnd(r20);
        r20.endReplaceGroup();
    L36:
        int r10 = (r3 >> 9) & 112;
        Object r111 = r19.invoke(r12, r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054592126, "CC(remember):Transition.kt#9igjgp");
        int r112 = r3 & 14;
        int r113 = r112 ^ 6;
        if (r113 <= 4) goto L41;
        if (r20.changed(r16) == false) goto L41;
    L42:
        boolean r114 = true;
    L44:
        Object r11 = r20.rememberedValue();
        if (r114 == false) goto L47;
    L48:
        r11 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(r16));
        r20.updateRememberedValue(r11);
    L49:
        ComposerKt.sourceInformationMarkerEnd(r20);
        Object r1 = r19.invoke(((State) r11).getValue(), r20, Integer.valueOf(r10));
        ComposerKt.sourceInformationMarkerStart(r20, -1054589058, "CC(remember):Transition.kt#9igjgp");
        if (r113 <= 4) goto L54;
        if (r20.changed(r16) == false) goto L54;
    L55:
        boolean r23 = true;
    L57:
        Object r24 = r20.rememberedValue();
        if (r23 == false) goto L60;
    L61:
        r24 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$animationSpec$1$1(r16));
        r20.updateRememberedValue(r24);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r20);
        State<Rect> r0 = createTransitionAnimation(r16, r111, r1, (FiniteAnimationSpec) r2.invoke(((State) r24).getValue(), r20, Integer.valueOf((r3 >> 3) & 112)), r4, r5, r20, r112 | ((r3 << 6) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r20);
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r0;
    L60:
        if (r24 != Composer.Companion.getEmpty()) goto L62;
    L54:
        if ((r3 & 6) == 4) goto L55;
        r23 = false;
        goto L57
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r3 & 6) == 4) goto L42;
        r114 = false;
    L32:
        th = move-exception;
        r9.restoreNonObservable(r13, r15, r14);
        throw th;
    L27:
        r14 = null;
        goto L28
    L23:
        if (r12 != Composer.Companion.getEmpty()) goto L31;
    L17:
        if ((r3 & 6) == 4) goto L18;
        r8 = false;
        goto L20
    L35:
        r20.startReplaceGroup(1666853325);
        r20.endReplaceGroup();
        r12 = r16.getCurrentState();
        goto L36
    L9:
        r5 = r18;
        goto L10
    L5:
        r2 = r17;
        goto L7
    }

    private static final DisposableEffectResult updateTransition$lambda$3$lambda$2(final Transition r0, DisposableEffectScope r1) {
        return new TransitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1(r0);
    }

    private static final DisposableEffectResult rememberTransition$lambda$13$lambda$12(final Transition r0, DisposableEffectScope r1) {
        return new TransitionKt$rememberTransition$lambda$13$lambda$12$$inlined$onDispose$1(r0);
    }

    private static final DisposableEffectResult createDeferredAnimation$lambda$17$lambda$16(final Transition r0, final Transition.DeferredAnimation r1, DisposableEffectScope r2) {
        return new TransitionKt$createDeferredAnimation$lambda$17$lambda$16$$inlined$onDispose$1(r0, r1);
    }
}
