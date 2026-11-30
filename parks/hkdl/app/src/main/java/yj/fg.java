package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryReportProcessor", f = "TelemetryReportProcessor.kt", i = {0, 1, 2, 3, 4, 5}, l = {27, MapBundleKey.MapLayerType.EMAP_COMPPOI, MapBundleKey.MapLayerType.EMAP_SHARELOCATIONBUBBLE, MapBundleKey.MapLayerType.EMAP_STREET_POPUP, 31, 32}, m = "collectEventsFromAgents", n = {"this", "this", "this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
public final class fg extends ContinuationImpl {
    public rg j;
    public Iterator k;
    public Object l;
    public /* synthetic */ Object m;
    public final /* synthetic */ rg n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg(rg rgVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = rgVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.a(null, this);
    }
}
