package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facility.model.Menus;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.base.Preconditions;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MenuApiClientImpl implements MenuApiClient {
    private static final String SERVICE_PATH = "product-service/orchestration/menus/";
    private final FacilityEnvironment environment;
    private final OAuthApiClient httpClient;

    @Inject
    public MenuApiClientImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment) {
        Preconditions.checkNotNull(oAuthApiClient);
        Preconditions.checkNotNull(facilityEnvironment);
        this.httpClient = oAuthApiClient;
        this.environment = facilityEnvironment;
    }

    @Override // com.disney.wdpro.facility.business.MenuApiClient
    public Menus fetchMenusForFacility(String str, String str2, MenuApiClient.MealType mealType) throws IOException {
        String str3;
        Preconditions.checkNotNull(str, "The facilityId cannot be null.");
        HttpApiClient.RequestBuilder requestBuilderAcceptsJson = this.httpClient.get(this.environment.getServiceBaseUrl(), Menus.class).withPublicAuthentication().appendEncodedPath(SERVICE_PATH).appendEncodedPath(str).setJsonContentType().acceptsJson();
        if (str2 != null && !str2.isEmpty()) {
            requestBuilderAcceptsJson.withParam("meal-period-id", str2);
        }
        if (mealType != null && (str3 = mealType.parameterType) != null) {
            requestBuilderAcceptsJson.withParam("meal-period-type", str3);
        }
        return (Menus) requestBuilderAcceptsJson.execute().getPayload();
    }
}
