package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u00018\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u001b\u001a\u00020\u001c*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u00020\u001c*\u00020\u001c¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u00020\u001d*\u00020\u001c¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u00020'*\u00020\u001d¢\u0006\u0004\b(\u0010\u001fJ\u0013\u0010#\u001a\u00020\u001d*\u00020'H\u0002¢\u0006\u0004\b)\u0010%J\u0013\u0010*\u001a\u00020'*\u00020'H\u0002¢\u0006\u0004\b+\u0010\"J\u001b\u0010,\u001a\u00020'*\u00020'2\u0006\u0010-\u001a\u00020\u001dH\u0002¢\u0006\u0004\b.\u0010/J\n\u00100\u001a\u00020\u001d*\u00020\u001dJ\u0011\u00100\u001a\u00020\u001c*\u00020\u001c¢\u0006\u0004\b1\u0010\"J#\u0010<\u001a\u00020\u001c*\u0002062\u0006\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u000203H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u001c2\u0006\u0010D\u001a\u00020\u001cH\u0016¢\u0006\u0004\bE\u0010\"J\u0017\u0010F\u001a\u00020\u001c2\u0006\u0010D\u001a\u00020\u001cH\u0002¢\u0006\u0004\bG\u0010\"J \u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020'2\u0006\u0010K\u001a\u00020\u000bH\u0086@¢\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u001dH\u0002J\u0018\u0010P\u001a\u00020'2\u0006\u0010Q\u001a\u00020'H\u0096@¢\u0006\u0004\bR\u0010SJ\u0006\u0010T\u001a\u00020\u000bJA\u0010D\u001a\u00020I2\b\b\u0002\u0010U\u001a\u00020V2'\u0010W\u001a#\b\u0001\u0012\u0004\u0012\u00020Y\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0Z\u0012\u0006\u0012\u0004\u0018\u00010[0X¢\u0006\u0002\b\\H\u0086@¢\u0006\u0002\u0010]J8\u0010,\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010^\u001a\u00020\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0010\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0004\n\u0002\u00104R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0004\n\u0002\u00109R\u001a\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0;X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010A\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u001a¨\u0006_"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollingLogic;", "Landroidx/compose/foundation/gestures/ScrollLogic;", "scrollableState", "Landroidx/compose/foundation/gestures/ScrollableState;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "reverseDirection", "", "nestedScrollDispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "onScrollChangedDispatcher", "Landroidx/compose/foundation/gestures/OnScrollChangedDispatcher;", "isScrollableNodeAttached", "Lkotlin/Function0;", "<init>", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;Landroidx/compose/foundation/gestures/OnScrollChangedDispatcher;Lkotlin/jvm/functions/Function0;)V", "getScrollableState", "()Landroidx/compose/foundation/gestures/ScrollableState;", "setScrollableState", "(Landroidx/compose/foundation/gestures/ScrollableState;)V", "value", "isFlinging", "()Z", "toOffset", "Landroidx/compose/ui/geometry/Offset;", "", "toOffset-tuRUvjQ", "(F)J", "singleAxisOffset", "singleAxisOffset-MK-Hz9U", "(J)J", "toFloat", "toFloat-k-4lQ0M", "(J)F", "toVelocity", "Landroidx/compose/ui/unit/Velocity;", "toVelocity-adjELrA", "toFloat-TH1AsA0", "singleAxisVelocity", "singleAxisVelocity-AH228Gc", "update", "newValue", "update-QWom1Mo", "(JF)J", "reverseIfNeeded", "reverseIfNeeded-MK-Hz9U", "latestScrollSource", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "I", "outerStateScope", "Landroidx/compose/foundation/gestures/ScrollScope;", "nestedScrollScope", "androidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1", "Landroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1;", "performScrollForOverscroll", "Lkotlin/Function1;", "performScroll", "delta", "source", "performScroll-3eAAhYA", "(Landroidx/compose/foundation/gestures/ScrollScope;JI)J", "shouldDispatchOverscroll", "getShouldDispatchOverscroll", "performRawScroll", "scroll", "performRawScroll-MK-Hz9U", "dispatchRawDelta", "dispatchRawDelta-MK-Hz9U", "onScrollStopped", "", "initialVelocity", "isMouseWheel", "onScrollStopped-BMRW4eQ", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldCancelFling", "pixels", "doFlingAnimation", "available", "doFlingAnimation-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldScrollImmediately", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/NestedScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isVertical", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScrollingLogic implements ScrollLogic {
    public static final int $stable = 8;
    private FlingBehavior flingBehavior;
    private boolean isFlinging;
    private final Function0<Boolean> isScrollableNodeAttached;
    private int latestScrollSource;
    private NestedScrollDispatcher nestedScrollDispatcher;
    private final ScrollingLogic$nestedScrollScope$1 nestedScrollScope;
    private OnScrollChangedDispatcher onScrollChangedDispatcher;
    private Orientation orientation;
    private ScrollScope outerStateScope;
    private OverscrollEffect overscrollEffect;
    private final Function1<Offset, Offset> performScrollForOverscroll;
    private boolean reverseDirection;
    private ScrollableState scrollableState;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollingLogic$scroll$2, reason: invalid class name */
    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", f = "Scrollable.kt", i = {}, l = {861}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<NestedScrollScope, Continuation<? super Unit>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ScrollingLogic this$0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ScrollingLogic r1, Function2<? super NestedScrollScope, ? super Continuation<? super Unit>, ? extends Object> r2, Continuation<? super AnonymousClass2> r3) {
            this.this$0 = r1;
            this.$block = r2;
            super(2, r3);
        }

        public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
            Continuation<Unit> r0 = new AnonymousClass2(this.this$0, this.$block, r4);
            r0.L$0 = r3;
            return r0;
        }

        public final Object invoke(ScrollScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((ScrollScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r4) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r4);
        L12:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r4);
            ScrollScope r5 = (ScrollScope) this.L$0;
            ScrollingLogic.access$setOuterStateScope$p(this.this$0, r5);
            Function2<NestedScrollScope, Continuation<? super Unit>, Object> r6 = this.$block;
            ScrollingLogic$nestedScrollScope$1 r2 = ScrollingLogic.access$getNestedScrollScope$p(this.this$0);
            this.label = 1;
            if (r6.invoke(r2, this) != r0) goto L12;
            return r0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$mPVMx9V3nB-pBTwvP9PiftCPPyE, reason: not valid java name */
    public static /* synthetic */ Offset m726$r8$lambda$mPVMx9V3nBpBTwvP9PiftCPPyE(ScrollingLogic r0, Offset r1) {
        return performScrollForOverscroll$lambda$1(r0, r1);
    }

    static {
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1] */
    public ScrollingLogic(ScrollableState r1, OverscrollEffect r2, FlingBehavior r3, Orientation r4, boolean r5, NestedScrollDispatcher r6, OnScrollChangedDispatcher r7, Function0<Boolean> r8) {
        this.scrollableState = r1;
        this.overscrollEffect = r2;
        this.flingBehavior = r3;
        this.orientation = r4;
        this.reverseDirection = r5;
        this.nestedScrollDispatcher = r6;
        this.onScrollChangedDispatcher = r7;
        this.isScrollableNodeAttached = r8;
        this.latestScrollSource = NestedScrollSource.Companion.getUserInput-WNlRxjI();
        this.outerStateScope = ScrollableKt.access$getNoOpScrollScope$p();
        this.nestedScrollScope = new ScrollingLogic$nestedScrollScope$1(this);
        this.performScrollForOverscroll = new ScrollingLogic$$ExternalSyntheticLambda0(this);
    }

    public static final /* synthetic */ FlingBehavior access$getFlingBehavior$p(ScrollingLogic r0) {
        return r0.flingBehavior;
    }

    public static final /* synthetic */ int access$getLatestScrollSource$p(ScrollingLogic r0) {
        return r0.latestScrollSource;
    }

    public static final /* synthetic */ NestedScrollDispatcher access$getNestedScrollDispatcher$p(ScrollingLogic r0) {
        return r0.nestedScrollDispatcher;
    }

    public static final /* synthetic */ ScrollingLogic$nestedScrollScope$1 access$getNestedScrollScope$p(ScrollingLogic r0) {
        return r0.nestedScrollScope;
    }

    public static final /* synthetic */ ScrollScope access$getOuterStateScope$p(ScrollingLogic r0) {
        return r0.outerStateScope;
    }

    public static final /* synthetic */ OverscrollEffect access$getOverscrollEffect$p(ScrollingLogic r0) {
        return r0.overscrollEffect;
    }

    public static final /* synthetic */ Function1 access$getPerformScrollForOverscroll$p(ScrollingLogic r0) {
        return r0.performScrollForOverscroll;
    }

    public static final /* synthetic */ boolean access$getShouldDispatchOverscroll(ScrollingLogic r0) {
        return r0.getShouldDispatchOverscroll();
    }

    public static final /* synthetic */ Function0 access$isScrollableNodeAttached$p(ScrollingLogic r0) {
        return r0.isScrollableNodeAttached;
    }

    /* JADX INFO: renamed from: access$performScroll-3eAAhYA, reason: not valid java name */
    public static final /* synthetic */ long m727access$performScroll3eAAhYA(ScrollingLogic r0, ScrollScope r1, long r2, int r4) {
        return r0.m731performScroll3eAAhYA(r1, r2, r4);
    }

    public static final /* synthetic */ void access$setLatestScrollSource$p(ScrollingLogic r0, int r1) {
        r0.latestScrollSource = r1;
    }

    public static final /* synthetic */ void access$setOuterStateScope$p(ScrollingLogic r0, ScrollScope r1) {
        r0.outerStateScope = r1;
    }

    public static final /* synthetic */ boolean access$shouldCancelFling(ScrollingLogic r0, float r1) {
        return r0.shouldCancelFling(r1);
    }

    /* JADX INFO: renamed from: access$toFloat-TH1AsA0, reason: not valid java name */
    public static final /* synthetic */ float m728access$toFloatTH1AsA0(ScrollingLogic r0, long r1) {
        return r0.m733toFloatTH1AsA0(r1);
    }

    /* JADX INFO: renamed from: access$update-QWom1Mo, reason: not valid java name */
    public static final /* synthetic */ long m729access$updateQWom1Mo(ScrollingLogic r0, long r1, float r3) {
        return r0.m734updateQWom1Mo(r1, r3);
    }

    public final ScrollableState getScrollableState() {
        return this.scrollableState;
    }

    public final void setScrollableState(ScrollableState r1) {
        this.scrollableState = r1;
    }

    @Override // androidx.compose.foundation.gestures.ScrollLogic
    public boolean isFlinging() {
        return this.isFlinging;
    }

    /* JADX INFO: renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m739toOffsettuRUvjQ(float r6) {
        if (r6 != 0.0f) goto L7;
        return Offset.Companion.getZero-F1C5BW0();
    L7:
        if (this.orientation == Orientation.Horizontal) goto L9;
        long r0 = Float.floatToRawIntBits(0.0f);
        return Offset.constructor-impl((((long) Float.floatToRawIntBits(r6)) & 4294967295L) | (r0 << 32));
    L9:
        return Offset.constructor-impl((Float.floatToRawIntBits(r6) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
    }

    /* JADX INFO: renamed from: singleAxisOffset-MK-Hz9U, reason: not valid java name */
    public final long m737singleAxisOffsetMKHz9U(long r8) {
        if (this.orientation != Orientation.Horizontal) goto L7;
        return Offset.copy-dBAh8RU$default(r8, 0.0f, 0.0f, 1, null);
    L7:
        return Offset.copy-dBAh8RU$default(r8, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m738toFloatk4lQ0M(long r3) {
        if (this.orientation != Orientation.Horizontal) goto L7;
        long r2 = r3 >> 32;
    L6:
        return Float.intBitsToFloat((int) r2);
    L7:
        r2 = r3 & 4294967295L;
        goto L6
    }

    /* JADX INFO: renamed from: toVelocity-adjELrA, reason: not valid java name */
    public final long m740toVelocityadjELrA(float r3) {
        if (r3 != 0.0f) goto L7;
        return Velocity.Companion.getZero-9UxMQ8M();
    L7:
        if (this.orientation != Orientation.Horizontal) goto L11;
        return VelocityKt.Velocity(r3, 0.0f);
    L11:
        return VelocityKt.Velocity(0.0f, r3);
    }

    /* JADX INFO: renamed from: toFloat-TH1AsA0, reason: not valid java name */
    private final float m733toFloatTH1AsA0(long r2) {
        if (this.orientation != Orientation.Horizontal) goto L7;
        return Velocity.getX-impl(r2);
    L7:
        return Velocity.getY-impl(r2);
    }

    /* JADX INFO: renamed from: singleAxisVelocity-AH228Gc, reason: not valid java name */
    private final long m732singleAxisVelocityAH228Gc(long r8) {
        if (this.orientation != Orientation.Horizontal) goto L7;
        return Velocity.copy-OhffZ5M$default(r8, 0.0f, 0.0f, 1, null);
    L7:
        return Velocity.copy-OhffZ5M$default(r8, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: update-QWom1Mo, reason: not valid java name */
    private final long m734updateQWom1Mo(long r8, float r10) {
        if (this.orientation != Orientation.Horizontal) goto L7;
        return Velocity.copy-OhffZ5M$default(r8, r10, 0.0f, 2, null);
    L7:
        return Velocity.copy-OhffZ5M$default(r8, 0.0f, r10, 1, null);
    }

    public final float reverseIfNeeded(float r1) {
        if (this.reverseDirection == true) goto L5;
        return r1;
    L5:
        return r1 * (-1);
    }

    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m736reverseIfNeededMKHz9U(long r1) {
        if (this.reverseDirection == true) goto L5;
        return r1;
    L5:
        return Offset.times-tuRUvjQ(r1, -1.0f);
    }

    private static final Offset performScrollForOverscroll$lambda$1(ScrollingLogic r3, Offset r4) {
        return Offset.box-impl(r3.m731performScroll3eAAhYA(r3.outerStateScope, r4.unbox-impl(), r3.latestScrollSource));
    }

    /* JADX INFO: renamed from: performScroll-3eAAhYA, reason: not valid java name */
    private final long m731performScroll3eAAhYA(ScrollScope r11, long r12, int r14) {
        long r0 = this.nestedScrollDispatcher.dispatchPreScroll-OzD1aCk(r12, r14);
        long r13 = Offset.minus-MK-Hz9U(r12, r0);
        long r5 = m736reverseIfNeededMKHz9U(m739toOffsettuRUvjQ(r11.scrollBy(m738toFloatk4lQ0M(m736reverseIfNeededMKHz9U(m737singleAxisOffsetMKHz9U(r13))))));
        if (ComposeFoundationFlags.isOnScrollChangedCallbackEnabled == false) goto L5;
        this.onScrollChangedDispatcher.mo664dispatchScrollDeltaInfok4lQ0M(r5);
    L5:
        long r7 = Offset.minus-MK-Hz9U(r13, r5);
        long r10 = this.nestedScrollDispatcher.dispatchPostScroll-DzOQY0M(r5, r7, r14);
        return Offset.plus-MK-Hz9U(Offset.plus-MK-Hz9U(r0, r5), r10);
    }

    private final boolean getShouldDispatchOverscroll() {
        if (this.scrollableState.getCanScrollForward() == false) goto L5;
        return true;
    L5:
        if (this.scrollableState.getCanScrollBackward() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // androidx.compose.foundation.gestures.ScrollLogic
    /* JADX INFO: renamed from: performRawScroll-MK-Hz9U */
    public long mo705performRawScrollMKHz9U(long r2) {
        if (this.scrollableState.isScrollInProgress() == false) goto L7;
        return Offset.Companion.getZero-F1C5BW0();
    L7:
        return m730dispatchRawDeltaMKHz9U(r2);
    }

    /* JADX INFO: renamed from: dispatchRawDelta-MK-Hz9U, reason: not valid java name */
    private final long m730dispatchRawDeltaMKHz9U(long r2) {
        return m739toOffsettuRUvjQ(reverseIfNeeded(this.scrollableState.dispatchRawDelta(reverseIfNeeded(m738toFloatk4lQ0M(r2)))));
    }

    /* JADX INFO: renamed from: onScrollStopped-BMRW4eQ, reason: not valid java name */
    public final Object m735onScrollStoppedBMRW4eQ(long r2, boolean r4, Continuation<? super Unit> r5) {
        if (r4 == true) goto L4;
    L7:
        long r3 = m732singleAxisVelocityAH228Gc(r2);
        ScrollingLogic$onScrollStopped$performFling$1 r6 = new ScrollingLogic$onScrollStopped$performFling$1(this, null);
        OverscrollEffect r0 = this.overscrollEffect;
        if (r0 != null) goto L10;
    L16:
        Object r1 = r6.invoke(Velocity.box-impl(r3), r5);
        if (r1 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L20;
        return r1;
    L20:
        return Unit.INSTANCE;
    L10:
        if (getShouldDispatchOverscroll() == false) goto L16;
        Object r7 = r0.mo326applyToFlingBMRW4eQ(r3, r6, r5);
        if (r7 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L15;
        return r7;
    L15:
        return Unit.INSTANCE;
    L4:
        if (ScrollableKt.access$getShouldBeTriggeredByMouseWheel(this.flingBehavior) == true) goto L7;
        return Unit.INSTANCE;
    }

    private final boolean shouldCancelFling(float r3) {
        if (r3 <= 0.0f) goto L7;
        if (this.scrollableState.getCanScrollForward() == true) goto L7;
        return true;
    L7:
        if (r3 >= 0.0f) goto L11;
        if (this.scrollableState.getCanScrollBackward() == true) goto L11;
        return true;
    L11:
        if (((Boolean) this.isScrollableNodeAttached.invoke()).booleanValue() == false) goto L17;
        return false;
    L17:
        return true;
    }

    @Override // androidx.compose.foundation.gestures.ScrollLogic
    /* JADX INFO: renamed from: doFlingAnimation-QWom1Mo */
    public Object mo704doFlingAnimationQWom1Mo(long r12, Continuation<? super Velocity> r14) {
        if ((r14 instanceof ScrollingLogic$doFlingAnimation$1) == false) goto L7;
        ScrollingLogic$doFlingAnimation$1 r0 = (ScrollingLogic$doFlingAnimation$1) r14;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r15 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L18;
        if (r2 != 1) goto L17;
        Ref.LongRef r13 = (Ref.LongRef) r0.L$0;
        ResultKt.throwOnFailure(r15);     // Catch: Throwable -> L14
        ScrollingLogic r6 = this;
    L25:
        r6.isFlinging = false;
        return Velocity.box-impl(r13.element);
    L14:
        th = move-exception;
        Throwable r16 = th;
        r6 = this;
    L32:
        r6.isFlinging = false;
        throw r16;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        ResultKt.throwOnFailure(r15);
        Ref.LongRef r7 = new Ref.LongRef();
        r7.element = r12;
        this.isFlinging = true;
        MutatePriority r17 = MutatePriority.Default;     // Catch: Throwable -> L29
        r6 = this;
        ScrollingLogic$doFlingAnimation$2 r5 = new ScrollingLogic$doFlingAnimation$2(r6, r7, r12, null);     // Catch: Throwable -> L27
        r0.L$0 = r7;     // Catch: Throwable -> L27
        r0.label = 1;     // Catch: Throwable -> L27
        if (r6.scroll(r17, r5, r0) != r1) goto L24;
        return r1;
    L24:
        r13 = r7;
    L27:
        th = th;
    L31:
        r16 = th;
    L29:
        th = th;
        r6 = this;
    L7:
        r0 = new ScrollingLogic$doFlingAnimation$1(this, r14);
        goto L8
    }

    public final boolean shouldScrollImmediately() {
        if (this.scrollableState.isScrollInProgress() == true) goto L11;
        OverscrollEffect r1 = this.overscrollEffect;
        if (r1 == null) goto L7;
        boolean r2 = r1.isInProgress();
    L8:
        if (r2 == true) goto L13;
        return false;
    L13:
        return true;
    L7:
        r2 = false;
        goto L8
    L11:
        return true;
    }

    public static /* synthetic */ Object scroll$default(ScrollingLogic r0, MutatePriority r1, Function2 r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = MutatePriority.Default;
    L6:
        return r0.scroll(r1, r2, r3);
    }

    public final Object scroll(MutatePriority r4, Function2<? super NestedScrollScope, ? super Continuation<? super Unit>, ? extends Object> r5, Continuation<? super Unit> r6) {
        Object r3 = this.scrollableState.scroll(r4, new AnonymousClass2(this, r5, null), r6);
        if (r3 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r3;
    L6:
        return Unit.INSTANCE;
    }

    public final boolean update(ScrollableState r3, Orientation r4, OverscrollEffect r5, boolean r6, FlingBehavior r7, NestedScrollDispatcher r8) {
        boolean r1 = true;
        if (Intrinsics.areEqual(this.scrollableState, r3) == true) goto L5;
        this.scrollableState = r3;
        boolean r9 = true;
    L6:
        this.overscrollEffect = r5;
        if (this.orientation == r4) goto L10;
        this.orientation = r4;
        r9 = true;
    L10:
        if (this.reverseDirection == r6) goto L12;
        this.reverseDirection = r6;
    L13:
        this.flingBehavior = r7;
        this.nestedScrollDispatcher = r8;
        return r1;
    L12:
        r1 = r9;
        goto L13
    L5:
        r9 = false;
        goto L6
    }

    public final boolean isVertical() {
        if (this.orientation != Orientation.Vertical) goto L6;
        return true;
    L6:
        return false;
    }
}
