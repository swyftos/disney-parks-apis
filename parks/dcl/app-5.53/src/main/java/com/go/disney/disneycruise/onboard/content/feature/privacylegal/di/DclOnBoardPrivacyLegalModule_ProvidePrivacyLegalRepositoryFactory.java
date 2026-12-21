package com.go.disney.disneycruise.onboard.content.feature.privacylegal.di;

import com.go.disney.disneycruise.onboard.content.feature.privacylegal.data.PrivacyLegalRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory implements Factory<PrivacyLegalRepository> {
    private final DclOnBoardPrivacyLegalModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory(DclOnBoardPrivacyLegalModule module, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PrivacyLegalRepository m1309get() {
        return providePrivacyLegalRepository(this.module, (RemoteConfig) this.remoteConfigProvider.get());
    }

    public static DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory create(DclOnBoardPrivacyLegalModule module, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory(module, remoteConfigProvider);
    }

    public static PrivacyLegalRepository providePrivacyLegalRepository(DclOnBoardPrivacyLegalModule instance, RemoteConfig remoteConfig) {
        return (PrivacyLegalRepository) Preconditions.checkNotNullFromProvides(instance.providePrivacyLegalRepository(remoteConfig));
    }
}
