package androidx.compose.foundation.gestures;

import androidx.autofill.HintConstants;
import androidx.collection.SieveCacheKt;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: DragGestureDetector.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aV\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000426\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a0\u0010\u000f\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0080\u0001\u0010\u0018\u001a\u00020\f*\u00020\u00192\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00122\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001c26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0002\u0010\u001f\u001aè\u0001\u0010\u0018\u001a\u00020\f*\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010!2M\b\u0002\u0010\u001a\u001aG\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\f0\"2#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\f0\u00122\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001c2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0002\u0010'\u001a\u0080\u0001\u0010(\u001a\u00020\f*\u00020\u00192\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00122\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001c26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0002\u0010\u001f\u001aV\u0010)\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000426\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0004\b+\u0010\u000e\u001a^\u0010,\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.26\u0010/\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0004\b0\u00101\u001a0\u00102\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u0012H\u0086@¢\u0006\u0004\b3\u0010\u0014\u001a\u001e\u00104\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b5\u0010\u0017\u001a\u0080\u0001\u00106\u001a\u00020\f*\u00020\u00192\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00122\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001c26\u00107\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0002\u0010\u001f\u001aV\u00108\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000426\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0004\b9\u0010\u000e\u001a^\u0010:\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.26\u0010/\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0004\b;\u00101\u001a0\u0010<\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u0012H\u0086@¢\u0006\u0004\b=\u0010\u0014\u001a\u001e\u0010>\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b?\u0010\u0017\u001a\u0080\u0001\u0010@\u001a\u00020\f*\u00020\u00192\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00122\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001c26\u0010A\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\f0\u0006H\u0086@¢\u0006\u0002\u0010\u001f\u001aP\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u00122\b\u0010B\u001a\u0004\u0018\u00010!2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u0012H\u0080H¢\u0006\u0004\bD\u0010E\u001a2\u0010F\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u0012H\u0082H¢\u0006\u0004\bH\u0010\u0014\u001aT\u0010I\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.2\b\u0010B\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010J\u001a\u00020\n2\u0018\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0006H\u0080H¢\u0006\u0004\bK\u0010L\u001a$\u0010M\u001a\u00020\u0010*\u00020\u00022\u0006\u0010J\u001a\u00020\u00012\b\b\u0002\u0010N\u001a\u00020OH\u0080@¢\u0006\u0002\u0010P\u001a\u001e\u0010Q\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0004\bR\u0010\u0017\u001a\u001b\u0010S\u001a\u00020\u0010*\u00020T2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\bU\u0010V\u001a\u001b\u0010\\\u001a\u00020**\u00020]2\u0006\u0010-\u001a\u00020.H\u0000¢\u0006\u0004\b^\u0010_\"\u0010\u0010W\u001a\u00020XX\u0082\u0004¢\u0006\u0004\n\u0002\u0010Y\"\u0010\u0010Z\u001a\u00020XX\u0082\u0004¢\u0006\u0004\n\u0002\u0010Y\"\u000e\u0010[\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"awaitTouchSlopOrCancellation", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "onTouchSlopReached", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "change", "Landroidx/compose/ui/geometry/Offset;", "overSlop", "", "awaitTouchSlopOrCancellation-jO51t88", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drag", "", "onDrag", "Lkotlin/Function1;", "drag-jO51t88", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitDragOrCancellation", "awaitDragOrCancellation-rnUCldI", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectDragGestures", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onDragStart", "onDragEnd", "Lkotlin/Function0;", "onDragCancel", "dragAmount", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orientationLock", "Landroidx/compose/foundation/gestures/Orientation;", "Lkotlin/Function3;", "down", "slopTriggerChange", "overSlopOffset", "shouldAwaitTouchSlop", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectDragGesturesAfterLongPress", "awaitVerticalTouchSlopOrCancellation", "", "awaitVerticalTouchSlopOrCancellation-jO51t88", "awaitVerticalPointerSlopOrCancellation", "pointerType", "Landroidx/compose/ui/input/pointer/PointerType;", "onPointerSlopReached", "awaitVerticalPointerSlopOrCancellation-gDDlDlE", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verticalDrag", "verticalDrag-jO51t88", "awaitVerticalDragOrCancellation", "awaitVerticalDragOrCancellation-rnUCldI", "detectVerticalDragGestures", "onVerticalDrag", "awaitHorizontalTouchSlopOrCancellation", "awaitHorizontalTouchSlopOrCancellation-jO51t88", "awaitHorizontalPointerSlopOrCancellation", "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", "horizontalDrag", "horizontalDrag-jO51t88", "awaitHorizontalDragOrCancellation", "awaitHorizontalDragOrCancellation-rnUCldI", "detectHorizontalDragGestures", "onHorizontalDrag", "orientation", "motionConsumed", "drag-VnAYq1g", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitDragOrUp", "hasDragged", "awaitDragOrUp-jO51t88", "awaitPointerSlopOrCancellation", "initialPositionChange", "awaitPointerSlopOrCancellation-6ksA65w", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILandroidx/compose/foundation/gestures/Orientation;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAllPointersUpWithSlopDetection", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerInputChange;Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitLongPressOrCancellation", "awaitLongPressOrCancellation-rnUCldI", "isPointerUp", "Landroidx/compose/ui/input/pointer/PointerEvent;", "isPointerUp-DmW0f2w", "(Landroidx/compose/ui/input/pointer/PointerEvent;J)Z", "mouseSlop", "Landroidx/compose/ui/unit/Dp;", "F", "defaultTouchSlop", "mouseToTouchSlopRatio", "pointerSlop", "Landroidx/compose/ui/platform/ViewConfiguration;", "pointerSlop-E8SPZFQ", "(Landroidx/compose/ui/platform/ViewConfiguration;I)F", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DragGestureDetectorKt {
    private static final float defaultTouchSlop = 0.0f;
    private static final float mouseSlop = 0.0f;
    private static final float mouseToTouchSlopRatio = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitAllPointersUpWithSlopDetection$1, reason: invalid class name */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 0}, l = {895}, m = "awaitAllPointersUpWithSlopDetection", n = {"$this$awaitAllPointersUpWithSlopDetection", "pass", "pointer", "touchSlopDetector", "pointerSlopReached", "touchSlop"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "F$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return DragGestureDetectorKt.awaitAllPointersUpWithSlopDetection(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13, reason: invalid class name */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", f = "DragGestureDetector.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7}, l = {249, 255, 1105, 1142, 282, 1181, 1219, 1231}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "initialDown", "awaitTouchSlop", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "drag", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$4", "L$5", "F$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "F$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4", "L$5", "F$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "F$0", "L$0", "L$2", "L$3", "L$4"})
    static final class AnonymousClass13 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<PointerInputChange, Offset, Unit> $onDrag;
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function1<PointerInputChange, Unit> $onDragEnd;
        final /* synthetic */ Function3<PointerInputChange, PointerInputChange, Offset, Unit> $onDragStart;
        final /* synthetic */ Orientation $orientationLock;
        final /* synthetic */ Ref.LongRef $overSlop;
        final /* synthetic */ Function0<Boolean> $shouldAwaitTouchSlop;
        float F$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;

        AnonymousClass13(Function0<Boolean> r1, Ref.LongRef r2, Orientation r3, Function3<? super PointerInputChange, ? super PointerInputChange, ? super Offset, Unit> r4, Function2<? super PointerInputChange, ? super Offset, Unit> r5, Function0<Unit> r6, Function1<? super PointerInputChange, Unit> r7, Continuation<? super AnonymousClass13> r8) {
            this.$shouldAwaitTouchSlop = r1;
            this.$overSlop = r2;
            this.$orientationLock = r3;
            this.$onDragStart = r4;
            this.$onDrag = r5;
            this.$onDragCancel = r6;
            this.$onDragEnd = r7;
            super(2, r8);
        }

        public final Continuation<Unit> create(Object r10, Continuation<?> r11) {
            Continuation<Unit> r0 = new AnonymousClass13(this.$shouldAwaitTouchSlop, this.$overSlop, this.$orientationLock, this.$onDragStart, this.$onDrag, this.$onDragCancel, this.$onDragEnd, r11);
            r0.L$0 = r10;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x0397 -> B:157:0x048d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x0403 -> B:156:0x048b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x040b -> B:156:0x048b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x0437 -> B:156:0x048b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x045a -> B:81:0x02c5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x0483 -> B:154:0x0485). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x0491 -> B:115:0x03b1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:161:0x0498 -> B:81:0x02c5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x04fe -> B:175:0x0501). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x01b7 -> B:73:0x02ac). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0226 -> B:72:0x02ab). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0277 -> B:73:0x02ac). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x02a2 -> B:69:0x02a4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x033f -> B:89:0x02ec). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r23) {
            Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r7 = 0;
            int r8 = 1;
            PointerInputChange r9 = null;
            switch(this.label) {
                case 0: goto L14;
                case 1: goto L13;
                case 2: goto L12;
                case 3: goto L11;
                case 4: goto L10;
                case 5: goto L9;
                case 6: goto L8;
                case 7: goto L7;
                case 8: goto L6;
                default: goto L5;
            };
        L6:
            Ref.LongRef r2 = (Ref.LongRef) this.L$4;
            AwaitPointerEventScope r3 = (AwaitPointerEventScope) this.L$3;
            Orientation r4 = (Orientation) this.L$2;
            Function2<PointerInputChange, Offset, Unit> r5 = (Function2) this.L$1;
            AwaitPointerEventScope r6 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r23);
            Object r10 = r23;
        L175:
            PointerEvent r11 = (PointerEvent) r10;
            List r12 = r11.getChanges();
            int r13 = r12.size();
            int r14 = 0;
        L176:
            if (r14 >= r13) goto L181;
            Object r15 = r12.get(r14);
            if (PointerId.equals-impl0(((PointerInputChange) r15).getId-J3iCeTQ(), r2.element) == true) goto L182;
            r14 = r14 + 1;
        L182:
            PointerInputChange r16 = (PointerInputChange) r15;
            if (r16 != null) goto L186;
            PointerInputChange r17 = null;
        L212:
            if (r17 != null) goto L215;
        L213:
            PointerInputChange r18 = null;
        L220:
            if (r18 != null) goto L222;
            this.$onDragCancel.invoke();
        L225:
            return Unit.INSTANCE;
        L222:
            this.$onDragEnd.invoke(r18);
            goto L225
        L215:
            if (r17.isConsumed() == true) goto L213;
            if (PointerEventKt.changedToUpIgnoreConsumed(r17) == false) goto L223;
            r18 = r17;
            goto L220
        L223:
            r5.invoke(r17, Offset.box-impl(PointerEventKt.positionChange(r17)));
            r17.consume();
            long r19 = r17.getId-J3iCeTQ();
            Orientation r20 = r4;
            Function2<PointerInputChange, Offset, Unit> r21 = r5;
            AwaitPointerEventScope r110 = r6;
        L171:
            Ref.LongRef r22 = new Ref.LongRef();
            r22.element = r19;
            r2 = r22;
            r3 = r110;
            r6 = r3;
            r5 = r21;
            r4 = r20;
        L172:
            this.L$0 = r6;
            this.L$1 = r5;
            this.L$2 = r4;
            this.L$3 = r3;
            this.L$4 = r2;
            this.L$5 = null;
            this.L$6 = null;
            this.label = 8;
            r10 = AwaitPointerEventScope.awaitPointerEvent$default(r3, null, (Continuation) this, 1, null);
            if (r10 != r1) goto L175;
        L174:
            return r1;
        L186:
            if (PointerEventKt.changedToUpIgnoreConsumed(r16) == false) goto L198;
            List r24 = r11.getChanges();
            int r25 = r24.size();
            int r111 = 0;
        L188:
            if (r111 >= r25) goto L193;
            Object r112 = r24.get(r111);
            if (((PointerInputChange) r112).getPressed() == true) goto L191;
            r111 = r111 + 1;
            goto L188
        L191:
            Object r26 = r112;
        L194:
            PointerInputChange r27 = (PointerInputChange) r26;
            if (r27 == null) goto L211;
            r2.element = r27.getId-J3iCeTQ();
        L211:
            r17 = r16;
            goto L212
        L193:
            r26 = null;
            goto L194
        L198:
            long r28 = PointerEventKt.positionChangeIgnoreConsumed(r16);
            if (r4 != null) goto L202;
            float r29 = Offset.getDistance-impl(r28);
        L207:
            if (r29 != 0.0f) goto L209;
            boolean r30 = true;
        L210:
            if (r30 == true) goto L172;
        L209:
            r30 = false;
            goto L210
        L202:
            if (r4 != Orientation.Vertical) goto L204;
            long r31 = r28 & 4294967295L;
        L205:
            r29 = Float.intBitsToFloat((int) r31);
            goto L207
        L204:
            r31 = r28 >> 32;
            goto L205
        L181:
            r15 = null;
            goto L182
        L7:
            float r32 = this.F$0;
            PointerInputChange r113 = (PointerInputChange) this.L$6;
            TouchSlopDetector r114 = (TouchSlopDetector) this.L$5;
            Ref.LongRef r115 = (Ref.LongRef) this.L$4;
            Ref.LongRef r116 = (Ref.LongRef) this.L$3;
            AwaitPointerEventScope r117 = (AwaitPointerEventScope) this.L$2;
            PointerInputChange r118 = (PointerInputChange) this.L$1;
            long r119 = 9205357640488583168L;
            AwaitPointerEventScope r33 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r23);
            AwaitPointerEventScope r34 = r33;
            TouchSlopDetector r35 = r114;
            Ref.LongRef r120 = r115;
            AwaitPointerEventScope r36 = r117;
            PointerInputChange r37 = r118;
            long r121 = SieveCacheKt.InvalidMapping;
        L155:
            if (r113.isConsumed() == false) goto L158;
        L156:
            PointerInputChange r38 = r37;
            r110 = r34;
        L157:
            PointerInputChange r39 = null;
        L82:
            if (ComposeFoundationFlags.DragGesturePickUpEnabled == false) goto L163;
            if (r39 != null) goto L163;
            List r40 = r110.getCurrentEvent().getChanges();
            int r41 = r40.size();
            int r42 = 0;
        L85:
            if (r42 >= r41) goto L163;
            if (((PointerInputChange) r40.get(r42)).getPressed() == true) goto L88;
            r42 = r42 + 1;
            goto L85
        L88:
            PointerInputChange r43 = r39;
            r37 = r38;
            r36 = r110;
        L89:
            this.L$0 = r36;
            this.L$1 = r37;
            this.L$2 = r43;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.label = 5;
            Object r44 = r36.awaitPointerEvent(PointerEventPass.Final, (Continuation) this);
            if (r44 == r1) goto L174;
        L92:
            PointerEvent r45 = (PointerEvent) r44;
            List r46 = r45.getChanges();
            int r47 = r46.size();
            int r48 = 0;
        L93:
            if (r48 >= r47) goto L103;
            if (((PointerInputChange) r46.get(r48)).isConsumed() == true) goto L96;
            r48 = r48 + 1;
            goto L93
        L96:
            List r49 = r45.getChanges();
            int r50 = r49.size();
            int r51 = 0;
        L97:
            if (r51 >= r50) goto L103;
            if (((PointerInputChange) r49.get(r51)).getPressed() == true) goto L89;
            r51 = r51 + 1;
        L103:
            List r52 = r45.getChanges();
            int r53 = r52.size();
            int r54 = 0;
        L104:
            if (r54 >= r53) goto L161;
            if (((PointerInputChange) r52.get(r54)).getPressed() == true) goto L107;
            r54 = r54 + 1;
            goto L104
        L107:
            PointerInputChange r55 = (PointerInputChange) CollectionsKt.firstOrNull(r45.getChanges());
            if (r55 == null) goto L110;
            long r56 = r55.getPosition-F1C5BW0();
        L111:
            long r57 = Offset.minus-MK-Hz9U(r56, r37.getPosition-F1C5BW0());
            long r58 = r37.getId-J3iCeTQ();
            int r59 = r37.getType-T8wyACA();
            Orientation r60 = this.$orientationLock;
            Ref.LongRef r122 = this.$overSlop;
            if (DragGestureDetectorKt.m607access$isPointerUpDmW0f2w(r36.getCurrentEvent(), r58) == false) goto L114;
            r110 = r36;
            r38 = r37;
            goto L157
        L114:
            r32 = DragGestureDetectorKt.m626pointerSlopE8SPZFQ(r36.getViewConfiguration(), r59);
            r120 = new Ref.LongRef();
            r120.element = r58;
            PointerEventPass r61 = null;
            r35 = new TouchSlopDetector(r60, r57, null);
            r34 = r36;
        L115:
            this.L$0 = r34;
            this.L$1 = r37;
            this.L$2 = r36;
            this.L$3 = r122;
            this.L$4 = r120;
            this.L$5 = r35;
            this.L$6 = r61;
            this.F$0 = r32;
            this.label = 6;
            Object r62 = AwaitPointerEventScope.awaitPointerEvent$default(r36, r61, (Continuation) this, 1, r61);
            if (r62 == r1) goto L174;
        L118:
            PointerEvent r63 = (PointerEvent) r62;
            List r64 = r63.getChanges();
            int r65 = r64.size();
            int r123 = 0;
        L119:
            if (r123 >= r65) goto L124;
            Object r124 = r64.get(r123);
            List r210 = r64;
            int r211 = r65;
            if (PointerId.equals-impl0(((PointerInputChange) r124).getId-J3iCeTQ(), r120.element) == true) goto L125;
            r123 = r123 + 1;
            r64 = r210;
            r65 = r211;
        L125:
            PointerInputChange r66 = (PointerInputChange) r124;
            if (r66 == null) goto L156;
            if (r66.isConsumed() == true) goto L156;
            if (PointerEventKt.changedToUpIgnoreConsumed(r66) == false) goto L145;
            List r67 = r63.getChanges();
            int r68 = r67.size();
            int r69 = 0;
        L134:
            if (r69 >= r68) goto L139;
            Object r125 = r67.get(r69);
            if (((PointerInputChange) r125).getPressed() == true) goto L140;
            r69 = r69 + 1;
        L140:
            PointerInputChange r126 = (PointerInputChange) r125;
            if (r126 == null) goto L156;
            r120.element = r126.getId-J3iCeTQ();
        L159:
            r61 = null;
            goto L115
        L139:
            r125 = null;
            goto L140
        L145:
            if ((r35.m754addPointerInputChangedBAh8RU(r66, r32) & r121) == r119) goto L150;
            r66.consume();
            r122.element = PointerEventKt.positionChange(r66);
            if (r66.isConsumed() == false) goto L149;
            r38 = r37;
            r110 = r34;
            r39 = r66;
            goto L82
        L149:
            r35.reset();
            goto L159
        L150:
            this.L$0 = r34;
            this.L$1 = r37;
            this.L$2 = r36;
            this.L$3 = r122;
            this.L$4 = r120;
            this.L$5 = r35;
            this.L$6 = r66;
            this.F$0 = r32;
            this.label = 7;
            if (r36.awaitPointerEvent(PointerEventPass.Final, (Continuation) this) == r1) goto L174;
            r116 = r122;
            r113 = r66;
            goto L155
        L124:
            r124 = null;
            goto L125
        L110:
            r56 = Offset.Companion.getZero-F1C5BW0();
            goto L111
        L161:
            r110 = r36;
            r38 = r37;
            r39 = r43;
        L163:
            if (r39 == null) goto L225;
            this.$onDragStart.invoke(r38, r39, Offset.box-impl(this.$overSlop.element));
            this.$onDrag.invoke(r39, Offset.box-impl(this.$overSlop.element));
            r19 = r39.getId-J3iCeTQ();
            r21 = this.$onDrag;
            if (ComposeFoundationFlags.DragGesturePickUpEnabled == false) goto L167;
            r20 = null;
        L169:
            if (DragGestureDetectorKt.m607access$isPointerUpDmW0f2w(r110.getCurrentEvent(), r19) == false) goto L171;
        L167:
            r20 = this.$orientationLock;
            goto L169
        L158:
            r122 = r116;
            goto L159
        L8:
            r119 = 9205357640488583168L;
            r32 = this.F$0;
            TouchSlopDetector r70 = (TouchSlopDetector) this.L$5;
            Ref.LongRef r71 = (Ref.LongRef) this.L$4;
            r122 = (Ref.LongRef) this.L$3;
            AwaitPointerEventScope r127 = (AwaitPointerEventScope) this.L$2;
            PointerInputChange r128 = (PointerInputChange) this.L$1;
            AwaitPointerEventScope r129 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r23);
            r120 = r71;
            r36 = r127;
            r62 = r23;
            r35 = r70;
            r37 = r128;
            r34 = r129;
            r121 = SieveCacheKt.InvalidMapping;
            goto L118
        L9:
            r119 = 9205357640488583168L;
            r43 = (PointerInputChange) this.L$2;
            r37 = (PointerInputChange) this.L$1;
            r36 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r23);
            r44 = r23;
            r121 = SieveCacheKt.InvalidMapping;
            goto L92
        L10:
            r119 = 9205357640488583168L;
            float r72 = this.F$0;
            PointerInputChange r73 = (PointerInputChange) this.L$6;
            TouchSlopDetector r74 = (TouchSlopDetector) this.L$5;
            Ref.LongRef r130 = (Ref.LongRef) this.L$4;
            Ref.LongRef r131 = (Ref.LongRef) this.L$3;
            AwaitPointerEventScope r132 = (AwaitPointerEventScope) this.L$2;
            PointerInputChange r133 = (PointerInputChange) this.L$1;
            AwaitPointerEventScope r134 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r23);
            float r75 = r72;
            TouchSlopDetector r76 = r74;
            Ref.LongRef r77 = r130;
            r110 = r132;
            r38 = r133;
            r121 = SieveCacheKt.InvalidMapping;
            Ref.LongRef r135 = r131;
        L70:
            if (r73.isConsumed() == false) goto L78;
            r110 = r134;
        L72:
            r39 = null;
        L73:
            if (r39 == null) goto L82;
            if (r39.isConsumed() == true) goto L82;
            r7 = 0;
            r8 = 1;
            r9 = null;
        L25:
            long r78 = r38.getId-J3iCeTQ();
            int r136 = r38.getType-T8wyACA();
            Orientation r137 = this.$orientationLock;
            r135 = this.$overSlop;
            long r138 = Offset.Companion.getZero-F1C5BW0();
            r121 = SieveCacheKt.InvalidMapping;
            if (DragGestureDetectorKt.m607access$isPointerUpDmW0f2w(r110.getCurrentEvent(), r78) == false) goto L28;
            r39 = r9;
            goto L73
        L28:
            r75 = DragGestureDetectorKt.m626pointerSlopE8SPZFQ(r110.getViewConfiguration(), r136);
            r77 = new Ref.LongRef();
            r77.element = r78;
            r76 = new TouchSlopDetector(r137, r138, r9);
            AwaitPointerEventScope r79 = r110;
        L29:
            this.L$0 = r79;
            this.L$1 = r38;
            this.L$2 = r110;
            this.L$3 = r135;
            this.L$4 = r77;
            this.L$5 = r76;
            this.L$6 = r9;
            this.F$0 = r75;
            this.label = 3;
            Object r139 = AwaitPointerEventScope.awaitPointerEvent$default(r110, r9, (Continuation) this, r8, r9);
            if (r139 == r1) goto L174;
        L32:
            PointerEvent r140 = (PointerEvent) r139;
            List r141 = r140.getChanges();
            int r142 = r141.size();
            int r143 = r7;
        L33:
            if (r143 >= r142) goto L38;
            Object r212 = r141.get(r143);
            AwaitPointerEventScope r213 = r110;
            if (PointerId.equals-impl0(((PointerInputChange) r212).getId-J3iCeTQ(), r77.element) == true) goto L39;
            r143 = r143 + 1;
            r110 = r213;
        L39:
            PointerInputChange r80 = (PointerInputChange) r212;
            if (r80 != null) goto L43;
        L41:
            r110 = r79;
            goto L72
        L43:
            if (r80.isConsumed() == true) goto L41;
            if (PointerEventKt.changedToUpIgnoreConsumed(r80) == false) goto L58;
            List r81 = r140.getChanges();
            int r82 = r81.size();
            int r83 = 0;
        L48:
            if (r83 >= r82) goto L53;
            Object r144 = r81.get(r83);
            if (((PointerInputChange) r144).getPressed() == true) goto L54;
            r83 = r83 + 1;
        L54:
            PointerInputChange r145 = (PointerInputChange) r144;
            if (r145 == null) goto L41;
            r77.element = r145.getId-J3iCeTQ();
        L64:
            r110 = r213;
            r7 = 0;
            r8 = 1;
            r9 = null;
            goto L29
        L53:
            r144 = null;
            goto L54
        L58:
            long r84 = r76.m754addPointerInputChangedBAh8RU(r80, r75);
            if ((r84 & r121) == r119) goto L65;
            r80.consume();
            r135.element = r84;
            if (r80.isConsumed() == false) goto L63;
            r110 = r79;
            r39 = r80;
            goto L73
        L63:
            r76.reset();
            goto L64
        L65:
            this.L$0 = r79;
            this.L$1 = r38;
            r110 = r213;
            this.L$2 = r110;
            this.L$3 = r135;
            this.L$4 = r77;
            this.L$5 = r76;
            this.L$6 = r80;
            this.F$0 = r75;
            this.label = 4;
            if (r110.awaitPointerEvent(PointerEventPass.Final, (Continuation) this) == r1) goto L174;
            r134 = r79;
            r73 = r80;
            goto L70
        L38:
            r213 = r110;
            r212 = null;
            goto L39
        L78:
            r79 = r134;
            r7 = 0;
            r8 = 1;
            r9 = null;
            goto L29
        L11:
            r119 = 9205357640488583168L;
            float r85 = this.F$0;
            TouchSlopDetector r86 = (TouchSlopDetector) this.L$5;
            Ref.LongRef r87 = (Ref.LongRef) this.L$4;
            Ref.LongRef r146 = (Ref.LongRef) this.L$3;
            AwaitPointerEventScope r147 = (AwaitPointerEventScope) this.L$2;
            PointerInputChange r148 = (PointerInputChange) this.L$1;
            AwaitPointerEventScope r149 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r23);
            r75 = r85;
            r76 = r86;
            r77 = r87;
            r38 = r148;
            r79 = r149;
            r121 = SieveCacheKt.InvalidMapping;
            r135 = r146;
            r110 = r147;
            r139 = r23;
            goto L32
        L12:
            r119 = 9205357640488583168L;
            boolean r88 = this.Z$0;
            r39 = (PointerInputChange) this.L$1;
            AwaitPointerEventScope r89 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r23);
            r110 = r89;
            Object r90 = r23;
        L23:
            r38 = (PointerInputChange) r90;
            Ref.LongRef r150 = this.$overSlop;
            r150.element = Offset.Companion.getZero-F1C5BW0();
            if (r88 == true) goto L25;
            r121 = SieveCacheKt.InvalidMapping;
            goto L82
        L13:
            r119 = 9205357640488583168L;
            AwaitPointerEventScope r91 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r23);
            Object r92 = r23;
        L17:
            r110 = r91;
            r39 = (PointerInputChange) r92;
            r88 = ((Boolean) this.$shouldAwaitTouchSlop.invoke()).booleanValue();
            if (r88 == true) goto L20;
            r39.consume();
        L20:
            this.L$0 = r110;
            this.L$1 = r39;
            this.Z$0 = r88;
            this.label = 2;
            r90 = TapGestureDetectorKt.awaitFirstDown$default(r110, false, null, (Continuation) this, 2, null);
            if (r90 != r1) goto L23;
        L14:
            r119 = 9205357640488583168L;
            ResultKt.throwOnFailure(r23);
            r91 = (AwaitPointerEventScope) this.L$0;
            this.L$0 = r91;
            this.label = 1;
            r92 = TapGestureDetectorKt.awaitFirstDown(r91, false, PointerEventPass.Initial, (Continuation) this);
            if (r92 != r1) goto L17;
        L5:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5, reason: invalid class name */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", i = {0, 1, 2}, l = {362, 363, 368}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass5 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<PointerInputChange, Offset, Unit> $onDrag;
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function0<Unit> $onDragEnd;
        final /* synthetic */ Function1<Offset, Unit> $onDragStart;
        private /* synthetic */ Object L$0;
        int label;

        public static /* synthetic */ Unit $r8$lambda$YWb3gh7n5j4chxE45IWwGfo21tM(Function2 r0, PointerInputChange r1) {
            return invokeSuspend$lambda$0(r0, r1);
        }

        AnonymousClass5(Function1<? super Offset, Unit> r1, Function0<Unit> r2, Function0<Unit> r3, Function2<? super PointerInputChange, ? super Offset, Unit> r4, Continuation<? super AnonymousClass5> r5) {
            this.$onDragStart = r1;
            this.$onDragEnd = r2;
            this.$onDragCancel = r3;
            this.$onDrag = r4;
            super(2, r5);
        }

        public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
            Continuation<Unit> r0 = new AnonymousClass5(this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$onDrag, r8);
            r0.L$0 = r7;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r12) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L18;
            if (r1 == 1) goto L15;
            if (r1 == 2) goto L12;
            if (r1 != 3) goto L11;
            AwaitPointerEventScope r2 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r12);     // Catch: CancellationException -> L44
        L33:
            if (((Boolean) r12).booleanValue() == false) goto L41;
            List r13 = r2.getCurrentEvent().getChanges();     // Catch: CancellationException -> L44
            int r3 = r13.size();     // Catch: CancellationException -> L44
            int r4 = 0;
        L35:
            if (r4 >= r3) goto L40;
            PointerInputChange r5 = (PointerInputChange) r13.get(r4);     // Catch: CancellationException -> L44
            if (PointerEventKt.changedToUp(r5) == false) goto L39;
            r5.consume();     // Catch: CancellationException -> L44
        L39:
            r4 = r4 + 1;     // Catch: CancellationException -> L44
            goto L35
        L40:
            this.$onDragEnd.invoke();     // Catch: CancellationException -> L44
        L43:
            return Unit.INSTANCE;
        L41:
            this.$onDragCancel.invoke();     // Catch: CancellationException -> L44
            goto L43
        L11:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L12:
            AwaitPointerEventScope r6 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r12);     // Catch: CancellationException -> L44
        L26:
            PointerInputChange r14 = (PointerInputChange) r12;     // Catch: CancellationException -> L44
            if (r14 == null) goto L43;
            this.$onDragStart.invoke(Offset.box-impl(r14.getPosition-F1C5BW0()));     // Catch: CancellationException -> L44
            long r7 = r14.getId-J3iCeTQ();     // Catch: CancellationException -> L44
            final Function2<PointerInputChange, Offset, Unit> r15 = this.$onDrag;     // Catch: CancellationException -> L44
            this.L$0 = r6;     // Catch: CancellationException -> L44
            this.label = 3;     // Catch: CancellationException -> L44
            r12 = DragGestureDetectorKt.m623dragjO51t88(r6, r7, new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5$$ExternalSyntheticLambda0(r15), (Continuation) this);     // Catch: CancellationException -> L44
            if (r12 != r0) goto L31;
        L30:
            return r0;
        L31:
            r2 = r6;
            goto L33
        L15:
            r6 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r12);     // Catch: CancellationException -> L44
        L23:
            this.L$0 = r6;     // Catch: CancellationException -> L44
            this.label = 2;     // Catch: CancellationException -> L44
            r12 = DragGestureDetectorKt.m613awaitLongPressOrCancellationrnUCldI(r6, ((PointerInputChange) r12).getId-J3iCeTQ(), (Continuation) this);     // Catch: CancellationException -> L44
            if (r12 != r0) goto L26;
        L18:
            ResultKt.throwOnFailure(r12);
            AwaitPointerEventScope r8 = (AwaitPointerEventScope) this.L$0;
            this.L$0 = r8;     // Catch: CancellationException -> L44
            this.label = 1;     // Catch: CancellationException -> L44
            r12 = TapGestureDetectorKt.awaitFirstDown$default(r8, false, null, (Continuation) this, 2, null);     // Catch: CancellationException -> L44
            if (r12 == r0) goto L30;
            r6 = r8;
        L44:
            e = move-exception;
            this.$onDragCancel.invoke();
            throw e;
        }

        private static final Unit invokeSuspend$lambda$0(Function2 r2, PointerInputChange r3) {
            r2.invoke(r3, Offset.box-impl(PointerEventKt.positionChange(r3)));
            r3.consume();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {705, 708, 716}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"})
    static final class C01125 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function0<Unit> $onDragEnd;
        final /* synthetic */ Function1<Offset, Unit> $onDragStart;
        final /* synthetic */ Function2<PointerInputChange, Float, Unit> $onHorizontalDrag;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public static /* synthetic */ Unit $r8$lambda$PeKIxqIvDVxH_gVYRivixIt7teM(Ref.FloatRef r0, PointerInputChange r1, float r2) {
            return invokeSuspend$lambda$0(r0, r1, r2);
        }

        public static /* synthetic */ Unit $r8$lambda$dLHkDbx1Mrk4XfL5UoL23ppv4oA(Function2 r0, PointerInputChange r1) {
            return invokeSuspend$lambda$1(r0, r1);
        }

        C01125(Function1<? super Offset, Unit> r1, Function2<? super PointerInputChange, ? super Float, Unit> r2, Function0<Unit> r3, Function0<Unit> r4, Continuation<? super C01125> r5) {
            this.$onDragStart = r1;
            this.$onHorizontalDrag = r2;
            this.$onDragEnd = r3;
            this.$onDragCancel = r4;
            super(2, r5);
        }

        public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
            Continuation<Unit> r0 = new C01125(this.$onDragStart, this.$onHorizontalDrag, this.$onDragEnd, this.$onDragCancel, r8);
            r0.L$0 = r7;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r12) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L12;
            if (r1 == 1) goto L11;
            if (r1 == 2) goto L10;
            if (r1 != 3) goto L9;
            ResultKt.throwOnFailure(r12);
        L26:
            if (((Boolean) r12).booleanValue() == false) goto L28;
            this.$onDragEnd.invoke();
        L30:
            return Unit.INSTANCE;
        L28:
            this.$onDragCancel.invoke();
            goto L30
        L9:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            final Ref.FloatRef r2 = (Ref.FloatRef) this.L$1;
            AwaitPointerEventScope r3 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r12);
        L20:
            PointerInputChange r13 = (PointerInputChange) r12;
            if (r13 == null) goto L30;
            this.$onDragStart.invoke(Offset.box-impl(r13.getPosition-F1C5BW0()));
            this.$onHorizontalDrag.invoke(r13, Boxing.boxFloat(r2.element));
            long r4 = r13.getId-J3iCeTQ();
            final Function2<PointerInputChange, Float, Unit> r14 = this.$onHorizontalDrag;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
            r12 = DragGestureDetectorKt.m624horizontalDragjO51t88(r3, r4, new DragGestureDetectorKt$detectHorizontalDragGestures$5$$ExternalSyntheticLambda1(r14), (Continuation) this);
            if (r12 != r0) goto L26;
        L24:
            return r0;
        L11:
            AwaitPointerEventScope r5 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r12);
            AwaitPointerEventScope r6 = r5;
        L16:
            PointerInputChange r15 = (PointerInputChange) r12;
            r2 = new Ref.FloatRef();
            this.L$0 = r6;
            this.L$1 = r2;
            this.label = 2;
            r12 = DragGestureDetectorKt.m611awaitHorizontalPointerSlopOrCancellationgDDlDlE(r6, r15.getId-J3iCeTQ(), r15.getType-T8wyACA(), new DragGestureDetectorKt$detectHorizontalDragGestures$5$$ExternalSyntheticLambda0(r2), (Continuation) this);
            if (r12 == r0) goto L24;
            r3 = r6;
            goto L20
        L12:
            ResultKt.throwOnFailure(r12);
            AwaitPointerEventScope r7 = (AwaitPointerEventScope) this.L$0;
            this.L$0 = r7;
            this.label = 1;
            r12 = TapGestureDetectorKt.awaitFirstDown$default(r7, false, null, (Continuation) this, 2, null);
            if (r12 == r0) goto L24;
            r6 = r7;
            goto L16
        }

        private static final Unit invokeSuspend$lambda$0(Ref.FloatRef r0, PointerInputChange r1, float r2) {
            r1.consume();
            r0.element = r2;
            return Unit.INSTANCE;
        }

        private static final Unit invokeSuspend$lambda$1(Function2 r3, PointerInputChange r4) {
            r3.invoke(r4, Float.valueOf(Float.intBitsToFloat((int) (PointerEventKt.positionChange(r4) >> 32))));
            r4.consume();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {536, 539, 547}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"})
    static final class C01135 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function0<Unit> $onDragEnd;
        final /* synthetic */ Function1<Offset, Unit> $onDragStart;
        final /* synthetic */ Function2<PointerInputChange, Float, Unit> $onVerticalDrag;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: $r8$lambda$5vjhkfrPJE-UbNl-X6kgzOg70Xo, reason: not valid java name */
        public static /* synthetic */ Unit m628$r8$lambda$5vjhkfrPJEUbNlX6kgzOg70Xo(Ref.FloatRef r0, PointerInputChange r1, float r2) {
            return invokeSuspend$lambda$0(r0, r1, r2);
        }

        public static /* synthetic */ Unit $r8$lambda$jJf90uLTz9KNkzn5teQLryC_ckk(Function2 r0, PointerInputChange r1) {
            return invokeSuspend$lambda$1(r0, r1);
        }

        C01135(Function1<? super Offset, Unit> r1, Function2<? super PointerInputChange, ? super Float, Unit> r2, Function0<Unit> r3, Function0<Unit> r4, Continuation<? super C01135> r5) {
            this.$onDragStart = r1;
            this.$onVerticalDrag = r2;
            this.$onDragEnd = r3;
            this.$onDragCancel = r4;
            super(2, r5);
        }

        public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
            Continuation<Unit> r0 = new C01135(this.$onDragStart, this.$onVerticalDrag, this.$onDragEnd, this.$onDragCancel, r8);
            r0.L$0 = r7;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r12) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L12;
            if (r1 == 1) goto L11;
            if (r1 == 2) goto L10;
            if (r1 != 3) goto L9;
            ResultKt.throwOnFailure(r12);
        L26:
            if (((Boolean) r12).booleanValue() == false) goto L28;
            this.$onDragEnd.invoke();
        L30:
            return Unit.INSTANCE;
        L28:
            this.$onDragCancel.invoke();
            goto L30
        L9:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            final Ref.FloatRef r2 = (Ref.FloatRef) this.L$1;
            AwaitPointerEventScope r3 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r12);
        L20:
            PointerInputChange r13 = (PointerInputChange) r12;
            if (r13 == null) goto L30;
            this.$onDragStart.invoke(Offset.box-impl(r13.getPosition-F1C5BW0()));
            this.$onVerticalDrag.invoke(r13, Boxing.boxFloat(r2.element));
            long r4 = r13.getId-J3iCeTQ();
            final Function2<PointerInputChange, Float, Unit> r14 = this.$onVerticalDrag;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
            r12 = DragGestureDetectorKt.m627verticalDragjO51t88(r3, r4, new DragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda1(r14), (Continuation) this);
            if (r12 != r0) goto L26;
        L24:
            return r0;
        L11:
            AwaitPointerEventScope r5 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r12);
            AwaitPointerEventScope r6 = r5;
        L16:
            PointerInputChange r15 = (PointerInputChange) r12;
            r2 = new Ref.FloatRef();
            this.L$0 = r6;
            this.L$1 = r2;
            this.label = 2;
            r12 = DragGestureDetectorKt.m619awaitVerticalPointerSlopOrCancellationgDDlDlE(r6, r15.getId-J3iCeTQ(), r15.getType-T8wyACA(), new DragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda0(r2), (Continuation) this);
            if (r12 == r0) goto L24;
            r3 = r6;
            goto L20
        L12:
            ResultKt.throwOnFailure(r12);
            AwaitPointerEventScope r7 = (AwaitPointerEventScope) this.L$0;
            this.L$0 = r7;
            this.label = 1;
            r12 = TapGestureDetectorKt.awaitFirstDown$default(r7, false, null, (Continuation) this, 2, null);
            if (r12 == r0) goto L24;
            r6 = r7;
            goto L16
        }

        private static final Unit invokeSuspend$lambda$0(Ref.FloatRef r0, PointerInputChange r1, float r2) {
            r1.consume();
            r0.element = r2;
            return Unit.INSTANCE;
        }

        private static final Unit invokeSuspend$lambda$1(Function2 r4, PointerInputChange r5) {
            r4.invoke(r5, Float.valueOf(Float.intBitsToFloat((int) (PointerEventKt.positionChange(r5) & 4294967295L))));
            r5.consume();
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$0jSuVVdeW5kSJoyyP4kD_YHSw0k() {
        return detectHorizontalDragGestures$lambda$27();
    }

    public static /* synthetic */ Unit $r8$lambda$1X0KE1tUVumddpThqanpeArO0jw() {
        return detectDragGestures$lambda$9();
    }

    public static /* synthetic */ Unit $r8$lambda$3iUx8BccvAAokmTP4t_bJzciPYk() {
        return detectDragGestures$lambda$2();
    }

    public static /* synthetic */ Unit $r8$lambda$A6HMmvPxZg6hmTJ_F6n9wIEOXwU() {
        return detectVerticalDragGestures$lambda$20();
    }

    public static /* synthetic */ Unit $r8$lambda$Gfs5PA0gYq9eE1Y1lQUcAToXl10(Offset r0) {
        return detectDragGestures$lambda$1(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$OI99WdkbCUhASEN2woketJZUgBM() {
        return detectDragGesturesAfterLongPress$lambda$12();
    }

    public static /* synthetic */ Unit $r8$lambda$RpkYnj7yOgZJUAyiYzxv2485d68(Offset r0) {
        return detectDragGesturesAfterLongPress$lambda$11(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$TPemeE8Ex938mVFP_Rvfc5zRQaY(Offset r0) {
        return detectHorizontalDragGestures$lambda$25(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$bnvdr316HjYO5dIFX7vGWXHaH2g() {
        return detectHorizontalDragGestures$lambda$26();
    }

    /* JADX INFO: renamed from: $r8$lambda$cf-nNRN34Y1c8EpgTmAZAxtetbo, reason: not valid java name */
    public static /* synthetic */ Unit m604$r8$lambda$cfnNRN34Y1c8EpgTmAZAxtetbo(PointerInputChange r0, PointerInputChange r1, Offset r2) {
        return detectDragGestures$lambda$7(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$hyfozoHQcWFxhWl2s1uxvl-BM_E, reason: not valid java name */
    public static /* synthetic */ Unit m605$r8$lambda$hyfozoHQcWFxhWl2s1uxvlBM_E(Function1 r0, PointerInputChange r1, PointerInputChange r2, Offset r3) {
        return detectDragGestures$lambda$4(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$iwcaC7FUnmkDIyvtUgeEpLM2xSM() {
        return detectVerticalDragGestures$lambda$19();
    }

    public static /* synthetic */ boolean $r8$lambda$m9q4O0X74axWyIP3iUwYqO_8GxA() {
        return detectDragGestures$lambda$10();
    }

    public static /* synthetic */ Unit $r8$lambda$mSsNhF4WgdKoHvfOA7n3HrbvfuA(PointerInputChange r0) {
        return detectDragGestures$lambda$8(r0);
    }

    public static /* synthetic */ boolean $r8$lambda$msHDAvhH9jBLgImbJjOUgFfoFPQ() {
        return detectDragGestures$lambda$6();
    }

    public static /* synthetic */ Unit $r8$lambda$nospAtnC6NRujJ26wLes2ow389Q() {
        return detectDragGesturesAfterLongPress$lambda$13();
    }

    public static /* synthetic */ Unit $r8$lambda$q6ciNLFgesIqXFikF9OnQjcN5d0(Offset r0) {
        return detectVerticalDragGestures$lambda$18(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$vzK-ZCvhDDzpUKUfPU09K0HcwzI, reason: not valid java name */
    public static /* synthetic */ Unit m606$r8$lambda$vzKZCvhDDzpUKUfPU09K0HcwzI(Function0 r0, PointerInputChange r1) {
        return detectDragGestures$lambda$5(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$ziPt6eGmenytzfB1uI6tXwitXSU() {
        return detectDragGestures$lambda$3();
    }

    /* JADX INFO: renamed from: access$isPointerUp-DmW0f2w, reason: not valid java name */
    public static final /* synthetic */ boolean m607access$isPointerUpDmW0f2w(PointerEvent r0, long r1) {
        return m625isPointerUpDmW0f2w(r0, r1);
    }

    private static final boolean detectDragGestures$lambda$10() {
        return true;
    }

    private static final boolean detectDragGestures$lambda$6() {
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x017e -> B:61:0x0184). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    public static final Object m617awaitTouchSlopOrCancellationjO51t88(AwaitPointerEventScope r19, long r20, Function2<? super PointerInputChange, ? super Offset, Unit> r22, Continuation<? super PointerInputChange> r23) {
        if ((r23 instanceof DragGestureDetectorKt$awaitTouchSlopOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 r3 = (DragGestureDetectorKt$awaitTouchSlopOrCancellation$1) r23;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        int r7 = 1;
        PointerEventPass r8 = null;
        if (r5 == 0) goto L16;
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L14;
        float r0 = r3.F$0;
        PointerInputChange r1 = (PointerInputChange) r3.L$4;
        TouchSlopDetector r6 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r9 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r10 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Offset, Unit> r11 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        TouchSlopDetector r12 = r6;
        PointerEventPass r17 = null;
        DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 r13 = r3;
        float r14 = r0;
        AwaitPointerEventScope r15 = r10;
    L62:
        if (r1.isConsumed() == false) goto L64;
        return r17;
    L64:
        Function2<? super PointerInputChange, ? super Offset, Unit> r16 = r11;
    L65:
        r8 = r17;
        r7 = 1;
    L20:
        r13.L$0 = r16;
        r13.L$1 = r15;
        r13.L$2 = r9;
        r13.L$3 = r12;
        r13.L$4 = r8;
        r13.F$0 = r14;
        r13.label = r7;
        Object r18 = AwaitPointerEventScope.awaitPointerEvent$default(r15, r8, r13, r7, r8);
        if (r18 == r4) goto L59;
        float r110 = r14;
        TouchSlopDetector r21 = r12;
        r2 = r18;
        Ref.LongRef r111 = r9;
        DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 r24 = r13;
        float r25 = r110;
    L24:
        PointerEvent r26 = (PointerEvent) r2;
        List r112 = r26.getChanges();
        int r113 = r112.size();
        int r114 = 0;
    L25:
        if (r114 >= r113) goto L30;
        Object r115 = r112.get(r114);
        r17 = r8;
        int r116 = r114;
        if (PointerId.equals-impl0(((PointerInputChange) r115).getId-J3iCeTQ(), r111.element) == true) goto L31;
        r114 = r116 + 1;
        r8 = r17;
    L31:
        PointerInputChange r27 = (PointerInputChange) r115;
        if (r27 != null) goto L35;
        return r17;
    L35:
        if (r27.isConsumed() == false) goto L38;
        return r17;
    L38:
        if (PointerEventKt.changedToUpIgnoreConsumed(r27) == false) goto L50;
        List r28 = r26.getChanges();
        int r29 = r28.size();
        int r117 = 0;
    L40:
        if (r117 >= r29) goto L45;
        Object r30 = r28.get(r117);
        if (((PointerInputChange) r30).getPressed() == true) goto L46;
        r117 = r117 + 1;
    L46:
        PointerInputChange r31 = (PointerInputChange) r30;
        if (r31 != null) goto L49;
        return r17;
    L49:
        r111.element = r31.getId-J3iCeTQ();
        r12 = r21;
        r14 = r25;
        r13 = r24;
        r9 = r111;
        goto L65
    L45:
        r30 = r17;
        goto L46
    L50:
        long r118 = r21.m754addPointerInputChangedBAh8RU(r27, r25);
        if ((SieveCacheKt.InvalidMapping & r118) == 9205357640488583168L) goto L57;
        r16.invoke(r27, Offset.box-impl(r118));
        if (r27.isConsumed() == false) goto L55;
        return r27;
    L55:
        r21.reset();
        r12 = r21;
        r14 = r25;
        r13 = r24;
        r9 = r111;
        goto L65
    L57:
        PointerEventPass r32 = PointerEventPass.Final;
        r24.L$0 = r16;
        r24.L$1 = r15;
        r24.L$2 = r111;
        r24.L$3 = r21;
        r24.L$4 = r27;
        r24.F$0 = r25;
        r24.label = 2;
        if (r15.awaitPointerEvent(r32, r24) == r4) goto L59;
        r11 = r16;
        r12 = r21;
        r14 = r25;
        r1 = r27;
        r13 = r24;
        r9 = r111;
        goto L62
    L30:
        r17 = r8;
        r115 = r17;
    L59:
        return r4;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r33 = r3.F$0;
        TouchSlopDetector r34 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r35 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r36 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Offset, Unit> r119 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        r25 = r33;
        r15 = r36;
        r24 = r3;
        r21 = r34;
        r16 = r119;
        r111 = r35;
        goto L24
    L16:
        ResultKt.throwOnFailure(r2);
        int r37 = PointerType.Companion.getTouch-T8wyACA();
        long r38 = Offset.Companion.getZero-F1C5BW0();
        if (m607access$isPointerUpDmW0f2w(r19.getCurrentEvent(), r20) == false) goto L19;
        return null;
    L19:
        float r39 = m626pointerSlopE8SPZFQ(r19.getViewConfiguration(), r37);
        Ref.LongRef r40 = new Ref.LongRef();
        r40.element = r20;
        TouchSlopDetector r41 = new TouchSlopDetector(null, r38, null);
        r16 = r22;
        r9 = r40;
        r13 = r3;
        r14 = r39;
        r12 = r41;
        r15 = r19;
    L7:
        r3 = new DragGestureDetectorKt$awaitTouchSlopOrCancellation$1(r23);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004a -> B:18:0x004d). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: drag-jO51t88, reason: not valid java name */
    public static final Object m623dragjO51t88(AwaitPointerEventScope r4, long r5, Function1<? super PointerInputChange, Unit> r7, Continuation<? super Boolean> r8) {
        if ((r8 instanceof DragGestureDetectorKt$drag$1) == false) goto L7;
        DragGestureDetectorKt$drag$1 r0 = (DragGestureDetectorKt$drag$1) r8;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        Function1<? super PointerInputChange, Unit> r6 = (Function1) r0.L$1;
        AwaitPointerEventScope r10 = (AwaitPointerEventScope) r0.L$0;
        ResultKt.throwOnFailure(r9);
        r7 = r6;
        r4 = r10;
    L18:
        PointerInputChange r11 = (PointerInputChange) r9;
        if (r11 != null) goto L23;
        return Boxing.boxBoolean(false);
    L23:
        if (PointerEventKt.changedToUpIgnoreConsumed(r11) == true) goto L25;
        r7.invoke(r11);
        r5 = r11.getId-J3iCeTQ();
    L15:
        r0.L$0 = r4;
        r0.L$1 = r7;
        r0.label = 1;
        r9 = m608awaitDragOrCancellationrnUCldI(r4, r5, r0);
        if (r9 != r1) goto L18;
        return r1;
    L25:
        return Boxing.boxBoolean(true);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r9);
    L7:
        r0 = new DragGestureDetectorKt$drag$1(r8);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0069 -> B:22:0x006e). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitDragOrCancellation-rnUCldI, reason: not valid java name */
    public static final Object m608awaitDragOrCancellationrnUCldI(AwaitPointerEventScope r17, long r18, Continuation<? super PointerInputChange> r20) {
        if ((r20 instanceof DragGestureDetectorKt$awaitDragOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitDragOrCancellation$1 r3 = (DragGestureDetectorKt$awaitDragOrCancellation$1) r20;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        if (r5 == 0) goto L14;
        if (r5 != 1) goto L13;
        Ref.LongRef r0 = (Ref.LongRef) r3.L$1;
        AwaitPointerEventScope r1 = (AwaitPointerEventScope) r3.L$0;
        ResultKt.throwOnFailure(r2);
        Ref.LongRef r6 = r0;
        AwaitPointerEventScope r7 = r1;
    L22:
        PointerEvent r8 = (PointerEvent) r2;
        List r9 = r8.getChanges();
        int r10 = r9.size();
        int r11 = 0;
        int r12 = 0;
    L23:
        if (r12 >= r10) goto L28;
        Object r13 = r9.get(r12);
        if (PointerId.equals-impl0(((PointerInputChange) r13).getId-J3iCeTQ(), r6.element) == true) goto L29;
        r12 = r12 + 1;
    L29:
        PointerInputChange r14 = (PointerInputChange) r13;
        if (r14 != null) goto L33;
        r14 = null;
    L47:
        if (r14 != null) goto L49;
    L51:
        return null;
    L49:
        if (r14.isConsumed() == true) goto L51;
        return r14;
    L33:
        if (PointerEventKt.changedToUpIgnoreConsumed(r14) == false) goto L46;
        List r15 = r8.getChanges();
        int r16 = r15.size();
    L35:
        if (r11 >= r16) goto L40;
        Object r19 = r15.get(r11);
        if (((PointerInputChange) r19).getPressed() == true) goto L41;
        r11 = r11 + 1;
    L41:
        PointerInputChange r21 = (PointerInputChange) r19;
        if (r21 == null) goto L47;
        r6.element = r21.getId-J3iCeTQ();
    L52:
        Ref.LongRef r22 = r6;
    L18:
        r3.L$0 = r7;
        r3.L$1 = r22;
        r3.label = 1;
        Object r23 = AwaitPointerEventScope.awaitPointerEvent$default(r7, null, r3, 1, null);
        if (r23 != r4) goto L21;
        return r4;
    L21:
        Ref.LongRef r110 = r22;
        r2 = r23;
        r6 = r110;
        goto L22
    L40:
        r19 = null;
        goto L41
    L46:
        if (PointerEventKt.positionChangedIgnoreConsumed(r14) == false) goto L52;
    L28:
        r13 = null;
        goto L29
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r2);
        if (m625isPointerUpDmW0f2w(r17.getCurrentEvent(), r18) == false) goto L17;
        return null;
    L17:
        r22 = new Ref.LongRef();
        r22.element = r18;
        r7 = r17;
    L7:
        r3 = new DragGestureDetectorKt$awaitDragOrCancellation$1(r20);
        goto L8
    }

    public static /* synthetic */ Object detectDragGestures$default(PointerInputScope r0, Function1 r1, Function0 r2, Function0 r3, Function2 r4, Continuation r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r1 = new DragGestureDetectorKt$$ExternalSyntheticLambda4();
    L6:
        if ((r6 & 2) == 0) goto L9;
        r2 = new DragGestureDetectorKt$$ExternalSyntheticLambda5();
    L9:
        if ((r6 & 4) == 0) goto L11;
        r3 = new DragGestureDetectorKt$$ExternalSyntheticLambda6();
    L11:
        Function0 r8 = r3;
        Function1 r9 = r1;
        return detectDragGestures(r0, r9, r2, r8, r4, r5);
    }

    private static final Unit detectDragGestures$lambda$1(Offset r0) {
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGestures$lambda$2() {
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGestures$lambda$3() {
        return Unit.INSTANCE;
    }

    public static final Object detectDragGestures(PointerInputScope r8, final Function1<? super Offset, Unit> r9, final Function0<Unit> r10, Function0<Unit> r11, Function2<? super PointerInputChange, ? super Offset, Unit> r12, Continuation<? super Unit> r13) {
        Object r14 = detectDragGestures(r8, null, new DragGestureDetectorKt$$ExternalSyntheticLambda12(r9), new DragGestureDetectorKt$$ExternalSyntheticLambda13(r10), r11, new DragGestureDetectorKt$$ExternalSyntheticLambda14(), r12, r13);
        if (r14 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r14;
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGestures$lambda$4(Function1 r0, PointerInputChange r1, PointerInputChange r2, Offset r3) {
        r0.invoke(Offset.box-impl(r2.getPosition-F1C5BW0()));
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGestures$lambda$5(Function0 r0, PointerInputChange r1) {
        r0.invoke();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object detectDragGestures$default(PointerInputScope r8, Orientation r9, Function3 r10, Function1 r11, Function0 r12, Function0 r13, Function2 r14, Continuation r15, int r16, Object r17) {
        if ((r16 & 2) == 0) goto L5;
        r10 = new DragGestureDetectorKt$$ExternalSyntheticLambda15();
    L5:
        Function3 r2 = r10;
        if ((r16 & 4) == 0) goto L8;
        r11 = new DragGestureDetectorKt$$ExternalSyntheticLambda16();
    L8:
        Function1 r3 = r11;
        if ((r16 & 8) == 0) goto L11;
        r12 = new DragGestureDetectorKt$$ExternalSyntheticLambda17();
    L11:
        Function0 r4 = r12;
        if ((r16 & 16) == 0) goto L15;
        r13 = new DragGestureDetectorKt$$ExternalSyntheticLambda18();
    L15:
        return detectDragGestures(r8, r9, r2, r3, r4, r13, r14, r15);
    }

    private static final Unit detectDragGestures$lambda$7(PointerInputChange r0, PointerInputChange r1, Offset r2) {
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGestures$lambda$8(PointerInputChange r0) {
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGestures$lambda$9() {
        return Unit.INSTANCE;
    }

    public static final Object detectDragGestures(PointerInputScope r9, Orientation r10, Function3<? super PointerInputChange, ? super PointerInputChange, ? super Offset, Unit> r11, Function1<? super PointerInputChange, Unit> r12, Function0<Unit> r13, Function0<Boolean> r14, Function2<? super PointerInputChange, ? super Offset, Unit> r15, Continuation<? super Unit> r16) {
        Object r17 = ForEachGestureKt.awaitEachGesture(r9, new AnonymousClass13(r14, new Ref.LongRef(), r10, r11, r15, r13, r12, null), r16);
        if (r17 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r17;
    L6:
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object detectDragGesturesAfterLongPress$default(PointerInputScope r0, Function1 r1, Function0 r2, Function0 r3, Function2 r4, Continuation r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r1 = new DragGestureDetectorKt$$ExternalSyntheticLambda1();
    L6:
        if ((r6 & 2) == 0) goto L9;
        r2 = new DragGestureDetectorKt$$ExternalSyntheticLambda2();
    L9:
        if ((r6 & 4) == 0) goto L11;
        r3 = new DragGestureDetectorKt$$ExternalSyntheticLambda3();
    L11:
        Function0 r8 = r3;
        Function1 r9 = r1;
        return detectDragGesturesAfterLongPress(r0, r9, r2, r8, r4, r5);
    }

    private static final Unit detectDragGesturesAfterLongPress$lambda$11(Offset r0) {
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesAfterLongPress$lambda$12() {
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesAfterLongPress$lambda$13() {
        return Unit.INSTANCE;
    }

    public static final Object detectDragGesturesAfterLongPress(PointerInputScope r6, Function1<? super Offset, Unit> r7, Function0<Unit> r8, Function0<Unit> r9, Function2<? super PointerInputChange, ? super Offset, Unit> r10, Continuation<? super Unit> r11) {
        Object r12 = ForEachGestureKt.awaitEachGesture(r6, new AnonymousClass5(r7, r8, r9, r10, null), r11);
        if (r12 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r12;
    L6:
        return Unit.INSTANCE;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0189 -> B:61:0x018f). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitVerticalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    public static final Object m620awaitVerticalTouchSlopOrCancellationjO51t88(AwaitPointerEventScope r21, long r22, Function2<? super PointerInputChange, ? super Float, Unit> r24, Continuation<? super PointerInputChange> r25) {
        if ((r25 instanceof DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 r3 = (DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1) r25;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        int r7 = 1;
        PointerEventPass r8 = null;
        if (r5 == 0) goto L16;
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L14;
        float r0 = r3.F$0;
        PointerInputChange r1 = (PointerInputChange) r3.L$4;
        TouchSlopDetector r6 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r9 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r10 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r11 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        TouchSlopDetector r12 = r6;
        PointerEventPass r17 = null;
        DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 r13 = r3;
        float r14 = r0;
        AwaitPointerEventScope r15 = r10;
    L62:
        if (r1.isConsumed() == false) goto L64;
        return r17;
    L64:
        Function2<? super PointerInputChange, ? super Float, Unit> r16 = r11;
        r8 = r17;
        r7 = 1;
        Ref.LongRef r18 = r9;
    L20:
        r13.L$0 = r16;
        r13.L$1 = r15;
        r13.L$2 = r18;
        r13.L$3 = r12;
        r13.L$4 = r8;
        r13.F$0 = r14;
        r13.label = r7;
        Object r19 = AwaitPointerEventScope.awaitPointerEvent$default(r15, r8, r13, r7, r8);
        if (r19 == r4) goto L59;
        float r20 = r14;
        TouchSlopDetector r23 = r12;
        r2 = r19;
        DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 r26 = r13;
        float r27 = r20;
    L24:
        PointerEvent r28 = (PointerEvent) r2;
        List r110 = r28.getChanges();
        int r111 = r110.size();
        int r112 = 0;
    L25:
        if (r112 >= r111) goto L30;
        Object r113 = r110.get(r112);
        r17 = r8;
        int r114 = r112;
        if (PointerId.equals-impl0(((PointerInputChange) r113).getId-J3iCeTQ(), r18.element) == true) goto L31;
        r112 = r114 + 1;
        r8 = r17;
    L31:
        PointerInputChange r29 = (PointerInputChange) r113;
        if (r29 != null) goto L35;
        return r17;
    L35:
        if (r29.isConsumed() == false) goto L38;
        return r17;
    L38:
        if (PointerEventKt.changedToUpIgnoreConsumed(r29) == false) goto L50;
        List r30 = r28.getChanges();
        int r31 = r30.size();
        int r115 = 0;
    L40:
        if (r115 >= r31) goto L45;
        Object r32 = r30.get(r115);
        if (((PointerInputChange) r32).getPressed() == true) goto L46;
        r115 = r115 + 1;
    L46:
        PointerInputChange r33 = (PointerInputChange) r32;
        if (r33 != null) goto L49;
        return r17;
    L49:
        r18.element = r33.getId-J3iCeTQ();
        r12 = r23;
        r14 = r27;
        r13 = r26;
        r8 = r17;
        r7 = 1;
        goto L20
    L45:
        r32 = r17;
        goto L46
    L50:
        long r116 = r23.m754addPointerInputChangedBAh8RU(r29, r27);
        if ((SieveCacheKt.InvalidMapping & r116) == 9205357640488583168L) goto L57;
        r16.invoke(r29, Boxing.boxFloat(Float.intBitsToFloat((int) (r116 & 4294967295L))));
        if (r29.isConsumed() == false) goto L55;
        return r29;
    L55:
        r23.reset();
        r12 = r23;
        r14 = r27;
        r13 = r26;
        r8 = r17;
        r7 = 1;
        goto L20
    L57:
        PointerEventPass r34 = PointerEventPass.Final;
        r26.L$0 = r16;
        r26.L$1 = r15;
        r26.L$2 = r18;
        r26.L$3 = r23;
        r26.L$4 = r29;
        r26.F$0 = r27;
        r26.label = 2;
        if (r15.awaitPointerEvent(r34, r26) == r4) goto L59;
        r12 = r23;
        r14 = r27;
        r13 = r26;
        r9 = r18;
        r11 = r16;
        r1 = r29;
        goto L62
    L30:
        r17 = r8;
        r113 = r17;
    L59:
        return r4;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r35 = r3.F$0;
        TouchSlopDetector r36 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r37 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r38 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r117 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        r18 = r37;
        r27 = r35;
        r15 = r38;
        r26 = r3;
        r23 = r36;
        r16 = r117;
        goto L24
    L16:
        ResultKt.throwOnFailure(r2);
        int r39 = PointerType.Companion.getTouch-T8wyACA();
        Orientation r40 = Orientation.Vertical;
        long r41 = Offset.Companion.getZero-F1C5BW0();
        if (m607access$isPointerUpDmW0f2w(r21.getCurrentEvent(), r22) == false) goto L19;
        return null;
    L19:
        float r42 = m626pointerSlopE8SPZFQ(r21.getViewConfiguration(), r39);
        r18 = new Ref.LongRef();
        r18.element = r22;
        TouchSlopDetector r43 = new TouchSlopDetector(r40, r41, null);
        r16 = r24;
        r13 = r3;
        r14 = r42;
        r12 = r43;
        r15 = r21;
    L7:
        r3 = new DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1(r25);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0183 -> B:61:0x0189). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitVerticalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    public static final Object m619awaitVerticalPointerSlopOrCancellationgDDlDlE(AwaitPointerEventScope r21, long r22, int r24, Function2<? super PointerInputChange, ? super Float, Unit> r25, Continuation<? super PointerInputChange> r26) {
        if ((r26 instanceof DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 r3 = (DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) r26;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        int r7 = 1;
        PointerEventPass r8 = null;
        if (r5 == 0) goto L16;
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L14;
        float r0 = r3.F$0;
        PointerInputChange r1 = (PointerInputChange) r3.L$4;
        TouchSlopDetector r6 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r9 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r10 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r11 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        TouchSlopDetector r12 = r6;
        PointerEventPass r17 = null;
        float r13 = r0;
        AwaitPointerEventScope r14 = r10;
    L62:
        if (r1.isConsumed() == false) goto L64;
        return r17;
    L64:
        Function2<? super PointerInputChange, ? super Float, Unit> r15 = r11;
        r8 = r17;
        r7 = 1;
        Ref.LongRef r16 = r9;
    L20:
        r3.L$0 = r15;
        r3.L$1 = r14;
        r3.L$2 = r16;
        r3.L$3 = r12;
        r3.L$4 = r8;
        r3.F$0 = r13;
        r3.label = r7;
        Object r18 = AwaitPointerEventScope.awaitPointerEvent$default(r14, r8, r3, r7, r8);
        if (r18 == r4) goto L59;
        DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 r20 = r3;
        TouchSlopDetector r19 = r12;
        r2 = r18;
        float r23 = r13;
        DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 r27 = r20;
    L24:
        PointerEvent r28 = (PointerEvent) r2;
        List r110 = r28.getChanges();
        int r111 = r110.size();
        int r112 = 0;
    L25:
        if (r112 >= r111) goto L30;
        Object r113 = r110.get(r112);
        r17 = r8;
        int r114 = r112;
        if (PointerId.equals-impl0(((PointerInputChange) r113).getId-J3iCeTQ(), r16.element) == true) goto L31;
        r112 = r114 + 1;
        r8 = r17;
    L31:
        PointerInputChange r29 = (PointerInputChange) r113;
        if (r29 != null) goto L35;
        return r17;
    L35:
        if (r29.isConsumed() == false) goto L38;
        return r17;
    L38:
        if (PointerEventKt.changedToUpIgnoreConsumed(r29) == false) goto L50;
        List r30 = r28.getChanges();
        int r31 = r30.size();
        int r115 = 0;
    L40:
        if (r115 >= r31) goto L45;
        Object r32 = r30.get(r115);
        if (((PointerInputChange) r32).getPressed() == true) goto L46;
        r115 = r115 + 1;
    L46:
        PointerInputChange r33 = (PointerInputChange) r32;
        if (r33 != null) goto L49;
        return r17;
    L49:
        r16.element = r33.getId-J3iCeTQ();
        r12 = r19;
        r3 = r27;
        r13 = r23;
        r8 = r17;
        r7 = 1;
        goto L20
    L45:
        r32 = r17;
        goto L46
    L50:
        long r116 = r19.m754addPointerInputChangedBAh8RU(r29, r23);
        if ((SieveCacheKt.InvalidMapping & r116) == 9205357640488583168L) goto L57;
        r15.invoke(r29, Boxing.boxFloat(Float.intBitsToFloat((int) (r116 & 4294967295L))));
        if (r29.isConsumed() == false) goto L55;
        return r29;
    L55:
        r19.reset();
        r12 = r19;
        r3 = r27;
        r13 = r23;
        r8 = r17;
        r7 = 1;
        goto L20
    L57:
        PointerEventPass r34 = PointerEventPass.Final;
        r27.L$0 = r15;
        r27.L$1 = r14;
        r27.L$2 = r16;
        r27.L$3 = r19;
        r27.L$4 = r29;
        r27.F$0 = r23;
        r27.label = 2;
        if (r14.awaitPointerEvent(r34, r27) == r4) goto L59;
        r12 = r19;
        r3 = r27;
        r13 = r23;
        r9 = r16;
        r11 = r15;
        r1 = r29;
        goto L62
    L30:
        r17 = r8;
        r113 = r17;
    L59:
        return r4;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r35 = r3.F$0;
        TouchSlopDetector r36 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r37 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r38 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r117 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        r23 = r35;
        r14 = r38;
        r16 = r37;
        r27 = r3;
        r19 = r36;
        r15 = r117;
        goto L24
    L16:
        ResultKt.throwOnFailure(r2);
        Orientation r39 = Orientation.Vertical;
        long r40 = Offset.Companion.getZero-F1C5BW0();
        if (m607access$isPointerUpDmW0f2w(r21.getCurrentEvent(), r22) == false) goto L19;
        return null;
    L19:
        r13 = m626pointerSlopE8SPZFQ(r21.getViewConfiguration(), r24);
        r16 = new Ref.LongRef();
        r16.element = r22;
        r15 = r25;
        r12 = new TouchSlopDetector(r39, r40, null);
        r14 = r21;
    L7:
        r3 = new DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1(r26);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0085 -> B:23:0x008b). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: verticalDrag-jO51t88, reason: not valid java name */
    public static final Object m627verticalDragjO51t88(AwaitPointerEventScope r17, long r18, Function1<? super PointerInputChange, Unit> r20, Continuation<? super Boolean> r21) {
        if ((r21 instanceof DragGestureDetectorKt$verticalDrag$1) == false) goto L7;
        DragGestureDetectorKt$verticalDrag$1 r1 = (DragGestureDetectorKt$verticalDrag$1) r21;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        Object r0 = r1.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r1.label;
        int r5 = 1;
        PointerInputChange r6 = null;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref.LongRef r4 = (Ref.LongRef) r1.L$4;
        AwaitPointerEventScope r7 = (AwaitPointerEventScope) r1.L$3;
        Orientation r8 = (Orientation) r1.L$2;
        AwaitPointerEventScope r9 = (AwaitPointerEventScope) r1.L$1;
        Function1<? super PointerInputChange, Unit> r10 = (Function1) r1.L$0;
        ResultKt.throwOnFailure(r0);
        DragGestureDetectorKt$verticalDrag$1 r11 = r1;
        Function1<? super PointerInputChange, Unit> r12 = r10;
    L23:
        PointerEvent r13 = (PointerEvent) r0;
        List r14 = r13.getChanges();
        int r15 = r14.size();
        int r16 = 0;
    L24:
        if (r16 >= r15) goto L29;
        Object r19 = r14.get(r16);
        AwaitPointerEventScope r110 = r7;
        if (PointerId.equals-impl0(((PointerInputChange) r19).getId-J3iCeTQ(), r4.element) == true) goto L30;
        r16 = r16 + 1;
        r7 = r110;
    L30:
        PointerInputChange r111 = (PointerInputChange) r19;
        if (r111 != null) goto L34;
        r111 = null;
    L59:
        if (r111 != null) goto L62;
    L60:
        r6 = null;
    L67:
        if (r6 == null) goto L69;
        boolean r22 = true;
    L71:
        return Boxing.boxBoolean(r22);
    L69:
        r22 = false;
        goto L71
    L62:
        if (r111.isConsumed() == true) goto L60;
        if (PointerEventKt.changedToUpIgnoreConsumed(r111) == false) goto L72;
        r6 = r111;
        goto L67
    L72:
        r12.invoke(r111);
        Orientation r23 = r8;
        long r24 = r111.getId-J3iCeTQ();
        AwaitPointerEventScope r25 = r9;
        DragGestureDetectorKt$verticalDrag$1 r26 = r11;
        r5 = 1;
        r6 = null;
    L18:
        Ref.LongRef r112 = new Ref.LongRef();
        r112.element = r24;
        r7 = r25;
        r8 = r23;
        r4 = r112;
    L19:
        r26.L$0 = r12;
        r26.L$1 = r25;
        r26.L$2 = r8;
        r26.L$3 = r7;
        r26.L$4 = r4;
        r26.label = r5;
        Object r113 = AwaitPointerEventScope.awaitPointerEvent$default(r7, r6, r26, r5, r6);
        if (r113 != r2) goto L22;
        return r2;
    L22:
        DragGestureDetectorKt$verticalDrag$1 r114 = r26;
        r9 = r25;
        r0 = r113;
        r11 = r114;
        goto L23
    L34:
        if (PointerEventKt.changedToUpIgnoreConsumed(r111) == false) goto L46;
        List r27 = r13.getChanges();
        int r28 = r27.size();
        int r29 = 0;
    L36:
        if (r29 >= r28) goto L41;
        Object r30 = r27.get(r29);
        if (((PointerInputChange) r30).getPressed() == true) goto L42;
        r29 = r29 + 1;
    L42:
        PointerInputChange r31 = (PointerInputChange) r30;
        if (r31 == null) goto L59;
        r4.element = r31.getId-J3iCeTQ();
    L73:
        r7 = r110;
        r25 = r9;
        r26 = r11;
        r5 = 1;
        r6 = null;
        goto L19
    L41:
        r30 = null;
        goto L42
    L46:
        long r32 = PointerEventKt.positionChangeIgnoreConsumed(r111);
        if (r8 != null) goto L50;
        float r33 = Offset.getDistance-impl(r32);
    L55:
        if (r33 != 0.0f) goto L57;
        boolean r34 = true;
    L58:
        if (r34 == true) goto L73;
    L57:
        r34 = false;
        goto L58
    L50:
        if (r8 != Orientation.Vertical) goto L52;
        long r35 = r32 & 4294967295L;
    L53:
        r33 = Float.intBitsToFloat((int) r35);
        goto L55
    L52:
        r35 = r32 >> 32;
        goto L53
    L29:
        r110 = r7;
        r19 = null;
        goto L30
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r0);
        Orientation r36 = Orientation.Vertical;
        r24 = r18;
        if (m607access$isPointerUpDmW0f2w(r17.getCurrentEvent(), r24) == true) goto L67;
        r23 = r36;
        r26 = r1;
        r25 = r17;
        r12 = r20;
    L7:
        r1 = new DragGestureDetectorKt$verticalDrag$1(r21);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0069 -> B:22:0x006e). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitVerticalDragOrCancellation-rnUCldI, reason: not valid java name */
    public static final Object m618awaitVerticalDragOrCancellationrnUCldI(AwaitPointerEventScope r17, long r18, Continuation<? super PointerInputChange> r20) {
        if ((r20 instanceof DragGestureDetectorKt$awaitVerticalDragOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitVerticalDragOrCancellation$1 r3 = (DragGestureDetectorKt$awaitVerticalDragOrCancellation$1) r20;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        if (r5 == 0) goto L14;
        if (r5 != 1) goto L13;
        Ref.LongRef r0 = (Ref.LongRef) r3.L$1;
        AwaitPointerEventScope r1 = (AwaitPointerEventScope) r3.L$0;
        ResultKt.throwOnFailure(r2);
        Ref.LongRef r6 = r0;
        AwaitPointerEventScope r7 = r1;
    L22:
        PointerEvent r8 = (PointerEvent) r2;
        List r9 = r8.getChanges();
        int r10 = r9.size();
        int r11 = 0;
        int r12 = 0;
    L23:
        if (r12 >= r10) goto L28;
        Object r13 = r9.get(r12);
        if (PointerId.equals-impl0(((PointerInputChange) r13).getId-J3iCeTQ(), r6.element) == true) goto L29;
        r12 = r12 + 1;
    L29:
        PointerInputChange r14 = (PointerInputChange) r13;
        if (r14 != null) goto L33;
        r14 = null;
    L49:
        if (r14 != null) goto L51;
    L53:
        return null;
    L51:
        if (r14.isConsumed() == true) goto L53;
        return r14;
    L33:
        if (PointerEventKt.changedToUpIgnoreConsumed(r14) == false) goto L46;
        List r15 = r8.getChanges();
        int r16 = r15.size();
    L35:
        if (r11 >= r16) goto L40;
        Object r19 = r15.get(r11);
        if (((PointerInputChange) r19).getPressed() == true) goto L41;
        r11 = r11 + 1;
    L41:
        PointerInputChange r21 = (PointerInputChange) r19;
        if (r21 == null) goto L49;
        r6.element = r21.getId-J3iCeTQ();
    L54:
        Ref.LongRef r22 = r6;
    L18:
        r3.L$0 = r7;
        r3.L$1 = r22;
        r3.label = 1;
        Object r23 = AwaitPointerEventScope.awaitPointerEvent$default(r7, null, r3, 1, null);
        if (r23 != r4) goto L21;
        return r4;
    L21:
        Ref.LongRef r110 = r22;
        r2 = r23;
        r6 = r110;
        goto L22
    L40:
        r19 = null;
        goto L41
    L46:
        if (Float.intBitsToFloat((int) (PointerEventKt.positionChangeIgnoreConsumed(r14) & 4294967295L)) != 0.0f) goto L48;
        r11 = 1;
    L48:
        if (r11 != 0) goto L54;
    L28:
        r13 = null;
        goto L29
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r2);
        if (m625isPointerUpDmW0f2w(r17.getCurrentEvent(), r18) == false) goto L17;
        return null;
    L17:
        r22 = new Ref.LongRef();
        r22.element = r18;
        r7 = r17;
    L7:
        r3 = new DragGestureDetectorKt$awaitVerticalDragOrCancellation$1(r20);
        goto L8
    }

    public static /* synthetic */ Object detectVerticalDragGestures$default(PointerInputScope r0, Function1 r1, Function0 r2, Function0 r3, Function2 r4, Continuation r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r1 = new DragGestureDetectorKt$$ExternalSyntheticLambda7();
    L6:
        if ((r6 & 2) == 0) goto L9;
        r2 = new DragGestureDetectorKt$$ExternalSyntheticLambda8();
    L9:
        if ((r6 & 4) == 0) goto L11;
        r3 = new DragGestureDetectorKt$$ExternalSyntheticLambda9();
    L11:
        Function0 r8 = r3;
        Function1 r9 = r1;
        return detectVerticalDragGestures(r0, r9, r2, r8, r4, r5);
    }

    private static final Unit detectVerticalDragGestures$lambda$18(Offset r0) {
        return Unit.INSTANCE;
    }

    private static final Unit detectVerticalDragGestures$lambda$19() {
        return Unit.INSTANCE;
    }

    private static final Unit detectVerticalDragGestures$lambda$20() {
        return Unit.INSTANCE;
    }

    public static final Object detectVerticalDragGestures(PointerInputScope r6, Function1<? super Offset, Unit> r7, Function0<Unit> r8, Function0<Unit> r9, Function2<? super PointerInputChange, ? super Float, Unit> r10, Continuation<? super Unit> r11) {
        Object r12 = ForEachGestureKt.awaitEachGesture(r6, new C01135(r7, r10, r8, r9, null), r11);
        if (r12 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r12;
    L6:
        return Unit.INSTANCE;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0186 -> B:61:0x018c). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitHorizontalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    public static final Object m612awaitHorizontalTouchSlopOrCancellationjO51t88(AwaitPointerEventScope r21, long r22, Function2<? super PointerInputChange, ? super Float, Unit> r24, Continuation<? super PointerInputChange> r25) {
        if ((r25 instanceof DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 r3 = (DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) r25;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        int r7 = 1;
        PointerEventPass r8 = null;
        if (r5 == 0) goto L16;
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L14;
        float r0 = r3.F$0;
        PointerInputChange r1 = (PointerInputChange) r3.L$4;
        TouchSlopDetector r6 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r9 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r10 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r11 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        TouchSlopDetector r12 = r6;
        PointerEventPass r17 = null;
        DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 r13 = r3;
        float r14 = r0;
        AwaitPointerEventScope r15 = r10;
    L62:
        if (r1.isConsumed() == false) goto L64;
        return r17;
    L64:
        Function2<? super PointerInputChange, ? super Float, Unit> r16 = r11;
        r8 = r17;
        r7 = 1;
        Ref.LongRef r18 = r9;
    L20:
        r13.L$0 = r16;
        r13.L$1 = r15;
        r13.L$2 = r18;
        r13.L$3 = r12;
        r13.L$4 = r8;
        r13.F$0 = r14;
        r13.label = r7;
        Object r19 = AwaitPointerEventScope.awaitPointerEvent$default(r15, r8, r13, r7, r8);
        if (r19 == r4) goto L59;
        float r20 = r14;
        TouchSlopDetector r23 = r12;
        r2 = r19;
        DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 r26 = r13;
        float r27 = r20;
    L24:
        PointerEvent r28 = (PointerEvent) r2;
        List r110 = r28.getChanges();
        int r111 = r110.size();
        int r112 = 0;
    L25:
        if (r112 >= r111) goto L30;
        Object r113 = r110.get(r112);
        r17 = r8;
        int r114 = r112;
        if (PointerId.equals-impl0(((PointerInputChange) r113).getId-J3iCeTQ(), r18.element) == true) goto L31;
        r112 = r114 + 1;
        r8 = r17;
    L31:
        PointerInputChange r29 = (PointerInputChange) r113;
        if (r29 != null) goto L35;
        return r17;
    L35:
        if (r29.isConsumed() == false) goto L38;
        return r17;
    L38:
        if (PointerEventKt.changedToUpIgnoreConsumed(r29) == false) goto L50;
        List r30 = r28.getChanges();
        int r31 = r30.size();
        int r115 = 0;
    L40:
        if (r115 >= r31) goto L45;
        Object r32 = r30.get(r115);
        if (((PointerInputChange) r32).getPressed() == true) goto L46;
        r115 = r115 + 1;
    L46:
        PointerInputChange r33 = (PointerInputChange) r32;
        if (r33 != null) goto L49;
        return r17;
    L49:
        r18.element = r33.getId-J3iCeTQ();
        r12 = r23;
        r14 = r27;
        r13 = r26;
        r8 = r17;
        r7 = 1;
        goto L20
    L45:
        r32 = r17;
        goto L46
    L50:
        long r116 = r23.m754addPointerInputChangedBAh8RU(r29, r27);
        if ((SieveCacheKt.InvalidMapping & r116) == 9205357640488583168L) goto L57;
        r16.invoke(r29, Boxing.boxFloat(Float.intBitsToFloat((int) (r116 >> 32))));
        if (r29.isConsumed() == false) goto L55;
        return r29;
    L55:
        r23.reset();
        r12 = r23;
        r14 = r27;
        r13 = r26;
        r8 = r17;
        r7 = 1;
        goto L20
    L57:
        PointerEventPass r34 = PointerEventPass.Final;
        r26.L$0 = r16;
        r26.L$1 = r15;
        r26.L$2 = r18;
        r26.L$3 = r23;
        r26.L$4 = r29;
        r26.F$0 = r27;
        r26.label = 2;
        if (r15.awaitPointerEvent(r34, r26) == r4) goto L59;
        r12 = r23;
        r14 = r27;
        r13 = r26;
        r9 = r18;
        r11 = r16;
        r1 = r29;
        goto L62
    L30:
        r17 = r8;
        r113 = r17;
    L59:
        return r4;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r35 = r3.F$0;
        TouchSlopDetector r36 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r37 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r38 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r117 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        r18 = r37;
        r27 = r35;
        r15 = r38;
        r26 = r3;
        r23 = r36;
        r16 = r117;
        goto L24
    L16:
        ResultKt.throwOnFailure(r2);
        int r39 = PointerType.Companion.getTouch-T8wyACA();
        Orientation r40 = Orientation.Horizontal;
        long r41 = Offset.Companion.getZero-F1C5BW0();
        if (m607access$isPointerUpDmW0f2w(r21.getCurrentEvent(), r22) == false) goto L19;
        return null;
    L19:
        float r42 = m626pointerSlopE8SPZFQ(r21.getViewConfiguration(), r39);
        r18 = new Ref.LongRef();
        r18.element = r22;
        TouchSlopDetector r43 = new TouchSlopDetector(r40, r41, null);
        r16 = r24;
        r13 = r3;
        r14 = r42;
        r12 = r43;
        r15 = r21;
    L7:
        r3 = new DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1(r25);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0180 -> B:61:0x0186). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    public static final Object m611awaitHorizontalPointerSlopOrCancellationgDDlDlE(AwaitPointerEventScope r21, long r22, int r24, Function2<? super PointerInputChange, ? super Float, Unit> r25, Continuation<? super PointerInputChange> r26) {
        if ((r26 instanceof DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = (DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) r26;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        int r7 = 1;
        PointerEventPass r8 = null;
        if (r5 == 0) goto L16;
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L14;
        float r0 = r3.F$0;
        PointerInputChange r1 = (PointerInputChange) r3.L$4;
        TouchSlopDetector r6 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r9 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r10 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r11 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        TouchSlopDetector r12 = r6;
        PointerEventPass r17 = null;
        float r13 = r0;
        AwaitPointerEventScope r14 = r10;
    L62:
        if (r1.isConsumed() == false) goto L64;
        return r17;
    L64:
        Function2<? super PointerInputChange, ? super Float, Unit> r15 = r11;
        r8 = r17;
        r7 = 1;
        Ref.LongRef r16 = r9;
    L20:
        r3.L$0 = r15;
        r3.L$1 = r14;
        r3.L$2 = r16;
        r3.L$3 = r12;
        r3.L$4 = r8;
        r3.F$0 = r13;
        r3.label = r7;
        Object r18 = AwaitPointerEventScope.awaitPointerEvent$default(r14, r8, r3, r7, r8);
        if (r18 == r4) goto L59;
        DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 r20 = r3;
        TouchSlopDetector r19 = r12;
        r2 = r18;
        float r23 = r13;
        DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 r27 = r20;
    L24:
        PointerEvent r28 = (PointerEvent) r2;
        List r110 = r28.getChanges();
        int r111 = r110.size();
        int r112 = 0;
    L25:
        if (r112 >= r111) goto L30;
        Object r113 = r110.get(r112);
        r17 = r8;
        int r114 = r112;
        if (PointerId.equals-impl0(((PointerInputChange) r113).getId-J3iCeTQ(), r16.element) == true) goto L31;
        r112 = r114 + 1;
        r8 = r17;
    L31:
        PointerInputChange r29 = (PointerInputChange) r113;
        if (r29 != null) goto L35;
        return r17;
    L35:
        if (r29.isConsumed() == false) goto L38;
        return r17;
    L38:
        if (PointerEventKt.changedToUpIgnoreConsumed(r29) == false) goto L50;
        List r30 = r28.getChanges();
        int r31 = r30.size();
        int r115 = 0;
    L40:
        if (r115 >= r31) goto L45;
        Object r32 = r30.get(r115);
        if (((PointerInputChange) r32).getPressed() == true) goto L46;
        r115 = r115 + 1;
    L46:
        PointerInputChange r33 = (PointerInputChange) r32;
        if (r33 != null) goto L49;
        return r17;
    L49:
        r16.element = r33.getId-J3iCeTQ();
        r12 = r19;
        r3 = r27;
        r13 = r23;
        r8 = r17;
        r7 = 1;
        goto L20
    L45:
        r32 = r17;
        goto L46
    L50:
        long r116 = r19.m754addPointerInputChangedBAh8RU(r29, r23);
        if ((SieveCacheKt.InvalidMapping & r116) == 9205357640488583168L) goto L57;
        r15.invoke(r29, Boxing.boxFloat(Float.intBitsToFloat((int) (r116 >> 32))));
        if (r29.isConsumed() == false) goto L55;
        return r29;
    L55:
        r19.reset();
        r12 = r19;
        r3 = r27;
        r13 = r23;
        r8 = r17;
        r7 = 1;
        goto L20
    L57:
        PointerEventPass r34 = PointerEventPass.Final;
        r27.L$0 = r15;
        r27.L$1 = r14;
        r27.L$2 = r16;
        r27.L$3 = r19;
        r27.L$4 = r29;
        r27.F$0 = r23;
        r27.label = 2;
        if (r14.awaitPointerEvent(r34, r27) == r4) goto L59;
        r12 = r19;
        r3 = r27;
        r13 = r23;
        r9 = r16;
        r11 = r15;
        r1 = r29;
        goto L62
    L30:
        r17 = r8;
        r113 = r17;
    L59:
        return r4;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r35 = r3.F$0;
        TouchSlopDetector r36 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r37 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r38 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r117 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        r23 = r35;
        r14 = r38;
        r16 = r37;
        r27 = r3;
        r19 = r36;
        r15 = r117;
        goto L24
    L16:
        ResultKt.throwOnFailure(r2);
        Orientation r39 = Orientation.Horizontal;
        long r40 = Offset.Companion.getZero-F1C5BW0();
        if (m607access$isPointerUpDmW0f2w(r21.getCurrentEvent(), r22) == false) goto L19;
        return null;
    L19:
        r13 = m626pointerSlopE8SPZFQ(r21.getViewConfiguration(), r24);
        r16 = new Ref.LongRef();
        r16.element = r22;
        r15 = r25;
        r12 = new TouchSlopDetector(r39, r40, null);
        r14 = r21;
    L7:
        r3 = new DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1(r26);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0085 -> B:23:0x008b). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: horizontalDrag-jO51t88, reason: not valid java name */
    public static final Object m624horizontalDragjO51t88(AwaitPointerEventScope r17, long r18, Function1<? super PointerInputChange, Unit> r20, Continuation<? super Boolean> r21) {
        if ((r21 instanceof DragGestureDetectorKt$horizontalDrag$1) == false) goto L7;
        DragGestureDetectorKt$horizontalDrag$1 r1 = (DragGestureDetectorKt$horizontalDrag$1) r21;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        Object r0 = r1.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r1.label;
        int r5 = 1;
        PointerInputChange r6 = null;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref.LongRef r4 = (Ref.LongRef) r1.L$4;
        AwaitPointerEventScope r7 = (AwaitPointerEventScope) r1.L$3;
        Orientation r8 = (Orientation) r1.L$2;
        AwaitPointerEventScope r9 = (AwaitPointerEventScope) r1.L$1;
        Function1<? super PointerInputChange, Unit> r10 = (Function1) r1.L$0;
        ResultKt.throwOnFailure(r0);
        DragGestureDetectorKt$horizontalDrag$1 r11 = r1;
        Function1<? super PointerInputChange, Unit> r12 = r10;
    L23:
        PointerEvent r13 = (PointerEvent) r0;
        List r14 = r13.getChanges();
        int r15 = r14.size();
        int r16 = 0;
    L24:
        if (r16 >= r15) goto L29;
        Object r19 = r14.get(r16);
        AwaitPointerEventScope r110 = r7;
        if (PointerId.equals-impl0(((PointerInputChange) r19).getId-J3iCeTQ(), r4.element) == true) goto L30;
        r16 = r16 + 1;
        r7 = r110;
    L30:
        PointerInputChange r111 = (PointerInputChange) r19;
        if (r111 != null) goto L34;
        r111 = null;
    L59:
        if (r111 != null) goto L62;
    L60:
        r6 = null;
    L67:
        if (r6 == null) goto L69;
        boolean r22 = true;
    L71:
        return Boxing.boxBoolean(r22);
    L69:
        r22 = false;
        goto L71
    L62:
        if (r111.isConsumed() == true) goto L60;
        if (PointerEventKt.changedToUpIgnoreConsumed(r111) == false) goto L72;
        r6 = r111;
        goto L67
    L72:
        r12.invoke(r111);
        Orientation r23 = r8;
        long r24 = r111.getId-J3iCeTQ();
        AwaitPointerEventScope r25 = r9;
        DragGestureDetectorKt$horizontalDrag$1 r26 = r11;
        r5 = 1;
        r6 = null;
    L18:
        Ref.LongRef r112 = new Ref.LongRef();
        r112.element = r24;
        r7 = r25;
        r8 = r23;
        r4 = r112;
    L19:
        r26.L$0 = r12;
        r26.L$1 = r25;
        r26.L$2 = r8;
        r26.L$3 = r7;
        r26.L$4 = r4;
        r26.label = r5;
        Object r113 = AwaitPointerEventScope.awaitPointerEvent$default(r7, r6, r26, r5, r6);
        if (r113 != r2) goto L22;
        return r2;
    L22:
        DragGestureDetectorKt$horizontalDrag$1 r114 = r26;
        r9 = r25;
        r0 = r113;
        r11 = r114;
        goto L23
    L34:
        if (PointerEventKt.changedToUpIgnoreConsumed(r111) == false) goto L46;
        List r27 = r13.getChanges();
        int r28 = r27.size();
        int r29 = 0;
    L36:
        if (r29 >= r28) goto L41;
        Object r30 = r27.get(r29);
        if (((PointerInputChange) r30).getPressed() == true) goto L42;
        r29 = r29 + 1;
    L42:
        PointerInputChange r31 = (PointerInputChange) r30;
        if (r31 == null) goto L59;
        r4.element = r31.getId-J3iCeTQ();
    L73:
        r7 = r110;
        r25 = r9;
        r26 = r11;
        r5 = 1;
        r6 = null;
        goto L19
    L41:
        r30 = null;
        goto L42
    L46:
        long r32 = PointerEventKt.positionChangeIgnoreConsumed(r111);
        if (r8 != null) goto L50;
        float r33 = Offset.getDistance-impl(r32);
    L55:
        if (r33 != 0.0f) goto L57;
        boolean r34 = true;
    L58:
        if (r34 == true) goto L73;
    L57:
        r34 = false;
        goto L58
    L50:
        if (r8 != Orientation.Vertical) goto L52;
        long r35 = r32 & 4294967295L;
    L53:
        r33 = Float.intBitsToFloat((int) r35);
        goto L55
    L52:
        r35 = r32 >> 32;
        goto L53
    L29:
        r110 = r7;
        r19 = null;
        goto L30
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r0);
        Orientation r36 = Orientation.Horizontal;
        r24 = r18;
        if (m607access$isPointerUpDmW0f2w(r17.getCurrentEvent(), r24) == true) goto L67;
        r23 = r36;
        r26 = r1;
        r25 = r17;
        r12 = r20;
    L7:
        r1 = new DragGestureDetectorKt$horizontalDrag$1(r21);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0069 -> B:22:0x006e). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitHorizontalDragOrCancellation-rnUCldI, reason: not valid java name */
    public static final Object m610awaitHorizontalDragOrCancellationrnUCldI(AwaitPointerEventScope r17, long r18, Continuation<? super PointerInputChange> r20) {
        if ((r20 instanceof DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 r3 = (DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1) r20;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        if (r5 == 0) goto L14;
        if (r5 != 1) goto L13;
        Ref.LongRef r0 = (Ref.LongRef) r3.L$1;
        AwaitPointerEventScope r1 = (AwaitPointerEventScope) r3.L$0;
        ResultKt.throwOnFailure(r2);
        Ref.LongRef r6 = r0;
        AwaitPointerEventScope r7 = r1;
    L22:
        PointerEvent r8 = (PointerEvent) r2;
        List r9 = r8.getChanges();
        int r10 = r9.size();
        int r11 = 0;
        int r12 = 0;
    L23:
        if (r12 >= r10) goto L28;
        Object r13 = r9.get(r12);
        if (PointerId.equals-impl0(((PointerInputChange) r13).getId-J3iCeTQ(), r6.element) == true) goto L29;
        r12 = r12 + 1;
    L29:
        PointerInputChange r14 = (PointerInputChange) r13;
        if (r14 != null) goto L33;
        r14 = null;
    L49:
        if (r14 != null) goto L51;
    L53:
        return null;
    L51:
        if (r14.isConsumed() == true) goto L53;
        return r14;
    L33:
        if (PointerEventKt.changedToUpIgnoreConsumed(r14) == false) goto L46;
        List r15 = r8.getChanges();
        int r16 = r15.size();
    L35:
        if (r11 >= r16) goto L40;
        Object r19 = r15.get(r11);
        if (((PointerInputChange) r19).getPressed() == true) goto L41;
        r11 = r11 + 1;
    L41:
        PointerInputChange r21 = (PointerInputChange) r19;
        if (r21 == null) goto L49;
        r6.element = r21.getId-J3iCeTQ();
    L54:
        Ref.LongRef r22 = r6;
    L18:
        r3.L$0 = r7;
        r3.L$1 = r22;
        r3.label = 1;
        Object r23 = AwaitPointerEventScope.awaitPointerEvent$default(r7, null, r3, 1, null);
        if (r23 != r4) goto L21;
        return r4;
    L21:
        Ref.LongRef r110 = r22;
        r2 = r23;
        r6 = r110;
        goto L22
    L40:
        r19 = null;
        goto L41
    L46:
        if (Float.intBitsToFloat((int) (PointerEventKt.positionChangeIgnoreConsumed(r14) >> 32)) != 0.0f) goto L48;
        r11 = 1;
    L48:
        if (r11 != 0) goto L54;
    L28:
        r13 = null;
        goto L29
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r2);
        if (m625isPointerUpDmW0f2w(r17.getCurrentEvent(), r18) == false) goto L17;
        return null;
    L17:
        r22 = new Ref.LongRef();
        r22.element = r18;
        r7 = r17;
    L7:
        r3 = new DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1(r20);
        goto L8
    }

    public static /* synthetic */ Object detectHorizontalDragGestures$default(PointerInputScope r0, Function1 r1, Function0 r2, Function0 r3, Function2 r4, Continuation r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r1 = new DragGestureDetectorKt$$ExternalSyntheticLambda0();
    L6:
        if ((r6 & 2) == 0) goto L9;
        r2 = new DragGestureDetectorKt$$ExternalSyntheticLambda10();
    L9:
        if ((r6 & 4) == 0) goto L11;
        r3 = new DragGestureDetectorKt$$ExternalSyntheticLambda11();
    L11:
        Function0 r8 = r3;
        Function1 r9 = r1;
        return detectHorizontalDragGestures(r0, r9, r2, r8, r4, r5);
    }

    private static final Unit detectHorizontalDragGestures$lambda$25(Offset r0) {
        return Unit.INSTANCE;
    }

    private static final Unit detectHorizontalDragGestures$lambda$26() {
        return Unit.INSTANCE;
    }

    private static final Unit detectHorizontalDragGestures$lambda$27() {
        return Unit.INSTANCE;
    }

    public static final Object detectHorizontalDragGestures(PointerInputScope r6, Function1<? super Offset, Unit> r7, Function0<Unit> r8, Function0<Unit> r9, Function2<? super PointerInputChange, ? super Float, Unit> r10, Continuation<? super Unit> r11) {
        Object r12 = ForEachGestureKt.awaitEachGesture(r6, new C01125(r7, r10, r8, r9, null), r11);
        if (r12 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r12;
    L6:
        return Unit.INSTANCE;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008f -> B:23:0x0095). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: drag-VnAYq1g, reason: not valid java name */
    public static final Object m621dragVnAYq1g(AwaitPointerEventScope r19, long r20, Function1<? super PointerInputChange, Unit> r22, Orientation r23, Function1<? super PointerInputChange, Boolean> r24, Continuation<? super PointerInputChange> r25) {
        if ((r25 instanceof DragGestureDetectorKt$drag$2) == false) goto L7;
        DragGestureDetectorKt$drag$2 r1 = (DragGestureDetectorKt$drag$2) r25;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        Object r0 = r1.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r1.label;
        int r4 = 1;
        PointerInputChange r5 = null;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref.LongRef r6 = (Ref.LongRef) r1.L$5;
        AwaitPointerEventScope r7 = (AwaitPointerEventScope) r1.L$4;
        Function1<? super PointerInputChange, Boolean> r8 = (Function1) r1.L$3;
        Orientation r9 = (Orientation) r1.L$2;
        Function1<? super PointerInputChange, Unit> r10 = (Function1) r1.L$1;
        AwaitPointerEventScope r11 = (AwaitPointerEventScope) r1.L$0;
        ResultKt.throwOnFailure(r0);
        DragGestureDetectorKt$drag$2 r12 = r1;
        Function1<? super PointerInputChange, Unit> r13 = r10;
        Ref.LongRef r14 = r6;
        Orientation r15 = r9;
        Function1<? super PointerInputChange, Boolean> r16 = r8;
    L23:
        PointerEvent r17 = (PointerEvent) r0;
        List r18 = r17.getChanges();
        int r110 = r18.size();
        int r111 = 0;
    L24:
        if (r111 >= r110) goto L29;
        Object r112 = r18.get(r111);
        PointerInputChange r113 = r5;
        int r114 = r111;
        if (PointerId.equals-impl0(((PointerInputChange) r112).getId-J3iCeTQ(), r14.element) == true) goto L30;
        r111 = r114 + 1;
        r5 = r113;
    L30:
        PointerInputChange r115 = (PointerInputChange) r112;
        if (r115 != null) goto L34;
        r115 = r113;
    L58:
        if (r115 != null) goto L61;
        return r113;
    L61:
        if (((Boolean) r16.invoke(r115)).booleanValue() == false) goto L64;
        return r113;
    L64:
        if (PointerEventKt.changedToUpIgnoreConsumed(r115) == false) goto L66;
        return r115;
    L66:
        r13.invoke(r115);
        long r21 = r115.getId-J3iCeTQ();
        AwaitPointerEventScope r26 = r11;
        r5 = r113;
        r4 = 1;
    L18:
        Ref.LongRef r116 = new Ref.LongRef();
        r116.element = r21;
        r7 = r26;
    L19:
        r12.L$0 = r26;
        r12.L$1 = r13;
        r12.L$2 = r15;
        r12.L$3 = r16;
        r12.L$4 = r7;
        r12.L$5 = r116;
        r12.label = r4;
        Object r27 = AwaitPointerEventScope.awaitPointerEvent$default(r7, r5, r12, r4, r5);
        if (r27 != r2) goto L22;
        return r2;
    L22:
        Ref.LongRef r117 = r116;
        r11 = r26;
        r0 = r27;
        r14 = r117;
        goto L23
    L34:
        if (PointerEventKt.changedToUpIgnoreConsumed(r115) == false) goto L46;
        List r28 = r17.getChanges();
        int r29 = r28.size();
        int r118 = 0;
    L36:
        if (r118 >= r29) goto L41;
        Object r30 = r28.get(r118);
        if (((PointerInputChange) r30).getPressed() == true) goto L42;
        r118 = r118 + 1;
    L42:
        PointerInputChange r31 = (PointerInputChange) r30;
        if (r31 == null) goto L58;
        r14.element = r31.getId-J3iCeTQ();
    L67:
        r26 = r11;
        r5 = r113;
        r4 = 1;
        r116 = r14;
        goto L19
    L41:
        r30 = r113;
        goto L42
    L46:
        long r32 = PointerEventKt.positionChangeIgnoreConsumed(r115);
        if (r15 != null) goto L50;
        float r33 = Offset.getDistance-impl(r32);
    L54:
        if (r33 != 0.0f) goto L56;
        boolean r119 = true;
    L57:
        if (r119 == true) goto L67;
    L56:
        r119 = false;
        goto L57
    L50:
        if (r15 != Orientation.Vertical) goto L52;
        r33 = Float.intBitsToFloat((int) (r32 & 4294967295L));
        goto L54
    L52:
        r33 = Float.intBitsToFloat((int) (r32 >> 32));
        goto L54
    L29:
        r113 = r5;
        r112 = r113;
        goto L30
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r0);
        r21 = r20;
        if (m607access$isPointerUpDmW0f2w(r19.getCurrentEvent(), r21) == false) goto L17;
        return null;
    L17:
        r26 = r19;
        r15 = r23;
        r16 = r24;
        r12 = r1;
        r13 = r22;
    L7:
        r1 = new DragGestureDetectorKt$drag$2(r25);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: drag-VnAYq1g$$forInline, reason: not valid java name */
    private static final Object m622dragVnAYq1g$$forInline(AwaitPointerEventScope r16, long r17, Function1<? super PointerInputChange, Unit> r19, Orientation r20, Function1<? super PointerInputChange, Boolean> r21, Continuation<? super PointerInputChange> r22) {
        long r2 = r17;
        if (m607access$isPointerUpDmW0f2w(r16.getCurrentEvent(), r2) == false) goto L5;
        return null;
    L5:
        Ref.LongRef r1 = new Ref.LongRef();
        r1.element = r2;
    L6:
        PointerEvent r6 = (PointerEvent) AwaitPointerEventScope.awaitPointerEvent$default(r16, null, r22, 1, null);
        List r7 = r6.getChanges();
        int r8 = r7.size();
        int r9 = 0;
        int r10 = 0;
    L7:
        if (r10 >= r8) goto L12;
        Object r11 = r7.get(r10);
        if (Boolean.valueOf(PointerId.equals-impl0(((PointerInputChange) r11).getId-J3iCeTQ(), r1.element)).booleanValue() == true) goto L13;
        r10 = r10 + 1;
    L13:
        PointerInputChange r12 = (PointerInputChange) r11;
        if (r12 == null) goto L41;
        if (PointerEventKt.changedToUpIgnoreConsumed(r12) == true) goto L17;
        long r13 = PointerEventKt.positionChangeIgnoreConsumed(r12);
        if (r20 != null) goto L32;
        float r14 = Offset.getDistance-impl(r13);
    L36:
        if (r14 != 0.0f) goto L39;
        r9 = 1;
    L39:
        if (Boolean.valueOf(1 ^ r9).booleanValue() == false) goto L6;
    L43:
        if (r12 == null) goto L51;
        if (((Boolean) r21.invoke(r12)).booleanValue() == true) goto L46;
        if (PointerEventKt.changedToUpIgnoreConsumed(r12) == true) goto L49;
        r19.invoke(r12);
        r2 = r12.getId-J3iCeTQ();
        goto L5
    L49:
        return r12;
    L46:
        return null;
    L51:
        return null;
    L32:
        if (r20 != Orientation.Vertical) goto L34;
        r14 = Float.intBitsToFloat((int) (r13 & 4294967295L));
        goto L36
    L34:
        r14 = Float.intBitsToFloat((int) (r13 >> 32));
        goto L36
    L17:
        List r3 = r6.getChanges();
        int r15 = r3.size();
    L18:
        if (r9 >= r15) goto L23;
        Object r18 = r3.get(r9);
        if (Boolean.valueOf(((PointerInputChange) r18).getPressed()).booleanValue() == true) goto L24;
        r9 = r9 + 1;
    L24:
        PointerInputChange r23 = (PointerInputChange) r18;
        if (r23 == null) goto L43;
        r1.element = r23.getId-J3iCeTQ();
        goto L6
    L23:
        r18 = null;
        goto L24
    L41:
        r12 = null;
        goto L43
    L12:
        r11 = null;
        goto L13
    }

    /* JADX INFO: renamed from: awaitDragOrUp-jO51t88, reason: not valid java name */
    private static final Object m609awaitDragOrUpjO51t88(AwaitPointerEventScope r10, long r11, Function1<? super PointerInputChange, Boolean> r13, Continuation<? super PointerInputChange> r14) {
        Ref.LongRef r0 = new Ref.LongRef();
        r0.element = r11;
    L3:
        Object r12 = null;
        PointerEvent r15 = (PointerEvent) AwaitPointerEventScope.awaitPointerEvent$default(r10, null, r14, 1, null);
        List r1 = r15.getChanges();
        int r2 = r1.size();
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= r2) goto L9;
        Object r5 = r1.get(r4);
        if (Boolean.valueOf(PointerId.equals-impl0(((PointerInputChange) r5).getId-J3iCeTQ(), r0.element)).booleanValue() == true) goto L10;
        r4 = r4 + 1;
    L10:
        PointerInputChange r6 = (PointerInputChange) r5;
        if (r6 == null) goto L27;
        if (PointerEventKt.changedToUpIgnoreConsumed(r6) == true) goto L14;
        if (((Boolean) r13.invoke(r6)).booleanValue() == false) goto L3;
    L26:
        return r6;
    L14:
        List r16 = r15.getChanges();
        int r7 = r16.size();
    L15:
        if (r3 >= r7) goto L20;
        Object r8 = r16.get(r3);
        if (Boolean.valueOf(((PointerInputChange) r8).getPressed()).booleanValue() == true) goto L18;
        r3 = r3 + 1;
        goto L15
    L18:
        r12 = r8;
    L20:
        PointerInputChange r17 = (PointerInputChange) r12;
        if (r17 == null) goto L26;
        r0.element = r17.getId-J3iCeTQ();
        goto L3
    L27:
        return null;
    L9:
        r5 = null;
        goto L10
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x017b -> B:61:0x0181). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitPointerSlopOrCancellation-6ksA65w, reason: not valid java name */
    public static final Object m614awaitPointerSlopOrCancellation6ksA65w(AwaitPointerEventScope r19, long r20, int r22, Orientation r23, long r24, Function2<? super PointerInputChange, ? super Offset, Unit> r26, Continuation<? super PointerInputChange> r27) {
        if ((r27 instanceof DragGestureDetectorKt$awaitPointerSlopOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitPointerSlopOrCancellation$1 r3 = (DragGestureDetectorKt$awaitPointerSlopOrCancellation$1) r27;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        int r7 = 1;
        PointerEventPass r8 = null;
        if (r5 == 0) goto L16;
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L14;
        float r0 = r3.F$0;
        PointerInputChange r1 = (PointerInputChange) r3.L$4;
        TouchSlopDetector r6 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r9 = (Ref.LongRef) r3.L$2;
        Function2<? super PointerInputChange, ? super Offset, Unit> r10 = (Function2) r3.L$1;
        AwaitPointerEventScope r11 = (AwaitPointerEventScope) r3.L$0;
        ResultKt.throwOnFailure(r2);
        TouchSlopDetector r12 = r6;
        PointerEventPass r17 = null;
        DragGestureDetectorKt$awaitPointerSlopOrCancellation$1 r13 = r3;
        float r14 = r0;
        AwaitPointerEventScope r15 = r11;
    L62:
        if (r1.isConsumed() == false) goto L64;
        return r17;
    L64:
        Function2<? super PointerInputChange, ? super Offset, Unit> r16 = r10;
    L65:
        r8 = r17;
        r7 = 1;
    L20:
        r13.L$0 = r15;
        r13.L$1 = r16;
        r13.L$2 = r9;
        r13.L$3 = r12;
        r13.L$4 = r8;
        r13.F$0 = r14;
        r13.label = r7;
        Object r18 = AwaitPointerEventScope.awaitPointerEvent$default(r15, r8, r13, r7, r8);
        if (r18 == r4) goto L59;
        float r110 = r14;
        TouchSlopDetector r21 = r12;
        r2 = r18;
        Ref.LongRef r111 = r9;
        DragGestureDetectorKt$awaitPointerSlopOrCancellation$1 r25 = r13;
        float r28 = r110;
    L24:
        PointerEvent r29 = (PointerEvent) r2;
        List r112 = r29.getChanges();
        int r113 = r112.size();
        int r114 = 0;
    L25:
        if (r114 >= r113) goto L30;
        Object r115 = r112.get(r114);
        r17 = r8;
        int r116 = r114;
        if (PointerId.equals-impl0(((PointerInputChange) r115).getId-J3iCeTQ(), r111.element) == true) goto L31;
        r114 = r116 + 1;
        r8 = r17;
    L31:
        PointerInputChange r30 = (PointerInputChange) r115;
        if (r30 != null) goto L35;
        return r17;
    L35:
        if (r30.isConsumed() == false) goto L38;
        return r17;
    L38:
        if (PointerEventKt.changedToUpIgnoreConsumed(r30) == false) goto L50;
        List r31 = r29.getChanges();
        int r32 = r31.size();
        int r117 = 0;
    L40:
        if (r117 >= r32) goto L45;
        Object r33 = r31.get(r117);
        if (((PointerInputChange) r33).getPressed() == true) goto L46;
        r117 = r117 + 1;
    L46:
        PointerInputChange r34 = (PointerInputChange) r33;
        if (r34 != null) goto L49;
        return r17;
    L49:
        r111.element = r34.getId-J3iCeTQ();
        r12 = r21;
        r14 = r28;
        r13 = r25;
        r9 = r111;
        goto L65
    L45:
        r33 = r17;
        goto L46
    L50:
        long r118 = r21.m754addPointerInputChangedBAh8RU(r30, r28);
        if ((SieveCacheKt.InvalidMapping & r118) == 9205357640488583168L) goto L57;
        r16.invoke(r30, Offset.box-impl(r118));
        if (r30.isConsumed() == false) goto L55;
        return r30;
    L55:
        r21.reset();
        r12 = r21;
        r14 = r28;
        r13 = r25;
        r9 = r111;
        goto L65
    L57:
        PointerEventPass r35 = PointerEventPass.Final;
        r25.L$0 = r15;
        r25.L$1 = r16;
        r25.L$2 = r111;
        r25.L$3 = r21;
        r25.L$4 = r30;
        r25.F$0 = r28;
        r25.label = 2;
        if (r15.awaitPointerEvent(r35, r25) == r4) goto L59;
        r12 = r21;
        r14 = r28;
        r13 = r25;
        r9 = r111;
        r10 = r16;
        r1 = r30;
        goto L62
    L30:
        r17 = r8;
        r115 = r17;
    L59:
        return r4;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r36 = r3.F$0;
        TouchSlopDetector r37 = (TouchSlopDetector) r3.L$3;
        Ref.LongRef r38 = (Ref.LongRef) r3.L$2;
        Function2<? super PointerInputChange, ? super Offset, Unit> r39 = (Function2) r3.L$1;
        AwaitPointerEventScope r119 = (AwaitPointerEventScope) r3.L$0;
        ResultKt.throwOnFailure(r2);
        r28 = r36;
        r15 = r119;
        r111 = r38;
        DragGestureDetectorKt$awaitPointerSlopOrCancellation$1 r120 = r3;
        r21 = r37;
        r16 = r39;
        r25 = r120;
        goto L24
    L16:
        ResultKt.throwOnFailure(r2);
        if (m607access$isPointerUpDmW0f2w(r19.getCurrentEvent(), r20) == false) goto L19;
        return null;
    L19:
        float r40 = m626pointerSlopE8SPZFQ(r19.getViewConfiguration(), r22);
        Ref.LongRef r41 = new Ref.LongRef();
        r41.element = r20;
        r16 = r26;
        r9 = r41;
        r13 = r3;
        r14 = r40;
        r12 = new TouchSlopDetector(r23, r24, null);
        r15 = r19;
    L7:
        r3 = new DragGestureDetectorKt$awaitPointerSlopOrCancellation$1(r27);
        goto L8
    }

    /* JADX INFO: renamed from: awaitPointerSlopOrCancellation-6ksA65w$default, reason: not valid java name */
    public static /* synthetic */ Object m616awaitPointerSlopOrCancellation6ksA65w$default(AwaitPointerEventScope r5, long r6, int r8, Orientation r9, long r10, Function2 r12, Continuation r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L6;
        r10 = Offset.Companion.getZero-F1C5BW0();
    L6:
        if (m607access$isPointerUpDmW0f2w(r5.getCurrentEvent(), r6) == false) goto L8;
        return null;
    L8:
        float r11 = m626pointerSlopE8SPZFQ(r5.getViewConfiguration(), r8);
        TouchSlopDetector r16 = new TouchSlopDetector(r9, r10, null);
    L9:
        PointerEvent r17 = (PointerEvent) AwaitPointerEventScope.awaitPointerEvent$default(r5, null, r13, 1, null);
        List r18 = r17.getChanges();
        int r19 = r18.size();
        int r0 = 0;
        int r1 = 0;
    L10:
        if (r1 >= r19) goto L15;
        Object r2 = r18.get(r1);
        if (PointerId.equals-impl0(((PointerInputChange) r2).getId-J3iCeTQ(), r6) == true) goto L16;
        r1 = r1 + 1;
    L16:
        PointerInputChange r3 = (PointerInputChange) r2;
        if (r3 == null) goto L42;
        if (r3.isConsumed() == true) goto L20;
        if (PointerEventKt.changedToUpIgnoreConsumed(r3) == true) goto L23;
        long r20 = r16.m754addPointerInputChangedBAh8RU(r3, r11);
        if ((SieveCacheKt.InvalidMapping & r20) != 9205357640488583168L) goto L36;
        r5.awaitPointerEvent(PointerEventPass.Final, r13);
        if (r3.isConsumed() == false) goto L9;
    L36:
        r12.invoke(r3, Offset.box-impl(r20));
        if (r3.isConsumed() == true) goto L38;
        r16.reset();
        goto L9
    L38:
        return r3;
    L23:
        List r7 = r17.getChanges();
        int r21 = r7.size();
    L24:
        if (r0 >= r21) goto L29;
        Object r22 = r7.get(r0);
        if (((PointerInputChange) r22).getPressed() == true) goto L30;
        r0 = r0 + 1;
    L30:
        PointerInputChange r23 = (PointerInputChange) r22;
        if (r23 == null) goto L32;
        r6 = r23.getId-J3iCeTQ();
        goto L9
    L32:
        return null;
    L29:
        r22 = null;
        goto L30
    L20:
        return null;
    L42:
        return null;
    L15:
        r2 = null;
        goto L16
    }

    /* JADX INFO: renamed from: awaitPointerSlopOrCancellation-6ksA65w$$forInline, reason: not valid java name */
    private static final Object m615awaitPointerSlopOrCancellation6ksA65w$$forInline(AwaitPointerEventScope r16, long r17, int r19, Orientation r20, long r21, Function2<? super PointerInputChange, ? super Offset, Unit> r23, Continuation<? super PointerInputChange> r24) {
        if (m607access$isPointerUpDmW0f2w(r16.getCurrentEvent(), r17) == false) goto L5;
        return null;
    L5:
        float r4 = m626pointerSlopE8SPZFQ(r16.getViewConfiguration(), r19);
        Ref.LongRef r6 = new Ref.LongRef();
        r6.element = r17;
        TouchSlopDetector r1 = new TouchSlopDetector(r20, r21, null);
    L6:
        PointerEvent r2 = (PointerEvent) AwaitPointerEventScope.awaitPointerEvent$default(r16, null, r24, 1, null);
        List r7 = r2.getChanges();
        int r8 = r7.size();
        int r9 = 0;
        int r10 = 0;
    L7:
        if (r10 >= r8) goto L12;
        Object r11 = r7.get(r10);
        if (Boolean.valueOf(PointerId.equals-impl0(((PointerInputChange) r11).getId-J3iCeTQ(), r6.element)).booleanValue() == true) goto L13;
        r10 = r10 + 1;
    L13:
        PointerInputChange r12 = (PointerInputChange) r11;
        if (r12 == null) goto L39;
        if (r12.isConsumed() == true) goto L17;
        if (PointerEventKt.changedToUpIgnoreConsumed(r12) == true) goto L20;
        long r13 = r1.m754addPointerInputChangedBAh8RU(r12, r4);
        if ((SieveCacheKt.InvalidMapping & r13) != 9205357640488583168L) goto L33;
        r16.awaitPointerEvent(PointerEventPass.Final, r24);
        if (r12.isConsumed() == false) goto L6;
    L33:
        r23.invoke(r12, Offset.box-impl(r13));
        if (r12.isConsumed() == true) goto L35;
        r1.reset();
        goto L6
    L35:
        return r12;
    L20:
        List r3 = r2.getChanges();
        int r14 = r3.size();
    L21:
        if (r9 >= r14) goto L26;
        Object r15 = r3.get(r9);
        if (Boolean.valueOf(((PointerInputChange) r15).getPressed()).booleanValue() == true) goto L27;
        r9 = r9 + 1;
    L27:
        PointerInputChange r18 = (PointerInputChange) r15;
        if (r18 == null) goto L29;
        r6.element = r18.getId-J3iCeTQ();
        goto L6
    L29:
        return null;
    L26:
        r15 = null;
        goto L27
    L17:
        return null;
    L39:
        return null;
    L12:
        r11 = null;
        goto L13
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a0 -> B:23:0x00a5). Please report as a decompilation issue!!! */
    public static final Object awaitAllPointersUpWithSlopDetection(AwaitPointerEventScope r18, PointerInputChange r19, PointerEventPass r20, Continuation<? super Boolean> r21) {
        if ((r21 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r1 = (AnonymousClass1) r21;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        Object r0 = r1.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r1.label;
        int r4 = 0;
        int r5 = 1;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        float r6 = r1.F$0;
        int r7 = r1.I$0;
        TouchSlopDetector r8 = (TouchSlopDetector) r1.L$3;
        Ref.LongRef r9 = (Ref.LongRef) r1.L$2;
        PointerEventPass r10 = (PointerEventPass) r1.L$1;
        AwaitPointerEventScope r11 = (AwaitPointerEventScope) r1.L$0;
        ResultKt.throwOnFailure(r0);
        AnonymousClass1 r12 = r1;
        PointerEventPass r13 = r10;
        Ref.LongRef r14 = r9;
        TouchSlopDetector r15 = r8;
        int r16 = r7;
        float r17 = r6;
    L23:
        PointerEvent r22 = (PointerEvent) r0;
        List r110 = r22.getChanges();
        int r111 = r110.size();
        int r112 = r4;
    L24:
        if (r112 >= r111) goto L29;
        Object r113 = r110.get(r112);
        if (PointerId.equals-impl0(((PointerInputChange) r113).getId-J3iCeTQ(), r14.element) == true) goto L27;
        r112 = r112 + 1;
        goto L24
    L27:
        Object r114 = r113;
    L30:
        PointerInputChange r115 = (PointerInputChange) r114;
        if (r115 != null) goto L33;
    L38:
        List r23 = r22.getChanges();
        int r24 = r23.size();
        int r116 = 0;
    L39:
        if (r116 >= r24) goto L44;
        Object r117 = r23.get(r116);
        if (((PointerInputChange) r117).getPressed() == true) goto L42;
        r116 = r116 + 1;
        goto L39
    L42:
        Object r118 = r117;
    L45:
        PointerInputChange r119 = (PointerInputChange) r118;
        if (r119 != null) goto L52;
        if (r16 == 0) goto L49;
        boolean r25 = true;
    L51:
        return Boxing.boxBoolean(r25);
    L49:
        r25 = false;
        goto L51
    L52:
        r14.element = r119.getId-J3iCeTQ();
    L53:
        List r26 = r22.getChanges();
        int r27 = r26.size();
        int r28 = 0;
    L54:
        if (r28 >= r27) goto L59;
        if (((PointerInputChange) r26.get(r28)).getPressed() == true) goto L57;
        r28 = r28 + 1;
        goto L54
    L57:
        AwaitPointerEventScope r29 = r11;
        r4 = 0;
        r5 = 1;
    L19:
        r12.L$0 = r29;
        r12.L$1 = r13;
        r12.L$2 = r14;
        r12.L$3 = r15;
        r12.I$0 = r16;
        r12.F$0 = r17;
        r12.label = r5;
        Object r120 = r29.awaitPointerEvent(r13, r12);
        if (r120 != r2) goto L22;
        return r2;
    L22:
        r11 = r29;
        r0 = r120;
        goto L23
    L59:
        if (r16 == 0) goto L61;
        boolean r30 = true;
    L63:
        return Boxing.boxBoolean(r30);
    L61:
        r30 = false;
        goto L63
    L44:
        r118 = null;
        goto L45
    L33:
        if (PointerEventKt.changedToUpIgnoreConsumed(r115) == true) goto L38;
        if ((r15.m754addPointerInputChangedBAh8RU(r115, r17) & SieveCacheKt.InvalidMapping) == 9205357640488583168L) goto L53;
        r16 = 1;
        goto L53
    L29:
        r114 = null;
        goto L30
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r0);
        if (ForEachGestureKt.allPointersUp(r18) == true) goto L17;
        Ref.LongRef r31 = new Ref.LongRef();
        r31.element = r19.getId-J3iCeTQ();
        float r32 = m626pointerSlopE8SPZFQ(r18.getViewConfiguration(), r19.getType-T8wyACA());
        r14 = r31;
        r16 = 0;
        r15 = new TouchSlopDetector(null, 0, 3, null);
        r29 = r18;
        r17 = r32;
        r12 = r1;
        r13 = r20;
        goto L19
    L17:
        return Boxing.boxBoolean(false);
    L7:
        r1 = new AnonymousClass1(r21);
        goto L8
    }

    public static /* synthetic */ Object awaitAllPointersUpWithSlopDetection$default(AwaitPointerEventScope r0, PointerInputChange r1, PointerEventPass r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = PointerEventPass.Main;
    L6:
        return awaitAllPointersUpWithSlopDetection(r0, r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX INFO: renamed from: awaitLongPressOrCancellation-rnUCldI, reason: not valid java name */
    public static final Object m613awaitLongPressOrCancellationrnUCldI(AwaitPointerEventScope r9, Ref.ObjectRef r10, Continuation<? super PointerInputChange> r12) {
        if ((r12 instanceof DragGestureDetectorKt$awaitLongPressOrCancellation$1) == false) goto L7;
        DragGestureDetectorKt$awaitLongPressOrCancellation$1 r0 = (DragGestureDetectorKt$awaitLongPressOrCancellation$1) r12;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r13 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L16;
        if (r2 != 1) goto L15;
        Ref.BooleanRef r11 = (Ref.BooleanRef) r0.L$2;
        Ref.ObjectRef r14 = (Ref.ObjectRef) r0.L$1;
        PointerInputChange r15 = (PointerInputChange) r0.L$0;
        ResultKt.throwOnFailure(r13);     // Catch: PointerEventTimeoutCancellationException -> L41
        r10 = r14;
    L35:
        if (r11.element == false) goto L40;
        PointerInputChange r16 = (PointerInputChange) ((Ref.ObjectRef) r10).element;     // Catch: PointerEventTimeoutCancellationException -> L41
        if (r16 != null) goto L39;
        return r15;
    L39:
        return r16;
    L40:
        return null;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        ResultKt.throwOnFailure(r13);
        if (m625isPointerUpDmW0f2w(r9.getCurrentEvent(), r10) == false) goto L19;
        return null;
    L19:
        List r17 = r9.getCurrentEvent().getChanges();
        int r3 = r17.size();
        int r5 = 0;
    L20:
        if (r5 >= r3) goto L25;
        Object r6 = r17.get(r5);
        if (PointerId.equals-impl0(((PointerInputChange) r6).getId-J3iCeTQ(), r10) == true) goto L26;
        r5 = r5 + 1;
    L26:
        r15 = (PointerInputChange) r6;
        if (r15 != null) goto L29;
        return null;
    L29:
        Ref.ObjectRef r18 = new Ref.ObjectRef();
        Ref.ObjectRef r19 = new Ref.ObjectRef();
        r19.element = r15;
        long r7 = r9.getViewConfiguration().getLongPressTimeoutMillis();
        Ref.BooleanRef r4 = new Ref.BooleanRef();     // Catch: PointerEventTimeoutCancellationException -> L41
        DragGestureDetectorKt$awaitLongPressOrCancellation$2 r8 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(r4, r19, r18, null);     // Catch: PointerEventTimeoutCancellationException -> L41
        r0.L$0 = r15;     // Catch: PointerEventTimeoutCancellationException -> L41
        r0.L$1 = r18;     // Catch: PointerEventTimeoutCancellationException -> L41
        r0.L$2 = r4;     // Catch: PointerEventTimeoutCancellationException -> L41
        r0.label = 1;     // Catch: PointerEventTimeoutCancellationException -> L41
        if (r9.withTimeout(r7, r8, r0) != r1) goto L33;
        return r1;
    L33:
        r11 = r4;
        r10 = r18;
        goto L35
    L25:
        r6 = null;
    L41:
        PointerInputChange r20 = (PointerInputChange) r10.element;
        if (r20 != null) goto L45;
        return r15;
    L45:
        return r20;
    L7:
        r0 = new DragGestureDetectorKt$awaitLongPressOrCancellation$1(r12);
        goto L8
    }

    /* JADX INFO: renamed from: isPointerUp-DmW0f2w, reason: not valid java name */
    private static final boolean m625isPointerUpDmW0f2w(PointerEvent r6, long r7) {
        List r8 = r6.getChanges();
        int r0 = r8.size();
        boolean r1 = false;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        Object r3 = r8.get(r2);
        if (PointerId.equals-impl0(((PointerInputChange) r3).getId-J3iCeTQ(), r7) == true) goto L9;
        r2 = r2 + 1;
    L9:
        PointerInputChange r4 = (PointerInputChange) r3;
        if (r4 == null) goto L15;
        if (r4.getPressed() != true) goto L15;
        r1 = true;
    L15:
        return true ^ r1;
    L8:
        r3 = null;
        goto L9
    }

    /* JADX INFO: renamed from: pointerSlop-E8SPZFQ, reason: not valid java name */
    public static final float m626pointerSlopE8SPZFQ(ViewConfiguration r1, int r2) {
        if (PointerType.equals-impl0(r2, PointerType.Companion.getMouse-T8wyACA()) == false) goto L7;
        return r1.getTouchSlop() * mouseToTouchSlopRatio;
    L7:
        return r1.getTouchSlop();
    }

    static {
        float r0 = Dp.constructor-impl((float) 0.125d);
        mouseSlop = r0;
        float r1 = Dp.constructor-impl(18);
        defaultTouchSlop = r1;
        mouseToTouchSlopRatio = r0 / r1;
    }
}
