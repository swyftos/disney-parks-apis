package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TimeAgent", f = "TimeAgent.kt", i = {0}, l = {45}, m = "stop", n = {"this"}, s = {"L$0"})
public final class xm extends ContinuationImpl {
    public mm j;
    public /* synthetic */ Object k;
    public final /* synthetic */ mm l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm(mm mmVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = mmVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.l.a(this);
    }
}
