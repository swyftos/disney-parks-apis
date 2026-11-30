package ak;

import java.util.Iterator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryReportProcessor", f = "TelemetryReportProcessor.kt", i = {0, 1, 2, 3, 4, 5}, l = {27, 28, 29, 30, 31, 32}, m = "collectEventsFromAgents", n = {"this", "this", "this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
public final class fg extends ContinuationImpl {
    public rg o;
    public Iterator p;
    public Object q;
    public /* synthetic */ Object r;
    public final /* synthetic */ rg s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg(rg rgVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.s = rgVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.a(null, this);
    }
}
