package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.content.deeplink.MmdpCmsDeeplinkRepository;
import com.disney.wdpro.mmdp.data.repositories.content.deeplink.MmdpDeeplinkRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpUiDataRepositoriesModule_ProvideDeeplinkRepository$mmdp_data_releaseFactory implements e<MmdpDeeplinkRepository> {
    private final j<MmdpCmsDeeplinkRepository> cmsDeeplinkRepositoryProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvideDeeplinkRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpCmsDeeplinkRepository> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.cmsDeeplinkRepositoryProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvideDeeplinkRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpCmsDeeplinkRepository> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvideDeeplinkRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpDeeplinkRepository provideDeeplinkRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpCmsDeeplinkRepository mmdpCmsDeeplinkRepository) {
        return (MmdpDeeplinkRepository) i.e(mmdpUiDataRepositoriesModule.provideDeeplinkRepository$mmdp_data_release(mmdpCmsDeeplinkRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDeeplinkRepository m102get() {
        return provideDeeplinkRepository$mmdp_data_release(this.module, (MmdpCmsDeeplinkRepository) this.cmsDeeplinkRepositoryProvider.get());
    }
}
