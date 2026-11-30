package wn;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class b implements e<a> {
    private final j<pm.a> p0Provider;

    private b(j<pm.a> jVar) {
        this.p0Provider = jVar;
    }

    public static b a(j<pm.a> jVar) {
        return new b(jVar);
    }

    public static a c(pm.a aVar) {
        return new a(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((pm.a) this.p0Provider.get());
    }
}
