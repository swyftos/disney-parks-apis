package com.disney.wdpro.eservices_ui.folio.detail.di;

import com.disney.wdpro.eservices_ui.folio.detail.FolioDetailFragment;
import com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DetailsModule_ProvideDisclaimerListener$resort_folio_releaseFactory implements e<DisclaimerListener> {
    private final j<FolioDetailFragment> folioDetailFragmentProvider;
    private final DetailsModule module;

    private DetailsModule_ProvideDisclaimerListener$resort_folio_releaseFactory(DetailsModule detailsModule, j<FolioDetailFragment> jVar) {
        this.module = detailsModule;
        this.folioDetailFragmentProvider = jVar;
    }

    public static DetailsModule_ProvideDisclaimerListener$resort_folio_releaseFactory create(DetailsModule detailsModule, j<FolioDetailFragment> jVar) {
        return new DetailsModule_ProvideDisclaimerListener$resort_folio_releaseFactory(detailsModule, jVar);
    }

    public static DisclaimerListener provideDisclaimerListener$resort_folio_release(DetailsModule detailsModule, FolioDetailFragment folioDetailFragment) {
        return (DisclaimerListener) i.e(detailsModule.provideDisclaimerListener$resort_folio_release(folioDetailFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisclaimerListener m48get() {
        return provideDisclaimerListener$resort_folio_release(this.module, (FolioDetailFragment) this.folioDetailFragmentProvider.get());
    }
}
