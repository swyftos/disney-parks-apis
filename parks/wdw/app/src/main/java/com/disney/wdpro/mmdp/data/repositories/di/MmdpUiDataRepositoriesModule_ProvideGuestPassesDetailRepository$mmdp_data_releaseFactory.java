package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepositoryImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class MmdpUiDataRepositoriesModule_ProvideGuestPassesDetailRepository$mmdp_data_releaseFactory implements e<MmdpGuestPassesDetailRepository> {
    private final j<MmdpGuestPassesDetailRepositoryImpl> implProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvideGuestPassesDetailRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpGuestPassesDetailRepositoryImpl> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.implProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvideGuestPassesDetailRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpGuestPassesDetailRepositoryImpl> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvideGuestPassesDetailRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpGuestPassesDetailRepository provideGuestPassesDetailRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpGuestPassesDetailRepositoryImpl mmdpGuestPassesDetailRepositoryImpl) {
        return (MmdpGuestPassesDetailRepository) i.e(mmdpUiDataRepositoriesModule.provideGuestPassesDetailRepository$mmdp_data_release(mmdpGuestPassesDetailRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGuestPassesDetailRepository m105get() {
        return provideGuestPassesDetailRepository$mmdp_data_release(this.module, (MmdpGuestPassesDetailRepositoryImpl) this.implProvider.get());
    }
}
