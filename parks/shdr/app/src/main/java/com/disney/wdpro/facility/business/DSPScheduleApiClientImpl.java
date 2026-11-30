package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.DSPSchedule;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.base.Preconditions;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DSPScheduleApiClientImpl implements DSPScheduleApiClient {
    private static final String SERVICE_PATH = "/orchestration/park/shdr/dsp/operation-schedules";
    private final FacilityEnvironment environment;
    private final OAuthApiClient httpApiClient;

    @Inject
    public DSPScheduleApiClientImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment) {
        this.httpApiClient = (OAuthApiClient) Preconditions.checkNotNull(oAuthApiClient);
        this.environment = (FacilityEnvironment) Preconditions.checkNotNull(facilityEnvironment);
    }

    @Override // com.disney.wdpro.facility.business.DSPScheduleApiClient
    public DSPSchedule retrieveDSPScheduleForParkID() throws IOException {
        return (DSPSchedule) this.httpApiClient.get(this.environment.getFastPassServiceUrl() + SERVICE_PATH, DSPSchedule.class).withPublicAuthentication().setUrlEncodedContentType().execute().getPayload();
    }
}
