package jf0;

import com.launchdarkly.sdk.android.e1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j {
    private final int a;
    private final Map<String, String> b;
    private final boolean c;

    public j(int i, Map<String, String> map, e1 e1Var, boolean z) {
        this.a = i;
        this.b = map == null ? Collections.EMPTY_MAP : new HashMap<>(map);
        this.c = z;
    }

    public int a() {
        return this.a;
    }

    public Iterable<Map.Entry<String, String>> b() {
        return this.b.entrySet();
    }

    public e1 c() {
        return null;
    }

    public boolean d() {
        return this.c;
    }
}
