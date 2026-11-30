package rq;

import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements jm0.e<a> {
    private final j<up.a> breadcrumbManagerProvider;
    private final j<c> resourceWrapperProvider;

    private b(j<up.a> jVar, j<c> jVar2) {
        this.breadcrumbManagerProvider = jVar;
        this.resourceWrapperProvider = jVar2;
    }

    public static b a(j<up.a> jVar, j<c> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(up.a aVar, c cVar) {
        return new a(aVar, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((up.a) this.breadcrumbManagerProvider.get(), (c) this.resourceWrapperProvider.get());
    }
}
