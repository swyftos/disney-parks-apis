package com.disney.wdpro.eservices_ui.resort.data.impl;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.configuration.CountdownConfiguration;
import com.disney.wdpro.eservices_ui.resort.couchbase.repository.ConfigurationRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class CountdownRepositoryImpl_Factory implements e<CountdownRepositoryImpl> {
    private final j<ConfigurationRepository> configurationRepositoryProvider;
    private final j<CountdownConfiguration> countdownConfigurationProvider;
    private final j<Executor> executorProvider;
    private final j<CommonNewRelicUtils> newRelicUtilsProvider;

    private CountdownRepositoryImpl_Factory(j<Executor> jVar, j<CountdownConfiguration> jVar2, j<ConfigurationRepository> jVar3, j<CommonNewRelicUtils> jVar4) {
        this.executorProvider = jVar;
        this.countdownConfigurationProvider = jVar2;
        this.configurationRepositoryProvider = jVar3;
        this.newRelicUtilsProvider = jVar4;
    }

    public static CountdownRepositoryImpl_Factory create(j<Executor> jVar, j<CountdownConfiguration> jVar2, j<ConfigurationRepository> jVar3, j<CommonNewRelicUtils> jVar4) {
        return new CountdownRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CountdownRepositoryImpl newInstance(Executor executor, CountdownConfiguration countdownConfiguration, ConfigurationRepository configurationRepository, CommonNewRelicUtils commonNewRelicUtils) {
        return new CountdownRepositoryImpl(executor, countdownConfiguration, configurationRepository, commonNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CountdownRepositoryImpl m324get() {
        return newInstance((Executor) this.executorProvider.get(), (CountdownConfiguration) this.countdownConfigurationProvider.get(), (ConfigurationRepository) this.configurationRepositoryProvider.get(), (CommonNewRelicUtils) this.newRelicUtilsProvider.get());
    }
}
