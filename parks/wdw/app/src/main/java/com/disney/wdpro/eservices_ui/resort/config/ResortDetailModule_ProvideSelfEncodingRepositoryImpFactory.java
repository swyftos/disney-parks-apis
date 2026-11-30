package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.local.SelfEncodeConfiguration;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodeApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingConfigurationRepository;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideSelfEncodingRepositoryImpFactory implements e<SelfEncodingRepositoryImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CommonPreferencesUtils> commonPreferencesUtilsProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<Executor> executorProvider;
    private final ResortDetailModule module;
    private final j<SelfEncodeApiClient> selfEncodeApiClientProvider;
    private final j<SelfEncodeConfiguration> selfEncodeConfigurationProvider;
    private final j<SelfEncodingApiClient> selfEncodingApiClientProvider;
    private final j<SelfEncodingConfigurationRepository> selfEncodingConfigurationRepositoryProvider;

    private ResortDetailModule_ProvideSelfEncodingRepositoryImpFactory(ResortDetailModule resortDetailModule, j<AuthenticationManager> jVar, j<Executor> jVar2, j<SelfEncodeConfiguration> jVar3, j<SelfEncodingConfigurationRepository> jVar4, j<SelfEncodeApiClient> jVar5, j<DateTimeUtils> jVar6, j<CommonPreferencesUtils> jVar7, j<SelfEncodingApiClient> jVar8) {
        this.module = resortDetailModule;
        this.authenticationManagerProvider = jVar;
        this.executorProvider = jVar2;
        this.selfEncodeConfigurationProvider = jVar3;
        this.selfEncodingConfigurationRepositoryProvider = jVar4;
        this.selfEncodeApiClientProvider = jVar5;
        this.dateTimeUtilsProvider = jVar6;
        this.commonPreferencesUtilsProvider = jVar7;
        this.selfEncodingApiClientProvider = jVar8;
    }

    public static ResortDetailModule_ProvideSelfEncodingRepositoryImpFactory create(ResortDetailModule resortDetailModule, j<AuthenticationManager> jVar, j<Executor> jVar2, j<SelfEncodeConfiguration> jVar3, j<SelfEncodingConfigurationRepository> jVar4, j<SelfEncodeApiClient> jVar5, j<DateTimeUtils> jVar6, j<CommonPreferencesUtils> jVar7, j<SelfEncodingApiClient> jVar8) {
        return new ResortDetailModule_ProvideSelfEncodingRepositoryImpFactory(resortDetailModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static SelfEncodingRepositoryImpl provideSelfEncodingRepositoryImp(ResortDetailModule resortDetailModule, AuthenticationManager authenticationManager, Executor executor, SelfEncodeConfiguration selfEncodeConfiguration, SelfEncodingConfigurationRepository selfEncodingConfigurationRepository, SelfEncodeApiClient selfEncodeApiClient, DateTimeUtils dateTimeUtils, CommonPreferencesUtils commonPreferencesUtils, SelfEncodingApiClient selfEncodingApiClient) {
        return (SelfEncodingRepositoryImpl) i.e(resortDetailModule.provideSelfEncodingRepositoryImp(authenticationManager, executor, selfEncodeConfiguration, selfEncodingConfigurationRepository, selfEncodeApiClient, dateTimeUtils, commonPreferencesUtils, selfEncodingApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodingRepositoryImpl m315get() {
        return provideSelfEncodingRepositoryImp(this.module, (AuthenticationManager) this.authenticationManagerProvider.get(), (Executor) this.executorProvider.get(), (SelfEncodeConfiguration) this.selfEncodeConfigurationProvider.get(), (SelfEncodingConfigurationRepository) this.selfEncodingConfigurationRepositoryProvider.get(), (SelfEncodeApiClient) this.selfEncodeApiClientProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (CommonPreferencesUtils) this.commonPreferencesUtilsProvider.get(), (SelfEncodingApiClient) this.selfEncodingApiClientProvider.get());
    }
}
