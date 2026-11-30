package zq;

import tk0.e;
import tk0.j;
import yq.c;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class b<T extends l> implements e<a<T>> {
    private final j<c> externalDeeplinkCacheProvider;

    private b(j<c> jVar) {
        this.externalDeeplinkCacheProvider = jVar;
    }

    public static <T extends l> b<T> a(j<c> jVar) {
        return new b<>(jVar);
    }

    public static <T extends l> a<T> c(c cVar) {
        return new a<>(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a<T> get() {
        return c((c) this.externalDeeplinkCacheProvider.get());
    }
}
