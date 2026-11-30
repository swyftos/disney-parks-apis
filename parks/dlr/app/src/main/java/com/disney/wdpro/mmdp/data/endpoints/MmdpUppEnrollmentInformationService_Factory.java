package com.disney.wdpro.mmdp.data.endpoints;

import com.disney.wdpro.mmdp.services.MmdpApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpUppEnrollmentInformationService_Factory implements e<MmdpUppEnrollmentInformationService> {
    private final j<MmdpApiClient> mmdpApiClientProvider;

    private MmdpUppEnrollmentInformationService_Factory(j<MmdpApiClient> jVar) {
        this.mmdpApiClientProvider = jVar;
    }

    public static MmdpUppEnrollmentInformationService_Factory create(j<MmdpApiClient> jVar) {
        return new MmdpUppEnrollmentInformationService_Factory(jVar);
    }

    public static MmdpUppEnrollmentInformationService newInstance(MmdpApiClient mmdpApiClient) {
        return new MmdpUppEnrollmentInformationService(mmdpApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpUppEnrollmentInformationService m82get() {
        return newInstance((MmdpApiClient) this.mmdpApiClientProvider.get());
    }
}
