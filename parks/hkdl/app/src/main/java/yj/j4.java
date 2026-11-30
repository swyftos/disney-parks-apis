package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j4 {
    public static final List<Integer> c = CollectionsKt.listOf(new Integer[]{25, 26, 21, Integer.valueOf(SessionRecordingV1.Event.b.CUSTOM_ERROR.getNumber()), Integer.valueOf(SessionRecordingV1.Event.b.JS_ERROR.getNumber()), Integer.valueOf(SessionRecordingV1.Event.b.NETWORK_REQUEST_METRIC.getNumber())});
    public final oi.a a;
    public final LinkedHashMap b;

    public j4(oi.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "screenViewTracker");
        this.a = aVar;
        this.b = new LinkedHashMap();
    }

    public final boolean a(int i) {
        if (!c.contains(Integer.valueOf(i))) {
            return false;
        }
        if (this.a.c()) {
            this.b.clear();
            this.a.e();
        }
        Integer num = (Integer) this.b.get(Integer.valueOf(i));
        return (num != null ? num.intValue() : 0) >= 20;
    }
}
