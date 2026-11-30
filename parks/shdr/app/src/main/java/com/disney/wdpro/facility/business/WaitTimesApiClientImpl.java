package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dto.WaitTimeResponseDTO;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class WaitTimesApiClientImpl implements WaitTimesApiClient {
    private static final String REGION_PARAM = "region";
    private static final String URL_PATTERN_WITH_DESTINATION = "resource-assembler-platform/public/wait-times/%s";
    private final FacilityEnvironment environment;
    private final OAuthApiClient httpApiClient;
    private final DisneyLocale locale;

    @Inject
    public WaitTimesApiClientImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment, DisneyLocale disneyLocale) {
        this.httpApiClient = (OAuthApiClient) Preconditions.checkNotNull(oAuthApiClient);
        this.environment = (FacilityEnvironment) Preconditions.checkNotNull(facilityEnvironment);
        this.locale = (DisneyLocale) Preconditions.checkNotNull(disneyLocale);
    }

    private Map<String, WaitTimeInfo> parseResponse(WaitTimeResponseDTO waitTimeResponseDTO) {
        if (waitTimeResponseDTO.getEntries().isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap mapNewHashMap = Maps.newHashMap();
        for (WaitTimeInfo waitTimeInfo : waitTimeResponseDTO.getEntries()) {
            mapNewHashMap.put(waitTimeInfo.getFacilityId(), waitTimeInfo);
        }
        return mapNewHashMap;
    }

    @Override // com.disney.wdpro.facility.business.WaitTimesApiClient
    public Map<String, WaitTimeInfo> retrieveWaitTimesForDestination(String str) throws IOException {
        Preconditions.checkArgument(str != null, "destination must not be null");
        HashMap map = new HashMap();
        map.putAll(parseResponse((WaitTimeResponseDTO) this.httpApiClient.get(this.environment.getServiceBaseUrl(), WaitTimeResponseDTO.class).withPublicAuthentication().appendEncodedPath(String.format(Locale.US, URL_PATTERN_WITH_DESTINATION, str)).withParam("region", this.locale.getRegion()).acceptsJson().setUrlEncodedContentType().execute().getPayload()));
        return map;
    }
}
