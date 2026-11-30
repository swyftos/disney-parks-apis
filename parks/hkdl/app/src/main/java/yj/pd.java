package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager", f = "TelemetryManager.kt", i = {0, 0, 1, 1}, l = {264, 265}, m = "processReport", n = {"this", "reportType", "this", "reportType"}, s = {"L$0", "L$1", "L$0", "L$1"})
public final class pd extends ContinuationImpl {
    public nc j;
    public String k;
    public Iterator l;
    public /* synthetic */ Object m;
    public final /* synthetic */ nc n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd(nc ncVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = ncVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= LinearLayoutManager.INVALID_OFFSET;
        return nc.a(this.n, null, this);
    }
}
