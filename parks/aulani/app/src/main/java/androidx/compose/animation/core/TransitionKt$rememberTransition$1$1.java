package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", f = "Transition.kt", i = {0}, l = {2173}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
final class TransitionKt$rememberTransition$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransitionState<T> $transitionState;
    Object L$0;
    Object L$1;
    int label;

    TransitionKt$rememberTransition$1$1(TransitionState<T> r1, Continuation<? super TransitionKt$rememberTransition$1$1> r2) {
        this.$transitionState = r1;
        super(2, r2);
    }

    public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
        return new TransitionKt$rememberTransition$1$1(this.$transitionState, r2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((CoroutineScope) r1, (Continuation) r2);
    }

    public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object r6) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        TransitionState r2 = (TransitionState) this.L$1;
        Mutex r5 = (Mutex) this.L$0;
        ResultKt.throwOnFailure(r6);
    L21:
        ((SeekableTransitionState) r2).setComposedTargetState$animation_core(((SeekableTransitionState) r2).getTargetState());     // Catch: Throwable -> L18
        Continuation r7 = ((SeekableTransitionState) r2).getCompositionContinuation$animation_core();     // Catch: Throwable -> L18
        if (r7 == null) goto L15;
        Result.Companion r3 = Result.Companion;     // Catch: Throwable -> L18
        r7.resumeWith(Result.constructor-impl(((SeekableTransitionState) r2).getTargetState()));     // Catch: Throwable -> L18
    L15:
        ((SeekableTransitionState) r2).setCompositionContinuation$animation_core(null);     // Catch: Throwable -> L18
        Unit r8 = Unit.INSTANCE;     // Catch: Throwable -> L18
        r5.unlock(null);
        return Unit.INSTANCE;
    L18:
        th = move-exception;
        r5.unlock(null);
        throw th;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.throwOnFailure(r6);
        ((SeekableTransitionState) this.$transitionState).observeTotalDuration$animation_core();
        Mutex r9 = ((SeekableTransitionState) this.$transitionState).getCompositionContinuationMutex$animation_core();
        TransitionState r4 = this.$transitionState;
        this.L$0 = r9;
        this.L$1 = r4;
        this.label = 1;
        if (r9.lock(null, (Continuation) this) != r0) goto L11;
        return r0;
    L11:
        r5 = r9;
        r2 = r4;
        goto L21
    }
}
