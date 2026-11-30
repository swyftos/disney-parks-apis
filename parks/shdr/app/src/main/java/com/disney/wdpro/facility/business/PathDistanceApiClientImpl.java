package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PathDistanceApiClientImpl {
    private PathDistanceDecoder distanceDecoder;
    private FacilityEnvironment environment;
    private OAuthApiClient httpApiClient;

    @Inject
    public PathDistanceApiClientImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment, PathDistanceDecoder pathDistanceDecoder) {
        this.httpApiClient = (OAuthApiClient) Preconditions.checkNotNull(oAuthApiClient);
        this.environment = (FacilityEnvironment) Preconditions.checkNotNull(facilityEnvironment);
        this.distanceDecoder = (PathDistanceDecoder) Preconditions.checkNotNull(pathDistanceDecoder);
    }

    public void getFacilitiesDistance(Double d, Double d2, List<Facility> list) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("&destinations=");
        for (int i = 0; i < list.size(); i++) {
            if (list.size() <= 1 || i < 0 || i == list.size() - 1) {
                sb.append(list.get(i).getLatitude());
                sb.append(",");
                sb.append(list.get(i).getLongitude());
            } else {
                sb.append(list.get(i).getLatitude());
                sb.append(",");
                sb.append(list.get(i).getLongitude());
                sb.append("|");
            }
        }
        // NOTE: the hardcoded Baidu routematrix AK has been redacted from this public mirror.
        String str = "https://api.map.baidu.com/routematrix/v2/walking?output=json&origins=" + d + "," + d2 + sb.toString() + "&ak=REDACTED_BAIDU_ROUTEMATRIX_AK";
        this.distanceDecoder.setFacilities(list);
        this.httpApiClient.get(str, Void.class).withPublicAuthentication().acceptsJson().withResponseDecoder(this.distanceDecoder).execute();
    }
}
