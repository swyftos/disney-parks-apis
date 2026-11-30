package bo.app;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class y4 {
    public static final y4 a = new y4();

    private y4() {
    }

    public static final Map a() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip, deflate");
        map.put("Content-Type", "application/json");
        return map;
    }
}
