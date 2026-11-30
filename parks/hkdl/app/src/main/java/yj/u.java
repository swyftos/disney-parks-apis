package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.AppLifeCycleAgent", f = "AppLifeCycleAgent.kt", i = {0}, l = {74}, m = "stop", n = {"this"}, s = {"L$0"})
public final class u extends ContinuationImpl {
    public a j;
    public /* synthetic */ Object k;
    public final /* synthetic */ a l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = aVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.l.a(this);
    }
}
