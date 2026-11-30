package ys;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements e<b> {
    private final j<ku.a> apiClientProvider;

    private c(j<ku.a> jVar) {
        this.apiClientProvider = jVar;
    }

    public static c a(j<ku.a> jVar) {
        return new c(jVar);
    }

    public static b c(ku.a aVar) {
        return new b(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((ku.a) this.apiClientProvider.get());
    }
}
