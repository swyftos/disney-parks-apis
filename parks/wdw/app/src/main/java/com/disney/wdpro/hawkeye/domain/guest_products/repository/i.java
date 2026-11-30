package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.j;
import pu.m;

/* JADX INFO: loaded from: classes33.dex */
public final class i implements jm0.e<h> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<qs.a<HawkeyeMagicBandPlusDetails>> detailsCacheProvider;
    private final j<ModelMapper<su.o, HawkeyeMagicBandPlusDetails>> getMagicBandPlusDetailsMapperProvider;
    private final j<m> productsResourceProvider;

    private i(j<m> jVar, j<AuthenticationManager> jVar2, j<ModelMapper<su.o, HawkeyeMagicBandPlusDetails>> jVar3, j<qs.a<HawkeyeMagicBandPlusDetails>> jVar4, j<o> jVar5) {
        this.productsResourceProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.getMagicBandPlusDetailsMapperProvider = jVar3;
        this.detailsCacheProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static i a(j<m> jVar, j<AuthenticationManager> jVar2, j<ModelMapper<su.o, HawkeyeMagicBandPlusDetails>> jVar3, j<qs.a<HawkeyeMagicBandPlusDetails>> jVar4, j<o> jVar5) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static h c(m mVar, AuthenticationManager authenticationManager, ModelMapper<su.o, HawkeyeMagicBandPlusDetails> modelMapper, qs.a<HawkeyeMagicBandPlusDetails> aVar, o oVar) {
        return new h(mVar, authenticationManager, modelMapper, aVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((m) this.productsResourceProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ModelMapper) this.getMagicBandPlusDetailsMapperProvider.get(), (qs.a) this.detailsCacheProvider.get(), (o) this.crashHelperProvider.get());
    }
}
