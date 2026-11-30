package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lkotlinx/coroutines/y;", "T", "Lkotlinx/coroutines/l2;", "Lkotlinx/coroutines/x;", "Lkotlinx/coroutines/f2;", "parent", "<init>", "(Lkotlinx/coroutines/f2;)V", "getCompleted", "()Ljava/lang/Object;", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "", "D", "(Ljava/lang/Object;)Z", "", "exception", "a", "(Ljava/lang/Throwable;)Z", "c0", "()Z", "onCancelComplete", "Lfn0/g;", "getOnAwait", "()Lfn0/g;", "onAwait", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y<T> extends l2 implements x<T> {
    public y(@Nullable f2 f2Var) {
        super(true);
        k0(f2Var);
    }

    @Override // kotlinx.coroutines.x
    public boolean D(T value) {
        return q0(value);
    }

    @Override // kotlinx.coroutines.x
    public boolean a(@NotNull Throwable exception) {
        return q0(new c0(exception, false, 2, null));
    }

    @Override // kotlinx.coroutines.w0
    @Nullable
    public Object await(@NotNull Continuation<? super T> continuation) throws Throwable {
        Object objC = C(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objC;
    }

    @Override // kotlinx.coroutines.l2
    public boolean c0() {
        return true;
    }

    @Override // kotlinx.coroutines.w0
    public T getCompleted() {
        return (T) U();
    }

    @Override // kotlinx.coroutines.w0
    @NotNull
    public fn0.g<T> getOnAwait() {
        fn0.g<T> gVar = (fn0.g<T>) a0();
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.CompletableDeferredImpl>");
        return gVar;
    }
}
