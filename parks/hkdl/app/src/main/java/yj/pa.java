package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.storage.TelemetryEventStorage", f = "TelemetryEventStorage.kt", i = {}, l = {85}, m = "fetch", n = {}, s = {})
public final class pa extends ContinuationImpl {
    public /* synthetic */ Object j;
    public final /* synthetic */ ob k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa(ob obVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = obVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= LinearLayoutManager.INVALID_OFFSET;
        return this.k.b(this);
    }
}
