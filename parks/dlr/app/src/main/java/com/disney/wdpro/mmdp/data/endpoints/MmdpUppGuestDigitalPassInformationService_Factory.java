package com.disney.wdpro.mmdp.data.endpoints;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.services.MmdpApiClient;
import com.disney.wdpro.mmdp.services.models.PassBody;
import com.disney.wdpro.mmdp.services.models.get_passes.PassInfo;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpUppGuestDigitalPassInformationService_Factory implements e<MmdpUppGuestDigitalPassInformationService> {
    private final j<f> authenticationManagerProvider;
    private final j<MmdpApiClient> mmdpApiClientProvider;
    private final j<ModelMapper<PassInfo, MmdpDigitalPassInformation>> passInfoToMmdpDigitalPassInformationMapperProvider;
    private final j<ModelMapper<MmdpDigitalPassInformation, PassBody>> passInfoToPassBodyMapperProvider;

    private MmdpUppGuestDigitalPassInformationService_Factory(j<MmdpApiClient> jVar, j<f> jVar2, j<ModelMapper<PassInfo, MmdpDigitalPassInformation>> jVar3, j<ModelMapper<MmdpDigitalPassInformation, PassBody>> jVar4) {
        this.mmdpApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.passInfoToMmdpDigitalPassInformationMapperProvider = jVar3;
        this.passInfoToPassBodyMapperProvider = jVar4;
    }

    public static MmdpUppGuestDigitalPassInformationService_Factory create(j<MmdpApiClient> jVar, j<f> jVar2, j<ModelMapper<PassInfo, MmdpDigitalPassInformation>> jVar3, j<ModelMapper<MmdpDigitalPassInformation, PassBody>> jVar4) {
        return new MmdpUppGuestDigitalPassInformationService_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MmdpUppGuestDigitalPassInformationService newInstance(MmdpApiClient mmdpApiClient, f fVar, ModelMapper<PassInfo, MmdpDigitalPassInformation> modelMapper, ModelMapper<MmdpDigitalPassInformation, PassBody> modelMapper2) {
        return new MmdpUppGuestDigitalPassInformationService(mmdpApiClient, fVar, modelMapper, modelMapper2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpUppGuestDigitalPassInformationService m83get() {
        return newInstance((MmdpApiClient) this.mmdpApiClientProvider.get(), (f) this.authenticationManagerProvider.get(), (ModelMapper) this.passInfoToMmdpDigitalPassInformationMapperProvider.get(), (ModelMapper) this.passInfoToPassBodyMapperProvider.get());
    }
}
