package P0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HttpDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f3696a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f3697b;

    public synchronized Map<String, String> a() {
        try {
            if (this.f3697b == null) {
                this.f3697b = Collections.unmodifiableMap(new HashMap(this.f3696a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3697b;
    }
}
