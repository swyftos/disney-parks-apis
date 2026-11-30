package com.disney.wdpro.fnb.commons.geolocation;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<tp.a> analyticsHelperProvider;
    private final jm0.j<rq.a> breadcrumbsProvider;

    private q(jm0.j<tp.a> jVar, jm0.j<rq.a> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.breadcrumbsProvider = jVar2;
    }

    public static q a(jm0.j<tp.a> jVar, jm0.j<rq.a> jVar2) {
        return new q(jVar, jVar2);
    }

    public static p c(tp.a aVar, rq.a aVar2) {
        return new p(aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((tp.a) this.analyticsHelperProvider.get(), (rq.a) this.breadcrumbsProvider.get());
    }
}
