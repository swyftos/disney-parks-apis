package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesContentCachedRepository;
import com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesContentRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpUiDataRepositoriesModule_ProvidesManagePassesContentRepository$mmdp_data_releaseFactory implements e<MmdpManagePassesContentRepository> {
    private final j<MmdpManagePassesContentCachedRepository> implProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvidesManagePassesContentRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpManagePassesContentCachedRepository> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.implProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvidesManagePassesContentRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpManagePassesContentCachedRepository> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvidesManagePassesContentRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpManagePassesContentRepository providesManagePassesContentRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpManagePassesContentCachedRepository mmdpManagePassesContentCachedRepository) {
        return (MmdpManagePassesContentRepository) i.e(mmdpUiDataRepositoriesModule.providesManagePassesContentRepository$mmdp_data_release(mmdpManagePassesContentCachedRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesContentRepository m110get() {
        return providesManagePassesContentRepository$mmdp_data_release(this.module, (MmdpManagePassesContentCachedRepository) this.implProvider.get());
    }
}
