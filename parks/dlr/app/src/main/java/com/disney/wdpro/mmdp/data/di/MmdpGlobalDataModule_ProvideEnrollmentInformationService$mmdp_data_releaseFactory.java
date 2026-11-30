package com.disney.wdpro.mmdp.data.di;

import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import com.disney.wdpro.mmdp.data.endpoints.MmdpEnrollmentInformationService;
import com.disney.wdpro.mmdp.data.endpoints.MmdpUppEnrollmentInformationService;
import com.disney.wdpro.mmdp.services.MmdpApiClient;
import com.google.common.base.p;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpGlobalDataModule_ProvideEnrollmentInformationService$mmdp_data_releaseFactory implements e<MmdpEnrollmentInformationService> {
    private final j<MmdpUppEnrollmentInformationService> implProvider;
    private final j<MmdpApiClient> mmdpApiClientProvider;
    private final j<p<MmdpSecretConfig>> mmdpSecretConfigProvider;
    private final MmdpGlobalDataModule module;

    private MmdpGlobalDataModule_ProvideEnrollmentInformationService$mmdp_data_releaseFactory(MmdpGlobalDataModule mmdpGlobalDataModule, j<MmdpApiClient> jVar, j<p<MmdpSecretConfig>> jVar2, j<MmdpUppEnrollmentInformationService> jVar3) {
        this.module = mmdpGlobalDataModule;
        this.mmdpApiClientProvider = jVar;
        this.mmdpSecretConfigProvider = jVar2;
        this.implProvider = jVar3;
    }

    public static MmdpGlobalDataModule_ProvideEnrollmentInformationService$mmdp_data_releaseFactory create(MmdpGlobalDataModule mmdpGlobalDataModule, j<MmdpApiClient> jVar, j<p<MmdpSecretConfig>> jVar2, j<MmdpUppEnrollmentInformationService> jVar3) {
        return new MmdpGlobalDataModule_ProvideEnrollmentInformationService$mmdp_data_releaseFactory(mmdpGlobalDataModule, jVar, jVar2, jVar3);
    }

    public static MmdpEnrollmentInformationService provideEnrollmentInformationService$mmdp_data_release(MmdpGlobalDataModule mmdpGlobalDataModule, MmdpApiClient mmdpApiClient, p<MmdpSecretConfig> pVar, MmdpUppEnrollmentInformationService mmdpUppEnrollmentInformationService) {
        return (MmdpEnrollmentInformationService) i.e(mmdpGlobalDataModule.provideEnrollmentInformationService$mmdp_data_release(mmdpApiClient, pVar, mmdpUppEnrollmentInformationService));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpEnrollmentInformationService m70get() {
        return provideEnrollmentInformationService$mmdp_data_release(this.module, (MmdpApiClient) this.mmdpApiClientProvider.get(), (p) this.mmdpSecretConfigProvider.get(), (MmdpUppEnrollmentInformationService) this.implProvider.get());
    }
}
