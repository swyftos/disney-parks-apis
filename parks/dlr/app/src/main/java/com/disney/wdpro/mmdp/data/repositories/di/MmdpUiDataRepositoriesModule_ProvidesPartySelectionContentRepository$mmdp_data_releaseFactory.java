package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentCachedRepository;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpUiDataRepositoriesModule_ProvidesPartySelectionContentRepository$mmdp_data_releaseFactory implements e<MmdpPartySelectionContentRepository> {
    private final j<MmdpPartySelectionContentCachedRepository> implProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvidesPartySelectionContentRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpPartySelectionContentCachedRepository> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.implProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvidesPartySelectionContentRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpPartySelectionContentCachedRepository> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvidesPartySelectionContentRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpPartySelectionContentRepository providesPartySelectionContentRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpPartySelectionContentCachedRepository mmdpPartySelectionContentCachedRepository) {
        return (MmdpPartySelectionContentRepository) i.e(mmdpUiDataRepositoriesModule.providesPartySelectionContentRepository$mmdp_data_release(mmdpPartySelectionContentCachedRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPartySelectionContentRepository m111get() {
        return providesPartySelectionContentRepository$mmdp_data_release(this.module, (MmdpPartySelectionContentCachedRepository) this.implProvider.get());
    }
}
