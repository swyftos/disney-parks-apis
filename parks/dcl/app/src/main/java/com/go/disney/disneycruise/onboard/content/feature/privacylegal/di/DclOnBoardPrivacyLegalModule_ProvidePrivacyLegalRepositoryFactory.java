package com.go.disney.disneycruise.onboard.content.feature.privacylegal.di;

import com.go.disney.disneycruise.onboard.content.feature.privacylegal.data.PrivacyLegalRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory implements Factory<PrivacyLegalRepository> {
    private final DclOnBoardPrivacyLegalModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory(DclOnBoardPrivacyLegalModule module, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    @Override // javax.inject.Provider
    public PrivacyLegalRepository get() {
        return providePrivacyLegalRepository(this.module, this.remoteConfigProvider.get());
    }

    public static DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory create(DclOnBoardPrivacyLegalModule module, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory(module, remoteConfigProvider);
    }

    public static PrivacyLegalRepository providePrivacyLegalRepository(DclOnBoardPrivacyLegalModule instance, RemoteConfig remoteConfig) {
        return (PrivacyLegalRepository) Preconditions.checkNotNullFromProvides(instance.providePrivacyLegalRepository(remoteConfig));
    }
}
