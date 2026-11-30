package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestDigitalPassInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestDigitalPassInformationRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpUiDataRepositoriesModule_ProvideGuestDigitalPassInformationRepository$mmdp_data_releaseFactory implements e<MmdpGuestDigitalPassInformationRepository> {
    private final j<MmdpGuestDigitalPassInformationRepositoryImpl> implProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvideGuestDigitalPassInformationRepository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpGuestDigitalPassInformationRepositoryImpl> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.implProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvideGuestDigitalPassInformationRepository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpGuestDigitalPassInformationRepositoryImpl> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvideGuestDigitalPassInformationRepository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpGuestDigitalPassInformationRepository provideGuestDigitalPassInformationRepository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpGuestDigitalPassInformationRepositoryImpl mmdpGuestDigitalPassInformationRepositoryImpl) {
        return (MmdpGuestDigitalPassInformationRepository) i.e(mmdpUiDataRepositoriesModule.provideGuestDigitalPassInformationRepository$mmdp_data_release(mmdpGuestDigitalPassInformationRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGuestDigitalPassInformationRepository m104get() {
        return provideGuestDigitalPassInformationRepository$mmdp_data_release(this.module, (MmdpGuestDigitalPassInformationRepositoryImpl) this.implProvider.get());
    }
}
