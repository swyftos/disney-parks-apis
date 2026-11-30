package androidx.compose.foundation.gestures;

import androidx.autofill.HintConstants;
import androidx.compose.animation.SplineBasedDecayKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: Scrollable2D.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJM\u0010)\u001a\u00020*2=\u0010+\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110-¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020*0,\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0&\u0012\u0006\u0012\u0004\u0018\u00010'0\u001eH\u0096@¢\u0006\u0002\u0010/J\u0017\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020%H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020*2\u0006\u00105\u001a\u000206H\u0016¢\u0006\u0004\b7\u00103J\b\u00108\u001a\u00020\u000bH\u0016J4\u00109\u001a\u00020*2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\b\u0010:\u001a\u00020*H\u0016J\b\u0010;\u001a\u00020*H\u0002J\b\u0010<\u001a\u00020*H\u0016J'\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\f\u0010F\u001a\u00020**\u00020GH\u0016J\b\u0010H\u001a\u00020*H\u0002J\b\u0010I\u001a\u00020*H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\u001d\u001a4\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010$\u001a \b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0&\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010(¨\u0006J"}, d2 = {"Landroidx/compose/foundation/gestures/Scrollable2DNode;", "Landroidx/compose/foundation/gestures/DragGestureNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "state", "Landroidx/compose/foundation/gestures/Scrollable2DState;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "<init>", "(Landroidx/compose/foundation/gestures/Scrollable2DState;Landroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;)V", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "nestedScrollDispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "scrollableContainerNode", "Landroidx/compose/foundation/gestures/ScrollableContainerNode;", "defaultFlingBehavior", "Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "scrollingLogic", "Landroidx/compose/foundation/gestures/ScrollingLogic2D;", "nestedScrollConnection", "Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "scrollByAction", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "x", "y", "scrollByOffsetAction", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "drag", "", "forEachDelta", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "dragDelta", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDragStarted", "startedPosition", "onDragStarted-k-4lQ0M", "(J)V", "onDragStopped", "velocity", "Landroidx/compose/ui/unit/Velocity;", "onDragStopped-TH1AsA0", "startDragImmediately", "update", "onAttach", "updateDefaultFlingBehavior", "onDensityChange", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "setScrollSemanticsActions", "clearScrollSemanticsActions", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Scrollable2DNode extends DragGestureNode implements SemanticsModifierNode, CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private final DefaultFlingBehavior defaultFlingBehavior;
    private FlingBehavior flingBehavior;
    private final ScrollableNestedScrollConnection nestedScrollConnection;
    private final NestedScrollDispatcher nestedScrollDispatcher;
    private OverscrollEffect overscrollEffect;
    private Function2<? super Float, ? super Float, Boolean> scrollByAction;
    private Function2<? super Offset, ? super Continuation<? super Offset>, ? extends Object> scrollByOffsetAction;
    private final ScrollableContainerNode scrollableContainerNode;
    private final ScrollingLogic2D scrollingLogic;
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.Scrollable2DNode$setScrollSemanticsActions$2, reason: invalid class name */
    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/geometry/Offset;", "offset"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.Scrollable2DNode$setScrollSemanticsActions$2", f = "Scrollable2D.kt", i = {}, l = {290}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Offset, Continuation<? super Offset>, Object> {
        /* synthetic */ long J$0;
        int label;
        final /* synthetic */ Scrollable2DNode this$0;

        AnonymousClass2(Scrollable2DNode r1, Continuation<? super AnonymousClass2> r2) {
            this.this$0 = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new AnonymousClass2(this.this$0, r3);
            r0.J$0 = ((Offset) r2).unbox-impl();
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
            return m715invoke3MmeM6k(((Offset) r3).unbox-impl(), (Continuation) r4);
        }

        /* JADX INFO: renamed from: invoke-3MmeM6k, reason: not valid java name */
        public final Object m715invoke3MmeM6k(long r1, Continuation<? super Offset> r3) {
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
            Object r5 = Scrollable2DKt.m709access$semanticsScrollByd4ec7I(Scrollable2DNode.access$getScrollingLogic$p(this.this$0), r3, (Continuation) this);
            if (r5 != r0) goto L12;
            return r0;
        L12:
            return r5;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$Rt_mzYHHL_6214JchIPAq_eqEoQ(Scrollable2DNode r0) {
        return scrollingLogic$lambda$0(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$XUD2-wuFgls4MNsP2bxPn6fUNaI, reason: not valid java name */
    public static /* synthetic */ boolean m713$r8$lambda$XUD2wuFgls4MNsP2bxPn6fUNaI(Scrollable2DNode r0, float r1, float r2) {
        return setScrollSemanticsActions$lambda$5(r0, r1, r2);
    }

    static {
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public void mo573onDragStartedk4lQ0M(long r1) {
    }

    public static final /* synthetic */ ScrollingLogic2D access$getScrollingLogic$p(Scrollable2DNode r0) {
        return r0.scrollingLogic;
    }

    public Scrollable2DNode(Scrollable2DState r9, OverscrollEffect r10, FlingBehavior r11, boolean r12, MutableInteractionSource r13) {
        MotionDurationScale r1 = null;
        super(ScrollableKt.getCanDragCalculation(), r12, r13, null);
        this.overscrollEffect = r10;
        this.flingBehavior = r11;
        NestedScrollDispatcher r6 = new NestedScrollDispatcher();
        this.nestedScrollDispatcher = r6;
        this.scrollableContainerNode = delegate((DelegatableNode) new ScrollableContainerNode(r12));
        DefaultFlingBehavior r14 = new DefaultFlingBehavior(SplineBasedDecayKt.splineBasedDecay(ScrollableKt.getUnityDensity()), r1, 2, r1);
        this.defaultFlingBehavior = r14;
        OverscrollEffect r4 = this.overscrollEffect;
        DefaultFlingBehavior r15 = this.flingBehavior;
        if (r15 != null) goto L5;
        r15 = r14;
    L5:
        ScrollingLogic2D r2 = new ScrollingLogic2D(r9, r4, r15, r6, new Scrollable2DNode$$ExternalSyntheticLambda1(this));
        this.scrollingLogic = r2;
        ScrollableNestedScrollConnection r16 = new ScrollableNestedScrollConnection(r2, r12);
        this.nestedScrollConnection = r16;
        delegate(NestedScrollNodeKt.nestedScrollModifierNode(r16, r6));
    }

    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    private static final boolean scrollingLogic$lambda$0(Scrollable2DNode r0) {
        return r0.isAttached();
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(Function2<? super Function1<? super DragEvent.DragDelta, Unit>, ? super Continuation<? super Unit>, ? extends Object> r4, Continuation<? super Unit> r5) {
        Object r3 = this.scrollingLogic.scroll(MutatePriority.UserInput, new Scrollable2DNode$drag$2$1(r4, null), r5);
        if (r3 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r3;
    L6:
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public void mo574onDragStoppedTH1AsA0(long r8) {
        BuildersKt.launch$default(this.nestedScrollDispatcher.getCoroutineScope(), null, null, new Scrollable2DNode$onDragStopped$1(this, r8, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
        return this.scrollingLogic.shouldScrollImmediately();
    }

    public final void update(Scrollable2DState r11, OverscrollEffect r12, boolean r13, FlingBehavior r14, MutableInteractionSource r15) {
        if (getEnabled() == r13) goto L5;
        this.nestedScrollConnection.setEnabled(r13);
        this.scrollableContainerNode.update(r13);
        boolean r4 = true;
    L6:
        boolean r9 = r4;
        if (r14 != null) goto L9;
        DefaultFlingBehavior r5 = this.defaultFlingBehavior;
    L10:
        boolean r6 = this.scrollingLogic.update(r11, r12, r5, this.nestedScrollDispatcher);
        this.overscrollEffect = r12;
        this.flingBehavior = r14;
        DragGestureNode.update$default(this, ScrollableKt.getCanDragCalculation(), r13, r15, null, r6, 8, null);
        if (r9 == false) goto L14;
        clearScrollSemanticsActions();
        SemanticsModifierNodeKt.invalidateSemantics(this);
        return;
    L14:
        return;
    L9:
        r5 = r14;
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    public void onAttach() {
        updateDefaultFlingBehavior();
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
        return;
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
        this.scrollByAction = new Scrollable2DNode$$ExternalSyntheticLambda0(this);
        this.scrollByOffsetAction = new AnonymousClass2(this, null);
    }

    private static final boolean setScrollSemanticsActions$lambda$5(Scrollable2DNode r6, float r7, float r8) {
        BuildersKt.launch$default(r6.getCoroutineScope(), null, null, new Scrollable2DNode$setScrollSemanticsActions$1$1(r6, r7, r8, null), 3, null);
        return true;
    }

    private final void clearScrollSemanticsActions() {
        this.scrollByAction = null;
        this.scrollByOffsetAction = null;
    }
}
