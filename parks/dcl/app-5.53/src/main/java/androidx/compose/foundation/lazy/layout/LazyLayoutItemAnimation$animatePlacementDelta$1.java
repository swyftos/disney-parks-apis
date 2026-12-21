package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", i = {0}, l = {141, 148}, m = "invokeSuspend", n = {"finalSpec"}, s = {"L$0"})
final class LazyLayoutItemAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FiniteAnimationSpec<IntOffset> $spec;
    final /* synthetic */ long $totalDelta;
    Object L$0;
    int label;
    final /* synthetic */ LazyLayoutItemAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyLayoutItemAnimation$animatePlacementDelta$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec<IntOffset> finiteAnimationSpec, long j, Continuation<? super LazyLayoutItemAnimation$animatePlacementDelta$1> continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutItemAnimation;
        this.$spec = finiteAnimationSpec;
        this.$totalDelta = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LazyLayoutItemAnimation$animatePlacementDelta$1(this.this$0, this.$spec, this.$totalDelta, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a9, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r12, r4, r5, null, r7, r8, 4, null) == r0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FiniteAnimationSpec finiteAnimationSpec;
        FiniteAnimationSpec finiteAnimationSpec2;
        LazyLayoutItemAnimation$animatePlacementDelta$1 lazyLayoutItemAnimation$animatePlacementDelta$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    finiteAnimationSpec2 = (FiniteAnimationSpec) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    lazyLayoutItemAnimation$animatePlacementDelta$1 = this;
                }
                lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.setPlacementAnimationInProgress(false);
                lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.isRunningMovingAwayAnimation = false;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.placementDeltaAnimation.isRunning()) {
                FiniteAnimationSpec<IntOffset> finiteAnimationSpec3 = this.$spec;
                if (!(finiteAnimationSpec3 instanceof SpringSpec)) {
                    finiteAnimationSpec = LazyLayoutItemAnimationKt.InterruptionSpec;
                } else {
                    finiteAnimationSpec = (SpringSpec) finiteAnimationSpec3;
                }
            } else {
                finiteAnimationSpec = this.$spec;
            }
            finiteAnimationSpec2 = finiteAnimationSpec;
            if (!this.this$0.placementDeltaAnimation.isRunning()) {
                Animatable animatable = this.this$0.placementDeltaAnimation;
                IntOffset intOffsetM2781boximpl = IntOffset.m2781boximpl(this.$totalDelta);
                this.L$0 = finiteAnimationSpec2;
                this.label = 1;
                if (animatable.snapTo(intOffsetM2781boximpl, this) == coroutine_suspended) {
                }
            } else {
                FiniteAnimationSpec finiteAnimationSpec4 = finiteAnimationSpec2;
                final long jM2790minusqkQi6aY = IntOffset.m2790minusqkQi6aY(((IntOffset) this.this$0.placementDeltaAnimation.getValue()).getPackedValue(), this.$totalDelta);
                Animatable animatable2 = this.this$0.placementDeltaAnimation;
                IntOffset intOffsetM2781boximpl2 = IntOffset.m2781boximpl(jM2790minusqkQi6aY);
                final LazyLayoutItemAnimation lazyLayoutItemAnimation = this.this$0;
                Function1<Animatable<IntOffset, AnimationVector2D>, Unit> function1 = new Function1<Animatable<IntOffset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Animatable<IntOffset, AnimationVector2D>) obj2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Animatable<IntOffset, AnimationVector2D> animatable3) {
                        lazyLayoutItemAnimation.m405setPlacementDeltagyyYBs(IntOffset.m2790minusqkQi6aY(animatable3.getValue().getPackedValue(), jM2790minusqkQi6aY));
                        lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
                    }
                };
                this.L$0 = null;
                this.label = 2;
                lazyLayoutItemAnimation$animatePlacementDelta$1 = this;
            }
            return coroutine_suspended;
            this.this$0.onLayerPropertyChanged.invoke();
            FiniteAnimationSpec finiteAnimationSpec5 = finiteAnimationSpec2;
            final long jM2790minusqkQi6aY2 = IntOffset.m2790minusqkQi6aY(((IntOffset) this.this$0.placementDeltaAnimation.getValue()).getPackedValue(), this.$totalDelta);
            Animatable animatable3 = this.this$0.placementDeltaAnimation;
            IntOffset intOffsetM2781boximpl3 = IntOffset.m2781boximpl(jM2790minusqkQi6aY2);
            final LazyLayoutItemAnimation lazyLayoutItemAnimation2 = this.this$0;
            Function1<Animatable<IntOffset, AnimationVector2D>, Unit> function2 = new Function1<Animatable<IntOffset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Animatable<IntOffset, AnimationVector2D>) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(Animatable<IntOffset, AnimationVector2D> animatable4) {
                    lazyLayoutItemAnimation2.m405setPlacementDeltagyyYBs(IntOffset.m2790minusqkQi6aY(animatable4.getValue().getPackedValue(), jM2790minusqkQi6aY2));
                    lazyLayoutItemAnimation2.onLayerPropertyChanged.invoke();
                }
            };
            this.L$0 = null;
            this.label = 2;
            lazyLayoutItemAnimation$animatePlacementDelta$1 = this;
        } catch (CancellationException unused) {
        }
    }
}
