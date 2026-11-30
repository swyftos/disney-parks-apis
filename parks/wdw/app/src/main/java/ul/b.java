package ul;

import com.disney.wdpro.dash.couchbase.m;
import jm0.i;
import jm0.j;
import oo.o;

/* JADX INFO: loaded from: classes33.dex */
public final class b implements jm0.e<o> {
    private final j<m> dbManagerProvider;
    private final a module;

    private b(a aVar, j<m> jVar) {
        this.module = aVar;
        this.dbManagerProvider = jVar;
    }

    public static b a(a aVar, j<m> jVar) {
        return new b(aVar, jVar);
    }

    public static o c(a aVar, m mVar) {
        return (o) i.e(aVar.a(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c(this.module, (m) this.dbManagerProvider.get());
    }
}
