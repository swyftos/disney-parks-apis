package com.disney.wdpro.facility.business;

import com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facility.model.ParkCalendar;
import com.disney.wdpro.facility.model.ParkCalendarMode;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.inject.Inject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ParkCalendarApiClientImpl implements ParkCalendarApiClient {
    private FacilityEnvironment environment;
    private OAuthApiClient httpApiClient;

    @Inject
    public ParkCalendarApiClientImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment) {
        this.httpApiClient = (OAuthApiClient) Preconditions.checkNotNull(oAuthApiClient);
        this.environment = (FacilityEnvironment) Preconditions.checkNotNull(facilityEnvironment);
    }

    @Override // com.disney.wdpro.facility.business.ParkCalendarApiClient
    public ParkCalendar getCalendarForPark(String str, Date date, ParkCalendarMode parkCalendarMode) throws IOException {
        Preconditions.checkNotNull(str);
        HttpApiClient.RequestBuilder requestBuilderAppendEncodedPath = this.httpApiClient.get(this.environment.getServiceBaseUrl(), ParkCalendar.class).withPublicAuthentication().appendEncodedPath("mobile-service/public/finder/calendar").appendEncodedPath(str);
        if (date != null) {
            requestBuilderAppendEncodedPath.withParam("date", convertDateToString(date));
        }
        if (parkCalendarMode != null) {
            requestBuilderAppendEncodedPath.withParam(DeepLinkResortHybrid.MODE, parkCalendarMode.getValue());
        } else {
            requestBuilderAppendEncodedPath.withParam(DeepLinkResortHybrid.MODE, ParkCalendarMode.SIMPLE_DAY.getValue());
        }
        requestBuilderAppendEncodedPath.withParam("region", this.environment.getSite()).acceptsJson().setJsonContentType();
        return (ParkCalendar) requestBuilderAppendEncodedPath.execute().getPayload();
    }

    private String convertDateToString(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd").format(date);
    }
}
