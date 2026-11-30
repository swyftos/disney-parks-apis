package com.disney.wdpro.fnb.commons.geolocation;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class q implements tk0.e<p> {
    private final tk0.j<dp.a> analyticsHelperProvider;
    private final tk0.j<bq.a> breadcrumbsProvider;

    private q(tk0.j<dp.a> jVar, tk0.j<bq.a> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.breadcrumbsProvider = jVar2;
    }

    public static q a(tk0.j<dp.a> jVar, tk0.j<bq.a> jVar2) {
        return new q(jVar, jVar2);
    }

    public static p c(dp.a aVar, bq.a aVar2) {
        return new p(aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((dp.a) this.analyticsHelperProvider.get(), (bq.a) this.breadcrumbsProvider.get());
    }
}
