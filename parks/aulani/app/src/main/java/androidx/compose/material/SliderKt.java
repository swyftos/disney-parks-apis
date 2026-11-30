package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.PointMode;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u001a\u007f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0003\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001aj\u0010\u0015\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\t2\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00050\u00182\u0014\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f0\u0018H\u0002\u001a\u007f\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0003\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u001b\u001aK\u0010\u001c\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010!\u001ak\u0010\"\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010)\u001aC\u0010*\u001a\u00020\u0001*\u00020+2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\t2\u0006\u0010.\u001a\u00020-H\u0003¢\u0006\u0004\b/\u00100\u001aS\u00101\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0003H\u0003¢\u0006\u0002\u00104\u001a.\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0003H\u0002\u001a2\u00109\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u0003\u0018\u00010:*\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0082@¢\u0006\u0004\bA\u0010B\u001a\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a0\u0010D\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u0003H\u0002\u001a<\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u00032\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010H\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u0003H\u0002\u001a \u0010K\u001a\u00020\u00032\u0006\u0010L\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u00032\u0006\u0010N\u001a\u00020\u0003H\u0002\u001aS\u0010O\u001a\u00020\u00012\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00030S2\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010T\u001a\\\u0010U\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0002\u001aj\u0010V\u001a\u00020\u0007*\u00020\u00072\u0006\u0010W\u001a\u00020X2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\t2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0018\u0010Z\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00050\u00182\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00030S2\u0006\u0010\b\u001a\u00020\tH\u0002\u001a.\u0010\\\u001a\u00020\u00012\u0006\u0010W\u001a\u00020X2\u0006\u00106\u001a\u00020\u00032\u0006\u0010]\u001a\u00020\u00032\u0006\u0010^\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010_\u001a\u0098\u0001\u0010`\u001a\u00020\u0007*\u00020\u00072\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00112\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u00108\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0018\u0010Z\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00050\u00182\u001e\u0010c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010d0\u0018H\u0002\"\u0016\u0010e\u001a\u00020-X\u0080\u0004¢\u0006\n\n\u0002\u0010h\u001a\u0004\bf\u0010g\"\u0010\u0010i\u001a\u00020-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010h\"\u0010\u0010j\u001a\u00020-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010h\"\u0010\u0010k\u001a\u00020-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010h\"\u0016\u0010l\u001a\u00020-X\u0080\u0004¢\u0006\n\n\u0002\u0010h\u001a\u0004\bm\u0010g\"\u0010\u0010n\u001a\u00020-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010h\"\u0010\u0010o\u001a\u00020-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010h\"\u000e\u0010p\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00030rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006s"}, d2 = {"Slider", "", "value", "", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "valueRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "steps", "", "onValueChangeFinished", "Lkotlin/Function0;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "colors", "Landroidx/compose/material/SliderColors;", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/SliderColors;Landroidx/compose/runtime/Composer;II)V", "slideOnKeyEvents", "isRtl", "onValueChangeState", "Landroidx/compose/runtime/State;", "onValueChangeFinishedState", "RangeSlider", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material/SliderColors;Landroidx/compose/runtime/Composer;II)V", "SliderImpl", "positionFraction", "tickFractions", "", "width", "(ZFLjava/util/List;Landroidx/compose/material/SliderColors;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "RangeSliderImpl", "positionFractionStart", "positionFractionEnd", "startInteractionSource", "endInteractionSource", "startThumbSemantics", "endThumbSemantics", "(ZFFLjava/util/List;Landroidx/compose/material/SliderColors;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SliderThumb", "Landroidx/compose/foundation/layout/BoxScope;", "offset", "Landroidx/compose/ui/unit/Dp;", "thumbSize", "SliderThumb-PcYyNuk", "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/ui/Modifier;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/SliderColors;ZFLandroidx/compose/runtime/Composer;I)V", "Track", "thumbPx", "trackStrokeWidth", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/SliderColors;ZFFLjava/util/List;FFLandroidx/compose/runtime/Composer;I)V", "snapValueToTick", "current", "minPx", "maxPx", "awaitSlop", "Lkotlin/Pair;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "id", "Landroidx/compose/ui/input/pointer/PointerId;", "type", "Landroidx/compose/ui/input/pointer/PointerType;", "awaitSlop-8vUncbI", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stepsToTickFractions", "scale", "a1", "b1", "x1", "a2", "b2", "x", "calcFraction", "a", "b", "pos", "CorrectValueSideEffect", "scaleToOffset", "trackRange", "valueState", "Landroidx/compose/runtime/MutableState;", "(Lkotlin/jvm/functions/Function1;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/MutableState;FLandroidx/compose/runtime/Composer;I)V", "sliderSemantics", "sliderTapModifier", "draggableState", "Landroidx/compose/foundation/gestures/DraggableState;", "rawOffset", "gestureEndAction", "pressOffset", "animateToTarget", "target", "velocity", "(Landroidx/compose/foundation/gestures/DraggableState;FFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rangeSliderPressDragModifier", "rawOffsetStart", "rawOffsetEnd", "onDrag", "Lkotlin/Function2;", "ThumbRadius", "getThumbRadius", "()F", "F", "ThumbRippleRadius", "ThumbDefaultElevation", "ThumbPressedElevation", "TrackHeight", "getTrackHeight", "SliderHeight", "SliderMinWidth", "DefaultSliderConstraints", "SliderToTickAnimation", "Landroidx/compose/animation/core/TweenSpec;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SliderKt {
    private static final Modifier DefaultSliderConstraints = null;
    private static final float SliderHeight = 0.0f;
    private static final float SliderMinWidth = 0.0f;
    private static final TweenSpec<Float> SliderToTickAnimation = null;
    private static final float ThumbDefaultElevation = 0.0f;
    private static final float ThumbPressedElevation = 0.0f;
    private static final float ThumbRadius = 0.0f;
    private static final float ThumbRippleRadius = 0.0f;
    private static final float TrackHeight = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$RangeSlider$2, reason: invalid class name */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ SliderColors $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ MutableInteractionSource $endInteractionSource;
        final /* synthetic */ Function0<Unit> $onValueChangeFinished;
        final /* synthetic */ State<Function1<ClosedFloatingPointRange<Float>, Unit>> $onValueChangeState;
        final /* synthetic */ MutableInteractionSource $startInteractionSource;
        final /* synthetic */ int $steps;
        final /* synthetic */ List<Float> $tickFractions;
        final /* synthetic */ ClosedFloatingPointRange<Float> $value;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

        public static /* synthetic */ Unit $r8$lambda$1tJdS2Lc48q1OS0d3xbgA2U1gDE(State r0, float r1, float r2) {
            return invoke$lambda$10$lambda$9(r0, r1, r2);
        }

        public static /* synthetic */ Unit $r8$lambda$3M7Sks3FPgzqdr5KfYssPUsQiac(MutableFloatState r0, MutableFloatState r1, List r2, Ref.FloatRef r3, Ref.FloatRef r4, Function0 r5, CoroutineScope r6, State r7, ClosedFloatingPointRange r8, boolean r9) {
            return invoke$lambda$6$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
        }

        public static /* synthetic */ Unit $r8$lambda$UJAfLIMF2QslmNI3NsXnt3eANYo(State r0, float r1, float r2) {
            return invoke$lambda$12$lambda$11(r0, r1, r2);
        }

        public static /* synthetic */ Unit $r8$lambda$b40wJ5nNL205AVmWcLqs5rxbN7s(MutableFloatState r0, MutableFloatState r1, ClosedFloatingPointRange r2, Ref.FloatRef r3, Ref.FloatRef r4, State r5, ClosedFloatingPointRange r6, boolean r7, float r8) {
            return invoke$lambda$8$lambda$7(r0, r1, r2, r3, r4, r5, r6, r7, r8);
        }

        AnonymousClass2(ClosedFloatingPointRange<Float> r1, ClosedFloatingPointRange<Float> r2, List<Float> r3, Function0<Unit> r4, State<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> r5, MutableInteractionSource r6, MutableInteractionSource r7, boolean r8, int r9, SliderColors r10) {
            this.$valueRange = r1;
            this.$value = r2;
            this.$tickFractions = r3;
            this.$onValueChangeFinished = r4;
            this.$onValueChangeState = r5;
            this.$startInteractionSource = r6;
            this.$endInteractionSource = r7;
            this.$enabled = r8;
            this.$steps = r9;
            this.$colors = r10;
        }

        public static final /* synthetic */ float access$invoke$scaleToOffset(ClosedFloatingPointRange r0, Ref.FloatRef r1, Ref.FloatRef r2, float r3) {
            return invoke$scaleToOffset(r0, r1, r2, r3);
        }

        public static final /* synthetic */ ClosedFloatingPointRange access$invoke$scaleToUserValue(Ref.FloatRef r0, Ref.FloatRef r1, ClosedFloatingPointRange r2, ClosedFloatingPointRange r3) {
            return invoke$scaleToUserValue(r0, r1, r2, r3);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
            invoke((BoxWithConstraintsScope) r1, (Composer) r2, ((Number) r3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope r27, Composer r28, int r29) {
            ComposerKt.sourceInformation(r28, "C418@18639L7,423@18800L7,434@19228L60,435@19316L67,438@19429L15,437@19393L165,445@19603L15,444@19567L170,452@19759L24,454@19867L1029,454@19827L1069,480@20978L985,480@20931L1032,525@23062L63,534@23393L65,540@23603L341:Slider.kt#jmzs0o");
            if ((r29 & 6) != 0) goto L9;
            BoxWithConstraintsScope r1 = r27;
            if (r28.changed(r1) == false) goto L7;
            int r2 = 4;
        L8:
            int r3 = r29 | r2;
        L11:
            if ((r3 & 19) == 18) goto L13;
            boolean r4 = true;
        L15:
            if (r28.shouldExecute(r4, r3 & 1) == true) goto L17;
            r28.skipToGroupEnd();
            return;
        L17:
            if (ComposerKt.isTraceInProgress() == false) goto L19;
            ComposerKt.traceEventStart(652589923, r3, -1, "androidx.compose.material.RangeSlider.<anonymous> (Slider.kt:418)");
        L19:
            CompositionLocal r5 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(r28, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r6 = r28.consume(r5);
            ComposerKt.sourceInformationMarkerEnd(r28);
            if (r6 != LayoutDirection.Rtl) goto L22;
            boolean r15 = true;
        L23:
            float r9 = Constraints.getMaxWidth-impl(r1.mo886getConstraintsmsEJaDk());
            final Ref.FloatRef r10 = new Ref.FloatRef();
            final Ref.FloatRef r11 = new Ref.FloatRef();
            CompositionLocal r7 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(r28, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r8 = r28.consume(r7);
            ComposerKt.sourceInformationMarkerEnd(r28);
            Density r12 = (Density) r8;
            r10.element = r9 - r12.toPx-0680j_4(SliderKt.getThumbRadius());
            r11.element = r12.toPx-0680j_4(SliderKt.getThumbRadius());
            ComposerKt.sourceInformationMarkerStart(r28, 73711071, "CC(remember):Slider.kt#9igjgp");
            ClosedFloatingPointRange<Float> r13 = this.$value;
            ClosedFloatingPointRange<Float> r14 = this.$valueRange;
            Object r16 = r28.rememberedValue();
            if (r16 != Composer.Companion.getEmpty()) goto L26;
            r16 = PrimitiveSnapshotStateKt.mutableFloatStateOf(invoke$scaleToOffset(r14, r11, r10, ((Number) r13.getStart()).floatValue()));
            r28.updateRememberedValue(r16);
        L26:
            final State r17 = (MutableFloatState) r16;
            ComposerKt.sourceInformationMarkerEnd(r28);
            ComposerKt.sourceInformationMarkerStart(r28, 73713894, "CC(remember):Slider.kt#9igjgp");
            ClosedFloatingPointRange<Float> r18 = this.$value;
            ClosedFloatingPointRange<Float> r19 = this.$valueRange;
            Object r20 = r28.rememberedValue();
            if (r20 != Composer.Companion.getEmpty()) goto L29;
            r20 = PrimitiveSnapshotStateKt.mutableFloatStateOf(invoke$scaleToOffset(r19, r11, r10, ((Number) r18.getEndInclusive()).floatValue()));
            r28.updateRememberedValue(r20);
        L29:
            final State r110 = (MutableFloatState) r20;
            ComposerKt.sourceInformationMarkerEnd(r28);
            ComposerKt.sourceInformationMarkerStart(r28, 73717458, "CC(remember):Slider.kt#9igjgp");
            boolean r21 = (r28.changed(this.$valueRange) | r28.changed(r11.element)) | r28.changed(r10.element);
            ClosedFloatingPointRange<Float> r22 = this.$valueRange;
            Object r23 = r28.rememberedValue();
            if (r21 == false) goto L32;
        L33:
            r23 = (KFunction) new SliderKt$RangeSlider$2$2$1(r22, r11, r10);
            r28.updateRememberedValue(r23);
        L34:
            ComposerKt.sourceInformationMarkerEnd(r28);
            SliderKt.access$CorrectValueSideEffect((KFunction) r23, this.$valueRange, RangesKt.rangeTo(r11.element, r10.element), (MutableState) r17, ((Number) this.$value.getStart()).floatValue(), r28, 3072);
            ComposerKt.sourceInformationMarkerStart(r28, 73723026, "CC(remember):Slider.kt#9igjgp");
            boolean r24 = (r28.changed(this.$valueRange) | r28.changed(r11.element)) | r28.changed(r10.element);
            ClosedFloatingPointRange<Float> r25 = this.$valueRange;
            Object r26 = r28.rememberedValue();
            if (r24 == false) goto L37;
        L38:
            r26 = (KFunction) new SliderKt$RangeSlider$2$3$1(r25, r11, r10);
            r28.updateRememberedValue(r26);
        L39:
            ComposerKt.sourceInformationMarkerEnd(r28);
            SliderKt.access$CorrectValueSideEffect((KFunction) r26, this.$valueRange, RangesKt.rangeTo(r11.element, r10.element), (MutableState) r110, ((Number) this.$value.getEndInclusive()).floatValue(), r28, 3072);
            ComposerKt.sourceInformationMarkerStart(r28, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(r28, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object r30 = r28.rememberedValue();
            if (r30 != Composer.Companion.getEmpty()) goto L42;
            r30 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r28);
            r28.updateRememberedValue(r30);
        L42:
            final CoroutineScope r31 = (CoroutineScope) r30;
            ComposerKt.sourceInformationMarkerEnd(r28);
            ComposerKt.sourceInformationMarkerEnd(r28);
            ComposerKt.sourceInformationMarkerStart(r28, 73732488, "CC(remember):Slider.kt#9igjgp");
            boolean r32 = (((((r28.changedInstance(this.$tickFractions) | r28.changed(r11.element)) | r28.changed(r10.element)) | r28.changed(this.$onValueChangeFinished)) | r28.changedInstance(r31)) | r28.changed(this.$onValueChangeState)) | r28.changed(this.$valueRange);
            final List<Float> r33 = this.$tickFractions;
            final Function0<Unit> r34 = this.$onValueChangeFinished;
            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> r35 = this.$onValueChangeState;
            final ClosedFloatingPointRange<Float> r36 = this.$valueRange;
            Object r111 = r28.rememberedValue();
            if (r32 == false) goto L45;
        L48:
            r111 = new SliderKt$RangeSlider$2$$ExternalSyntheticLambda0(r17, r110, r33, r11, r10, r34, r31, r35, r36);
            Ref.FloatRef r37 = r11;
            Ref.FloatRef r38 = r10;
            r28.updateRememberedValue(r111);
        L49:
            ComposerKt.sourceInformationMarkerEnd(r28);
            State r39 = SnapshotStateKt.rememberUpdatedState((Function1) r111, r28, 0);
            ComposerKt.sourceInformationMarkerStart(r28, 73767996, "CC(remember):Slider.kt#9igjgp");
            boolean r40 = (((r28.changed(this.$valueRange) | r28.changed(r37.element)) | r28.changed(r38.element)) | r28.changed(this.$value)) | r28.changed(this.$onValueChangeState);
            final ClosedFloatingPointRange<Float> r41 = this.$value;
            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> r42 = this.$onValueChangeState;
            final ClosedFloatingPointRange<Float> r112 = this.$valueRange;
            Object r113 = r28.rememberedValue();
            if (r40 == false) goto L52;
        L53:
            final Ref.FloatRef r210 = r38;
            final Ref.FloatRef r211 = r37;
            r113 = new SliderKt$RangeSlider$2$$ExternalSyntheticLambda1(r17, r110, r41, r211, r210, r42, r112);
            r28.updateRememberedValue(r113);
        L54:
            ComposerKt.sourceInformationMarkerEnd(r28);
            Modifier r43 = SliderKt.access$rangeSliderPressDragModifier(Modifier.Companion, this.$startInteractionSource, this.$endInteractionSource, r17, r110, this.$enabled, r15, r9, this.$valueRange, r39, SnapshotStateKt.rememberUpdatedState((Function2) r113, r28, 0));
            final float r114 = RangesKt.coerceIn(((Number) this.$value.getStart()).floatValue(), ((Number) this.$valueRange.getStart()).floatValue(), ((Number) this.$value.getEndInclusive()).floatValue());
            final float r44 = RangesKt.coerceIn(((Number) this.$value.getEndInclusive()).floatValue(), ((Number) this.$value.getStart()).floatValue(), ((Number) this.$valueRange.getEndInclusive()).floatValue());
            float r45 = SliderKt.access$calcFraction(((Number) this.$valueRange.getStart()).floatValue(), ((Number) this.$valueRange.getEndInclusive()).floatValue(), r114);
            float r46 = SliderKt.access$calcFraction(((Number) this.$valueRange.getStart()).floatValue(), ((Number) this.$valueRange.getEndInclusive()).floatValue(), r44);
            int r115 = (int) Math.floor(this.$steps * r46);
            int r47 = (int) Math.floor(this.$steps * (1.0f - r45));
            Modifier r116 = Modifier.Companion;
            boolean r117 = this.$enabled;
            ComposerKt.sourceInformationMarkerStart(r28, 73833762, "CC(remember):Slider.kt#9igjgp");
            boolean r118 = r28.changed(this.$onValueChangeState) | r28.changed(r44);
            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> r119 = this.$onValueChangeState;
            Object r120 = r28.rememberedValue();
            if (r118 == false) goto L57;
        L58:
            r120 = new SliderKt$RangeSlider$2$$ExternalSyntheticLambda2(r119, r44);
            r28.updateRememberedValue(r120);
        L59:
            ComposerKt.sourceInformationMarkerEnd(r28);
            Modifier r48 = SliderKt.access$sliderSemantics(r116, r114, r117, (Function1) r120, this.$onValueChangeFinished, RangesKt.rangeTo(((Number) this.$valueRange.getStart()).floatValue(), r44), r115);
            Modifier r121 = Modifier.Companion;
            boolean r122 = this.$enabled;
            ComposerKt.sourceInformationMarkerStart(r28, 73844356, "CC(remember):Slider.kt#9igjgp");
            boolean r49 = r28.changed(this.$onValueChangeState) | r28.changed(r114);
            final State<Function1<ClosedFloatingPointRange<Float>, Unit>> r123 = this.$onValueChangeState;
            Object r124 = r28.rememberedValue();
            if (r49 == false) goto L62;
        L63:
            r124 = new SliderKt$RangeSlider$2$$ExternalSyntheticLambda3(r123, r114);
            r28.updateRememberedValue(r124);
        L64:
            ComposerKt.sourceInformationMarkerEnd(r28);
            SliderKt.access$RangeSliderImpl(this.$enabled, r45, r46, this.$tickFractions, this.$colors, r38.element - r37.element, this.$startInteractionSource, this.$endInteractionSource, r43, r48, SliderKt.access$sliderSemantics(r121, r44, r122, (Function1) r124, this.$onValueChangeFinished, RangesKt.rangeTo(r114, ((Number) this.$valueRange.getEndInclusive()).floatValue()), r47), r28, 14155776, 0);
            if (ComposerKt.isTraceInProgress() == false) goto L70;
            ComposerKt.traceEventEnd();
            return;
        L70:
            return;
        L62:
            if (r124 != Composer.Companion.getEmpty()) goto L64;
        L57:
            if (r120 != Composer.Companion.getEmpty()) goto L59;
        L52:
            if (r113 != Composer.Companion.getEmpty()) goto L54;
        L45:
            if (r111 == Composer.Companion.getEmpty()) goto L48;
            r38 = r10;
            r37 = r11;
            goto L49
        L37:
            if (r26 != Composer.Companion.getEmpty()) goto L39;
        L32:
            if (r23 != Composer.Companion.getEmpty()) goto L34;
        L22:
            r15 = false;
            goto L23
        L13:
            r4 = false;
            goto L15
        L7:
            r2 = 2;
            goto L8
        L9:
            r1 = r27;
            r3 = r29;
            goto L11
        }

        private static final ClosedFloatingPointRange<Float> invoke$scaleToUserValue(Ref.FloatRef r1, Ref.FloatRef r2, ClosedFloatingPointRange<Float> r3, ClosedFloatingPointRange<Float> r4) {
            return SliderKt.access$scale(r1.element, r2.element, r4, ((Number) r3.getStart()).floatValue(), ((Number) r3.getEndInclusive()).floatValue());
        }

        private static final float invoke$scaleToOffset(ClosedFloatingPointRange<Float> r1, Ref.FloatRef r2, Ref.FloatRef r3, float r4) {
            return SliderKt.access$scale(((Number) r1.getStart()).floatValue(), ((Number) r1.getEndInclusive()).floatValue(), r4, r2.element, r3.element);
        }

        private static final Unit invoke$lambda$6$lambda$5(MutableFloatState r13, MutableFloatState r14, List r15, Ref.FloatRef r16, Ref.FloatRef r17, Function0 r18, CoroutineScope r19, State r20, ClosedFloatingPointRange r21, boolean r22) {
            if (r22 == false) goto L4;
            MutableFloatState r0 = r13;
        L5:
            float r2 = r0.getFloatValue();
            float r3 = SliderKt.access$snapValueToTick(r2, r15, r16.element, r17.element);
            if (r2 != r3) goto L11;
            if (r18 == null) goto L10;
            r18.invoke();
        L10:
            return Unit.INSTANCE;
        L11:
            BuildersKt.launch$default(r19, null, null, new SliderKt$RangeSlider$2$gestureEndAction$1$1$1(r2, r3, r18, r22, r13, r14, r20, r16, r17, r21, null), 3, null);
            return Unit.INSTANCE;
        L4:
            r0 = r14;
            goto L5
        }

        private static final Unit invoke$lambda$8$lambda$7(MutableFloatState r0, MutableFloatState r1, ClosedFloatingPointRange r2, Ref.FloatRef r3, Ref.FloatRef r4, State r5, ClosedFloatingPointRange r6, boolean r7, float r8) {
            if (r7 == false) goto L4;
            r0.setFloatValue(r0.getFloatValue() + r8);
            r1.setFloatValue(invoke$scaleToOffset(r6, r3, r4, ((Number) r2.getEndInclusive()).floatValue()));
            float r9 = r1.getFloatValue();
            ClosedFloatingPointRange r10 = RangesKt.rangeTo(RangesKt.coerceIn(r0.getFloatValue(), r3.element, r9), r9);
        L5:
            ((Function1) r5.getValue()).invoke(invoke$scaleToUserValue(r3, r4, r6, r10));
            return Unit.INSTANCE;
        L4:
            r1.setFloatValue(r1.getFloatValue() + r8);
            r0.setFloatValue(invoke$scaleToOffset(r6, r3, r4, ((Number) r2.getStart()).floatValue()));
            float r11 = r0.getFloatValue();
            r10 = RangesKt.rangeTo(r11, RangesKt.coerceIn(r1.getFloatValue(), r11, r4.element));
            goto L5
        }

        private static final Unit invoke$lambda$10$lambda$9(State r0, float r1, float r2) {
            ((Function1) r0.getValue()).invoke(RangesKt.rangeTo(r2, r1));
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$12$lambda$11(State r0, float r1, float r2) {
            ((Function1) r0.getValue()).invoke(RangesKt.rangeTo(r1, r2));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$Slider$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C02212 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ SliderColors $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ Function0<Unit> $onValueChangeFinished;
        final /* synthetic */ State<Function1<Float, Unit>> $onValueChangeState;
        final /* synthetic */ List<Float> $tickFractions;
        final /* synthetic */ float $value;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

        public static /* synthetic */ Unit $r8$lambda$QU0RD714ThUUCh5OSiunF0Brnys(MutableFloatState r0, List r1, Ref.FloatRef r2, Ref.FloatRef r3, CoroutineScope r4, SliderDraggableState r5, Function0 r6, float r7) {
            return invoke$lambda$7$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7);
        }

        /* JADX INFO: renamed from: $r8$lambda$jzZZ6XLLq-0WBrJ7XoujQRvy07M, reason: not valid java name */
        public static /* synthetic */ Unit m2483$r8$lambda$jzZZ6XLLq0WBrJ7XoujQRvy07M(MutableFloatState r0, MutableFloatState r1, Ref.FloatRef r2, Ref.FloatRef r3, State r4, ClosedFloatingPointRange r5, float r6) {
            return invoke$lambda$4$lambda$3(r0, r1, r2, r3, r4, r5, r6);
        }

        C02212(ClosedFloatingPointRange<Float> r1, float r2, List<Float> r3, Function0<Unit> r4, MutableInteractionSource r5, boolean r6, SliderColors r7, State<? extends Function1<? super Float, Unit>> r8) {
            this.$valueRange = r1;
            this.$value = r2;
            this.$tickFractions = r3;
            this.$onValueChangeFinished = r4;
            this.$interactionSource = r5;
            this.$enabled = r6;
            this.$colors = r7;
            this.$onValueChangeState = r8;
        }

        public static final /* synthetic */ float access$invoke$scaleToOffset(ClosedFloatingPointRange r0, Ref.FloatRef r1, Ref.FloatRef r2, float r3) {
            return invoke$scaleToOffset(r0, r1, r2, r3);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
            invoke((BoxWithConstraintsScope) r1, (Composer) r2, ((Number) r3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope r24, Composer r25, int r26) {
            ComposerKt.sourceInformation(r25, "C195@9057L7,200@9218L7,211@9632L24,212@9681L54,213@9762L36,216@9841L420,225@10294L15,225@10271L83,228@10437L633,228@10399L671,259@11645L55,266@11999L210:Slider.kt#jmzs0o");
            if ((r26 & 6) != 0) goto L9;
            BoxWithConstraintsScope r1 = r24;
            if (r25.changed(r1) == false) goto L7;
            int r2 = 4;
        L8:
            int r3 = r26 | r2;
        L11:
            if ((r3 & 19) == 18) goto L13;
            boolean r4 = true;
        L15:
            if (r25.shouldExecute(r4, r3 & 1) == true) goto L17;
            r25.skipToGroupEnd();
            return;
        L17:
            if (ComposerKt.isTraceInProgress() == false) goto L19;
            ComposerKt.traceEventStart(2085116814, r3, -1, "androidx.compose.material.Slider.<anonymous> (Slider.kt:195)");
        L19:
            CompositionLocal r5 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(r25, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r6 = r25.consume(r5);
            ComposerKt.sourceInformationMarkerEnd(r25);
            if (r6 != LayoutDirection.Rtl) goto L22;
            boolean r13 = true;
        L23:
            float r12 = Constraints.getMaxWidth-impl(r1.mo886getConstraintsmsEJaDk());
            final Ref.FloatRef r7 = new Ref.FloatRef();
            final Ref.FloatRef r8 = new Ref.FloatRef();
            CompositionLocal r9 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(r25, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r10 = r25.consume(r9);
            ComposerKt.sourceInformationMarkerEnd(r25);
            Density r11 = (Density) r10;
            r7.element = Math.max(r12 - r11.toPx-0680j_4(SliderKt.getThumbRadius()), 0.0f);
            r8.element = Math.min(r11.toPx-0680j_4(SliderKt.getThumbRadius()), r7.element);
            ComposerKt.sourceInformationMarkerStart(r25, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(r25, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object r14 = r25.rememberedValue();
            if (r14 != Composer.Companion.getEmpty()) goto L26;
            r14 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r25);
            r25.updateRememberedValue(r14);
        L26:
            final CoroutineScope r15 = (CoroutineScope) r14;
            ComposerKt.sourceInformationMarkerEnd(r25);
            ComposerKt.sourceInformationMarkerEnd(r25);
            ComposerKt.sourceInformationMarkerStart(r25, -1952447580, "CC(remember):Slider.kt#9igjgp");
            float r16 = this.$value;
            ClosedFloatingPointRange<Float> r17 = this.$valueRange;
            Object r18 = r25.rememberedValue();
            if (r18 != Composer.Companion.getEmpty()) goto L29;
            r18 = PrimitiveSnapshotStateKt.mutableFloatStateOf(invoke$scaleToOffset(r17, r8, r7, r16));
            r25.updateRememberedValue(r18);
        L29:
            final State r19 = (MutableFloatState) r18;
            ComposerKt.sourceInformationMarkerEnd(r25);
            ComposerKt.sourceInformationMarkerStart(r25, -1952445006, "CC(remember):Slider.kt#9igjgp");
            Object r20 = r25.rememberedValue();
            if (r20 != Composer.Companion.getEmpty()) goto L32;
            r20 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
            r25.updateRememberedValue(r20);
        L32:
            final MutableState r110 = (MutableFloatState) r20;
            ComposerKt.sourceInformationMarkerEnd(r25);
            ComposerKt.sourceInformationMarkerStart(r25, -1952442094, "CC(remember):Slider.kt#9igjgp");
            boolean r21 = (r25.changed(r8.element) | r25.changed(r7.element)) | r25.changed(this.$valueRange);
            final State<Function1<Float, Unit>> r22 = this.$onValueChangeState;
            final ClosedFloatingPointRange<Float> r23 = this.$valueRange;
            Object r27 = r25.rememberedValue();
            if (r21 == false) goto L35;
        L38:
            Ref.FloatRef r111 = r8;
            Ref.FloatRef r112 = r7;
            r27 = new SliderDraggableState(new SliderKt$Slider$2$$ExternalSyntheticLambda0(r19, r110, r8, r7, r22, r23));
            r25.updateRememberedValue(r27);
        L39:
            SliderDraggableState r28 = (SliderDraggableState) r27;
            ComposerKt.sourceInformationMarkerEnd(r25);
            ComposerKt.sourceInformationMarkerStart(r25, -1952428003, "CC(remember):Slider.kt#9igjgp");
            boolean r29 = (r25.changed(this.$valueRange) | r25.changed(r111.element)) | r25.changed(r112.element);
            ClosedFloatingPointRange<Float> r30 = this.$valueRange;
            Object r31 = r25.rememberedValue();
            if (r29 == false) goto L42;
        L43:
            r31 = (KFunction) new SliderKt$Slider$2$2$1(r30, r111, r112);
            r25.updateRememberedValue(r31);
        L44:
            ComposerKt.sourceInformationMarkerEnd(r25);
            SliderKt.access$CorrectValueSideEffect((KFunction) r31, this.$valueRange, RangesKt.rangeTo(r111.element, r112.element), (MutableState) r19, this.$value, r25, 3072);
            ComposerKt.sourceInformationMarkerStart(r25, -1952422809, "CC(remember):Slider.kt#9igjgp");
            boolean r32 = ((((r25.changedInstance(this.$tickFractions) | r25.changed(r111.element)) | r25.changed(r112.element)) | r25.changedInstance(r15)) | r25.changedInstance(r28)) | r25.changed(this.$onValueChangeFinished);
            final List<Float> r33 = this.$tickFractions;
            final Function0<Unit> r34 = this.$onValueChangeFinished;
            Object r35 = r25.rememberedValue();
            if (r32 == false) goto L47;
        L50:
            final Ref.FloatRef r113 = r111;
            final SliderDraggableState r210 = r28;
            final Ref.FloatRef r114 = r112;
            Function1 r115 = new SliderKt$Slider$2$$ExternalSyntheticLambda1(r19, r33, r113, r114, r15, r210, r34);
            Ref.FloatRef r36 = r113;
            Ref.FloatRef r37 = r114;
            r25.updateRememberedValue(r115);
            r35 = r115;
        L51:
            ComposerKt.sourceInformationMarkerEnd(r25);
            State r38 = SnapshotStateKt.rememberUpdatedState((Function1) r35, r25, 0);
            SliderDraggableState r116 = r210;
            Modifier r39 = SliderKt.access$sliderTapModifier(Modifier.Companion, r116, this.$interactionSource, r12, r13, r19, r38, r110, this.$enabled);
            Modifier r40 = Modifier.Companion;
            Orientation r117 = Orientation.Horizontal;
            boolean r118 = r210.isDragging();
            Modifier r41 = r40;
            boolean r119 = this.$enabled;
            boolean r120 = r13;
            MutableInteractionSource r121 = this.$interactionSource;
            ComposerKt.sourceInformationMarkerStart(r25, -1952384731, "CC(remember):Slider.kt#9igjgp");
            boolean r42 = r25.changed(r38);
            SliderKt$Slider$2$drag$1$1 r43 = r25.rememberedValue();
            if (r42 == false) goto L54;
        L55:
            r43 = new SliderKt$Slider$2$drag$1$1(r38, null);
            r25.updateRememberedValue(r43);
        L56:
            ComposerKt.sourceInformationMarkerEnd(r25);
            Modifier r44 = DraggableKt.draggable$default(r41, r116, r117, r119, r121, r118, null, (Function3) r43, r120, 32, null);
            SliderKt.access$SliderImpl(this.$enabled, SliderKt.access$calcFraction(((Number) this.$valueRange.getStart()).floatValue(), ((Number) this.$valueRange.getEndInclusive()).floatValue(), RangesKt.coerceIn(this.$value, ((Number) this.$valueRange.getStart()).floatValue(), ((Number) this.$valueRange.getEndInclusive()).floatValue())), this.$tickFractions, this.$colors, r37.element - r36.element, this.$interactionSource, r39.then(r44), r25, 0);
            if (ComposerKt.isTraceInProgress() == false) goto L62;
            ComposerKt.traceEventEnd();
            return;
        L62:
            return;
        L54:
            if (r43 != Composer.Companion.getEmpty()) goto L56;
        L47:
            if (r35 == Composer.Companion.getEmpty()) goto L50;
            r210 = r28;
            r37 = r112;
            r36 = r111;
            goto L51
        L42:
            if (r31 != Composer.Companion.getEmpty()) goto L44;
        L35:
            if (r27 == Composer.Companion.getEmpty()) goto L38;
            r112 = r7;
            r111 = r8;
            goto L39
        L22:
            r13 = false;
            goto L23
        L13:
            r4 = false;
            goto L15
        L7:
            r2 = 2;
            goto L8
        L9:
            r1 = r24;
            r3 = r26;
            goto L11
        }

        private static final float invoke$scaleToUserValue(Ref.FloatRef r1, Ref.FloatRef r2, ClosedFloatingPointRange<Float> r3, float r4) {
            return SliderKt.access$scale(r1.element, r2.element, r4, ((Number) r3.getStart()).floatValue(), ((Number) r3.getEndInclusive()).floatValue());
        }

        private static final float invoke$scaleToOffset(ClosedFloatingPointRange<Float> r1, Ref.FloatRef r2, Ref.FloatRef r3, float r4) {
            return SliderKt.access$scale(((Number) r1.getStart()).floatValue(), ((Number) r1.getEndInclusive()).floatValue(), r4, r2.element, r3.element);
        }

        private static final Unit invoke$lambda$4$lambda$3(MutableFloatState r1, MutableFloatState r2, Ref.FloatRef r3, Ref.FloatRef r4, State r5, ClosedFloatingPointRange r6, float r7) {
            r1.setFloatValue((r1.getFloatValue() + r7) + r2.getFloatValue());
            r2.setFloatValue(0.0f);
            float r8 = RangesKt.coerceIn(r1.getFloatValue(), r3.element, r4.element);
            ((Function1) r5.getValue()).invoke(Float.valueOf(invoke$scaleToUserValue(r3, r4, r6, r8)));
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$7$lambda$6(MutableFloatState r7, List r8, Ref.FloatRef r9, Ref.FloatRef r10, CoroutineScope r11, SliderDraggableState r12, Function0 r13, float r14) {
            float r2 = r7.getFloatValue();
            float r3 = SliderKt.access$snapValueToTick(r2, r8, r9.element, r10.element);
            if (r2 == r3) goto L5;
            BuildersKt.launch$default(r11, null, null, new SliderKt$Slider$2$gestureEndAction$1$1$1(r12, r2, r3, r14, r13, null), 3, null);
        L10:
            return Unit.INSTANCE;
        L5:
            if (r12.isDragging() == true) goto L10;
            if (r13 == null) goto L10;
            r13.invoke();
            goto L10
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$animateToTarget$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/DragScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.SliderKt$animateToTarget$2", f = "Slider.kt", i = {}, l = {1051}, m = "invokeSuspend", n = {}, s = {})
    static final class C02222 extends SuspendLambda implements Function2<DragScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $current;
        final /* synthetic */ float $target;
        final /* synthetic */ float $velocity;
        private /* synthetic */ Object L$0;
        int label;

        public static /* synthetic */ Unit $r8$lambda$IcogWeeO3ci5VNWrNrQbpxcSIJA(DragScope r0, Ref.FloatRef r1, Animatable r2) {
            return invokeSuspend$lambda$0(r0, r1, r2);
        }

        C02222(float r1, float r2, float r3, Continuation<? super C02222> r4) {
            this.$current = r1;
            this.$target = r2;
            this.$velocity = r3;
            super(2, r4);
        }

        public final Continuation<Unit> create(Object r4, Continuation<?> r5) {
            Continuation<Unit> r0 = new C02222(this.$current, this.$target, this.$velocity, r5);
            r0.L$0 = r4;
            return r0;
        }

        public final Object invoke(DragScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((DragScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r14) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r14);
        L12:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r14);
            final DragScope r15 = (DragScope) this.L$0;
            final Ref.FloatRef r2 = new Ref.FloatRef();
            r2.element = this.$current;
            this.label = 1;
            if (AnimatableKt.Animatable$default(this.$current, 0.0f, 2, null).animateTo(Boxing.boxFloat(this.$target), SliderKt.access$getSliderToTickAnimation$p(), Boxing.boxFloat(this.$velocity), new SliderKt$animateToTarget$2$$ExternalSyntheticLambda0(r15, r2), (Continuation) this) != r0) goto L12;
            return r0;
        }

        private static final Unit invokeSuspend$lambda$0(DragScope r2, Ref.FloatRef r3, Animatable r4) {
            r2.dragBy(((Number) r4.getValue()).floatValue() - r3.element);
            r3.element = ((Number) r4.getValue()).floatValue();
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$CmJUAUDyLKGzxpqAc_XdaoESz4o(boolean r0, float r1, List r2, SliderColors r3, float r4, MutableInteractionSource r5, Modifier r6, int r7, Composer r8, int r9) {
        return SliderImpl$lambda$12(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ Unit $r8$lambda$L7IzkvlsJM_ZFdIraqO79dTyku8(ClosedFloatingPointRange r0, Function1 r1, Modifier r2, boolean r3, ClosedFloatingPointRange r4, int r5, Function0 r6, SliderColors r7, int r8, int r9, Composer r10, int r11) {
        return RangeSlider$lambda$9(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ Unit $r8$lambda$OkBlJsLwzqormwh9Wap73wfz_qM(Function1 r0, ClosedFloatingPointRange r1, ClosedFloatingPointRange r2, MutableState r3, float r4, int r5, Composer r6, int r7) {
        return CorrectValueSideEffect$lambda$36(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Unit $r8$lambda$PHMfQEfNGLQWGpWnWM62zsv3W7I(float r0, Function1 r1, Modifier r2, boolean r3, ClosedFloatingPointRange r4, int r5, Function0 r6, MutableInteractionSource r7, SliderColors r8, int r9, int r10, Composer r11, int r12) {
        return Slider$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$X1tEpmSGt6OnjXtBTav63mpiFcg(String r0, SemanticsPropertyReceiver r1) {
        return RangeSliderImpl$lambda$18$lambda$17$lambda$16(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$ZfTWjjbuX1XykeKLzrXDPwMrE2Y(boolean r0, ClosedFloatingPointRange r1, int r2, float r3, Function1 r4, Function0 r5, SemanticsPropertyReceiver r6) {
        return sliderSemantics$lambda$38(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$aoIIvC2OdEkCVF9R9uhMZFalsp8(String r0, SemanticsPropertyReceiver r1) {
        return RangeSliderImpl$lambda$18$lambda$15$lambda$14(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$cUUffUzjgH9JRV7YJAcisS6nPJs(ClosedFloatingPointRange r0, Function1 r1, float r2, MutableState r3, ClosedFloatingPointRange r4) {
        return CorrectValueSideEffect$lambda$35$lambda$34(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$dd3sWBSxdmlCdckTfvHNRvNytcc(boolean r0, float r1, float r2, List r3, SliderColors r4, float r5, MutableInteractionSource r6, MutableInteractionSource r7, Modifier r8, Modifier r9, Modifier r10, int r11, int r12, Composer r13, int r14) {
        return RangeSliderImpl$lambda$19(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }

    public static /* synthetic */ Unit $r8$lambda$dy9IJxJSvPYvmnmgnJw995JGTis(float r0, State r1, float r2, float r3, float r4, State r5, List r6, State r7, State r8, DrawScope r9) {
        return Track$lambda$28$lambda$27(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$iNBp-Lq3ckCC2g0NEkiussafTrI, reason: not valid java name */
    public static /* synthetic */ Unit m2477$r8$lambda$iNBpLq3ckCC2g0NEkiussafTrI(BoxScope r0, Modifier r1, float r2, MutableInteractionSource r3, SliderColors r4, boolean r5, float r6, int r7, Composer r8, int r9) {
        return SliderThumb_PcYyNuk$lambda$23(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$p6TcaZY-RVJpTCnfSmLAdTDmq74, reason: not valid java name */
    public static /* synthetic */ Unit m2478$r8$lambda$p6TcaZYRVJpTCnfSmLAdTDmq74(Ref.FloatRef r0, PointerInputChange r1, float r2) {
        return awaitSlop_8vUncbI$lambda$32(r0, r1, r2);
    }

    public static /* synthetic */ boolean $r8$lambda$tTVTnZ8oy642Wcul_qnxElTiru8(ClosedFloatingPointRange r0, int r1, float r2, Function1 r3, Function0 r4, float r5) {
        return sliderSemantics$lambda$38$lambda$37(r0, r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: $r8$lambda$uu49jNFKy-qyyebzskU4it7Za-A, reason: not valid java name */
    public static /* synthetic */ Unit m2479$r8$lambda$uu49jNFKyqyyebzskU4it7ZaA(Modifier r0, SliderColors r1, boolean r2, float r3, float r4, List r5, float r6, float r7, int r8, Composer r9, int r10) {
        return Track$lambda$29(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    private static final Unit CorrectValueSideEffect$lambda$36(Function1 r7, ClosedFloatingPointRange r8, ClosedFloatingPointRange r9, MutableState r10, float r11, int r12, Composer r13, int r14) {
        CorrectValueSideEffect(r7, r8, r9, r10, r11, r13, RecomposeScopeImplKt.updateChangedFlags(r12 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit RangeSlider$lambda$9(ClosedFloatingPointRange r12, Function1 r13, Modifier r14, boolean r15, ClosedFloatingPointRange r16, int r17, Function0 r18, SliderColors r19, int r20, int r21, Composer r22, int r23) {
        RangeSlider(r12, r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit RangeSliderImpl$lambda$19(boolean r15, float r16, float r17, List r18, SliderColors r19, float r20, MutableInteractionSource r21, MutableInteractionSource r22, Modifier r23, Modifier r24, Modifier r25, int r26, int r27, Composer r28, int r29) {
        RangeSliderImpl(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r28, RecomposeScopeImplKt.updateChangedFlags(r26 | 1), RecomposeScopeImplKt.updateChangedFlags(r27));
        return Unit.INSTANCE;
    }

    private static final Unit Slider$lambda$3(float r13, Function1 r14, Modifier r15, boolean r16, ClosedFloatingPointRange r17, int r18, Function0 r19, MutableInteractionSource r20, SliderColors r21, int r22, int r23, Composer r24, int r25) {
        Slider(r13, r14, r15, r16, r17, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit SliderImpl$lambda$12(boolean r10, float r11, List r12, SliderColors r13, float r14, MutableInteractionSource r15, Modifier r16, int r17, Composer r18, int r19) {
        SliderImpl(r10, r11, r12, r13, r14, r15, r16, r18, RecomposeScopeImplKt.updateChangedFlags(r17 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SliderThumb_PcYyNuk$lambda$23(BoxScope r10, Modifier r11, float r12, MutableInteractionSource r13, SliderColors r14, boolean r15, float r16, int r17, Composer r18, int r19) {
        m2480SliderThumbPcYyNuk(r10, r11, r12, r13, r14, r15, r16, r18, RecomposeScopeImplKt.updateChangedFlags(r17 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Track$lambda$29(Modifier r11, SliderColors r12, boolean r13, float r14, float r15, List r16, float r17, float r18, int r19, Composer r20, int r21) {
        Track(r11, r12, r13, r14, r15, r16, r17, r18, r20, RecomposeScopeImplKt.updateChangedFlags(r19 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$CorrectValueSideEffect(Function1 r0, ClosedFloatingPointRange r1, ClosedFloatingPointRange r2, MutableState r3, float r4, Composer r5, int r6) {
        CorrectValueSideEffect(r0, r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void access$RangeSliderImpl(boolean r0, float r1, float r2, List r3, SliderColors r4, float r5, MutableInteractionSource r6, MutableInteractionSource r7, Modifier r8, Modifier r9, Modifier r10, Composer r11, int r12, int r13) {
        RangeSliderImpl(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static final /* synthetic */ void access$SliderImpl(boolean r0, float r1, List r2, SliderColors r3, float r4, MutableInteractionSource r5, Modifier r6, Composer r7, int r8) {
        SliderImpl(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static final /* synthetic */ Object access$animateToTarget(DraggableState r0, float r1, float r2, float r3, Continuation r4) {
        return animateToTarget(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: access$awaitSlop-8vUncbI, reason: not valid java name */
    public static final /* synthetic */ Object m2481access$awaitSlop8vUncbI(AwaitPointerEventScope r0, long r1, int r3, Continuation r4) {
        return m2482awaitSlop8vUncbI(r0, r1, r3, r4);
    }

    public static final /* synthetic */ float access$calcFraction(float r0, float r1, float r2) {
        return calcFraction(r0, r1, r2);
    }

    public static final /* synthetic */ TweenSpec access$getSliderToTickAnimation$p() {
        return SliderToTickAnimation;
    }

    public static final /* synthetic */ Modifier access$rangeSliderPressDragModifier(Modifier r0, MutableInteractionSource r1, MutableInteractionSource r2, State r3, State r4, boolean r5, boolean r6, float r7, ClosedFloatingPointRange r8, State r9, State r10) {
        return rangeSliderPressDragModifier(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static final /* synthetic */ float access$scale(float r0, float r1, float r2, float r3, float r4) {
        return scale(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ ClosedFloatingPointRange access$scale(float r0, float r1, ClosedFloatingPointRange r2, float r3, float r4) {
        return scale(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ Modifier access$sliderSemantics(Modifier r0, float r1, boolean r2, Function1 r3, Function0 r4, ClosedFloatingPointRange r5, int r6) {
        return sliderSemantics(r0, r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ Modifier access$sliderTapModifier(Modifier r0, DraggableState r1, MutableInteractionSource r2, float r3, boolean r4, State r5, State r6, MutableState r7, boolean r8) {
        return sliderTapModifier(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static final /* synthetic */ float access$snapValueToTick(float r0, List r1, float r2, float r3) {
        return snapValueToTick(r0, r1, r2, r3);
    }

    private static final float calcFraction(float r2, float r3, float r4) {
        float r5 = r3 - r2;
        float r0 = 0.0f;
        if (r5 != 0.0f) goto L5;
        float r6 = 0.0f;
    L7:
        if (r6 < 0.0f) goto L11;
        r0 = r6;
    L11:
        if (r0 <= 1.0f) goto L13;
        return 1.0f;
    L13:
        return r0;
    L5:
        r6 = (r4 - r2) / r5;
        goto L7
    }

    /* JADX WARN: Failed to calculate best type for var: r46v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r46v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r46v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r46v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v6 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v3 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void Slider(float r39, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r40, androidx.compose.ui.Modifier r41, boolean r42, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r43, int r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.foundation.interaction.MutableInteractionSource r46, androidx.compose.material.SliderColors r47, androidx.compose.runtime.Composer r48, int r49, int r50) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x02b7: MOVE (r46v6 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13v1 ?? I:??[boolean, int, float, short, byte, char]) A[DECLARE_VAR] in method: androidx.compose.material.SliderKt.Slider(float, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>, androidx.compose.ui.Modifier, boolean, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, int, kotlin.jvm.functions.Function0<kotlin.Unit>, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.material.SliderColors, androidx.compose.runtime.Composer, int, int):void, file: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 11 more
            */
        /*
            Method dump skipped, instruction units count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SliderKt.Slider(float, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.ranges.ClosedFloatingPointRange, int, kotlin.jvm.functions.Function0, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.material.SliderColors, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final Modifier slideOnKeyEvents(Modifier r8, final boolean r9, final int r10, final ClosedFloatingPointRange<Float> r11, final float r12, final boolean r13, final State<? extends Function1<? super Float, Unit>> r14, final State<? extends Function0<Unit>> r15) {
        if (r10 < 0) goto L6;
        return KeyInputModifierKt.onKeyEvent(r8, new C02232(r9, r11, r10, r14, r12, r13, r15));
    L6:
        throw new IllegalArgumentException("steps should be >= 0".toString());
    }

    public static final void RangeSlider(final ClosedFloatingPointRange<Float> r38, final Function1<? super ClosedFloatingPointRange<Float>, Unit> r39, Modifier r40, boolean r41, ClosedFloatingPointRange<Float> r42, int r43, Function0<Unit> r44, SliderColors r45, Composer r46, final int r47, final int r48) {
        Composer r1 = r46.startRestartGroup(-1556183027);
        ComposerKt.sourceInformation(r1, "C(RangeSlider)N(value,onValueChange,modifier,enabled,valueRange,steps,onValueChangeFinished,colors)405@18059L39,406@18156L39,409@18277L35,410@18337L47,417@18596L5354,412@18390L5560:Slider.kt#jmzs0o");
        if ((r48 & 1) == 0) goto L6;
        int r6 = r47 | 6;
    L14:
        if ((r48 & 2) == 0) goto L17;
        r6 = r6 | 48;
    L23:
        int r7 = r48 & 4;
        if (r7 == 0) goto L27;
        r6 = r6 | 384;
    L33:
        Modifier r8 = r40;
    L34:
        int r11 = r48 & 8;
        if (r11 == 0) goto L38;
        r6 = r6 | 3072;
    L46:
        if ((r47 & 24576) == 0) goto L48;
        ClosedFloatingPointRange<Float> r13 = r42;
    L56:
        int r14 = r48 & 32;
        if (r14 == 0) goto L59;
        r6 = r6 | 196608;
        int r15 = r43;
    L66:
        int r16 = r48 & 64;
        if (r16 == 0) goto L69;
        r6 = r6 | 1572864;
        Function0<Unit> r5 = r44;
    L77:
        if ((r47 & 12582912) == 0) goto L79;
        SliderColors r4 = r45;
    L87:
        boolean r36 = false;
        if ((r6 & 4793491) == 4793490) goto L90;
        boolean r0 = true;
    L92:
        if (r1.shouldExecute(r0, r6 & 1) == false) goto L149;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "403@17986L8");
        if ((r47 & 1) != 0) goto L96;
    L105:
        if (r7 == 0) goto L107;
        r8 = (Modifier) Modifier.Companion;
    L107:
        if (r11 == 0) goto L109;
        boolean r2 = true;
    L111:
        if ((r48 & 16) == 0) goto L113;
        ClosedFloatingPointRange<Float> r9 = RangesKt.rangeTo(0.0f, 1.0f);
        r6 = r6 & (-57345);
    L114:
        if (r14 == 0) goto L116;
        int r37 = 0;
    L117:
        if (r16 == 0) goto L120;
        r5 = null;
    L120:
        if ((r48 & 128) == 0) goto L122;
        int r3 = 131072;
        Composer r12 = r1;
        r6 = r6 & (-29360129);
        boolean r10 = true;
        SliderColors r21 = SliderDefaults.INSTANCE.m2476colorsq0g_0yA(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r1, 0, 6, 1023);
    L123:
        int r20 = r37;
    L124:
        r12.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L127;
        ComposerKt.traceEventStart(-1556183027, r6, -1, "androidx.compose.material.RangeSlider (Slider.kt:404)");
    L127:
        ComposerKt.sourceInformationMarkerStart(r12, -843254348, "CC(remember):Slider.kt#9igjgp");
        Object r17 = r12.rememberedValue();
        if (r17 != Composer.Companion.getEmpty()) goto L130;
        r17 = InteractionSourceKt.MutableInteractionSource();
        r12.updateRememberedValue(r17);
    L130:
        MutableInteractionSource r18 = (MutableInteractionSource) r17;
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerStart(r12, -843251244, "CC(remember):Slider.kt#9igjgp");
        Object r19 = r12.rememberedValue();
        if (r19 != Composer.Companion.getEmpty()) goto L133;
        r19 = InteractionSourceKt.MutableInteractionSource();
        r12.updateRememberedValue(r19);
    L133:
        MutableInteractionSource r110 = (MutableInteractionSource) r19;
        ComposerKt.sourceInformationMarkerEnd(r12);
        if (r20 < 0) goto L148;
        State r111 = SnapshotStateKt.rememberUpdatedState(r39, r12, (r6 >> 3) & 14);
        ComposerKt.sourceInformationMarkerStart(r12, -843245444, "CC(remember):Slider.kt#9igjgp");
        if ((458752 & r6) != r3) goto L138;
        r36 = r10;
    L138:
        Object r22 = r12.rememberedValue();
        if (r36 == false) goto L141;
    L142:
        r22 = stepsToTickFractions(r20);
        r12.updateRememberedValue(r22);
    L143:
        List r112 = (List) r22;
        ComposerKt.sourceInformationMarkerEnd(r12);
        Modifier r23 = InteractiveComponentSizeKt.minimumInteractiveComponentSize(r8);
        float r24 = ThumbRadius;
        Modifier r25 = SizeKt.m1079requiredSizeInqDBjuR0$default(r23, Dp.constructor-impl(4 * r24), Dp.constructor-impl(r24 * 2), 0.0f, 0.0f, 12, null);
        Composer r26 = r12;
        ClosedFloatingPointRange<Float> r113 = r9;
        BoxWithConstraintsKt.BoxWithConstraints(r25, null, false, ComposableLambdaKt.rememberComposableLambda(652589923, r10, new AnonymousClass2(r113, r38, r112, r5, r111, r18, r110, r2, r20, r21), r26, 54), r26, 3072, 6);
        Composer r32 = r26;
        if (ComposerKt.isTraceInProgress() == false) goto L146;
        ComposerKt.traceEventEnd();
    L146:
        final Modifier r27 = r8;
        final ClosedFloatingPointRange<Float> r28 = r113;
        final Function0<Unit> r29 = r5;
        final boolean r30 = r2;
        final int r31 = r20;
        final SliderColors r33 = r21;
    L150:
        ScopeUpdateScope r114 = r32.endRestartGroup();
        if (r114 == null) goto L154;
        r114.updateScope(new SliderKt$$ExternalSyntheticLambda5(r38, r39, r27, r30, r28, r31, r29, r33, r47, r48));
        return;
    L154:
        return;
    L141:
        if (r22 != Composer.Companion.getEmpty()) goto L143;
    L148:
        throw new IllegalArgumentException("steps should be >= 0".toString());
    L122:
        r10 = true;
        r12 = r1;
        r3 = 131072;
        r21 = r4;
        goto L123
    L116:
        r37 = r15;
        goto L117
    L113:
        r9 = r13;
        goto L114
    L109:
        r2 = r41;
        goto L111
    L96:
        if (r1.getDefaultsInvalid() == true) goto L105;
        r1.skipToGroupEnd();
        if ((r48 & 16) == 0) goto L102;
        r6 = r6 & (-57345);
    L102:
        if ((r48 & 128) == 0) goto L104;
        r6 = r6 & (-29360129);
    L104:
        r2 = r41;
        r21 = r4;
        r10 = true;
        r9 = r13;
        r20 = r15;
        r12 = r1;
        r5 = r5;
        r3 = 131072;
        goto L124
    L149:
        r32 = r1;
        r32.skipToGroupEnd();
        r29 = r5;
        r27 = r8;
        r28 = r13;
        r31 = r15;
        r33 = r4;
        r30 = r41;
        goto L150
    L90:
        r0 = false;
        goto L92
    L79:
        if ((r48 & 128) != 0) goto L83;
        r4 = r45;
        if (r1.changed(r4) == false) goto L84;
        int r115 = 8388608;
    L85:
        r6 = r6 | r115;
    L84:
        r115 = 4194304;
        goto L85
    L83:
        r4 = r45;
        goto L84
    L69:
        r5 = r44;
        if ((r47 & 1572864) != 0) goto L77;
        if (r1.changedInstance(r5) == false) goto L74;
        int r116 = 1048576;
    L75:
        r6 = r6 | r116;
        goto L77
    L74:
        r116 = 524288;
        goto L75
    L59:
        r15 = r43;
        if ((r47 & 196608) != 0) goto L66;
        if (r1.changed(r15) == false) goto L64;
        int r117 = 131072;
    L65:
        r6 = r6 | r117;
        goto L66
    L64:
        r117 = 65536;
        goto L65
    L48:
        if ((r48 & 16) != 0) goto L52;
        r13 = r42;
        if (r1.changed(r13) == false) goto L53;
        int r118 = 16384;
    L54:
        r6 = r6 | r118;
    L53:
        r118 = 8192;
        goto L54
    L52:
        r13 = r42;
        goto L53
    L38:
        if ((r47 & 3072) != 0) goto L46;
        if (r1.changed(r41) == false) goto L42;
        int r119 = 2048;
    L43:
        r6 = r6 | r119;
        goto L46
    L42:
        r119 = 1024;
        goto L43
    L27:
        if ((r47 & 384) != 0) goto L33;
        r8 = r40;
        if (r1.changed(r8) == false) goto L31;
        int r120 = 256;
    L32:
        r6 = r6 | r120;
        goto L34
    L31:
        r120 = 128;
        goto L32
    L17:
        if ((r47 & 48) != 0) goto L23;
        if (r1.changedInstance(r39) == false) goto L21;
        int r34 = 32;
    L22:
        r6 = r6 | r34;
        goto L23
    L21:
        r34 = 16;
        goto L22
    L6:
        if ((r47 & 6) == 0) goto L8;
        r6 = r47;
        goto L14
    L8:
        if (r1.changed(r38) == false) goto L10;
        int r35 = 4;
    L11:
        r6 = r35 | r47;
        goto L14
    L10:
        r35 = 2;
        goto L11
    }

    private static final void SliderImpl(final boolean r20, final float r21, final List<Float> r22, final SliderColors r23, final float r24, final MutableInteractionSource r25, final Modifier r26, Composer r27, final int r28) {
        Composer r8 = r27.startRestartGroup(1679682785);
        ComposerKt.sourceInformation(r8, "C(SliderImpl)N(enabled,positionFraction,tickFractions,colors,width,interactionSource,modifier)684@29780L713:Slider.kt#jmzs0o");
        if ((r28 & 6) == 0) goto L5;
        int r4 = r28;
    L11:
        if ((r28 & 48) != 0) goto L18;
        if (r8.changed(r21) == false) goto L15;
        int r5 = 32;
    L16:
        r4 = r4 | r5;
        goto L18
    L15:
        r5 = 16;
    L18:
        if ((r28 & 384) != 0) goto L24;
        List<Float> r6 = r22;
        if (r8.changedInstance(r6) == false) goto L22;
        int r7 = 256;
    L23:
        r4 = r4 | r7;
    L26:
        if ((r28 & 3072) != 0) goto L34;
        if (r8.changed(r23) == false) goto L30;
        int r9 = 2048;
    L31:
        r4 = r4 | r9;
        goto L34
    L30:
        r9 = 1024;
    L34:
        if ((r28 & 24576) != 0) goto L41;
        if (r8.changed(r24) == false) goto L38;
        int r10 = 16384;
    L39:
        r4 = r4 | r10;
        goto L41
    L38:
        r10 = 8192;
    L41:
        if ((196608 & r28) != 0) goto L48;
        if (r8.changed(r25) == false) goto L45;
        int r11 = 131072;
    L46:
        r4 = r4 | r11;
        goto L48
    L45:
        r11 = 65536;
    L48:
        if ((1572864 & r28) == 0) goto L50;
    L54:
        int r14 = r4;
        if ((599187 & r14) == 599186) goto L57;
        boolean r12 = true;
    L59:
        if (r8.shouldExecute(r12, r14 & 1) == true) goto L61;
        r8.skipToGroupEnd();
    L79:
        ScopeUpdateScope r13 = r8.endRestartGroup();
        if (r13 == null) goto L83;
        r13.updateScope(new SliderKt$$ExternalSyntheticLambda3(r20, r21, r22, r23, r24, r25, r26, r28));
        return;
    L83:
        return;
    L61:
        if (ComposerKt.isTraceInProgress() == false) goto L63;
        ComposerKt.traceEventStart(1679682785, r14, -1, "androidx.compose.material.SliderImpl (Slider.kt:683)");
    L63:
        Modifier r0 = r26.then(DefaultSliderConstraints);
        ComposerKt.sourceInformationMarkerStart(r8, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r8, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r16 = ComposablesKt.getCurrentCompositeKeyHash(r8, 0);
        CompositionLocalMap r17 = r8.getCurrentCompositionLocalMap();
        Modifier r1 = ComposedModifierKt.materializeModifier(r8, r0);
        Function0 r18 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r8, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r8.getApplier() instanceof Applier) == true) goto L66;
        ComposablesKt.invalidApplier();
    L66:
        r8.startReusableNode();
        if (r8.getInserting() == false) goto L69;
        r8.createNode(r18);
    L70:
        Composer r2 = Updater.constructor-impl(r8);
        Updater.set-impl(r2, r15, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r2, r17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r2.getInserting() == false) goto L73;
    L74:
        r2.updateRememberedValue(Integer.valueOf(r16));
        r2.apply(Integer.valueOf(r16), r3);
    L75:
        Updater.set-impl(r2, r1, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r8, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r19 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r8, 2014920892, "C688@29940L7,697@30185L217,707@30411L76:Slider.kt#jmzs0o");
        CompositionLocal r29 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r8, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r30 = r8.consume(r29);
        ComposerKt.sourceInformationMarkerEnd(r8);
        Density r31 = (Density) r30;
        float r32 = r31.toPx-0680j_4(TrackHeight);
        float r33 = ThumbRadius;
        float r34 = r31.toPx-0680j_4(r33);
        float r35 = r31.toDp-u2uoSUM(r24);
        float r110 = Dp.constructor-impl(r33 * 2);
        float r111 = Dp.constructor-impl(r35 * r21);
        int r36 = r14 >> 6;
        int r37 = r14 << 9;
        Track(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), r23, r20, 0.0f, r21, r6, r34, r32, r8, ((((r36 & 112) | 3078) | ((r14 << 6) & 896)) | (r37 & 57344)) | (r37 & 458752));
        m2480SliderThumbPcYyNuk(r19, Modifier.Companion, r111, r25, r23, r20, r110, r8, (((r36 & 7168) | 1572918) | ((r14 << 3) & 57344)) | ((r14 << 15) & 458752));
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        r8.endNode();
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        if (ComposerKt.isTraceInProgress() == false) goto L79;
        ComposerKt.traceEventEnd();
        goto L79
    L73:
        if (Intrinsics.areEqual(r2.rememberedValue(), Integer.valueOf(r16)) == true) goto L75;
    L69:
        r8.useNode();
        goto L70
    L57:
        r12 = false;
        goto L59
    L50:
        if (r8.changed(r26) == false) goto L52;
        int r38 = 1048576;
    L53:
        r4 = r4 | r38;
        goto L54
    L52:
        r38 = 524288;
        goto L53
    L22:
        r7 = 128;
        goto L23
    L24:
        r6 = r22;
        goto L26
    L5:
        if (r8.changed(r20) == false) goto L7;
        int r39 = 4;
    L8:
        r4 = r39 | r28;
        goto L11
    L7:
        r39 = 2;
        goto L8
    }

    private static final void RangeSliderImpl(final boolean r25, final float r26, final float r27, final List<Float> r28, final SliderColors r29, final float r30, final MutableInteractionSource r31, final MutableInteractionSource r32, final Modifier r33, final Modifier r34, Modifier r35, Composer r36, final int r37, final int r38) {
        Composer r7 = r36.startRestartGroup(-278895713);
        ComposerKt.sourceInformation(r7, "C(RangeSliderImpl)N(enabled,positionFractionStart,positionFractionEnd,tickFractions,colors,width,startInteractionSource,endInteractionSource,modifier,startThumbSemantics,endThumbSemantics)726@30939L35,727@31007L33,728@31045L1529:Slider.kt#jmzs0o");
        if ((r37 & 6) == 0) goto L5;
        int r8 = r37;
    L11:
        if ((r37 & 48) != 0) goto L18;
        if (r7.changed(r26) == false) goto L15;
        int r9 = 32;
    L16:
        r8 = r8 | r9;
        goto L18
    L15:
        r9 = 16;
    L18:
        if ((r37 & 384) != 0) goto L25;
        if (r7.changed(r27) == false) goto L22;
        int r10 = 256;
    L23:
        r8 = r8 | r10;
        goto L25
    L22:
        r10 = 128;
    L25:
        if ((r37 & 3072) != 0) goto L31;
        List<Float> r11 = r28;
        if (r7.changedInstance(r11) == false) goto L29;
        int r16 = 2048;
    L30:
        r8 = r8 | r16;
    L33:
        if ((r37 & 24576) != 0) goto L39;
        SliderColors r5 = r29;
        if (r7.changed(r5) == false) goto L37;
        int r17 = 16384;
    L38:
        r8 = r8 | r17;
    L41:
        if ((r37 & 196608) != 0) goto L48;
        if (r7.changed(r30) == false) goto L45;
        int r18 = 131072;
    L46:
        r8 = r8 | r18;
        goto L48
    L45:
        r18 = 65536;
    L48:
        if ((r37 & 1572864) != 0) goto L55;
        if (r7.changed(r31) == false) goto L52;
        int r19 = 1048576;
    L53:
        r8 = r8 | r19;
        goto L55
    L52:
        r19 = 524288;
    L55:
        if ((r37 & 12582912) != 0) goto L62;
        if (r7.changed(r32) == false) goto L59;
        int r110 = 8388608;
    L60:
        r8 = r8 | r110;
        goto L62
    L59:
        r110 = 4194304;
    L62:
        if ((r37 & 100663296) != 0) goto L69;
        if (r7.changed(r33) == false) goto L66;
        int r111 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L67:
        r8 = r8 | r111;
        goto L69
    L66:
        r111 = 33554432;
    L69:
        if ((r37 & 805306368) != 0) goto L76;
        if (r7.changed(r34) == false) goto L73;
        int r112 = 536870912;
    L74:
        r8 = r8 | r112;
        goto L76
    L73:
        r112 = 268435456;
    L76:
        if ((r38 & 6) == 0) goto L78;
        int r1 = r38;
    L84:
        if ((r8 & 306783379) == 306783378) goto L86;
    L89:
        boolean r0 = true;
    L91:
        if (r7.shouldExecute(r0, r8 & 1) == true) goto L93;
        final Modifier r12 = r35;
        r7.skipToGroupEnd();
    L121:
        ScopeUpdateScope r15 = r7.endRestartGroup();
        if (r15 == null) goto L125;
        r15.updateScope(new SliderKt$$ExternalSyntheticLambda9(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r12, r37, r38));
        return;
    L125:
        return;
    L93:
        if (ComposerKt.isTraceInProgress() == false) goto L95;
        ComposerKt.traceEventStart(-278895713, r8, r1, "androidx.compose.material.RangeSliderImpl (Slider.kt:724)");
    L95:
        final String r2 = Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2510getSliderRangeStartUdPEhr4(), r7, 6);
        final String r3 = Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2509getSliderRangeEndUdPEhr4(), r7, 6);
        Modifier r6 = r33.then(DefaultSliderConstraints);
        ComposerKt.sourceInformationMarkerStart(r7, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r7, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r13 = ComposablesKt.getCurrentCompositeKeyHash(r7, 0);
        CompositionLocalMap r14 = r7.getCurrentCompositionLocalMap();
        Modifier r20 = ComposedModifierKt.materializeModifier(r7, r6);
        Function0 r21 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r7, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r7.getApplier() instanceof Applier) == true) goto L98;
        ComposablesKt.invalidApplier();
    L98:
        r7.startReusableNode();
        if (r7.getInserting() == false) goto L101;
        r7.createNode(r21);
    L102:
        Composer r22 = Updater.constructor-impl(r7);
        Updater.set-impl(r22, r4, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r22, r14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r22.getInserting() == false) goto L105;
    L106:
        r22.updateRememberedValue(Integer.valueOf(r13));
        r22.apply(Integer.valueOf(r13), r23);
    L107:
        Updater.set-impl(r22, r20, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r7, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r24 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r7, 2114792334, "C732@31205L7,741@31513L268,753@31860L84,752@31791L389,765@32258L82,764@32189L379:Slider.kt#jmzs0o");
        CompositionLocal r39 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r7, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r40 = r7.consume(r39);
        ComposerKt.sourceInformationMarkerEnd(r7);
        Density r41 = (Density) r40;
        float r42 = r41.toPx-0680j_4(TrackHeight);
        float r43 = ThumbRadius;
        float r44 = r41.toPx-0680j_4(r43);
        float r45 = r41.toDp-u2uoSUM(r30);
        float r113 = Dp.constructor-impl(r43 * 2);
        float r210 = Dp.constructor-impl(r45 * r26);
        float r211 = Dp.constructor-impl(r45 * r27);
        Modifier r46 = SizeKt.fillMaxSize$default(r24.align((Modifier) Modifier.Companion, Alignment.Companion.getCenterStart()), 0.0f, 1, null);
        int r47 = r8 >> 9;
        int r48 = r8 << 6;
        int r114 = r8;
        Track(r46, r5, r25, r26, r27, r11, r44, r42, r7, (r48 & 458752) | ((((r48 & 896) | (r47 & 112)) | (r48 & 7168)) | (r48 & 57344)));
        r7 = r7;
        Modifier r49 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r7, 1730810029, "CC(remember):Slider.kt#9igjgp");
        boolean r50 = r7.changed(r2);
        Object r51 = r7.rememberedValue();
        if (r50 == false) goto L110;
    L111:
        r51 = new SliderKt$$ExternalSyntheticLambda7(r2);
        r7.updateRememberedValue(r51);
    L112:
        ComposerKt.sourceInformationMarkerEnd(r7);
        int r115 = r114 & 57344;
        int r116 = (r114 << 15) & 458752;
        m2480SliderThumbPcYyNuk(r24, FocusableKt.focusable(SemanticsModifierKt.semantics(r49, true, (Function1) r51), true, r31).then(r34), r210, r31, r29, r25, r113, r7, (((r47 & 7168) | 1572870) | r115) | r116);
        Modifier r52 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r7, 1730822763, "CC(remember):Slider.kt#9igjgp");
        boolean r53 = r7.changed(r3);
        Object r54 = r7.rememberedValue();
        if (r53 == false) goto L115;
    L116:
        r54 = new SliderKt$$ExternalSyntheticLambda8(r3);
        r7.updateRememberedValue(r54);
    L117:
        ComposerKt.sourceInformationMarkerEnd(r7);
        r12 = r35;
        m2480SliderThumbPcYyNuk(r24, FocusableKt.focusable(SemanticsModifierKt.semantics(r52, true, (Function1) r54), true, r32).then(r12), r211, r32, r29, r25, r113, r7, ((((r114 >> 12) & 7168) | 1572870) | r115) | r116);
        ComposerKt.sourceInformationMarkerEnd(r7);
        ComposerKt.sourceInformationMarkerEnd(r7);
        r7.endNode();
        ComposerKt.sourceInformationMarkerEnd(r7);
        ComposerKt.sourceInformationMarkerEnd(r7);
        ComposerKt.sourceInformationMarkerEnd(r7);
        if (ComposerKt.isTraceInProgress() == false) goto L121;
        ComposerKt.traceEventEnd();
        goto L121
    L115:
        if (r54 != Composer.Companion.getEmpty()) goto L117;
    L110:
        if (r51 != Composer.Companion.getEmpty()) goto L112;
    L105:
        if (Intrinsics.areEqual(r22.rememberedValue(), Integer.valueOf(r13)) == true) goto L107;
    L101:
        r7.useNode();
        goto L102
    L86:
        if ((r1 & 3) != 2) goto L89;
        r0 = false;
        goto L91
    L78:
        if (r7.changed(r35) == false) goto L80;
        int r117 = 4;
    L81:
        r1 = r38 | r117;
        goto L84
    L80:
        r117 = 2;
        goto L81
    L37:
        r17 = 8192;
        goto L38
    L39:
        r5 = r29;
        goto L41
    L29:
        r16 = 1024;
        goto L30
    L31:
        r11 = r28;
        goto L33
    L5:
        if (r7.changed(r25) == false) goto L7;
        int r55 = 4;
    L8:
        r8 = r55 | r37;
        goto L11
    L7:
        r55 = 2;
        goto L8
    }

    private static final Unit RangeSliderImpl$lambda$18$lambda$15$lambda$14(String r0, SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setContentDescription(r1, r0);
        return Unit.INSTANCE;
    }

    private static final Unit RangeSliderImpl$lambda$18$lambda$17$lambda$16(String r0, SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setContentDescription(r1, r0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SliderThumb-PcYyNuk, reason: not valid java name */
    private static final void m2480SliderThumbPcYyNuk(final BoxScope r28, final Modifier r29, final float r30, final MutableInteractionSource r31, final SliderColors r32, final boolean r33, final float r34, Composer r35, final int r36) {
        Composer r3 = r35.startRestartGroup(428907178);
        ComposerKt.sourceInformation(r3, "C(SliderThumb)N(modifier,offset:c#ui.unit.Dp,interactionSource,colors,enabled,thumbSize:c#ui.unit.Dp)788@32788L1539:Slider.kt#jmzs0o");
        if ((r36 & 6) == 0) goto L5;
        int r9 = r36;
    L11:
        if ((r36 & 48) != 0) goto L18;
        if (r3.changed(r29) == false) goto L15;
        int r11 = 32;
    L16:
        r9 = r9 | r11;
        goto L18
    L15:
        r11 = 16;
    L18:
        if ((r36 & 384) != 0) goto L25;
        if (r3.changed(r30) == false) goto L22;
        int r12 = 256;
    L23:
        r9 = r9 | r12;
        goto L25
    L22:
        r12 = 128;
    L25:
        if ((r36 & 3072) != 0) goto L32;
        if (r3.changed(r31) == false) goto L29;
        int r13 = 2048;
    L30:
        r9 = r9 | r13;
        goto L32
    L29:
        r13 = 1024;
    L32:
        if ((r36 & 24576) != 0) goto L39;
        if (r3.changed(r32) == false) goto L36;
        int r14 = 16384;
    L37:
        r9 = r9 | r14;
        goto L39
    L36:
        r14 = 8192;
    L39:
        if ((196608 & r36) != 0) goto L46;
        if (r3.changed(r33) == false) goto L43;
        int r15 = 131072;
    L44:
        r9 = r9 | r15;
        goto L46
    L43:
        r15 = 65536;
    L46:
        if ((1572864 & r36) == 0) goto L48;
    L52:
        boolean r19 = true;
        if ((599187 & r9) == 599186) goto L55;
        boolean r16 = true;
    L57:
        if (r3.shouldExecute(r16, r9 & 1) == true) goto L59;
        r3.skipToGroupEnd();
    L97:
        ScopeUpdateScope r10 = r3.endRestartGroup();
        if (r10 == null) goto L101;
        r10.updateScope(new SliderKt$$ExternalSyntheticLambda6(r28, r29, r30, r31, r32, r33, r34, r36));
        return;
    L101:
        return;
    L59:
        if (ComposerKt.isTraceInProgress() == false) goto L61;
        ComposerKt.traceEventStart(428907178, r9, -1, "androidx.compose.material.SliderThumb (Slider.kt:787)");
    L61:
        Modifier r17 = r28.align(PaddingKt.m1028paddingqDBjuR0$default(Modifier.Companion, r30, 0.0f, 0.0f, 0.0f, 14, null), Alignment.Companion.getCenterStart());
        ComposerKt.sourceInformationMarkerStart(r3, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r18 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r110 = ComposablesKt.getCurrentCompositeKeyHash(r3, 0);
        CompositionLocalMap r111 = r3.getCurrentCompositionLocalMap();
        Modifier r112 = ComposedModifierKt.materializeModifier(r3, r17);
        Function0 r113 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r3, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r3.getApplier() instanceof Applier) == true) goto L64;
        ComposablesKt.invalidApplier();
    L64:
        r3.startReusableNode();
        if (r3.getInserting() == false) goto L67;
        r3.createNode(r113);
    L68:
        Composer r0 = Updater.constructor-impl(r3);
        Updater.set-impl(r0, r18, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r0, r111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r0.getInserting() == false) goto L71;
    L72:
        r0.updateRememberedValue(Integer.valueOf(r110));
        r0.apply(Integer.valueOf(r110), r114);
    L73:
        Updater.set-impl(r0, r112, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r3, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r1 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r3, -264746013, "C789@32884L46,790@32973L658,790@32939L692,818@34272L19,809@33821L500:Slider.kt#jmzs0o");
        ComposerKt.sourceInformationMarkerStart(r3, -2086750978, "CC(remember):Slider.kt#9igjgp");
        Object r2 = r3.rememberedValue();
        if (r2 != Composer.Companion.getEmpty()) goto L76;
        r2 = SnapshotStateKt.mutableStateListOf();
        r3.updateRememberedValue(r2);
    L76:
        Collection r4 = (SnapshotStateList) r2;
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerStart(r3, -2086747518, "CC(remember):Slider.kt#9igjgp");
        if ((r9 & 7168) == 2048) goto L80;
        r19 = false;
    L80:
        SliderKt$SliderThumb$1$1$1 r115 = r3.rememberedValue();
        if (r19 == false) goto L83;
    L84:
        r115 = new SliderKt$SliderThumb$1$1$1(r31, r4, null);
        r3.updateRememberedValue(r115);
    L85:
        ComposerKt.sourceInformationMarkerEnd(r3);
        int r116 = r9 >> 9;
        EffectsKt.LaunchedEffect(r31, (Function2) r115, r3, r116 & 14);
        if (r4.isEmpty() == true) goto L88;
        float r5 = ThumbPressedElevation;
    L89:
        Modifier r117 = HoverableKt.hoverable$default(IndicationKt.indication(SizeKt.m1085sizeVpY3zN4(r29, r34, r34), r31, RippleKt.m2463rippleH2RKhps$default(false, ThumbRippleRadius, 0, 4, null)), r31, false, 2, null);
        if (r33 == true) goto L93;
        r5 = Dp.constructor-impl(0);
    L93:
        SpacerKt.Spacer(BackgroundKt.m348backgroundbw27NRU(ShadowKt.shadow-s4CzXII$default(r117, r5, RoundedCornerShapeKt.getCircleShape(), false, 0, 0, 24, null), ((Color) r32.thumbColor(r33, r3, ((r9 >> 15) & 14) | (r116 & 112)).getValue()).unbox-impl(), RoundedCornerShapeKt.getCircleShape()), r3, 0);
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r3.endNode();
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventEnd();
        goto L97
    L88:
        r5 = ThumbDefaultElevation;
        goto L89
    L83:
        if (r115 != Composer.Companion.getEmpty()) goto L85;
    L71:
        if (Intrinsics.areEqual(r0.rememberedValue(), Integer.valueOf(r110)) == true) goto L73;
    L67:
        r3.useNode();
        goto L68
    L55:
        r16 = false;
        goto L57
    L48:
        if (r3.changed(r34) == false) goto L50;
        int r118 = 1048576;
    L51:
        r9 = r9 | r118;
        goto L52
    L50:
        r118 = 524288;
        goto L51
    L5:
        if (r3.changed(r28) == false) goto L7;
        int r20 = 4;
    L8:
        r9 = r20 | r36;
        goto L11
    L7:
        r20 = 2;
        goto L8
    }

    private static final void Track(final Modifier r17, final SliderColors r18, final boolean r19, final float r20, final float r21, final List<Float> r22, final float r23, final float r24, Composer r25, final int r26) {
        Composer r14 = r25.startRestartGroup(1833126050);
        ComposerKt.sourceInformation(r14, "C(Track)N(modifier,colors,enabled,positionFractionStart,positionFractionEnd,tickFractions,thumbPx,trackStrokeWidth)834@34621L35,835@34691L34,836@34761L34,837@34829L33,838@34884L1463,838@34867L1480:Slider.kt#jmzs0o");
        if ((r26 & 6) == 0) goto L5;
        int r5 = r26;
    L11:
        if ((r26 & 48) != 0) goto L18;
        if (r14.changed(r18) == false) goto L15;
        int r7 = 32;
    L16:
        r5 = r5 | r7;
        goto L18
    L15:
        r7 = 16;
    L18:
        if ((r26 & 384) != 0) goto L25;
        if (r14.changed(r19) == false) goto L22;
        int r8 = 256;
    L23:
        r5 = r5 | r8;
        goto L25
    L22:
        r8 = 128;
    L25:
        if ((r26 & 3072) != 0) goto L32;
        if (r14.changed(r20) == false) goto L29;
        int r9 = 2048;
    L30:
        r5 = r5 | r9;
        goto L32
    L29:
        r9 = 1024;
    L32:
        if ((r26 & 24576) != 0) goto L38;
        float r10 = r21;
        if (r14.changed(r10) == false) goto L36;
        int r11 = 16384;
    L37:
        r5 = r5 | r11;
    L40:
        if ((196608 & r26) != 0) goto L47;
        if (r14.changedInstance(r22) == false) goto L44;
        int r12 = 131072;
    L45:
        r5 = r5 | r12;
        goto L47
    L44:
        r12 = 65536;
    L47:
        if ((1572864 & r26) != 0) goto L53;
        float r13 = r23;
        if (r14.changed(r13) == false) goto L51;
        int r15 = 1048576;
    L52:
        r5 = r5 | r15;
    L55:
        if ((12582912 & r26) != 0) goto L63;
        if (r14.changed(r24) == false) goto L59;
        int r16 = 8388608;
    L60:
        r5 = r5 | r16;
        goto L63
    L59:
        r16 = 4194304;
    L63:
        if ((r5 & 4793491) == 4793490) goto L65;
        boolean r27 = true;
    L67:
        if (r14.shouldExecute(r27, r5 & 1) == true) goto L69;
        r14.skipToGroupEnd();
    L98:
        ScopeUpdateScope r110 = r14.endRestartGroup();
        if (r110 == null) goto L102;
        r110.updateScope(new SliderKt$$ExternalSyntheticLambda11(r17, r18, r19, r20, r21, r22, r23, r24, r26));
        return;
    L102:
        return;
    L69:
        if (ComposerKt.isTraceInProgress() == false) goto L71;
        ComposerKt.traceEventStart(1833126050, r5, -1, "androidx.compose.material.Track (Slider.kt:833)");
    L71:
        int r4 = (((r5 >> 6) & 14) | 48) | ((r5 << 3) & 896);
        final State<Color> r28 = r18.trackColor(r19, false, r14, r4);
        final State<Color> r111 = r18.trackColor(r19, true, r14, r4);
        final State<Color> r0 = r18.tickColor(r19, false, r14, r4);
        final State<Color> r6 = r18.tickColor(r19, true, r14, r4);
        ComposerKt.sourceInformationMarkerStart(r14, 697561849, "CC(remember):Slider.kt#9igjgp");
        if ((3670016 & r5) != 1048576) goto L74;
        boolean r112 = true;
    L75:
        boolean r113 = r112 | r14.changed(r28);
        if ((29360128 & r5) != 8388608) goto L78;
        boolean r2 = true;
    L79:
        boolean r3 = r2 | r113;
        if ((57344 & r5) != 16384) goto L82;
        boolean r114 = true;
    L83:
        boolean r29 = r3 | r114;
        if ((r5 & 7168) != 2048) goto L86;
        boolean r115 = true;
    L87:
        boolean r30 = ((((r29 | r115) | r14.changed(r111)) | r14.changedInstance(r22)) | r14.changed(r0)) | r14.changed(r6);
        Object r116 = r14.rememberedValue();
        if (r30 == false) goto L90;
    L93:
        final float r31 = r13;
        final float r32 = r10;
        Function1 r33 = new SliderKt$$ExternalSyntheticLambda10(r31, r28, r24, r32, r20, r111, r22, r0, r6);
        r14.updateRememberedValue(r33);
        r116 = r33;
    L94:
        ComposerKt.sourceInformationMarkerEnd(r14);
        CanvasKt.Canvas(r17, (Function1) r116, r14, r5 & 14);
        if (ComposerKt.isTraceInProgress() == false) goto L98;
        ComposerKt.traceEventEnd();
        goto L98
    L90:
        if (r116 != Composer.Companion.getEmpty()) goto L94;
    L86:
        r115 = false;
        goto L87
    L82:
        r114 = false;
        goto L83
    L78:
        r2 = false;
        goto L79
    L74:
        r112 = false;
        goto L75
    L65:
        r27 = false;
        goto L67
    L51:
        r15 = 524288;
        goto L52
    L53:
        r13 = r23;
        goto L55
    L36:
        r11 = 8192;
        goto L37
    L38:
        r10 = r21;
        goto L40
    L5:
        if (r14.changed(r17) == false) goto L7;
        int r34 = 4;
    L8:
        r5 = r34 | r26;
        goto L11
    L7:
        r34 = 2;
        goto L8
    }

    private static final Unit Track$lambda$28$lambda$27(float r40, State r41, float r42, float r43, float r44, State r45, List r46, State r47, State r48, DrawScope r49) {
        if (r49.getLayoutDirection() != LayoutDirection.Rtl) goto L5;
        boolean r0 = true;
    L6:
        long r6 = 4294967295L;
        float r1 = Float.intBitsToFloat((int) (r49.getCenter-F1C5BW0() & 4294967295L));
        long r4 = Offset.constructor-impl((Float.floatToRawIntBits(r40) << 32) | (((long) Float.floatToRawIntBits(r1)) & 4294967295L));
        float r8 = Float.intBitsToFloat((int) (r49.getSize-NH-jbRc() >> 32)) - r40;
        float r9 = Float.intBitsToFloat((int) (r49.getCenter-F1C5BW0() & 4294967295L));
        long r10 = Float.floatToRawIntBits(r8);
        long r11 = Offset.constructor-impl((((long) Float.floatToRawIntBits(r9)) & 4294967295L) | (r10 << 32));
        if (r0 == false) goto L9;
        long r13 = r11;
    L10:
        if (r0 == false) goto L12;
        long r15 = r4;
    L13:
        DrawScope.drawLine-NGM6Ib0$default(r49, ((Color) r41.getValue()).unbox-impl(), r13, r15, r42, StrokeCap.Companion.getRound-KaPHkGw(), null, 0.0f, null, 0, 480, null);
        long r12 = r15;
        int r2 = (int) (r13 >> 32);
        int r5 = (int) (r12 >> 32);
        float r7 = Float.intBitsToFloat(r2) + ((Float.intBitsToFloat(r5) - Float.intBitsToFloat(r2)) * r43);
        float r14 = Float.intBitsToFloat((int) (r49.getCenter-F1C5BW0() & 4294967295L));
        long r16 = Float.floatToRawIntBits(r7);
        long r30 = Offset.constructor-impl((((long) Float.floatToRawIntBits(r14)) & 4294967295L) | (r16 << 32));
        float r3 = Float.intBitsToFloat(r2) + ((Float.intBitsToFloat(r5) - Float.intBitsToFloat(r2)) * r44);
        float r17 = Float.intBitsToFloat((int) (r49.getCenter-F1C5BW0() & 4294967295L));
        DrawScope.drawLine-NGM6Ib0$default(r49, ((Color) r45.getValue()).unbox-impl(), Offset.constructor-impl((Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(r17) & 4294967295L)), r30, r42, StrokeCap.Companion.getRound-KaPHkGw(), null, 0.0f, null, 0, 480, null);
        LinkedHashMap r18 = new LinkedHashMap();
        Iterator r19 = r46.iterator();
    L15:
        if (r19.hasNext() == false) goto L27;
        Object r20 = r19.next();
        float r21 = ((Number) r20).floatValue();
        if (r21 <= r43) goto L19;
    L22:
        boolean r22 = true;
    L23:
        Boolean r23 = Boolean.valueOf(r22);
        Object r24 = r18.get(r23);
        if (r24 != null) goto L26;
        r24 = (List) new ArrayList();
        r18.put(r23, r24);
    L26:
        ((List) r24).add(r20);
        goto L15
    L19:
        if (r21 < r44) goto L22;
        r22 = false;
        goto L23
    L27:
        Iterator r25 = r18.entrySet().iterator();
    L29:
        if (r25.hasNext() == false) goto L39;
        Map.Entry r26 = (Map.Entry) r25.next();
        boolean r27 = ((Boolean) r26.getKey()).booleanValue();
        List r28 = (List) r26.getValue();
        ArrayList r29 = new ArrayList(r28.size());
        int r31 = r28.size();
        int r110 = 0;
    L31:
        if (r110 >= r31) goto L33;
        ArrayList r111 = r29;
        ArrayList r410 = r29;
        float r32 = Float.intBitsToFloat((int) (OffsetKt.lerp-Wko1d7g(r13, r12, ((Number) r28.get(r110)).floatValue()) >> 32));
        long r112 = r6;
        float r33 = Float.intBitsToFloat((int) (r49.getCenter-F1C5BW0() & r112));
        long r34 = Float.floatToRawIntBits(r32);
        r111.add(Offset.box-impl(Offset.constructor-impl((((long) Float.floatToRawIntBits(r33)) & r112) | (r34 << 32))));
        r110 = r110 + 1;
        r29 = r410;
        r6 = r112;
        goto L31
    L33:
        long r113 = r6;
        ArrayList r210 = r29;
        int r211 = PointMode.Companion.getPoints-r_lszbg();
        if (r27 == false) goto L36;
        State r35 = r47;
    L37:
        DrawScope.drawPoints-F8ZwMP8$default(r49, r210, r211, ((Color) r35.getValue()).unbox-impl(), r42, StrokeCap.Companion.getRound-KaPHkGw(), null, 0.0f, null, 0, 480, null);
        r6 = r113;
        goto L29
    L36:
        r35 = r48;
        goto L37
    L39:
        return Unit.INSTANCE;
    L12:
        r15 = r11;
        goto L13
    L9:
        r13 = r4;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    /* JADX INFO: renamed from: awaitSlop-8vUncbI, reason: not valid java name */
    private static final Object m2482awaitSlop8vUncbI(AwaitPointerEventScope r8, long r9, int r11, Continuation<? super Pair<PointerInputChange, Float>> r12) {
        if ((r12 instanceof SliderKt$awaitSlop$1) == false) goto L7;
        SliderKt$awaitSlop$1 r0 = (SliderKt$awaitSlop$1) r12;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        SliderKt$awaitSlop$1 r6 = r0;
        Object r13 = r6.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r6.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        Ref.FloatRef r10 = (Ref.FloatRef) r6.L$0;
        ResultKt.throwOnFailure(r13);
    L18:
        PointerInputChange r14 = (PointerInputChange) r13;
        if (r14 != null) goto L21;
        return null;
    L21:
        return TuplesKt.to(r14, Boxing.boxFloat(r10.element));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r13);
        final Ref.FloatRef r15 = new Ref.FloatRef();
        Function2 r5 = new SliderKt$$ExternalSyntheticLambda12(r15);
        r6.L$0 = r15;
        r6.label = 1;
        Object r16 = DragGestureDetectorCopyKt.m2312awaitHorizontalPointerSlopOrCancellationgDDlDlE(r8, r9, r11, r5, r6);
        if (r16 != r1) goto L17;
        return r1;
    L17:
        r13 = r16;
        r10 = r15;
    L7:
        r0 = new SliderKt$awaitSlop$1(r12);
        goto L8
    }

    private static final Unit awaitSlop_8vUncbI$lambda$32(Ref.FloatRef r0, PointerInputChange r1, float r2) {
        r1.consume();
        r0.element = r2;
        return Unit.INSTANCE;
    }

    private static final List<Float> stepsToTickFractions(int r5) {
        if (r5 == 0) goto L4;
        int r0 = r5 + 2;
        ArrayList r1 = new ArrayList(r0);
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L9;
        r1.add(Float.valueOf(r2 / (r5 + 1)));
        r2 = r2 + 1;
        goto L6
    L9:
        return r1;
    L4:
        return CollectionsKt.emptyList();
    }

    private static final float scale(float r0, float r1, float r2, float r3, float r4) {
        return MathHelpersKt.lerp(r3, r4, calcFraction(r0, r1, r2));
    }

    private static final ClosedFloatingPointRange<Float> scale(float r1, float r2, ClosedFloatingPointRange<Float> r3, float r4, float r5) {
        return RangesKt.rangeTo(scale(r1, r2, ((Number) r3.getStart()).floatValue(), r4, r5), scale(r1, r2, ((Number) r3.getEndInclusive()).floatValue(), r4, r5));
    }

    private static final void CorrectValueSideEffect(final Function1<? super Float, Float> r17, final ClosedFloatingPointRange<Float> r18, final ClosedFloatingPointRange<Float> r19, final MutableState<Float> r20, final float r21, Composer r22, final int r23) {
        Composer r1 = r22.startRestartGroup(-743965752);
        ComposerKt.sourceInformation(r1, "C(CorrectValueSideEffect)N(scaleToOffset,valueRange,trackRange,valueState,value)928@38204L300,928@38193L311:Slider.kt#jmzs0o");
        if ((r23 & 6) == 0) goto L5;
        int r2 = r23;
    L11:
        if ((r23 & 48) != 0) goto L18;
        if (r1.changed(r18) == false) goto L15;
        int r4 = 32;
    L16:
        r2 = r2 | r4;
        goto L18
    L15:
        r4 = 16;
    L18:
        if ((r23 & 384) != 0) goto L25;
        if (r1.changed(r19) == false) goto L22;
        int r5 = 256;
    L23:
        r2 = r2 | r5;
        goto L25
    L22:
        r5 = 128;
    L25:
        if ((r23 & 3072) != 0) goto L32;
        if (r1.changed(r20) == false) goto L29;
        int r6 = 2048;
    L30:
        r2 = r2 | r6;
        goto L32
    L29:
        r6 = 1024;
    L32:
        if ((r23 & 24576) != 0) goto L38;
        float r7 = r21;
        if (r1.changed(r7) == false) goto L36;
        int r14 = 16384;
    L37:
        r2 = r2 | r14;
    L39:
        boolean r16 = true;
        if ((r2 & 9363) == 9362) goto L42;
        boolean r15 = true;
    L44:
        if (r1.shouldExecute(r15, r2 & 1) == true) goto L46;
        r1.skipToGroupEnd();
    L79:
        ScopeUpdateScope r8 = r1.endRestartGroup();
        if (r8 == null) goto L83;
        r8.updateScope(new SliderKt$$ExternalSyntheticLambda1(r17, r18, r19, r20, r21, r23));
        return;
    L83:
        return;
    L46:
        if (ComposerKt.isTraceInProgress() == false) goto L48;
        ComposerKt.traceEventStart(-743965752, r2, -1, "androidx.compose.material.CorrectValueSideEffect (Slider.kt:927)");
    L48:
        ComposerKt.sourceInformationMarkerStart(r1, -1986508012, "CC(remember):Slider.kt#9igjgp");
        if ((r2 & 112) != 32) goto L51;
        boolean r0 = true;
    L53:
        if ((r2 & 14) != 4) goto L55;
        boolean r3 = true;
    L56:
        boolean r9 = r0 | r3;
        if ((57344 & r2) != 16384) goto L59;
        boolean r10 = true;
    L60:
        boolean r11 = r9 | r10;
        if ((r2 & 7168) != 2048) goto L63;
        boolean r12 = true;
    L64:
        boolean r13 = r11 | r12;
        if ((r2 & 896) == 256) goto L68;
        r16 = false;
    L68:
        boolean r24 = r13 | r16;
        Object r25 = r1.rememberedValue();
        if (r24 == false) goto L71;
    L74:
        final float r110 = r7;
        Function0 r26 = new SliderKt$$ExternalSyntheticLambda13(r18, r17, r110, r20, r19);
        r1.updateRememberedValue(r26);
        r25 = r26;
    L75:
        ComposerKt.sourceInformationMarkerEnd(r1);
        EffectsKt.SideEffect((Function0) r25, r1, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L79;
        ComposerKt.traceEventEnd();
        goto L79
    L71:
        if (r25 != Composer.Companion.getEmpty()) goto L75;
    L63:
        r12 = false;
        goto L64
    L59:
        r10 = false;
        goto L60
    L55:
        r3 = false;
        goto L56
    L51:
        r0 = false;
        goto L53
    L42:
        r15 = false;
        goto L44
    L36:
        r14 = 8192;
        goto L37
    L38:
        r7 = r21;
        goto L39
    L5:
        if (r1.changedInstance(r17) == false) goto L7;
        int r27 = 4;
    L8:
        r2 = r27 | r23;
        goto L11
    L7:
        r27 = 2;
        goto L8
    }

    private static final Unit CorrectValueSideEffect$lambda$35$lambda$34(ClosedFloatingPointRange r1, Function1 r2, float r3, MutableState r4, ClosedFloatingPointRange r5) {
        float r0 = (((Number) r1.getEndInclusive()).floatValue() - ((Number) r1.getStart()).floatValue()) / 1000;
        float r6 = ((Number) r2.invoke(Float.valueOf(r3))).floatValue();
        if (Math.abs(r6 - ((Number) r4.getValue()).floatValue()) <= r0) goto L8;
        if (r5.contains((Comparable) r4.getValue()) == false) goto L8;
        r4.setValue(Float.valueOf(r6));
    L8:
        return Unit.INSTANCE;
    }

    static /* synthetic */ Modifier sliderSemantics$default(Modifier r7, float r8, boolean r9, Function1 r10, Function0 r11, ClosedFloatingPointRange r12, int r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L5;
        r11 = null;
    L5:
        Function0 r4 = r11;
        if ((r14 & 16) == 0) goto L8;
        r12 = RangesKt.rangeTo(0.0f, 1.0f);
    L8:
        ClosedFloatingPointRange r5 = r12;
        if ((r14 & 32) == 0) goto L12;
        r13 = 0;
    L12:
        return sliderSemantics(r7, r8, r9, r10, r4, r5, r13);
    }

    private static final Modifier sliderSemantics(Modifier r9, float r10, final boolean r11, final Function1<? super Float, Unit> r12, final Function0<Unit> r13, final ClosedFloatingPointRange<Float> r14, final int r15) {
        final float r6 = RangesKt.coerceIn(r10, ((Number) r14.getStart()).floatValue(), ((Number) r14.getEndInclusive()).floatValue());
        return ProgressSemanticsKt.progressSemantics(SemanticsModifierKt.semantics$default(r9, false, new SliderKt$$ExternalSyntheticLambda4(r11, r14, r15, r6, r12, r13), 1, null), r10, r14, r15);
    }

    private static final Unit sliderSemantics$lambda$38(boolean r0, final ClosedFloatingPointRange r1, final int r2, final float r3, final Function1 r4, final Function0 r5, SemanticsPropertyReceiver r6) {
        if (r0 == true) goto L4;
        SemanticsPropertiesKt.disabled(r6);
    L4:
        SemanticsPropertiesKt.setProgress$default(r6, null, new SliderKt$$ExternalSyntheticLambda2(r1, r2, r3, r4, r5), 1, null);
        return Unit.INSTANCE;
    }

    private static final boolean sliderSemantics$lambda$38$lambda$37(ClosedFloatingPointRange r9, int r10, float r11, Function1 r12, Function0 r13, float r14) {
        float r15 = RangesKt.coerceIn(r14, ((Number) r9.getStart()).floatValue(), ((Number) r9.getEndInclusive()).floatValue());
        if (r10 <= 0) goto L14;
        int r16 = r10 + 1;
        if (r16 < 0) goto L14;
        float r3 = r15;
        float r4 = r3;
        int r2 = 0;
    L7:
        float r5 = MathHelpersKt.lerp(((Number) r9.getStart()).floatValue(), ((Number) r9.getEndInclusive()).floatValue(), r2 / r16);
        float r6 = r5 - r15;
        if (Math.abs(r6) > r3) goto L10;
        r3 = Math.abs(r6);
        r4 = r5;
    L10:
        if (r2 == r16) goto L12;
        r2 = r2 + 1;
        goto L7
    L12:
        r15 = r4;
    L14:
        if (r15 != r11) goto L16;
        return false;
    L16:
        r12.invoke(Float.valueOf(r15));
        if (r13 == null) goto L19;
        r13.invoke();
    L19:
        return true;
    }

    private static final Object animateToTarget(DraggableState r8, float r9, float r10, float r11, Continuation<? super Unit> r12) {
        Object r13 = DraggableState.drag$default(r8, null, new C02222(r9, r10, r11, null), r12, 1, null);
        if (r13 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r13;
    L6:
        return Unit.INSTANCE;
    }

    private static final Modifier rangeSliderPressDragModifier(Modifier r10, final MutableInteractionSource r11, final MutableInteractionSource r12, final State<Float> r13, final State<Float> r14, boolean r15, final boolean r16, final float r17, ClosedFloatingPointRange<Float> r18, final State<? extends Function1<? super Boolean, Unit>> r19, final State<? extends Function2<? super Boolean, ? super Float, Unit>> r20) {
        if (r15 == true) goto L4;
        return r10;
    L4:
        return SuspendingPointerInputFilterKt.pointerInput(r10, new Object[]{r11, r12, Float.valueOf(r17), Boolean.valueOf(r16), r18}, new AnonymousClass1(r11, r12, r13, r14, r20, r16, r17, r19));
    }

    public static final float getThumbRadius() {
        return ThumbRadius;
    }

    public static final float getTrackHeight() {
        return TrackHeight;
    }

    private static final float snapValueToTick(float r7, List<Float> r8, float r9, float r10) {
        if (r8.isEmpty() == false) goto L5;
        Float r11 = null;
    L13:
        Float r12 = r11;
        if (r12 != null) goto L16;
        return r7;
    L16:
        return MathHelpersKt.lerp(r9, r10, r12.floatValue());
    L5:
        Float r0 = r8.get(0);
        float r1 = Math.abs(MathHelpersKt.lerp(r9, r10, r0.floatValue()) - r7);
        int r2 = CollectionsKt.getLastIndex(r8);
        int r3 = 1;
        if (1 > r2) goto L12;
    L7:
        Float r4 = r8.get(r3);
        float r5 = Math.abs(MathHelpersKt.lerp(r9, r10, r4.floatValue()) - r7);
        if (Float.compare(r1, r5) <= 0) goto L10;
        r0 = r4;
        r1 = r5;
    L10:
        if (r3 == r2) goto L12;
        r3 = r3 + 1;
    L12:
        r11 = r0;
        goto L13
    }

    private static final Modifier sliderTapModifier(Modifier r11, final DraggableState r12, final MutableInteractionSource r13, final float r14, final boolean r15, final State<Float> r16, final State<? extends Function1<? super Float, Unit>> r17, final MutableState<Float> r18, final boolean r19) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SliderKt$sliderTapModifier$$inlined$debugInspectorInfo$1(r12, r13, r14, r15, r16, r17, r18, r19);
    L7:
        return ComposedModifierKt.composed(r11, r1, new C02242(r19, r12, r13, r14, r15, r18, r16, r17));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    static {
        ThumbRadius = Dp.constructor-impl(10);
        ThumbRippleRadius = Dp.constructor-impl(24);
        ThumbDefaultElevation = Dp.constructor-impl(1);
        ThumbPressedElevation = Dp.constructor-impl(6);
        TrackHeight = Dp.constructor-impl(4);
        float r1 = Dp.constructor-impl(48);
        SliderHeight = r1;
        float r2 = Dp.constructor-impl(144);
        SliderMinWidth = r2;
        DefaultSliderConstraints = SizeKt.m1071heightInVpY3zN4$default(SizeKt.m1090widthInVpY3zN4$default(Modifier.Companion, r2, 0.0f, 2, null), 0.0f, r1, 1, null);
        SliderToTickAnimation = new TweenSpec(100, 0, null, 6, null);
    }
}
