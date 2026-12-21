package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory implements Factory<GlobalEagleViewModelFactory> {
    private final Provider<GlobalEagleRepository> globalEagleRepositoryProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory(DclOnBoardCommonsModule module, Provider<GlobalEagleRepository> globalEagleRepositoryProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.globalEagleRepositoryProvider = globalEagleRepositoryProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalEagleViewModelFactory m1388get() {
        return provideGlobalEagleViewModelFactory(this.module, (GlobalEagleRepository) this.globalEagleRepositoryProvider.get(), (RemoteConfig) this.remoteConfigProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory create(DclOnBoardCommonsModule module, Provider<GlobalEagleRepository> globalEagleRepositoryProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory(module, globalEagleRepositoryProvider, remoteConfigProvider);
    }

    public static GlobalEagleViewModelFactory provideGlobalEagleViewModelFactory(DclOnBoardCommonsModule instance, GlobalEagleRepository globalEagleRepository, RemoteConfig remoteConfig) {
        return (GlobalEagleViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleViewModelFactory(globalEagleRepository, remoteConfig));
    }
}
