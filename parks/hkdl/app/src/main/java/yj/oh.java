package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryStatisticsStorage", f = "TelemetryStatisticsStorage.kt", i = {0, 0}, l = {45}, m = "store", n = {"this", "data"}, s = {"L$0", "L$1"})
public final class oh extends ContinuationImpl {
    public bi j;
    public StatisticRecord k;
    public /* synthetic */ Object l;
    public final /* synthetic */ bi m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh(bi biVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = biVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a(null, this);
    }
}
