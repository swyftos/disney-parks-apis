package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.errors.party_selection.DasDynamicDataPartySelectionContentRepository;
import com.disney.wdpro.ma.das.ui.errors.party_selection.DasPartySelectionContentRepository;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasErrorBannerDependenciesModule_ProvidePartySelectionBannerContentRepository$ma_das_ui_releaseFactory implements e<DasPartySelectionContentRepository> {
    private final DasErrorBannerDependenciesModule module;
    private final j<DasDynamicDataPartySelectionContentRepository> partySelectionErrorMessagesContentRepositoryProvider;

    private DasErrorBannerDependenciesModule_ProvidePartySelectionBannerContentRepository$ma_das_ui_releaseFactory(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, j<DasDynamicDataPartySelectionContentRepository> jVar) {
        this.module = dasErrorBannerDependenciesModule;
        this.partySelectionErrorMessagesContentRepositoryProvider = jVar;
    }

    public static DasErrorBannerDependenciesModule_ProvidePartySelectionBannerContentRepository$ma_das_ui_releaseFactory create(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, j<DasDynamicDataPartySelectionContentRepository> jVar) {
        return new DasErrorBannerDependenciesModule_ProvidePartySelectionBannerContentRepository$ma_das_ui_releaseFactory(dasErrorBannerDependenciesModule, jVar);
    }

    public static DasPartySelectionContentRepository providePartySelectionBannerContentRepository$ma_das_ui_release(DasErrorBannerDependenciesModule dasErrorBannerDependenciesModule, DasDynamicDataPartySelectionContentRepository dasDynamicDataPartySelectionContentRepository) {
        return (DasPartySelectionContentRepository) i.e(dasErrorBannerDependenciesModule.providePartySelectionBannerContentRepository$ma_das_ui_release(dasDynamicDataPartySelectionContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPartySelectionContentRepository m214get() {
        return providePartySelectionBannerContentRepository$ma_das_ui_release(this.module, (DasDynamicDataPartySelectionContentRepository) this.partySelectionErrorMessagesContentRepositoryProvider.get());
    }
}
