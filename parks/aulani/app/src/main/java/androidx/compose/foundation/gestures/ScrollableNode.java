package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.autofill.HintConstants;
import androidx.compose.animation.SplineBasedDecayKt;
import androidx.compose.foundation.FocusedBoundsObserverNode;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.focus.FocusTargetModifierNodeKt;
import androidx.compose.ui.focus.Focusability;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Velocity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005BO\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u00104\u001a\u0002052\u0006\u00106\u001a\u00020.H\u0016¢\u0006\u0004\b7\u00108JM\u00109\u001a\u0002052=\u0010:\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110<¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(=\u0012\u0004\u0012\u0002050;\u0012\n\u0012\b\u0012\u0004\u0012\u0002050/\u0012\u0006\u0012\u0004\u0018\u0001000'H\u0096@¢\u0006\u0002\u0010>J\u0017\u0010?\u001a\u0002052\u0006\u0010@\u001a\u00020.H\u0016¢\u0006\u0004\bA\u00108J\u0017\u0010B\u001a\u0002052\u0006\u0010C\u001a\u00020DH\u0016¢\u0006\u0004\bE\u00108J\u0017\u0010F\u001a\u0002052\u0006\u0010C\u001a\u00020DH\u0002¢\u0006\u0004\bG\u00108J\b\u0010H\u001a\u00020\u000fH\u0016J\b\u0010I\u001a\u000205H\u0002JN\u0010J\u001a\u0002052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\b\u0010K\u001a\u000205H\u0016J\b\u0010L\u001a\u000205H\u0002J\b\u0010M\u001a\u000205H\u0016J\u0017\u0010N\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020PH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020PH\u0016¢\u0006\u0004\bT\u0010RJ'\u0010U\u001a\u0002052\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J\f\u0010^\u001a\u000205*\u00020_H\u0016J\b\u0010`\u001a\u000205H\u0002J\b\u0010a\u001a\u000205H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010&\u001a4\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u000f\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010-\u001a \b\u0001\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0/\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010'X\u0082\u000e¢\u0006\u0004\n\u0002\u00101R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableNode;", "Landroidx/compose/foundation/gestures/DragGestureNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/foundation/gestures/OnScrollChangedDispatcher;", "state", "Landroidx/compose/foundation/gestures/ScrollableState;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "", "reverseDirection", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "bringIntoViewSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "<init>", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "nestedScrollDispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "scrollableContainerNode", "Landroidx/compose/foundation/gestures/ScrollableContainerNode;", "defaultFlingBehavior", "Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "scrollingLogic", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "nestedScrollConnection", "Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "contentInViewNode", "Landroidx/compose/foundation/gestures/ContentInViewNode;", "scrollByAction", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "x", "y", "scrollByOffsetAction", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "mouseWheelScrollingLogic", "Landroidx/compose/foundation/gestures/MouseWheelScrollingLogic;", "dispatchScrollDeltaInfo", "", "delta", "dispatchScrollDeltaInfo-k-4lQ0M", "(J)V", "drag", "forEachDelta", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "dragDelta", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDragStarted", "startedPosition", "onDragStarted-k-4lQ0M", "onDragStopped", "velocity", "Landroidx/compose/ui/unit/Velocity;", "onDragStopped-TH1AsA0", "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0", "startDragImmediately", "ensureMouseWheelScrollNodeInitialized", "update", "onAttach", "updateDefaultFlingBehavior", "onDensityChange", "onKeyEvent", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "onKeyEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "onPreKeyEvent", "onPreKeyEvent-ZmokQxo", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "setScrollSemanticsActions", "clearScrollSemanticsActions", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScrollableNode extends DragGestureNode implements KeyInputModifierNode, SemanticsModifierNode, CompositionLocalConsumerModifierNode, OnScrollChangedDispatcher {
    public static final int $stable = 8;
    private final ContentInViewNode contentInViewNode;
    private final DefaultFlingBehavior defaultFlingBehavior;
    private FlingBehavior flingBehavior;
    private MouseWheelScrollingLogic mouseWheelScrollingLogic;
    private final ScrollableNestedScrollConnection nestedScrollConnection;
    private final NestedScrollDispatcher nestedScrollDispatcher;
    private OverscrollEffect overscrollEffect;
    private Function2<? super Float, ? super Float, Boolean> scrollByAction;
    private Function2<? super Offset, ? super Continuation<? super Offset>, ? extends Object> scrollByOffsetAction;
    private final ScrollableContainerNode scrollableContainerNode;
    private final ScrollingLogic scrollingLogic;
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$ensureMouseWheelScrollNodeInitialized$1, reason: invalid class name */
    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2<Velocity, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass1(Object r8) {
            super(2, r8, ScrollableNode.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
            return m724invokesFctU(((Velocity) r3).unbox-impl(), (Continuation) r4);
        }

        /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
        public final Object m724invokesFctU(long r1, Continuation<? super Unit> r3) {
            return ScrollableNode.access$ensureMouseWheelScrollNodeInitialized$onWheelScrollStopped((ScrollableNode) this.receiver, r1, r3);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2, reason: invalid class name */
    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/geometry/Offset;", "offset"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", i = {}, l = {532}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Offset, Continuation<? super Offset>, Object> {
        /* synthetic */ long J$0;
        int label;
        final /* synthetic */ ScrollableNode this$0;

        AnonymousClass2(ScrollableNode r1, Continuation<? super AnonymousClass2> r2) {
            this.this$0 = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new AnonymousClass2(this.this$0, r3);
            r0.J$0 = ((Offset) r2).unbox-impl();
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
            return m725invoke3MmeM6k(((Offset) r3).unbox-impl(), (Continuation) r4);
        }

        /* JADX INFO: renamed from: invoke-3MmeM6k, reason: not valid java name */
        public final Object m725invoke3MmeM6k(long r1, Continuation<? super Offset> r3) {
            return create(Offset.box-impl(r1), r3).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r6) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L9;
            if (r1 != 1) goto L8;
            ResultKt.throwOnFailure(r6);
            return r6;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            ResultKt.throwOnFailure(r6);
            long r3 = this.J$0;
            this.label = 1;
            Object r5 = ScrollableKt.m717access$semanticsScrollByd4ec7I(ScrollableNode.access$getScrollingLogic$p(this.this$0), r3, (Continuation) this);
            if (r5 != r0) goto L12;
            return r0;
        L12:
            return r5;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$Z7sOx6uZf3o5xvX2YW7gu33oMH8(ScrollableNode r0, LayoutCoordinates r1) {
        return _init_$lambda$1(r0, r1);
    }

    public static /* synthetic */ boolean $r8$lambda$a_eEEi4VkmksU2Ig7bNm2GkJmd8(ScrollableNode r0) {
        return scrollingLogic$lambda$0(r0);
    }

    public static /* synthetic */ boolean $r8$lambda$xAR9T2uQY6CMKuPGYq3Jywf55mI(ScrollableNode r0, float r1, float r2) {
        return setScrollSemanticsActions$lambda$6(r0, r1, r2);
    }

    static {
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public void mo573onDragStartedk4lQ0M(long r1) {
    }

    /* JADX INFO: renamed from: onPreKeyEvent-ZmokQxo, reason: not valid java name */
    public boolean m723onPreKeyEventZmokQxo(KeyEvent r1) {
        return false;
    }

    public static final /* synthetic */ Object access$ensureMouseWheelScrollNodeInitialized$onWheelScrollStopped(ScrollableNode r0, long r1, Continuation r3) {
        return ensureMouseWheelScrollNodeInitialized$onWheelScrollStopped(r0, r1, r3);
    }

    public static final /* synthetic */ ScrollingLogic access$getScrollingLogic$p(ScrollableNode r0) {
        return r0.scrollingLogic;
    }

    public ScrollableNode(ScrollableState r13, OverscrollEffect r14, FlingBehavior r15, Orientation r16, boolean r17, boolean r18, MutableInteractionSource r19, BringIntoViewSpec r20) {
        super(ScrollableKt.getCanDragCalculation(), r17, r19, r16);
        this.overscrollEffect = r14;
        this.flingBehavior = r15;
        NestedScrollDispatcher r6 = new NestedScrollDispatcher();
        this.nestedScrollDispatcher = r6;
        this.scrollableContainerNode = delegate((DelegatableNode) new ScrollableContainerNode(r17));
        MotionDurationScale r10 = null;
        DefaultFlingBehavior r110 = new DefaultFlingBehavior(SplineBasedDecayKt.splineBasedDecay(ScrollableKt.getUnityDensity()), r10, 2, r10);
        this.defaultFlingBehavior = r110;
        OverscrollEffect r2 = this.overscrollEffect;
        DefaultFlingBehavior r111 = this.flingBehavior;
        if (r111 != null) goto L5;
        r111 = r110;
    L5:
        ScrollingLogic r0 = new ScrollingLogic(r13, r2, r111, r16, r18, r6, this, new ScrollableNode$$ExternalSyntheticLambda0(this));
        this.scrollingLogic = r0;
        ScrollableNestedScrollConnection r112 = new ScrollableNestedScrollConnection(r0, r17);
        this.nestedScrollConnection = r112;
        ContentInViewNode r113 = delegate((DelegatableNode) new ContentInViewNode(r16, r0, r18, r20));
        this.contentInViewNode = r113;
        delegate(NestedScrollNodeKt.nestedScrollModifierNode(r112, r6));
        delegate((DelegatableNode) FocusTargetModifierNodeKt.FocusTargetModifierNode-PYyLHbc$default(Focusability.Companion.getNever-LCbbffg(), null, 2, null));
        delegate((DelegatableNode) new BringIntoViewResponderNode(r113));
        delegate((DelegatableNode) new FocusedBoundsObserverNode(new ScrollableNode$$ExternalSyntheticLambda1(this)));
    }

    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    private static final boolean scrollingLogic$lambda$0(ScrollableNode r0) {
        return r0.isAttached();
    }

    private static final Unit _init_$lambda$1(ScrollableNode r0, LayoutCoordinates r1) {
        r0.contentInViewNode.onFocusBoundsChanged(r1);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.OnScrollChangedDispatcher
    /* JADX INFO: renamed from: dispatchScrollDeltaInfo-k-4lQ0M */
    public void mo664dispatchScrollDeltaInfok4lQ0M(long r2) {
        if (isAttached() == true) goto L5;
        return;
    L5:
        DelegatableNodeKt.dispatchOnScrollChanged-Uv8p0NA((DelegatableNode) this, r2);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(Function2<? super Function1<? super DragEvent.DragDelta, Unit>, ? super Continuation<? super Unit>, ? extends Object> r4, Continuation<? super Unit> r5) {
        ScrollingLogic r3 = this.scrollingLogic;
        Object r6 = r3.scroll(MutatePriority.UserInput, new ScrollableNode$drag$2$1(r4, r3, null), r5);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r6;
    L6:
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public void mo574onDragStoppedTH1AsA0(long r8) {
        BuildersKt.launch$default(this.nestedScrollDispatcher.getCoroutineScope(), null, null, new ScrollableNode$onDragStopped$1(this, r8, null), 3, null);
    }

    /* JADX INFO: renamed from: onWheelScrollStopped-TH1AsA0, reason: not valid java name */
    private final void m721onWheelScrollStoppedTH1AsA0(long r8) {
        BuildersKt.launch$default(this.nestedScrollDispatcher.getCoroutineScope(), null, null, new ScrollableNode$onWheelScrollStopped$1(this, r8, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
        return this.scrollingLogic.shouldScrollImmediately();
    }

    private final void ensureMouseWheelScrollNodeInitialized() {
        if (this.mouseWheelScrollingLogic != null) goto L5;
        this.mouseWheelScrollingLogic = new MouseWheelScrollingLogic(this.scrollingLogic, AndroidScrollable_androidKt.platformScrollConfig(this), new AnonymousClass1(this), DelegatableNodeKt.requireDensity((DelegatableNode) this));
    L5:
        MouseWheelScrollingLogic r0 = this.mouseWheelScrollingLogic;
        if (r0 == null) goto L9;
        r0.startReceivingMouseWheelEvents(getCoroutineScope());
        return;
    }

    private static final /* synthetic */ Object ensureMouseWheelScrollNodeInitialized$onWheelScrollStopped(ScrollableNode r0, long r1, Continuation r3) {
        r0.m721onWheelScrollStoppedTH1AsA0(r1);
        return Unit.INSTANCE;
    }

    public final void update(ScrollableState r15, Orientation r16, OverscrollEffect r17, boolean r18, boolean r19, FlingBehavior r20, MutableInteractionSource r21, BringIntoViewSpec r22) {
        if (getEnabled() == r18) goto L5;
        this.nestedScrollConnection.setEnabled(r18);
        this.scrollableContainerNode.update(r18);
        boolean r1 = true;
    L6:
        boolean r6 = r1;
        if (r20 != null) goto L9;
        FlingBehavior r12 = this.defaultFlingBehavior;
    L10:
        boolean r5 = this.scrollingLogic.update(r15, r16, r17, r19, r12, this.nestedScrollDispatcher);
        this.contentInViewNode.update(r16, r19, r22);
        this.overscrollEffect = r17;
        this.flingBehavior = r20;
        Function1<PointerInputChange, Boolean> r2 = ScrollableKt.getCanDragCalculation();
        if (this.scrollingLogic.isVertical() == false) goto L13;
        Orientation r110 = Orientation.Vertical;
    L14:
        update(r2, r18, r21, r110, r5);
        if (r6 == false) goto L18;
        clearScrollSemanticsActions();
        SemanticsModifierNodeKt.invalidateSemantics(this);
        return;
    L18:
        return;
    L13:
        r110 = Orientation.Horizontal;
        goto L14
    L9:
        r12 = r20;
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    public void onAttach() {
        updateDefaultFlingBehavior();
        MouseWheelScrollingLogic r0 = this.mouseWheelScrollingLogic;
        if (r0 == null) goto L6;
        r0.updateDensity(DelegatableNodeKt.requireDensity((DelegatableNode) this));
        return;
    }

    private final void updateDefaultFlingBehavior() {
        if (isAttached() == true) goto L5;
        return;
    L5:
        Density r0 = DelegatableNodeKt.requireDensity((DelegatableNode) this);
        this.defaultFlingBehavior.updateDensity(r0);
    }

    public void onDensityChange() {
        onCancelPointerInput();
        updateDefaultFlingBehavior();
        MouseWheelScrollingLogic r0 = this.mouseWheelScrollingLogic;
        if (r0 == null) goto L6;
        r0.updateDensity(DelegatableNodeKt.requireDensity((DelegatableNode) this));
        return;
    }

    /* JADX INFO: renamed from: onKeyEvent-ZmokQxo, reason: not valid java name */
    public boolean m722onKeyEventZmokQxo(KeyEvent r10) {
        if (getEnabled() == true) goto L5;
        return false;
    L5:
        if (Key.equals-impl0(KeyEvent_androidKt.getKey-ZmokQxo(r10), Key.Companion.getPageDown-EK5gGoQ()) == true) goto L9;
        if (Key.equals-impl0(KeyEvent_androidKt.getKey-ZmokQxo(r10), Key.Companion.getPageUp-EK5gGoQ()) == true) goto L9;
        return false;
    L9:
        if (KeyEventType.equals-impl0(KeyEvent_androidKt.getType-ZmokQxo(r10), KeyEventType.Companion.getKeyDown-CS__XNY()) == true) goto L11;
        return false;
    L11:
        if (KeyEvent_androidKt.isCtrlPressed-ZmokQxo(r10) == false) goto L13;
        return false;
    L13:
        if (this.scrollingLogic.isVertical() == false) goto L19;
        int r0 = (int) (this.contentInViewNode.m593getViewportSizeYbymL2g$foundation_release() & 4294967295L);
        if (Key.equals-impl0(KeyEvent_androidKt.getKey-ZmokQxo(r10), Key.Companion.getPageUp-EK5gGoQ()) == false) goto L17;
        float r11 = r0;
    L18:
        long r1 = Offset.constructor-impl((Float.floatToRawIntBits(0.0f) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(r11))));
    L24:
        BuildersKt.launch$default(getCoroutineScope(), null, null, new ScrollableNode$onKeyEvent$1(this, r1, null), 3, null);
        return true;
    L17:
        r11 = -r0;
        goto L18
    L19:
        int r2 = (int) (this.contentInViewNode.m593getViewportSizeYbymL2g$foundation_release() >> 32);
        if (Key.equals-impl0(KeyEvent_androidKt.getKey-ZmokQxo(r10), Key.Companion.getPageUp-EK5gGoQ()) == false) goto L22;
        float r12 = r2;
    L23:
        long r5 = Float.floatToRawIntBits(r12);
        r1 = Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (r5 << 32));
        goto L24
    L22:
        r12 = -r2;
        goto L23
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo630onPointerEventH0pRuoY(PointerEvent r6, PointerEventPass r7, long r8) {
        List r0 = r6.getChanges();
        int r1 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        PointerInputChange r3 = (PointerInputChange) r0.get(r2);
        if (((Boolean) getCanDrag().invoke(r3)).booleanValue() == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        super.mo630onPointerEventH0pRuoY(r6, r7, r8);
    L9:
        if (getEnabled() == true) goto L11;
        return;
    L11:
        if (r7 == PointerEventPass.Initial) goto L13;
    L15:
        MouseWheelScrollingLogic r5 = this.mouseWheelScrollingLogic;
        if (r5 == null) goto L22;
        r5.m655onPointerEventH0pRuoY(r6, r7, r8);
        return;
    L22:
        return;
    L13:
        if (PointerEventType.equals-impl0(r6.getType-7fucELk(), PointerEventType.Companion.getScroll-7fucELk()) == false) goto L15;
        ensureMouseWheelScrollNodeInitialized();
        goto L15
    }

    public void applySemantics(SemanticsPropertyReceiver r4) {
        if (getEnabled() == true) goto L5;
    L9:
        Function2<? super Float, ? super Float, Boolean> r0 = this.scrollByAction;
        if (r0 == null) goto L12;
        SemanticsPropertiesKt.scrollBy$default(r4, null, r0, 1, null);
    L12:
        Function2<? super Offset, ? super Continuation<? super Offset>, ? extends Object> r3 = this.scrollByOffsetAction;
        if (r3 == null) goto L16;
        SemanticsPropertiesKt.scrollByOffset(r4, r3);
        return;
    L16:
        return;
    L5:
        if (this.scrollByAction != null) goto L7;
    L8:
        setScrollSemanticsActions();
        goto L9
    L7:
        if (this.scrollByOffsetAction != null) goto L9;
        goto L8
    }

    private final void setScrollSemanticsActions() {
        this.scrollByAction = new ScrollableNode$$ExternalSyntheticLambda2(this);
        this.scrollByOffsetAction = new AnonymousClass2(this, null);
    }

    private static final boolean setScrollSemanticsActions$lambda$6(ScrollableNode r6, float r7, float r8) {
        BuildersKt.launch$default(r6.getCoroutineScope(), null, null, new ScrollableNode$setScrollSemanticsActions$1$1(r6, r7, r8, null), 3, null);
        return true;
    }

    private final void clearScrollSemanticsActions() {
        this.scrollByAction = null;
        this.scrollByOffsetAction = null;
    }
}
