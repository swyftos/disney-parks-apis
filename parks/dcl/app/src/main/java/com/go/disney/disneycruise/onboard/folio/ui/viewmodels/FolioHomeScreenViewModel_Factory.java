package com.go.disney.disneycruise.onboard.folio.ui.viewmodels;

import com.go.disney.disneycruise.onboard.folio.data.FolioDigitalReceiptsFeatureSettings;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioHomeScreenViewModel_Factory implements Factory<FolioHomeScreenViewModel> {
    private final Provider<FolioDigitalReceiptsFeatureSettings> folioDigitalReceiptsFeatureSettingsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private FolioHomeScreenViewModel_Factory(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioDigitalReceiptsFeatureSettings> folioDigitalReceiptsFeatureSettingsProvider, Provider<ResourceProvider> resourceProvider) {
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.folioDigitalReceiptsFeatureSettingsProvider = folioDigitalReceiptsFeatureSettingsProvider;
        this.resourceProvider = resourceProvider;
    }

    @Override // javax.inject.Provider
    public FolioHomeScreenViewModel get() {
        return newInstance(this.folioRepositoryProvider.get(), this.folioDigitalReceiptsFeatureSettingsProvider.get(), this.resourceProvider.get());
    }

    public static FolioHomeScreenViewModel_Factory create(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioDigitalReceiptsFeatureSettings> folioDigitalReceiptsFeatureSettingsProvider, Provider<ResourceProvider> resourceProvider) {
        return new FolioHomeScreenViewModel_Factory(folioRepositoryProvider, folioDigitalReceiptsFeatureSettingsProvider, resourceProvider);
    }

    public static FolioHomeScreenViewModel newInstance(FolioRepository folioRepository, FolioDigitalReceiptsFeatureSettings folioDigitalReceiptsFeatureSettings, ResourceProvider resourceProvider) {
        return new FolioHomeScreenViewModel(folioRepository, folioDigitalReceiptsFeatureSettings, resourceProvider);
    }
}
