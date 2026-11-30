package q6;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k0 extends IOException {
    public final j6.j a;
    public final Uri b;
    public final Map<String, List<String>> c;
    public final long d;

    public k0(j6.j jVar, Uri uri, Map<String, List<String>> map, long j, Throwable th2) {
        super(th2);
        this.a = jVar;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
