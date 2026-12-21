package com.go.disney.disneycruise.onboard.folio.ui.viewmodels;

import com.go.disney.disneycruise.onboard.folio.data.FolioDigitalReceiptsFeatureSettings;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioHomeScreenViewModel_Factory implements Factory<FolioHomeScreenViewModel> {
    private final Provider<FolioDigitalReceiptsFeatureSettings> folioDigitalReceiptsFeatureSettingsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private FolioHomeScreenViewModel_Factory(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioDigitalReceiptsFeatureSettings> folioDigitalReceiptsFeatureSettingsProvider, Provider<ResourceProvider> resourceProvider) {
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.folioDigitalReceiptsFeatureSettingsProvider = folioDigitalReceiptsFeatureSettingsProvider;
        this.resourceProvider = resourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioHomeScreenViewModel m1574get() {
        return newInstance((FolioRepository) this.folioRepositoryProvider.get(), (FolioDigitalReceiptsFeatureSettings) this.folioDigitalReceiptsFeatureSettingsProvider.get(), (ResourceProvider) this.resourceProvider.get());
    }

    public static FolioHomeScreenViewModel_Factory create(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioDigitalReceiptsFeatureSettings> folioDigitalReceiptsFeatureSettingsProvider, Provider<ResourceProvider> resourceProvider) {
        return new FolioHomeScreenViewModel_Factory(folioRepositoryProvider, folioDigitalReceiptsFeatureSettingsProvider, resourceProvider);
    }

    public static FolioHomeScreenViewModel newInstance(FolioRepository folioRepository, FolioDigitalReceiptsFeatureSettings folioDigitalReceiptsFeatureSettings, ResourceProvider resourceProvider) {
        return new FolioHomeScreenViewModel(folioRepository, folioDigitalReceiptsFeatureSettings, resourceProvider);
    }
}
