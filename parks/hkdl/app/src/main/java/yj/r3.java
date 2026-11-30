package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PublicUsageAgent", f = "PublicUsageAgent.kt", i = {0}, l = {109}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
public final class r3 extends ContinuationImpl {
    public o2 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ o2 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(o2 o2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = o2Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.l.c(this);
    }
}
