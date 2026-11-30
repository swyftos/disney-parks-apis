package ak;

import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryEventStorage", f = "TelemetryEventStorage.kt", i = {0, 0}, l = {46}, m = "store", n = {"this", "data"}, s = {"L$0", "L$1"})
public final class bb extends ContinuationImpl {
    public ob o;
    public List p;
    public /* synthetic */ Object q;
    public final /* synthetic */ ob r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(ob obVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = obVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.a(null, this);
    }
}
