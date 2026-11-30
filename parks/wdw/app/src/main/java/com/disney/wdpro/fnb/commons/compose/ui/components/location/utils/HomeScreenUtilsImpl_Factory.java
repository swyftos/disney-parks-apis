package com.disney.wdpro.fnb.commons.compose.ui.components.location.utils;

import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import jm0.e;
import jm0.j;
import oo.e0;
import oo.n;

/* JADX INFO: loaded from: classes15.dex */
public final class HomeScreenUtilsImpl_Factory implements e<HomeScreenUtilsImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<n> facilityStatusRepositoryProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<e0> schedulesRepositoryProvider;

    private HomeScreenUtilsImpl_Factory(j<MobileOrderCopyProvider> jVar, j<e0> jVar2, j<n> jVar3, j<OppTimeFormatter> jVar4, j<OppConfiguration> jVar5) {
        this.copyProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
        this.facilityStatusRepositoryProvider = jVar3;
        this.oppTimeFormatterProvider = jVar4;
        this.oppConfigurationProvider = jVar5;
    }

    public static HomeScreenUtilsImpl_Factory create(j<MobileOrderCopyProvider> jVar, j<e0> jVar2, j<n> jVar3, j<OppTimeFormatter> jVar4, j<OppConfiguration> jVar5) {
        return new HomeScreenUtilsImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static HomeScreenUtilsImpl newInstance(MobileOrderCopyProvider mobileOrderCopyProvider, e0 e0Var, n nVar, OppTimeFormatter oppTimeFormatter, OppConfiguration oppConfiguration) {
        return new HomeScreenUtilsImpl(mobileOrderCopyProvider, e0Var, nVar, oppTimeFormatter, oppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HomeScreenUtilsImpl m158get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get(), (e0) this.schedulesRepositoryProvider.get(), (n) this.facilityStatusRepositoryProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
