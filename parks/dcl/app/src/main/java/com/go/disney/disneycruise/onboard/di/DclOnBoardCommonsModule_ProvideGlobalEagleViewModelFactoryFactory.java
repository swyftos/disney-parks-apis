package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory implements Factory<GlobalEagleViewModelFactory> {
    private final Provider<GlobalEagleRepository> globalEagleRepositoryProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory(DclOnBoardCommonsModule module, Provider<GlobalEagleRepository> globalEagleRepositoryProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.globalEagleRepositoryProvider = globalEagleRepositoryProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    @Override // javax.inject.Provider
    public GlobalEagleViewModelFactory get() {
        return provideGlobalEagleViewModelFactory(this.module, this.globalEagleRepositoryProvider.get(), this.remoteConfigProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory create(DclOnBoardCommonsModule module, Provider<GlobalEagleRepository> globalEagleRepositoryProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory(module, globalEagleRepositoryProvider, remoteConfigProvider);
    }

    public static GlobalEagleViewModelFactory provideGlobalEagleViewModelFactory(DclOnBoardCommonsModule instance, GlobalEagleRepository globalEagleRepository, RemoteConfig remoteConfig) {
        return (GlobalEagleViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleViewModelFactory(globalEagleRepository, remoteConfig));
    }
}
