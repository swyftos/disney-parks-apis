package c6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f10972a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f10973b;

    public synchronized void a(Map<String, String> map) {
        this.f10973b = null;
        this.f10972a.clear();
        this.f10972a.putAll(map);
    }

    public synchronized Map<String, String> b() {
        try {
            if (this.f10973b == null) {
                this.f10973b = Collections.unmodifiableMap(new HashMap(this.f10972a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10973b;
    }
}
