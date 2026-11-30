package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BuildArrivalWindowErrorModelsUseCase_Factory implements e<BuildArrivalWindowErrorModelsUseCase> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderLiveConfigurations> liveConfigurationsProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<MobileOrderArrivalWindowErrorRepository> repositoryProvider;

    private BuildArrivalWindowErrorModelsUseCase_Factory(j<MobileOrderArrivalWindowErrorRepository> jVar, j<OppTimeFormatter> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderLiveConfigurations> jVar4) {
        this.repositoryProvider = jVar;
        this.oppTimeFormatterProvider = jVar2;
        this.copyProvider = jVar3;
        this.liveConfigurationsProvider = jVar4;
    }

    public static BuildArrivalWindowErrorModelsUseCase_Factory create(j<MobileOrderArrivalWindowErrorRepository> jVar, j<OppTimeFormatter> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderLiveConfigurations> jVar4) {
        return new BuildArrivalWindowErrorModelsUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static BuildArrivalWindowErrorModelsUseCase newInstance(MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository, OppTimeFormatter oppTimeFormatter, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return new BuildArrivalWindowErrorModelsUseCase(mobileOrderArrivalWindowErrorRepository, oppTimeFormatter, mobileOrderCopyProvider, mobileOrderLiveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildArrivalWindowErrorModelsUseCase m17get() {
        return newInstance((MobileOrderArrivalWindowErrorRepository) this.repositoryProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderLiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
