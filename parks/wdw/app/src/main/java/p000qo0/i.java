package p000qo0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import oo0.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.j;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lqo0/i;", "T", "Lqo0/h;", "Lpo0/i;", "flow", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Loo0/a;", "onBufferOverflow", "<init>", "(Lpo0/i;Lkotlin/coroutines/CoroutineContext;ILoo0/a;)V", "Lqo0/e;", "j", "(Lkotlin/coroutines/CoroutineContext;ILoo0/a;)Lqo0/e;", "k", "()Lpo0/i;", "Lpo0/j;", "collector", "", "r", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i<T> extends h<T, T> {
    public /* synthetic */ i(po0.i iVar, CoroutineContext coroutineContext, int i, a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? a.SUSPEND : aVar);
    }

    @Override // p000qo0.e
    @NotNull
    protected e<T> j(@NotNull CoroutineContext context, int capacity, @NotNull a onBufferOverflow) {
        return new i(this.flow, context, capacity, onBufferOverflow);
    }

    @Override // p000qo0.e
    @NotNull
    public po0.i<T> k() {
        return (po0.i<T>) this.flow;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p000qo0.h
    @Nullable
    protected Object r(@NotNull j<? super T> jVar, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.flow.collect((j<? super S>) jVar, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public i(@NotNull po0.i<? extends T> iVar, @NotNull CoroutineContext coroutineContext, int i, @NotNull a aVar) {
        super(iVar, coroutineContext, i, aVar);
    }
}
