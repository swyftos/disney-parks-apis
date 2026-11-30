package ls;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements e<b> {
    private final j<xt.a> apiClientProvider;

    private c(j<xt.a> jVar) {
        this.apiClientProvider = jVar;
    }

    public static c a(j<xt.a> jVar) {
        return new c(jVar);
    }

    public static b c(xt.a aVar) {
        return new b(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((xt.a) this.apiClientProvider.get());
    }
}
