package com.go.disney.disneycruise.onboard.content.feature.helpcenter.di;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.HelpCenterRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardHelpCenterModule_ProvideHelpCenterRepositoryFactory implements Factory<HelpCenterRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;
    private final DclOnBoardHelpCenterModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private DclOnBoardHelpCenterModule_ProvideHelpCenterRepositoryFactory(DclOnBoardHelpCenterModule module, Provider<ContentDatabase> contentDatabaseProvider, Provider<ResourceProvider> resourceProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.contentDatabaseProvider = contentDatabaseProvider;
        this.resourceProvider = resourceProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HelpCenterRepository m1306get() {
        return provideHelpCenterRepository(this.module, (ContentDatabase) this.contentDatabaseProvider.get(), (ResourceProvider) this.resourceProvider.get(), (RemoteConfig) this.remoteConfigProvider.get());
    }

    public static DclOnBoardHelpCenterModule_ProvideHelpCenterRepositoryFactory create(DclOnBoardHelpCenterModule module, Provider<ContentDatabase> contentDatabaseProvider, Provider<ResourceProvider> resourceProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardHelpCenterModule_ProvideHelpCenterRepositoryFactory(module, contentDatabaseProvider, resourceProvider, remoteConfigProvider);
    }

    public static HelpCenterRepository provideHelpCenterRepository(DclOnBoardHelpCenterModule instance, ContentDatabase contentDatabase, ResourceProvider resourceProvider, RemoteConfig remoteConfig) {
        return (HelpCenterRepository) Preconditions.checkNotNullFromProvides(instance.provideHelpCenterRepository(contentDatabase, resourceProvider, remoteConfig));
    }
}
