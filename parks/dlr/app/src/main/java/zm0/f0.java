package zm0;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00028\u00008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lzm0/f0;", "T", "Lkotlinx/coroutines/flow/StateFlow;", "Lzm0/c;", "Lan0/r;", "flow", "Lkotlinx/coroutines/f2;", "job", "<init>", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/f2;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lym0/a;", "onBufferOverflow", "Lzm0/i;", "c", "(Lkotlin/coroutines/CoroutineContext;ILym0/a;)Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lkotlinx/coroutines/f2;", "getValue", "()Ljava/lang/Object;", "value", "", "a", "()Ljava/util/List;", "replayCache", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class f0<T> implements StateFlow<T>, c<T>, kotlin.r<T> {
    private final /* synthetic */ StateFlow<T> a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final f2 job;

    /* JADX WARN: Multi-variable type inference failed */
    public f0(@NotNull StateFlow<? extends T> stateFlow, @Nullable f2 f2Var) {
        this.a = stateFlow;
        this.job = f2Var;
    }

    @Override // zm0.h0
    @NotNull
    public List<T> a() {
        return this.a.a();
    }

    @Override // kotlin.r
    @NotNull
    public i<T> c(@NotNull CoroutineContext context, int capacity, @NotNull ym0.a onBufferOverflow) {
        return s0.d(this, context, capacity, onBufferOverflow);
    }

    @Override // zm0.h0, zm0.i
    @Nullable
    public Object collect(@NotNull j<? super T> jVar, @NotNull Continuation<?> continuation) {
        return this.a.collect(jVar, continuation);
    }

    @Override // kotlinx.coroutines.flow.StateFlow
    public T getValue() {
        return this.a.getValue();
    }
}
