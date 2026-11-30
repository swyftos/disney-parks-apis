package ak;

import java.util.Iterator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager", f = "TelemetryManager.kt", i = {0, 0, 1, 1}, l = {264, 265}, m = "processReport", n = {"this", "reportType", "this", "reportType"}, s = {"L$0", "L$1", "L$0", "L$1"})
public final class pd extends ContinuationImpl {
    public nc o;
    public String p;
    public Iterator q;
    public /* synthetic */ Object r;
    public final /* synthetic */ nc s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd(nc ncVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.s = ncVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return nc.a(this.s, null, this);
    }
}
