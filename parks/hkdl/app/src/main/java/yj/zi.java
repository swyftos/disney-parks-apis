package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryTimeStorage", f = "TelemetryTimeStorage.kt", i = {}, l = {63}, m = "fetch", n = {}, s = {})
public final class zi extends ContinuationImpl {
    public /* synthetic */ Object j;
    public final /* synthetic */ ak k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi(ak akVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = akVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= LinearLayoutManager.INVALID_OFFSET;
        return this.k.b(this);
    }
}
