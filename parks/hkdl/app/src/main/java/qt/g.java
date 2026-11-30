package qt;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lqt/g;", "", "Ljs/d0;", "schedulesRepository", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Ljs/d0;Lkotlinx/coroutines/l0;)V", "Ljs/d0;", "Lkotlinx/coroutines/l0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {
    private final kotlinx.coroutines.l0 ioDispatcher;
    private final js.d0 schedulesRepository;

    public g(js.d0 d0Var, kotlinx.coroutines.l0 l0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.schedulesRepository = d0Var;
        this.ioDispatcher = l0Var;
    }
}
