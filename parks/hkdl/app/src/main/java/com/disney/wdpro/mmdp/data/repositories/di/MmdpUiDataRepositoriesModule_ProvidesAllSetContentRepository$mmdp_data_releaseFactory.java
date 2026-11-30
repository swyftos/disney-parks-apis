package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.content.allset.MmdpAllSetContentCachedRepository;
import com.disney.wdpro.mmdp.data.repositories.content.allset.MmdpAllSetContentRepository;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpUiDataRepositoriesModule_ProvidesAllSetContentRepository$mmdp_data_releaseFactory implements e<MmdpAllSetContentRepository> {
    private final j<MmdpAllSetContentCachedRepository> implProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvidesAllSetContentRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpAllSetContentCachedRepository> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.implProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvidesAllSetContentRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpAllSetContentCachedRepository> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvidesAllSetContentRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpAllSetContentRepository providesAllSetContentRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpAllSetContentCachedRepository mmdpAllSetContentCachedRepository) {
        return (MmdpAllSetContentRepository) i.e(mmdpUiDataRepositoriesModule.providesAllSetContentRepository$mmdp_data_release(mmdpAllSetContentCachedRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAllSetContentRepository m107get() {
        return providesAllSetContentRepository$mmdp_data_release(this.module, (MmdpAllSetContentCachedRepository) this.implProvider.get());
    }
}
