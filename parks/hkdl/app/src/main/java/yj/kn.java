package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TimeAgent", f = "TimeAgent.kt", i = {0}, l = {80}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
public final class kn extends ContinuationImpl {
    public mm j;
    public /* synthetic */ Object k;
    public final /* synthetic */ mm l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn(mm mmVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = mmVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.l.c(this);
    }
}
