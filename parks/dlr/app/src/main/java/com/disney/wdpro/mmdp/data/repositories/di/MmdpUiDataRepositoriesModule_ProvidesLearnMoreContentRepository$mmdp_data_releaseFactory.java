package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreContentRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpUiDataRepositoriesModule_ProvidesLearnMoreContentRepository$mmdp_data_releaseFactory implements e<MmdpLearnMoreContentRepository> {
    private final j<MmdpLearnMoreContentRepositoryImpl> implProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvidesLearnMoreContentRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpLearnMoreContentRepositoryImpl> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.implProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvidesLearnMoreContentRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpLearnMoreContentRepositoryImpl> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvidesLearnMoreContentRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpLearnMoreContentRepository providesLearnMoreContentRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpLearnMoreContentRepositoryImpl mmdpLearnMoreContentRepositoryImpl) {
        return (MmdpLearnMoreContentRepository) i.e(mmdpUiDataRepositoriesModule.providesLearnMoreContentRepository$mmdp_data_release(mmdpLearnMoreContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLearnMoreContentRepository m109get() {
        return providesLearnMoreContentRepository$mmdp_data_release(this.module, (MmdpLearnMoreContentRepositoryImpl) this.implProvider.get());
    }
}
