package com.disney.wdpro.eservices_ui.folio.detail.di;

import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.ScrollableLayoutManager;
import com.disney.wdpro.eservices_ui.folio.detail.FolioDetailFragment;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DetailsModule_ProvideScrollableLayoutManager$resort_folio_releaseFactory implements e<ScrollableLayoutManager> {
    private final j<FolioDetailFragment> folioDetailFragmentProvider;
    private final DetailsModule module;

    private DetailsModule_ProvideScrollableLayoutManager$resort_folio_releaseFactory(DetailsModule detailsModule, j<FolioDetailFragment> jVar) {
        this.module = detailsModule;
        this.folioDetailFragmentProvider = jVar;
    }

    public static DetailsModule_ProvideScrollableLayoutManager$resort_folio_releaseFactory create(DetailsModule detailsModule, j<FolioDetailFragment> jVar) {
        return new DetailsModule_ProvideScrollableLayoutManager$resort_folio_releaseFactory(detailsModule, jVar);
    }

    public static ScrollableLayoutManager provideScrollableLayoutManager$resort_folio_release(DetailsModule detailsModule, FolioDetailFragment folioDetailFragment) {
        return (ScrollableLayoutManager) i.e(detailsModule.provideScrollableLayoutManager$resort_folio_release(folioDetailFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScrollableLayoutManager m49get() {
        return provideScrollableLayoutManager$resort_folio_release(this.module, (FolioDetailFragment) this.folioDetailFragmentProvider.get());
    }
}
