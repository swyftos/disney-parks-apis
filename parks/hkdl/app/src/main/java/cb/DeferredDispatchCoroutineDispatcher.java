package cb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;

/* JADX INFO: renamed from: cb.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0017¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR%\u0010#\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000b\u0010%\u001a\u00020$8\u0002X\u0082\u0004¨\u0006&"}, d2 = {"Lcb/f;", "Lkotlinx/coroutines/l0;", "delegate", "<init>", "(Lkotlinx/coroutines/l0;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "isDispatchNeeded", "(Lkotlin/coroutines/CoroutineContext;)Z", "", "parallelism", "", "name", "limitedParallelism", "(ILjava/lang/String;)Lkotlinx/coroutines/l0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "dispatchYield", "toString", "()Ljava/lang/String;", "a", "Lkotlinx/coroutines/l0;", "O", "()Lkotlinx/coroutines/l0;", "currentDispatcher", "<set-?>", "getUnconfined", "()Z", "Y", "(Z)V", "unconfined", "Lkotlinx/atomicfu/AtomicBoolean;", "_unconfined", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class DeferredDispatchCoroutineDispatcher extends l0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(DeferredDispatchCoroutineDispatcher.class, "b");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final l0 delegate;
    private volatile /* synthetic */ int b = 1;

    public DeferredDispatchCoroutineDispatcher(l0 l0Var) {
        this.delegate = l0Var;
    }

    private final l0 O() {
        return c.get(this) == 1 ? g1.d() : this.delegate;
    }

    public final void Y(boolean z) {
        this.b = z ? 1 : 0;
    }

    public void dispatch(CoroutineContext context, Runnable block) {
        O().dispatch(context, block);
    }

    public void dispatchYield(CoroutineContext context, Runnable block) {
        O().dispatchYield(context, block);
    }

    public boolean isDispatchNeeded(CoroutineContext context) {
        return O().isDispatchNeeded(context);
    }

    public l0 limitedParallelism(int parallelism, String name) {
        return O().limitedParallelism(parallelism, name);
    }

    public String toString() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.delegate + ")";
    }
}
