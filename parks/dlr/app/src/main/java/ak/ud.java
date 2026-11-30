package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.CustomEventAgent", f = "CustomEventAgent.kt", i = {0}, l = {69}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
public final class ud extends ContinuationImpl {
    public tc o;
    public /* synthetic */ Object p;
    public final /* synthetic */ tc q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(tc tcVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.q = tcVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.c(this);
    }
}
