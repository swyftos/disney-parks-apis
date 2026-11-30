package j6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class t {
    private final Map<String, String> a = new HashMap();
    private Map<String, String> b;

    public synchronized void a(Map<String, String> map) {
        this.b = null;
        this.a.clear();
        this.a.putAll(map);
    }

    public synchronized Map<String, String> b() {
        try {
            if (this.b == null) {
                this.b = Collections.unmodifiableMap(new HashMap(this.a));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.b;
    }
}
