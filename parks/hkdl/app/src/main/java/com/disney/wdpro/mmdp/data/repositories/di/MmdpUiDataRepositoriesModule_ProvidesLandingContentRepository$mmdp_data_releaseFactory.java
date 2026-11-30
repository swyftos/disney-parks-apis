package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingContentRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpUiDataRepositoriesModule_ProvidesLandingContentRepository$mmdp_data_releaseFactory implements e<MmdpLandingContentRepository> {
    private final j<MmdpLandingContentRepositoryImpl> implProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvidesLandingContentRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpLandingContentRepositoryImpl> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.implProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvidesLandingContentRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpLandingContentRepositoryImpl> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvidesLandingContentRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpLandingContentRepository providesLandingContentRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpLandingContentRepositoryImpl mmdpLandingContentRepositoryImpl) {
        return (MmdpLandingContentRepository) i.e(mmdpUiDataRepositoriesModule.providesLandingContentRepository$mmdp_data_release(mmdpLandingContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLandingContentRepository m108get() {
        return providesLandingContentRepository$mmdp_data_release(this.module, (MmdpLandingContentRepositoryImpl) this.implProvider.get());
    }
}
