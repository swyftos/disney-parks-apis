package hk0;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x5 {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public final void a(ie ieVar) {
        if (ieVar != null) {
            for (Map.Entry entry : this.a.entrySet()) {
                if (q0.a((String) entry.getValue(), (String) entry.getKey()) != null) {
                    throw new UnsupportedOperationException("AndroidMediaMuxer::addMetadata");
                }
            }
        }
    }
}
