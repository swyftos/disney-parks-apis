package mo;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e<a> {
    private final j<hn.a> p0Provider;

    private b(j<hn.a> jVar) {
        this.p0Provider = jVar;
    }

    public static b a(j<hn.a> jVar) {
        return new b(jVar);
    }

    public static a c(hn.a aVar) {
        return new a(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((hn.a) this.p0Provider.get());
    }
}
