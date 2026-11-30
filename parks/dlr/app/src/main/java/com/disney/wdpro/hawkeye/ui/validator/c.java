package com.disney.wdpro.hawkeye.ui.validator;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements e<b> {
    private final j<f> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.hawkeye.domain.link.repository.a> lookupRepositoryProvider;
    private final j<tq.b<com.disney.wdpro.hawkeye.cms.validator.a>> scanTabContentRepoProvider;

    private c(j<com.disney.wdpro.hawkeye.domain.link.repository.a> jVar, j<f> jVar2, j<o> jVar3, j<tq.b<com.disney.wdpro.hawkeye.cms.validator.a>> jVar4) {
        this.lookupRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.scanTabContentRepoProvider = jVar4;
    }

    public static c a(j<com.disney.wdpro.hawkeye.domain.link.repository.a> jVar, j<f> jVar2, j<o> jVar3, j<tq.b<com.disney.wdpro.hawkeye.cms.validator.a>> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(com.disney.wdpro.hawkeye.domain.link.repository.a aVar, f fVar, o oVar, tq.b<com.disney.wdpro.hawkeye.cms.validator.a> bVar) {
        return new b(aVar, fVar, oVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((com.disney.wdpro.hawkeye.domain.link.repository.a) this.lookupRepositoryProvider.get(), (f) this.authenticationManagerProvider.get(), (o) this.crashHelperProvider.get(), (tq.b) this.scanTabContentRepoProvider.get());
    }
}
