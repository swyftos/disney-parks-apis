package fd;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class a {
    private final InputStream a;
    private final b b;
    private final Map<String, String> c;

    public a(InputStream inputStream, b bVar, Map<String, String> map) {
        this.a = inputStream;
        this.b = bVar;
        this.c = map == null ? new HashMap() : new HashMap(map);
    }

    public InputStream a() {
        return this.a;
    }

    public b b() {
        return this.b;
    }

    public Map<String, String> c() {
        return this.c;
    }
}
