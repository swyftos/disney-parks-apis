package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent", f = "PerformanceAgent.kt", i = {0}, l = {120}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
public final class kj extends ContinuationImpl {
    public xh o;
    public /* synthetic */ Object p;
    public final /* synthetic */ xh q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(xh xhVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.q = xhVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.c(this);
    }
}
