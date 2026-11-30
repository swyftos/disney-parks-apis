package ul;

import com.disney.wdpro.dash.couchbase.m;
import jm0.i;
import jm0.j;
import oo.z;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements jm0.e<z> {
    private final j<m> dbManagerProvider;
    private final a module;

    private c(a aVar, j<m> jVar) {
        this.module = aVar;
        this.dbManagerProvider = jVar;
    }

    public static c a(a aVar, j<m> jVar) {
        return new c(aVar, jVar);
    }

    public static z c(a aVar, m mVar) {
        return (z) i.e(aVar.b(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c(this.module, (m) this.dbManagerProvider.get());
    }
}
