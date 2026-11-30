package androidx.compose.foundation.gestures;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b!\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJM\u0010\u001f\u001a\u00020 2=\u0010!\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020 0\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0'\u0012\u0006\u0012\u0004\u0018\u00010(0\"H¦@¢\u0006\u0002\u0010)J\u0017\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u001dH&¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u000200H&¢\u0006\u0004\b1\u0010-J\b\u00102\u001a\u00020\u0006H&J\b\u00103\u001a\u00020 H\u0002J\b\u00106\u001a\u00020 H\u0016J'\u00107\u001a\u00020 2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\b\u0010@\u001a\u000205H\u0002J\b\u0010A\u001a\u00020 H\u0016J\u0016\u0010B\u001a\u00020 2\u0006\u0010C\u001a\u00020DH\u0082@¢\u0006\u0002\u0010EJ\u0016\u0010F\u001a\u00020 2\u0006\u0010C\u001a\u00020GH\u0082@¢\u0006\u0002\u0010HJ\u000e\u0010I\u001a\u00020 H\u0082@¢\u0006\u0002\u0010JJ\u0006\u0010K\u001a\u00020 JH\u0010L\u001a\u00020 2\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010M\u001a\u00020\u0006R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Landroidx/compose/foundation/gestures/DragGestureNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "canDrag", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "orientationLock", "Landroidx/compose/foundation/gestures/Orientation;", "<init>", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/Orientation;)V", "value", "getCanDrag", "()Lkotlin/jvm/functions/Function1;", "getEnabled", "()Z", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "_canDrag", "channel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/DragEvent;", "dragInteraction", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "isListeningForEvents", "nodeOffset", "Landroidx/compose/ui/geometry/Offset;", "J", "drag", "", "forEachDelta", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "dragDelta", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDragStarted", "startedPosition", "onDragStarted-k-4lQ0M", "(J)V", "onDragStopped", "velocity", "Landroidx/compose/ui/unit/Velocity;", "onDragStopped-TH1AsA0", "startDragImmediately", "startListeningForEvents", "pointerInputNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "onDetach", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "initializePointerInputNode", "onCancelPointerInput", "processDragStart", "event", "Landroidx/compose/foundation/gestures/DragEvent$DragStarted;", "(Landroidx/compose/foundation/gestures/DragEvent$DragStarted;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDragStop", "Landroidx/compose/foundation/gestures/DragEvent$DragStopped;", "(Landroidx/compose/foundation/gestures/DragEvent$DragStopped;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDragCancel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disposeInteractionSource", "update", "shouldResetPointerInputHandling", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DragGestureNode extends DelegatingNode implements PointerInputModifierNode {
    public static final int $stable = 8;
    private final Function1<PointerInputChange, Boolean> _canDrag;
    private Function1<? super PointerInputChange, Boolean> canDrag;
    private Channel<DragEvent> channel;
    private DragInteraction.Start dragInteraction;
    private boolean enabled;
    private MutableInteractionSource interactionSource;
    private boolean isListeningForEvents;
    private long nodeOffset;
    private Orientation orientationLock;
    private SuspendingPointerInputModifierNode pointerInputNode;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements PointerInputEventHandler {
        final /* synthetic */ DragGestureNode this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Draggable.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1", f = "Draggable.kt", i = {0}, l = {543}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
        static final class C00141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<PointerInputChange, Offset, Unit> $onDrag;
            final /* synthetic */ Function0<Unit> $onDragCancel;
            final /* synthetic */ Function1<PointerInputChange, Unit> $onDragEnd;
            final /* synthetic */ Function3<PointerInputChange, PointerInputChange, Offset, Unit> $onDragStart;
            final /* synthetic */ Function0<Boolean> $shouldAwaitTouchSlop;
            final /* synthetic */ PointerInputScope $this_SuspendingPointerInputModifierNode;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ DragGestureNode this$0;

            C00141(PointerInputScope r1, DragGestureNode r2, Function3<? super PointerInputChange, ? super PointerInputChange, ? super Offset, Unit> r3, Function1<? super PointerInputChange, Unit> r4, Function0<Unit> r5, Function0<Boolean> r6, Function2<? super PointerInputChange, ? super Offset, Unit> r7, Continuation<? super C00141> r8) {
                this.$this_SuspendingPointerInputModifierNode = r1;
                this.this$0 = r2;
                this.$onDragStart = r3;
                this.$onDragEnd = r4;
                this.$onDragCancel = r5;
                this.$shouldAwaitTouchSlop = r6;
                this.$onDrag = r7;
                super(2, r8);
            }

            public final Continuation<Unit> create(Object r10, Continuation<?> r11) {
                Continuation<Unit> r0 = new C00141(this.$this_SuspendingPointerInputModifierNode, this.this$0, this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$shouldAwaitTouchSlop, this.$onDrag, r11);
                r0.L$0 = r10;
                return r0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((CoroutineScope) r1, (Continuation) r2);
            }

            public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v0, types: [androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1] */
            /* JADX WARN: Type inference failed for: r11v1, types: [androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1] */
            /* JADX WARN: Type inference failed for: r11v10 */
            /* JADX WARN: Type inference failed for: r11v11 */
            /* JADX WARN: Type inference failed for: r11v8 */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.CoroutineScope] */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r1v7 */
            /* JADX WARN: Type inference failed for: r1v8 */
            public final Object invokeSuspend(Object r12) {
                Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ?? r1 = this.label;
                if (r1 == 0) goto L10;
                if (r1 != 1) goto L9;
                CoroutineScope r2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(r12);     // Catch: CancellationException -> L14
                r1 = r2;
                ?? this = this;
            L23:
            L21:
                return Unit.INSTANCE;
            L9:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L10:
                ResultKt.throwOnFailure(r12);
                CoroutineScope r3 = (CoroutineScope) this.L$0;
                this.L$0 = r3;     // Catch: CancellationException -> L14
                this.label = 1;     // Catch: CancellationException -> L14
                Object r11 = DragGestureDetectorKt.detectDragGestures(this.$this_SuspendingPointerInputModifierNode, DragGestureNode.access$getOrientationLock$p(this.this$0), this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$shouldAwaitTouchSlop, this.$onDrag, (Continuation) this);     // Catch: CancellationException -> L14
                r1 = r3;
                this = r11;
                if (r11 != r0) goto L23;
                return r0;
            L14:
                e = move-exception;
                Channel r13 = DragGestureNode.access$getChannel$p(this.this$0);
                if (r13 == null) goto L19;
                ChannelResult.box-impl(r13.trySend-JP2dKIU(DragEvent.DragCancelled.INSTANCE));
            L19:
                if (CoroutineScopeKt.isActive(r1) == true) goto L21;
                throw e;
            }
        }

        /* JADX INFO: renamed from: $r8$lambda$-aF1fC4RGrfgqzkr8Tkx55U4GW4, reason: not valid java name */
        public static /* synthetic */ Unit m631$r8$lambda$aF1fC4RGrfgqzkr8Tkx55U4GW4(VelocityTracker r0, PointerInputScope r1, DragGestureNode r2, PointerInputChange r3) {
            return invoke$lambda$1(r0, r1, r2, r3);
        }

        /* JADX INFO: renamed from: $r8$lambda$-g-iNkBHqC_wpVszQToNnKGLoE4, reason: not valid java name */
        public static /* synthetic */ boolean m632$r8$lambda$giNkBHqC_wpVszQToNnKGLoE4(DragGestureNode r0) {
            return invoke$lambda$3(r0);
        }

        public static /* synthetic */ Unit $r8$lambda$ilTITgBov6nHYp21_nRHk9Hvhfw(DragGestureNode r0, Ref.LongRef r1, VelocityTracker r2, PointerInputChange r3, Offset r4) {
            return invoke$lambda$4(r0, r1, r2, r3, r4);
        }

        /* JADX INFO: renamed from: $r8$lambda$sVzuhvV-4NF7QyDG8ysUmFvn_1Q, reason: not valid java name */
        public static /* synthetic */ Unit m633$r8$lambda$sVzuhvV4NF7QyDG8ysUmFvn_1Q(DragGestureNode r0, VelocityTracker r1, PointerInputChange r2, PointerInputChange r3, Offset r4) {
            return invoke$lambda$0(r0, r1, r2, r3, r4);
        }

        /* JADX INFO: renamed from: $r8$lambda$sYuxnek7xj8Sp6npH7-xG9zes_I, reason: not valid java name */
        public static /* synthetic */ Unit m634$r8$lambda$sYuxnek7xj8Sp6npH7xG9zes_I(DragGestureNode r0) {
            return invoke$lambda$2(r0);
        }

        AnonymousClass1(DragGestureNode r1) {
            this.this$0 = r1;
        }

        public final Object invoke(final PointerInputScope r13, Continuation<? super Unit> r14) {
            final VelocityTracker r0 = new VelocityTracker();
            final Ref.LongRef r1 = new Ref.LongRef();
            if (ComposeFoundationFlags.isAdjustPointerInputChangeOffsetForVelocityTrackerEnabled == false) goto L5;
            long r2 = LayoutCoordinatesKt.positionOnScreen(DelegatableNodeKt.requireLayoutCoordinates(this.this$0));
        L6:
            r1.element = r2;
            final DragGestureNode r3 = this.this$0;
            Function3 r6 = new DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda0(r3, r0);
            final DragGestureNode r4 = this.this$0;
            Function1 r7 = new DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1(r0, r13, r4);
            final DragGestureNode r5 = this.this$0;
            Function0 r8 = new DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda2(r5);
            final DragGestureNode r9 = this.this$0;
            Function0 r10 = new DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda3(r9);
            final DragGestureNode r11 = this.this$0;
            Function2 r12 = new DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4(r11, r1, r0);
            Object r15 = CoroutineScopeKt.coroutineScope(new C00141(r13, this.this$0, r6, r7, r8, r10, r12, null), r14);
            if (r15 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L10;
            return r15;
        L10:
            return Unit.INSTANCE;
        L5:
            r2 = Offset.Companion.getZero-F1C5BW0();
            goto L6
        }

        private static final Unit invoke$lambda$0(DragGestureNode r3, VelocityTracker r4, PointerInputChange r5, PointerInputChange r6, Offset r7) {
            DragGestureNode.access$setNodeOffset$p(r3, Offset.Companion.getZero-F1C5BW0());
            if (((Boolean) r3.getCanDrag().invoke(r5)).booleanValue() == false) goto L14;
            if (DragGestureNode.access$isListeningForEvents$p(r3) == false) goto L7;
        L10:
            VelocityTrackerKt.addPointerInputChange(r4, r5);
            long r8 = Offset.minus-MK-Hz9U(r6.getPosition-F1C5BW0(), r7.unbox-impl());
            Channel r9 = DragGestureNode.access$getChannel$p(r3);
            if (r9 == null) goto L14;
            ChannelResult.box-impl(r9.trySend-JP2dKIU(new DragEvent.DragStarted(r8, null)));
            goto L14
        L7:
            if (DragGestureNode.access$getChannel$p(r3) != null) goto L9;
            DragGestureNode.access$setChannel$p(r3, ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null));
        L9:
            DragGestureNode.access$startListeningForEvents(r3);
        L14:
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$1(VelocityTracker r2, PointerInputScope r3, DragGestureNode r4, PointerInputChange r5) {
            VelocityTrackerKt.addPointerInputChange(r2, r5);
            float r6 = r3.getViewConfiguration().getMaximumFlingVelocity();
            long r0 = r2.calculateVelocity-AH228Gc(VelocityKt.Velocity(r6, r6));
            r2.resetTracking();
            Channel r7 = DragGestureNode.access$getChannel$p(r4);
            if (r7 == null) goto L6;
            ChannelResult.box-impl(r7.trySend-JP2dKIU(new DragEvent.DragStopped(DraggableKt.m642access$toValidVelocityTH1AsA0(r0), null)));
        L6:
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$2(DragGestureNode r1) {
            Channel r2 = DragGestureNode.access$getChannel$p(r1);
            if (r2 == null) goto L6;
            ChannelResult.box-impl(r2.trySend-JP2dKIU(DragEvent.DragCancelled.INSTANCE));
        L6:
            return Unit.INSTANCE;
        }

        private static final boolean invoke$lambda$3(DragGestureNode r0) {
            return !r0.startDragImmediately();
        }

        private static final Unit invoke$lambda$4(DragGestureNode r6, Ref.LongRef r7, VelocityTracker r8, PointerInputChange r9, Offset r10) {
            if (ComposeFoundationFlags.isAdjustPointerInputChangeOffsetForVelocityTrackerEnabled == false) goto L8;
            long r0 = LayoutCoordinatesKt.positionOnScreen(DelegatableNodeKt.requireLayoutCoordinates((DelegatableNode) r6));
            if (Offset.equals-impl0(r0, r7.element) == true) goto L7;
            long r2 = Offset.minus-MK-Hz9U(r0, r7.element);
            DragGestureNode.access$setNodeOffset$p(r6, Offset.plus-MK-Hz9U(DragGestureNode.access$getNodeOffset$p(r6), r2));
        L7:
            r7.element = r0;
        L8:
            VelocityTrackerKt.addPointerInputChange-0AR0LA0(r8, r9, DragGestureNode.access$getNodeOffset$p(r6));
            Channel r11 = DragGestureNode.access$getChannel$p(r6);
            if (r11 == null) goto L12;
            ChannelResult.box-impl(r11.trySend-JP2dKIU(new DragEvent.DragDelta(r10.unbox-impl(), null)));
        L12:
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {}, l = {583}, m = "processDragCancel", n = {}, s = {})
    static final class C01141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DragGestureNode this$0;

        C01141(DragGestureNode r1, Continuation<? super C01141> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return DragGestureNode.access$processDragCancel(this.this$0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0, 1, 1}, l = {565, 568}, m = "processDragStart", n = {"event", "event", "interaction"}, s = {"L$0", "L$0", "L$1"})
    static final class C01151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DragGestureNode this$0;

        C01151(DragGestureNode r1, Continuation<? super C01151> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return DragGestureNode.access$processDragStart(this.this$0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0}, l = {575}, m = "processDragStop", n = {"event"}, s = {"L$0"})
    static final class C01161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DragGestureNode this$0;

        C01161(DragGestureNode r1, Continuation<? super C01161> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return DragGestureNode.access$processDragStop(this.this$0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5}, l = {436, 438, 440, 447, 449, 452}, m = "invokeSuspend", n = {"$this$launch", "event", "$this$launch", "event", "$this$launch", "event", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"})
    static final class C01171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ DragGestureNode this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Draggable.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "processDelta", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "dragDelta"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", f = "Draggable.kt", i = {0}, l = {443}, m = "invokeSuspend", n = {"processDelta"}, s = {"L$0"})
        static final class C00151 extends SuspendLambda implements Function2<Function1<? super DragEvent.DragDelta, ? extends Unit>, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<DragEvent> $event;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ DragGestureNode this$0;

            C00151(Ref.ObjectRef<DragEvent> r1, DragGestureNode r2, Continuation<? super C00151> r3) {
                this.$event = r1;
                this.this$0 = r2;
                super(2, r3);
            }

            public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
                Continuation<Unit> r0 = new C00151(this.$event, this.this$0, r4);
                r0.L$0 = r3;
                return r0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((Function1) r1, (Continuation) r2);
            }

            public final Object invoke(Function1<? super DragEvent.DragDelta, Unit> r1, Continuation<? super Unit> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0052 -> B:25:0x0067). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0061 -> B:24:0x0064). Please report as a decompilation issue!!! */
            public final Object invokeSuspend(Object r6) {
                Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int r1 = this.label;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                Ref.ObjectRef<DragEvent> r2 = (Ref.ObjectRef) this.L$1;
                Function1 r3 = (Function1) this.L$0;
                ResultKt.throwOnFailure(r6);
            L24:
                DragEvent r4 = (DragEvent) r6;
            L25:
                r2.element = r4;
            L10:
                if ((this.$event.element instanceof DragEvent.DragStopped) == true) goto L27;
                if ((this.$event.element instanceof DragEvent.DragCancelled) == true) goto L27;
                Object r7 = this.$event.element;
                r4 = null;
                if ((r7 instanceof DragEvent.DragDelta) == false) goto L16;
                DragEvent.DragDelta r8 = (DragEvent.DragDelta) r7;
            L17:
                if (r8 == null) goto L19;
                r3.invoke(r8);
            L19:
                r2 = this.$event;
                Channel r9 = DragGestureNode.access$getChannel$p(this.this$0);
                if (r9 == null) goto L25;
                this.L$0 = r3;
                this.L$1 = r2;
                this.label = 1;
                r6 = r9.receive((Continuation) this);
                if (r6 != r0) goto L24;
                return r0;
            L16:
                r8 = null;
            L27:
                return Unit.INSTANCE;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                ResultKt.throwOnFailure(r6);
                r3 = (Function1) this.L$0;
                goto L10
            }
        }

        C01171(DragGestureNode r1, Continuation<? super C01171> r2) {
            this.this$0 = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new C01171(this.this$0, r3);
            r0.L$0 = r2;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0093 -> B:19:0x0060). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ed -> B:19:0x0060). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f4 -> B:19:0x0060). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0106 -> B:19:0x0060). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x011a -> B:11:0x0028). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r8) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch(this.label) {
                case 0: goto L18;
                case 1: goto L17;
                case 2: goto L16;
                case 3: goto L12;
                case 4: goto L10;
                case 5: goto L7;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            CoroutineScope r1 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(r8);
        L11:
            CoroutineScope r4 = r1;
        L20:
            if (CoroutineScopeKt.isActive(r4) == false) goto L53;
            Ref.ObjectRef r2 = new Ref.ObjectRef();
            Channel r9 = DragGestureNode.access$getChannel$p(this.this$0);
            if (r9 == null) goto L28;
            this.L$0 = r4;
            this.L$1 = r2;
            this.L$2 = r2;
            this.label = 1;
            r8 = r9.receive((Continuation) this);
            if (r8 == r0) goto L51;
            Ref.ObjectRef r3 = r2;
        L27:
            DragEvent r10 = (DragEvent) r8;
        L29:
            r2.element = r10;
            if ((r3.element instanceof DragEvent.DragStarted) == false) goto L20;
            this.L$0 = r4;
            this.L$1 = r3;
            this.L$2 = null;
            this.label = 2;
            if (DragGestureNode.access$processDragStart(this.this$0, (DragEvent.DragStarted) r3.element, (Continuation) this) == r0) goto L51;
            Ref.ObjectRef r5 = r3;
            CoroutineScope r6 = r4;
        L35:
            this.L$0 = r6;     // Catch: CancellationException -> L15
            this.L$1 = r5;     // Catch: CancellationException -> L15
            this.label = 3;     // Catch: CancellationException -> L15
            if (this.this$0.drag(new C00151(r5, this.this$0, null), (Continuation) this) == r0) goto L51;
        L14:
            r4 = r6;
            if ((r5.element instanceof DragEvent.DragStopped) == false) goto L44;
            DragGestureNode r11 = this.this$0;     // Catch: CancellationException -> L48
            Object r7 = r5.element;     // Catch: CancellationException -> L48
            Intrinsics.checkNotNull(r7, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped");     // Catch: CancellationException -> L48
            this.L$0 = r4;     // Catch: CancellationException -> L48
            this.L$1 = null;     // Catch: CancellationException -> L48
            this.label = 4;     // Catch: CancellationException -> L48
            if (DragGestureNode.access$processDragStop(r11, (DragEvent.DragStopped) r7, (Continuation) this) != r0) goto L20;
        L44:
            if ((r5.element instanceof DragEvent.DragCancelled) == false) goto L20;
            this.L$0 = r4;     // Catch: CancellationException -> L48
            this.L$1 = null;     // Catch: CancellationException -> L48
            this.label = 5;     // Catch: CancellationException -> L48
            if (DragGestureNode.access$processDragCancel(this.this$0, (Continuation) this) != r0) goto L20;
        L48:
            r1 = r4;
        L49:
            this.L$0 = r1;
            this.L$1 = null;
            this.label = 6;
            if (DragGestureNode.access$processDragCancel(this.this$0, (Continuation) this) != r0) goto L11;
        L15:
            r1 = r6;
        L51:
            return r0;
        L28:
            r3 = r2;
            r10 = null;
            goto L29
        L53:
            return Unit.INSTANCE;
        L7:
            r1 = (CoroutineScope) this.L$0;
        L59:
            ResultKt.throwOnFailure(r8);     // Catch: CancellationException -> L54
        L10:
            r1 = (CoroutineScope) this.L$0;
            goto L59
        L12:
            r5 = (Ref.ObjectRef) this.L$1;
            r6 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(r8);     // Catch: CancellationException -> L15
            goto L14
        L16:
            r5 = (Ref.ObjectRef) this.L$1;
            r6 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(r8);
            goto L35
        L17:
            r2 = (Ref.ObjectRef) this.L$2;
            r3 = (Ref.ObjectRef) this.L$1;
            r4 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(r8);
            goto L27
        L18:
            ResultKt.throwOnFailure(r8);
            r4 = (CoroutineScope) this.L$0;
            goto L20
        L5:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$69kkY8rn-Fjx-mS8zLrjcAuD310, reason: not valid java name */
    public static /* synthetic */ boolean m629$r8$lambda$69kkY8rnFjxmS8zLrjcAuD310(DragGestureNode r0, PointerInputChange r1) {
        return _canDrag$lambda$0(r0, r1);
    }

    static {
    }

    public abstract Object drag(Function2<? super Function1<? super DragEvent.DragDelta, Unit>, ? super Continuation<? super Unit>, ? extends Object> r1, Continuation<? super Unit> r2);

    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public abstract void mo573onDragStartedk4lQ0M(long r1);

    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public abstract void mo574onDragStoppedTH1AsA0(long r1);

    public abstract boolean startDragImmediately();

    public static final /* synthetic */ Channel access$getChannel$p(DragGestureNode r0) {
        return r0.channel;
    }

    public static final /* synthetic */ long access$getNodeOffset$p(DragGestureNode r2) {
        return r2.nodeOffset;
    }

    public static final /* synthetic */ Orientation access$getOrientationLock$p(DragGestureNode r0) {
        return r0.orientationLock;
    }

    public static final /* synthetic */ boolean access$isListeningForEvents$p(DragGestureNode r0) {
        return r0.isListeningForEvents;
    }

    public static final /* synthetic */ Object access$processDragCancel(DragGestureNode r0, Continuation r1) {
        return r0.processDragCancel(r1);
    }

    public static final /* synthetic */ Object access$processDragStart(DragGestureNode r0, DragEvent.DragStarted r1, Continuation r2) {
        return r0.processDragStart(r1, r2);
    }

    public static final /* synthetic */ Object access$processDragStop(DragGestureNode r0, DragEvent.DragStopped r1, Continuation r2) {
        return r0.processDragStop(r1, r2);
    }

    public static final /* synthetic */ void access$setChannel$p(DragGestureNode r0, Channel r1) {
        r0.channel = r1;
    }

    public static final /* synthetic */ void access$setNodeOffset$p(DragGestureNode r0, long r1) {
        r0.nodeOffset = r1;
    }

    public static final /* synthetic */ void access$startListeningForEvents(DragGestureNode r0) {
        r0.startListeningForEvents();
    }

    public DragGestureNode(Function1<? super PointerInputChange, Boolean> r1, boolean r2, MutableInteractionSource r3, Orientation r4) {
        this.orientationLock = r4;
        this.canDrag = r1;
        this.enabled = r2;
        this.interactionSource = r3;
        this._canDrag = new DragGestureNode$$ExternalSyntheticLambda0(this);
        this.nodeOffset = Offset.Companion.getZero-F1C5BW0();
    }

    protected final Function1<PointerInputChange, Boolean> getCanDrag() {
        return this.canDrag;
    }

    protected final boolean getEnabled() {
        return this.enabled;
    }

    protected final MutableInteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    private static final boolean _canDrag$lambda$0(DragGestureNode r0, PointerInputChange r1) {
        return ((Boolean) r0.canDrag.invoke(r1)).booleanValue();
    }

    private final void startListeningForEvents() {
        this.isListeningForEvents = true;
        BuildersKt.launch$default(getCoroutineScope(), null, null, new C01171(this, null), 3, null);
    }

    public void onDetach() {
        this.isListeningForEvents = false;
        disposeInteractionSource();
        this.nodeOffset = Offset.Companion.getZero-F1C5BW0();
    }

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public void mo630onPointerEventH0pRuoY(PointerEvent r2, PointerEventPass r3, long r4) {
        if (this.enabled == true) goto L5;
    L7:
        SuspendingPointerInputModifierNode r1 = this.pointerInputNode;
        if (r1 == null) goto L11;
        r1.onPointerEvent-H0pRuoY(r2, r3, r4);
        return;
    L11:
        return;
    L5:
        if (this.pointerInputNode != null) goto L7;
        this.pointerInputNode = delegate((DelegatableNode) initializePointerInputNode());
        goto L7
    }

    private final SuspendingPointerInputModifierNode initializePointerInputNode() {
        return SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new AnonymousClass1(this));
    }

    public void onCancelPointerInput() {
        SuspendingPointerInputModifierNode r0 = this.pointerInputNode;
        if (r0 == null) goto L6;
        r0.onCancelPointerInput();
        return;
    }

    private final Object processDragStart(DragEvent.DragStarted r7, Continuation<? super Unit> r8) {
        if ((r8 instanceof C01151) == false) goto L7;
        C01151 r0 = (C01151) r8;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L16;
        if (r2 == 1) goto L15;
        if (r2 != 2) goto L14;
        DragInteraction.Start r10 = (DragInteraction.Start) r0.L$1;
        DragEvent.DragStarted r3 = (DragEvent.DragStarted) r0.L$0;
        ResultKt.throwOnFailure(r9);
    L29:
        DragInteraction.Start r11 = r10;
        r7 = r3;
    L30:
        this.dragInteraction = r11;
        mo573onDragStartedk4lQ0M(r7.m602getStartPointF1C5BW0());
        return Unit.INSTANCE;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r7 = (DragEvent.DragStarted) r0.L$0;
        ResultKt.throwOnFailure(r9);
    L23:
        r11 = new DragInteraction.Start();
        MutableInteractionSource r4 = this.interactionSource;
        if (r4 == null) goto L30;
        r0.L$0 = r7;
        r0.L$1 = r11;
        r0.label = 2;
        if (r4.emit(r11, r0) != r1) goto L28;
    L27:
        return r1;
    L28:
        r3 = r7;
        r10 = r11;
        goto L29
    L16:
        ResultKt.throwOnFailure(r9);
        DragInteraction.Start r12 = this.dragInteraction;
        if (r12 == null) goto L23;
        MutableInteractionSource r5 = this.interactionSource;
        if (r5 == null) goto L23;
        DragInteraction.Cancel r6 = new DragInteraction.Cancel(r12);
        r0.L$0 = r7;
        r0.label = 1;
        if (r5.emit(r6, r0) != r1) goto L23;
    L7:
        r0 = new C01151(this, r8);
        goto L8
    }

    private final Object processDragStop(DragEvent.DragStopped r6, Continuation<? super Unit> r7) {
        if ((r7 instanceof C01161) == false) goto L7;
        C01161 r0 = (C01161) r7;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        r6 = (DragEvent.DragStopped) r0.L$0;
        ResultKt.throwOnFailure(r8);
    L21:
        this.dragInteraction = null;
    L22:
        mo574onDragStoppedTH1AsA0(r6.m603getVelocity9UxMQ8M());
        return Unit.INSTANCE;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r8);
        DragInteraction.Start r9 = this.dragInteraction;
        if (r9 == null) goto L22;
        MutableInteractionSource r3 = this.interactionSource;
        if (r3 == null) goto L21;
        DragInteraction.Stop r4 = new DragInteraction.Stop(r9);
        r0.L$0 = r6;
        r0.label = 1;
        if (r3.emit(r4, r0) != r1) goto L21;
        return r1;
    L7:
        r0 = new C01161(this, r7);
        goto L8
    }

    private final Object processDragCancel(Continuation<? super Unit> r6) {
        if ((r6 instanceof C01141) == false) goto L7;
        C01141 r0 = (C01141) r6;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        ResultKt.throwOnFailure(r7);
    L21:
        this.dragInteraction = null;
    L22:
        mo574onDragStoppedTH1AsA0(Velocity.Companion.getZero-9UxMQ8M());
        return Unit.INSTANCE;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r7);
        DragInteraction.Start r8 = this.dragInteraction;
        if (r8 == null) goto L22;
        MutableInteractionSource r3 = this.interactionSource;
        if (r3 == null) goto L21;
        DragInteraction.Cancel r4 = new DragInteraction.Cancel(r8);
        r0.label = 1;
        if (r3.emit(r4, r0) != r1) goto L21;
        return r1;
    L7:
        r0 = new C01141(this, r6);
        goto L8
    }

    public final void disposeInteractionSource() {
        DragInteraction.Start r0 = this.dragInteraction;
        if (r0 == null) goto L9;
        MutableInteractionSource r1 = this.interactionSource;
        if (r1 == null) goto L7;
        r1.tryEmit(new DragInteraction.Cancel(r0));
    L7:
        this.dragInteraction = null;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void update$default(DragGestureNode r0, Function1 r1, boolean r2, MutableInteractionSource r3, Orientation r4, boolean r5, int r6, Object r7) {
        if (r7 != null) goto L21;
        if ((r6 & 1) == 0) goto L7;
        r1 = r0.canDrag;
    L7:
        if ((r6 & 2) == 0) goto L10;
        r2 = r0.enabled;
    L10:
        if ((r6 & 4) == 0) goto L13;
        r3 = r0.interactionSource;
    L13:
        if ((r6 & 8) == 0) goto L16;
        r4 = r0.orientationLock;
    L16:
        if ((r6 & 16) == 0) goto L18;
        r5 = false;
    L18:
        Orientation r8 = r4;
        boolean r9 = r5;
        MutableInteractionSource r10 = r3;
        Function1 r11 = r1;
        r0.update(r11, r2, r10, r8, r9);
        return;
    L21:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
    }

    public final void update(Function1<? super PointerInputChange, Boolean> r2, boolean r3, MutableInteractionSource r4, Orientation r5, boolean r6) {
        this.canDrag = r2;
        boolean r0 = true;
        if (this.enabled == r3) goto L12;
        this.enabled = r3;
        if (r3 == true) goto L10;
        disposeInteractionSource();
        SuspendingPointerInputModifierNode r7 = this.pointerInputNode;
        if (r7 == null) goto L9;
        undelegate((DelegatableNode) r7);
    L9:
        this.pointerInputNode = null;
    L10:
        r6 = true;
    L12:
        if (Intrinsics.areEqual(this.interactionSource, r4) == true) goto L15;
        disposeInteractionSource();
        this.interactionSource = r4;
    L15:
        if (this.orientationLock == r5) goto L17;
        this.orientationLock = r5;
    L18:
        if (r0 == false) goto L23;
        SuspendingPointerInputModifierNode r1 = this.pointerInputNode;
        if (r1 == null) goto L24;
        r1.resetPointerInputHandler();
        return;
    L24:
        return;
    L23:
        return;
    L17:
        r0 = r6;
        goto L18
    }
}
