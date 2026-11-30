package vu;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class b implements e<a> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<tq.b<xq.a>> configurationRepositoryProvider;
    private final j<qs.a> secretSettingsProvider;

    private b(j<tq.b<xq.a>> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<qs.a> jVar3) {
        this.configurationRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.secretSettingsProvider = jVar3;
    }

    public static b a(j<tq.b<xq.a>> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<qs.a> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(tq.b<xq.a> bVar, com.disney.wdpro.commons.utils.a aVar, qs.a aVar2) {
        return new a(bVar, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((tq.b) this.configurationRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (qs.a) this.secretSettingsProvider.get());
    }
}
