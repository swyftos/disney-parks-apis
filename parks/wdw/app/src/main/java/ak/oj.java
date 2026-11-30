package ak;

import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryTimeStorage", f = "TelemetryTimeStorage.kt", i = {0, 0}, l = {31}, m = "store", n = {"this", "data"}, s = {"L$0", "L$1"})
public final class oj extends ContinuationImpl {
    public ak o;
    public Map p;
    public /* synthetic */ Object q;
    public final /* synthetic */ ak r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj(ak akVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = akVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.a(null, this);
    }
}
