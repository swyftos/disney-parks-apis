package ak;

import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryStatisticsStorage", f = "TelemetryStatisticsStorage.kt", i = {0, 0}, l = {45}, m = "store", n = {"this", "data"}, s = {"L$0", "L$1"})
public final class oh extends ContinuationImpl {
    public bi o;
    public StatisticRecord p;
    public /* synthetic */ Object q;
    public final /* synthetic */ bi r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh(bi biVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = biVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.a(null, this);
    }
}
