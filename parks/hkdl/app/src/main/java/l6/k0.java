package l6;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k0 extends IOException {
    public final c6.k a;
    public final Uri b;
    public final Map<String, List<String>> c;
    public final long d;

    public k0(c6.k kVar, Uri uri, Map<String, List<String>> map, long j, Throwable th2) {
        super(th2);
        this.a = kVar;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
