package com.disney.wdpro.mmdp.data.di;

import com.disney.wdpro.mmdp.data.endpoints.MmdpGuestDigitalPassInformationService;
import com.disney.wdpro.mmdp.data.endpoints.MmdpUppGuestDigitalPassInformationService;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpGlobalDataModule_ProvideDigitalPassInformationService$mmdp_data_releaseFactory implements e<MmdpGuestDigitalPassInformationService> {
    private final j<MmdpUppGuestDigitalPassInformationService> implProvider;
    private final MmdpGlobalDataModule module;

    private MmdpGlobalDataModule_ProvideDigitalPassInformationService$mmdp_data_releaseFactory(MmdpGlobalDataModule mmdpGlobalDataModule, j<MmdpUppGuestDigitalPassInformationService> jVar) {
        this.module = mmdpGlobalDataModule;
        this.implProvider = jVar;
    }

    public static MmdpGlobalDataModule_ProvideDigitalPassInformationService$mmdp_data_releaseFactory create(MmdpGlobalDataModule mmdpGlobalDataModule, j<MmdpUppGuestDigitalPassInformationService> jVar) {
        return new MmdpGlobalDataModule_ProvideDigitalPassInformationService$mmdp_data_releaseFactory(mmdpGlobalDataModule, jVar);
    }

    public static MmdpGuestDigitalPassInformationService provideDigitalPassInformationService$mmdp_data_release(MmdpGlobalDataModule mmdpGlobalDataModule, MmdpUppGuestDigitalPassInformationService mmdpUppGuestDigitalPassInformationService) {
        return (MmdpGuestDigitalPassInformationService) i.e(mmdpGlobalDataModule.provideDigitalPassInformationService$mmdp_data_release(mmdpUppGuestDigitalPassInformationService));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGuestDigitalPassInformationService m69get() {
        return provideDigitalPassInformationService$mmdp_data_release(this.module, (MmdpUppGuestDigitalPassInformationService) this.implProvider.get());
    }
}
