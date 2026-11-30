package com.disney.wdpro.opp.dine.mvvm.home.domain.location.utils;

import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;
import yn.c0;
import yn.m;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class HomeScreenUtilsImpl_Factory implements e<HomeScreenUtilsImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<m> facilityStatusRepositoryProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<c0> schedulesRepositoryProvider;

    private HomeScreenUtilsImpl_Factory(j<MobileOrderCopyProvider> jVar, j<c0> jVar2, j<m> jVar3, j<OppTimeFormatter> jVar4, j<OppConfiguration> jVar5) {
        this.copyProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
        this.facilityStatusRepositoryProvider = jVar3;
        this.oppTimeFormatterProvider = jVar4;
        this.oppConfigurationProvider = jVar5;
    }

    public static HomeScreenUtilsImpl_Factory create(j<MobileOrderCopyProvider> jVar, j<c0> jVar2, j<m> jVar3, j<OppTimeFormatter> jVar4, j<OppConfiguration> jVar5) {
        return new HomeScreenUtilsImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static HomeScreenUtilsImpl newInstance(MobileOrderCopyProvider mobileOrderCopyProvider, c0 c0Var, m mVar, OppTimeFormatter oppTimeFormatter, OppConfiguration oppConfiguration) {
        return new HomeScreenUtilsImpl(mobileOrderCopyProvider, c0Var, mVar, oppTimeFormatter, oppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HomeScreenUtilsImpl m158get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get(), (c0) this.schedulesRepositoryProvider.get(), (m) this.facilityStatusRepositoryProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
