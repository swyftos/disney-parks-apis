package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.configuration.CountdownConfiguration;
import com.disney.wdpro.eservices_ui.resort.couchbase.repository.ConfigurationRepository;
import com.disney.wdpro.eservices_ui.resort.data.CountdownRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideCountdownRepositoryFactory implements e<CountdownRepository> {
    private final j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final j<ConfigurationRepository> configurationRepositoryProvider;
    private final j<CountdownConfiguration> countdownConfigurationProvider;
    private final j<Executor> executorProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideCountdownRepositoryFactory(ResortDetailModule resortDetailModule, j<Executor> jVar, j<CountdownConfiguration> jVar2, j<ConfigurationRepository> jVar3, j<CommonNewRelicUtils> jVar4) {
        this.module = resortDetailModule;
        this.executorProvider = jVar;
        this.countdownConfigurationProvider = jVar2;
        this.configurationRepositoryProvider = jVar3;
        this.commonNewRelicUtilsProvider = jVar4;
    }

    public static ResortDetailModule_ProvideCountdownRepositoryFactory create(ResortDetailModule resortDetailModule, j<Executor> jVar, j<CountdownConfiguration> jVar2, j<ConfigurationRepository> jVar3, j<CommonNewRelicUtils> jVar4) {
        return new ResortDetailModule_ProvideCountdownRepositoryFactory(resortDetailModule, jVar, jVar2, jVar3, jVar4);
    }

    public static CountdownRepository provideCountdownRepository(ResortDetailModule resortDetailModule, Executor executor, CountdownConfiguration countdownConfiguration, ConfigurationRepository configurationRepository, CommonNewRelicUtils commonNewRelicUtils) {
        return (CountdownRepository) i.e(resortDetailModule.provideCountdownRepository(executor, countdownConfiguration, configurationRepository, commonNewRelicUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CountdownRepository m284get() {
        return provideCountdownRepository(this.module, (Executor) this.executorProvider.get(), (CountdownConfiguration) this.countdownConfigurationProvider.get(), (ConfigurationRepository) this.configurationRepositoryProvider.get(), (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get());
    }
}
