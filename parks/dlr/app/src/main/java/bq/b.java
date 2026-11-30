package bq;

import tk0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements tk0.e<a> {
    private final j<ep.a> breadcrumbManagerProvider;
    private final j<c> resourceWrapperProvider;

    private b(j<ep.a> jVar, j<c> jVar2) {
        this.breadcrumbManagerProvider = jVar;
        this.resourceWrapperProvider = jVar2;
    }

    public static b a(j<ep.a> jVar, j<c> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(ep.a aVar, c cVar) {
        return new a(aVar, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((ep.a) this.breadcrumbManagerProvider.get(), (c) this.resourceWrapperProvider.get());
    }
}
