package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryTimeStorage", f = "TelemetryTimeStorage.kt", i = {0, 0}, l = {31}, m = "store", n = {"this", "data"}, s = {"L$0", "L$1"})
public final class oj extends ContinuationImpl {
    public ak j;
    public Map k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ak m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj(ak akVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = akVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a(null, this);
    }
}
