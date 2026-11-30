package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import cu.m;
import fu.GuestProductDetails;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class i implements tk0.e<h> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<cs.a<HawkeyeMagicBandPlusDetails>> detailsCacheProvider;
    private final j<ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails>> getMagicBandPlusDetailsMapperProvider;
    private final j<m> productsResourceProvider;

    private i(j<m> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails>> jVar3, j<cs.a<HawkeyeMagicBandPlusDetails>> jVar4, j<o> jVar5) {
        this.productsResourceProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.getMagicBandPlusDetailsMapperProvider = jVar3;
        this.detailsCacheProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static i a(j<m> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails>> jVar3, j<cs.a<HawkeyeMagicBandPlusDetails>> jVar4, j<o> jVar5) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static h c(m mVar, com.disney.wdpro.httpclient.authentication.f fVar, ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails> modelMapper, cs.a<HawkeyeMagicBandPlusDetails> aVar, o oVar) {
        return new h(mVar, fVar, modelMapper, aVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((m) this.productsResourceProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ModelMapper) this.getMagicBandPlusDetailsMapperProvider.get(), (cs.a) this.detailsCacheProvider.get(), (o) this.crashHelperProvider.get());
    }
}
