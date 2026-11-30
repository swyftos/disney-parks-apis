package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline", f = "AnalyticsPipeline.kt", i = {0}, l = {204}, m = "synchronizeHeapBridge", n = {"this"}, s = {"L$0"})
public final class eh extends ContinuationImpl {
    public rc j;
    public /* synthetic */ Object k;
    public final /* synthetic */ rc l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh(rc rcVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = rcVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return rc.c(this.l, null, this);
    }
}
