package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryEventStorage", f = "TelemetryEventStorage.kt", i = {0, 0}, l = {46}, m = "store", n = {"this", "data"}, s = {"L$0", "L$1"})
public final class bb extends ContinuationImpl {
    public ob j;
    public List k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ob m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(ob obVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = obVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a(null, this);
    }
}
