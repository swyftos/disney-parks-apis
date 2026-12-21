package O0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HttpDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f9437a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f9438b;

    public synchronized Map<String, String> a() {
        try {
            if (this.f9438b == null) {
                this.f9438b = Collections.unmodifiableMap(new HashMap(this.f9437a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9438b;
    }
}
