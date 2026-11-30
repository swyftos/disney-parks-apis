package com.disney.hkdlcore.di.managers;

import android.content.Context;
import com.disney.hkdlcore.di.HKDLCoreConfig;
import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import com.disney.hkdlcore.domain.CommonResourceUseCase;
import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.domain.TranslationUseCase;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCommonResourceManager_Factory implements dl0.e<HKDLCommonResourceManager> {
    private final j<CommonResourceUseCase> commonResourceUseCaseProvider;
    private final j<HKDLCoreConfig> configProvider;
    private final j<Context> contextProvider;
    private final j<n> crashHelperProvider;
    private final j<DataResourceUseCase> dataResourceUseCaseProvider;
    private final j<HKDLCoreEnvironmentProvider> envProvider;
    private final j<NetworkManager> networkManagerProvider;
    private final j<TranslationUseCase> translationUseCaseProvider;

    private HKDLCommonResourceManager_Factory(j<NetworkManager> jVar, j<Context> jVar2, j<HKDLCoreEnvironmentProvider> jVar3, j<HKDLCoreConfig> jVar4, j<DataResourceUseCase> jVar5, j<TranslationUseCase> jVar6, j<CommonResourceUseCase> jVar7, j<n> jVar8) {
        this.networkManagerProvider = jVar;
        this.contextProvider = jVar2;
        this.envProvider = jVar3;
        this.configProvider = jVar4;
        this.dataResourceUseCaseProvider = jVar5;
        this.translationUseCaseProvider = jVar6;
        this.commonResourceUseCaseProvider = jVar7;
        this.crashHelperProvider = jVar8;
    }

    public static HKDLCommonResourceManager_Factory create(j<NetworkManager> jVar, j<Context> jVar2, j<HKDLCoreEnvironmentProvider> jVar3, j<HKDLCoreConfig> jVar4, j<DataResourceUseCase> jVar5, j<TranslationUseCase> jVar6, j<CommonResourceUseCase> jVar7, j<n> jVar8) {
        return new HKDLCommonResourceManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static HKDLCommonResourceManager newInstance(NetworkManager networkManager, Context context, HKDLCoreEnvironmentProvider hKDLCoreEnvironmentProvider, HKDLCoreConfig hKDLCoreConfig, DataResourceUseCase dataResourceUseCase, TranslationUseCase translationUseCase, CommonResourceUseCase commonResourceUseCase, n nVar) {
        return new HKDLCommonResourceManager(networkManager, context, hKDLCoreEnvironmentProvider, hKDLCoreConfig, dataResourceUseCase, translationUseCase, commonResourceUseCase, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCommonResourceManager m319get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get(), (Context) this.contextProvider.get(), (HKDLCoreEnvironmentProvider) this.envProvider.get(), (HKDLCoreConfig) this.configProvider.get(), (DataResourceUseCase) this.dataResourceUseCaseProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get(), (CommonResourceUseCase) this.commonResourceUseCaseProvider.get(), (n) this.crashHelperProvider.get());
    }
}
