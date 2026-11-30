package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.ui.unit.IntOffset;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", i = {0}, l = {141, 148}, m = "invokeSuspend", n = {"finalSpec"}, s = {"L$0"})
final class LazyLayoutItemAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FiniteAnimationSpec<IntOffset> $spec;
    final /* synthetic */ long $totalDelta;
    Object L$0;
    int label;
    final /* synthetic */ LazyLayoutItemAnimation this$0;

    public static /* synthetic */ Unit $r8$lambda$r7qFPQ9C9moCTBxwDM1YKDXYEXk(LazyLayoutItemAnimation r0, long r1, Animatable r3) {
        return invokeSuspend$lambda$0(r0, r1, r3);
    }

    LazyLayoutItemAnimation$animatePlacementDelta$1(LazyLayoutItemAnimation r1, FiniteAnimationSpec<IntOffset> r2, long r3, Continuation<? super LazyLayoutItemAnimation$animatePlacementDelta$1> r5) {
        this.this$0 = r1;
        this.$spec = r2;
        this.$totalDelta = r3;
        super(2, r5);
    }

    public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
        return new LazyLayoutItemAnimation$animatePlacementDelta$1(this.this$0, this.$spec, this.$totalDelta, r8);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((CoroutineScope) r1, (Continuation) r2);
    }

    public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object r14) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L13;
        if (r1 == 1) goto L10;
        if (r1 != 2) goto L9;
        ResultKt.throwOnFailure(r14);     // Catch: CancellationException -> L34
    L31:
        LazyLayoutItemAnimation.access$setPlacementAnimationInProgress(this.this$0, false);     // Catch: CancellationException -> L34
        LazyLayoutItemAnimation.access$setRunningMovingAwayAnimation$p(this.this$0, false);     // Catch: CancellationException -> L34
        goto L33
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        FiniteAnimationSpec<IntOffset> r2 = (FiniteAnimationSpec) this.L$0;
        ResultKt.throwOnFailure(r14);     // Catch: CancellationException -> L34
    L27:
        LazyLayoutItemAnimation.access$getOnLayerPropertyChanged$p(this.this$0).invoke();     // Catch: CancellationException -> L34
    L28:
        final long r3 = IntOffset.minus-qkQi6aY(((IntOffset) LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(this.this$0).getValue()).unbox-impl(), this.$totalDelta);     // Catch: CancellationException -> L34
        final LazyLayoutItemAnimation r15 = this.this$0;     // Catch: CancellationException -> L34
        this.L$0 = null;     // Catch: CancellationException -> L34
        this.label = 2;     // Catch: CancellationException -> L34
        if (Animatable.animateTo$default(LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(this.this$0), IntOffset.box-impl(r3), r2, null, new LazyLayoutItemAnimation$animatePlacementDelta$1$$ExternalSyntheticLambda0(r15, r3), (Continuation) this, 4, null) != r0) goto L31;
    L30:
        return r0;
    L13:
        ResultKt.throwOnFailure(r14);
        if (LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(this.this$0).isRunning() == false) goto L21;
        FiniteAnimationSpec<IntOffset> r16 = this.$spec;     // Catch: CancellationException -> L34
        if ((r16 instanceof SpringSpec) == false) goto L19;
        SpringSpec r17 = (SpringSpec) r16;     // Catch: CancellationException -> L34
    L20:
        SpringSpec r18 = r17;     // Catch: CancellationException -> L34
    L22:
        r2 = r18;
        if (LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(this.this$0).isRunning() == true) goto L28;
        this.L$0 = r2;     // Catch: CancellationException -> L34
        this.label = 1;     // Catch: CancellationException -> L34
        if (LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(this.this$0).snapTo(IntOffset.box-impl(this.$totalDelta), (Continuation) this) != r0) goto L27;
    L19:
        r17 = LazyLayoutItemAnimationKt.access$getInterruptionSpec$p();     // Catch: CancellationException -> L34
        goto L20
    L21:
        r18 = this.$spec;     // Catch: CancellationException -> L34
    L33:
        return Unit.INSTANCE;
    }

    private static final Unit invokeSuspend$lambda$0(LazyLayoutItemAnimation r2, long r3, Animatable r5) {
        LazyLayoutItemAnimation.m1238access$setPlacementDeltagyyYBs(r2, IntOffset.minus-qkQi6aY(((IntOffset) r5.getValue()).unbox-impl(), r3));
        LazyLayoutItemAnimation.access$getOnLayerPropertyChanged$p(r2).invoke();
        return Unit.INSTANCE;
    }
}
