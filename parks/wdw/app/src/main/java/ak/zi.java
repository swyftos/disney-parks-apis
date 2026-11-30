package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryTimeStorage", f = "TelemetryTimeStorage.kt", i = {}, l = {63}, m = "fetch", n = {}, s = {})
public final class zi extends ContinuationImpl {
    public /* synthetic */ Object o;
    public final /* synthetic */ ak p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi(ak akVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.p = akVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.b(this);
    }
}
