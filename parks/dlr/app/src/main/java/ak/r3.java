package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PublicUsageAgent", f = "PublicUsageAgent.kt", i = {0}, l = {109}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
public final class r3 extends ContinuationImpl {
    public o2 o;
    public /* synthetic */ Object p;
    public final /* synthetic */ o2 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(o2 o2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.q = o2Var;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.c(this);
    }
}
