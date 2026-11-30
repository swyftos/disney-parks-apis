package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.CustomEventAgent", f = "CustomEventAgent.kt", i = {0}, l = {69}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
public final class ud extends ContinuationImpl {
    public tc j;
    public /* synthetic */ Object k;
    public final /* synthetic */ tc l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(tc tcVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = tcVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.l.c(this);
    }
}
