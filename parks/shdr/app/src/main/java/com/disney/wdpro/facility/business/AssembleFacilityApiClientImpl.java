package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityUpdateDAO;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facility.model.FvasRequestBody;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.harvest.InitUrlConnection;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AssembleFacilityApiClientImpl {
    private static final String FACILITY_VERSION = "10.3";
    private static final String FINDER_FVAS = "finder-view-assembler-service/version/compare";
    private static final String FINDER_FVASV1 = "resource-assembler-platform/v1/version/compare";
    private static final String REGION_PARAM = "region";
    private AssembleFacilityDecoder assemblefacilityDecoder;
    private FacilityUpdateDAO dao;
    private FacilityEnvironment environment;
    private OAuthApiClient httpApiClient;
    private DisneyLocale locale;

    @Inject
    public AssembleFacilityApiClientImpl(OAuthApiClient oAuthApiClient, FacilityUpdateDAO facilityUpdateDAO, AssembleFacilityDecoder assembleFacilityDecoder, FacilityEnvironment facilityEnvironment, DisneyLocale disneyLocale) {
        this.httpApiClient = (OAuthApiClient) Preconditions.checkNotNull(oAuthApiClient);
        this.environment = (FacilityEnvironment) Preconditions.checkNotNull(facilityEnvironment);
        this.dao = (FacilityUpdateDAO) Preconditions.checkNotNull(facilityUpdateDAO);
        this.assemblefacilityDecoder = (AssembleFacilityDecoder) Preconditions.checkNotNull(assembleFacilityDecoder);
        this.locale = disneyLocale;
    }

    public void loadAssembleFacility(FvasRequestBody fvasRequestBody, boolean z) throws IOException {
        loadAssembleFacility(this.environment.getServiceBaseUrl(), fvasRequestBody, z);
    }

    public void loadAssembleFacility(String str, FvasRequestBody fvasRequestBody, boolean z) throws IOException {
        System.currentTimeMillis();
        fvasRequestBody.setVersion(FACILITY_VERSION);
        this.httpApiClient.post(str, Void.class).withPublicAuthentication().appendEncodedPath(z ? FINDER_FVASV1 : FINDER_FVAS).withHeader("Content-Type", InitUrlConnection.CONTENT_TYPE_VALUE).withHeader("storeId", "shdr_mobile").withHeader("x-newrelic-id", "Uw4BWVZSGwICU1RWBAME").acceptsJson().withBody(fvasRequestBody).withResponseDecoder(this.assemblefacilityDecoder).execute();
        System.currentTimeMillis();
    }
}
