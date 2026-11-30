package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline", f = "AnalyticsPipeline.kt", i = {0}, l = {204}, m = "synchronizeHeapBridge", n = {"this"}, s = {"L$0"})
public final class eh extends ContinuationImpl {
    public rc o;
    public /* synthetic */ Object p;
    public final /* synthetic */ rc q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh(rc rcVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.q = rcVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return rc.c(this.q, null, this);
    }
}
