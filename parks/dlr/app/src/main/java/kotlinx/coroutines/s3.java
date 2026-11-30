package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s3 {
    @Nullable
    public static final Object a(@NotNull Continuation<? super Unit> continuation) {
        Object coroutine_suspended;
        CoroutineContext context = continuation.getContext();
        i2.k(context);
        Continuation continuationIntercepted = IntrinsicsKt.intercepted(continuation);
        bn0.i iVar = continuationIntercepted instanceof bn0.i ? (bn0.i) continuationIntercepted : null;
        if (iVar == null) {
            coroutine_suspended = Unit.INSTANCE;
        } else {
            if (bn0.j.d(iVar.dispatcher, context)) {
                iVar.k(context, Unit.INSTANCE);
            } else {
                r3 r3Var = new r3();
                CoroutineContext coroutineContextPlus = context.plus(r3Var);
                Unit unit = Unit.INSTANCE;
                iVar.k(coroutineContextPlus, unit);
                coroutine_suspended = (!r3Var.dispatcherWasUnconfined || bn0.j.e(iVar)) ? IntrinsicsKt.getCOROUTINE_SUSPENDED() : unit;
            }
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }
}
