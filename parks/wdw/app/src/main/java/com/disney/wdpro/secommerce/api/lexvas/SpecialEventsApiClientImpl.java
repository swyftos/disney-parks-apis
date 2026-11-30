package com.disney.wdpro.secommerce.api.lexvas;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.mvp.models.AffiliationIdsResponse;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventTicket;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventsResponse;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.google.common.base.s;
import com.google.common.base.y;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class SpecialEventsApiClientImpl implements SpecialEventsApiClient {
    public static final String AFFILIATION_IDS = "affiliation-ids";
    public static final String HEADER_GUEST_RESORT_RESERVATIONS = "X-Disney-Internal-ProductTypes-Guest-Resort-Reservations";
    public static final String HEADER_TIME_MACHINE = "x-disney-internal-systemdateoverride";
    public static final String LEXVAS_PATH = "lexicon-view-assembler-service";
    public static final String PARAM_AFFILIATIONS = "affiliations";
    public static final String PARAM_CATEGORY = "category";
    public static final String PARAM_DESTINATION_ID = "destinationId";
    public static final String PARAM_GUEST_RESORT_RESERVATIONS = "guestResortReservations";
    public static final String PARAM_LOWEST_PRICE_CALENDAR = "lowestPriceCalendar";
    public static final String PARAM_MARKETABLE = "marketable";
    public static final String PARAM_PRICE_GRID_TYPE = "priceGridType";
    public static final String PARAM_RENEWAL = "renewal";
    public static final String PARAM_STORE_ID = "storeId";
    private static final String PRODUCT_TYPES = "product-types";
    private a appVersionUtils;
    private o crashHelper;
    private final SpecialEventsEnvironment environment;
    private final x oAuthApiClient;
    private RemoteConfiguration remoteConfiguration;

    @Inject
    public SpecialEventsApiClientImpl(x xVar, SpecialEventsEnvironment specialEventsEnvironment, o oVar, RemoteConfiguration remoteConfiguration, a aVar) {
        s.s(xVar);
        s.s(specialEventsEnvironment);
        this.oAuthApiClient = xVar;
        this.environment = specialEventsEnvironment;
        this.crashHelper = oVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    @Override // com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient
    public AffiliationIdsResponse getAllowedAffiliationIds(AffiliationIdsRequestData affiliationIdsRequestData) throws Throwable {
        Throwable th;
        e0 e0VarI;
        List listA;
        int iD;
        String specialEventsLexVasServiceUrl = this.environment.getSpecialEventsLexVasServiceUrl();
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableLexVASExtHostForAndroid", Boolean.class))) {
            specialEventsLexVasServiceUrl = this.environment.getSpecialEventsLexVasExtServiceUrl();
        }
        l.d dVarG = this.oAuthApiClient.c(specialEventsLexVasServiceUrl, AffiliationIdsResponse.class).e().f(LEXVAS_PATH).g(AFFILIATION_IDS);
        if (!y.b(affiliationIdsRequestData.getSellableOnDate())) {
            dVarG.t(HEADER_TIME_MACHINE, affiliationIdsRequestData.getSellableOnDate());
        }
        dVarG.u(PARAM_CATEGORY, affiliationIdsRequestData.getCategory()).u(PARAM_MARKETABLE, Boolean.valueOf(affiliationIdsRequestData.isMarketable()).toString()).u("destinationId", affiliationIdsRequestData.getDestination()).u(PARAM_STORE_ID, affiliationIdsRequestData.getStoreId()).m().c();
        j0 j0VarG = j0.s(specialEventsLexVasServiceUrl).a().c(PARAM_CATEGORY, affiliationIdsRequestData.getCategory()).c(PARAM_MARKETABLE, Boolean.valueOf(affiliationIdsRequestData.isMarketable()).toString()).c("destinationId", affiliationIdsRequestData.getDestination()).c(PARAM_STORE_ID, affiliationIdsRequestData.getStoreId()).g();
        HashMap map = new HashMap();
        map.put(SpecialEventCommerceConstants.ANALYTICS_FLOW, "SpecialEvents");
        map.put(SpecialEventCommerceConstants.ANALYTICS_ENDPOINT, j0VarG.toString());
        this.crashHelper.trackTimedActionStart("Affiliations", map);
        try {
            e0VarI = dVarG.i();
            th = null;
        } catch (IOException e) {
            th = e;
            e0VarI = null;
        }
        if (e0VarI != null) {
            iD = e0VarI.d();
            listA = e0VarI.a(SpecialEventCommerceConstants.X_CONVERSATION_ID);
        } else if (th instanceof i0) {
            i0 i0Var = (i0) th;
            int statusCode = i0Var.getStatusCode();
            Map headers = i0Var.getHeaders();
            listA = headers != null ? (List) headers.get(SpecialEventCommerceConstants.X_CONVERSATION_ID) : null;
            iD = statusCode;
        } else {
            listA = null;
            iD = 0;
        }
        map.put("statusCode", Integer.valueOf(iD));
        if (!d.a(listA)) {
            map.put(SpecialEventCommerceConstants.ANALYTICS_CONVERSATION_ID, listA.get(0));
        }
        this.crashHelper.trackTimedActionUpdate("Affiliations", map);
        if (th != null) {
            throw th;
        }
        if (e0VarI.c() != null) {
            return (AffiliationIdsResponse) e0VarI.c();
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
    }

    @Override // com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient
    public Object getSpecialEventsResponse(SpecialEventsRequestData specialEventsRequestData) throws Throwable {
        Throwable th;
        e0 e0VarI;
        List listA;
        int iD;
        String specialEventsLexVasServiceUrl = this.environment.getSpecialEventsLexVasServiceUrl();
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableLexVASExtHostForAndroid", Boolean.class))) {
            specialEventsLexVasServiceUrl = this.environment.getSpecialEventsLexVasExtServiceUrl();
        }
        l.d dVarG = y.b(specialEventsRequestData.getProductType()) ? this.oAuthApiClient.c(specialEventsLexVasServiceUrl, SpecialEventsResponse.class).e().f(LEXVAS_PATH).g(PRODUCT_TYPES) : this.oAuthApiClient.c(specialEventsLexVasServiceUrl, SpecialEventTicket.class).e().f(LEXVAS_PATH).g(PRODUCT_TYPES).g(specialEventsRequestData.getProductType());
        if (!y.b(specialEventsRequestData.getSellableOnDate())) {
            dVarG.t(HEADER_TIME_MACHINE, specialEventsRequestData.getSellableOnDate());
        }
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsGuestResortReservations", String.class), false)) {
            dVarG.t(HEADER_GUEST_RESORT_RESERVATIONS, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE);
        }
        dVarG.u(PARAM_CATEGORY, specialEventsRequestData.getCategory()).u(PARAM_PRICE_GRID_TYPE, specialEventsRequestData.getPriceGridType()).u(PARAM_LOWEST_PRICE_CALENDAR, Boolean.valueOf(specialEventsRequestData.isLowestPriceCalendar()).toString()).u(PARAM_MARKETABLE, Boolean.valueOf(specialEventsRequestData.isMarketable()).toString()).u("affiliations", specialEventsRequestData.getAffiliations()).u("destinationId", specialEventsRequestData.getDestination()).u(PARAM_RENEWAL, Boolean.valueOf(specialEventsRequestData.isIncludeRenewal()).toString()).u(PARAM_STORE_ID, specialEventsRequestData.getStoreId()).m().c();
        if (!y.b(specialEventsRequestData.getGuestResortReservations())) {
            dVarG.u(PARAM_GUEST_RESORT_RESERVATIONS, specialEventsRequestData.getGuestResortReservations());
        }
        j0.c cVarC = j0.s(specialEventsLexVasServiceUrl).a().c(PARAM_CATEGORY, specialEventsRequestData.getCategory()).c(PARAM_PRICE_GRID_TYPE, specialEventsRequestData.getPriceGridType()).c(PARAM_LOWEST_PRICE_CALENDAR, Boolean.valueOf(specialEventsRequestData.isLowestPriceCalendar()).toString()).c(PARAM_MARKETABLE, Boolean.valueOf(specialEventsRequestData.isMarketable()).toString()).c("affiliations", specialEventsRequestData.getAffiliations()).c("destinationId", specialEventsRequestData.getDestination()).c(PARAM_RENEWAL, Boolean.valueOf(specialEventsRequestData.isIncludeRenewal()).toString()).c(PARAM_STORE_ID, specialEventsRequestData.getStoreId());
        if (!y.b(specialEventsRequestData.getGuestResortReservations())) {
            cVarC.c(PARAM_GUEST_RESORT_RESERVATIONS, specialEventsRequestData.getGuestResortReservations());
        }
        j0 j0VarG = cVarC.g();
        HashMap map = new HashMap();
        map.put(SpecialEventCommerceConstants.ANALYTICS_FLOW, "SpecialEvents");
        map.put(SpecialEventCommerceConstants.ANALYTICS_ENDPOINT, j0VarG.toString());
        this.crashHelper.trackTimedActionStart(SpecialEventCommerceConstants.ANALYTICS_PRODUCT_TYPES, map);
        try {
            e0VarI = dVarG.i();
            th = null;
        } catch (IOException e) {
            th = e;
            e0VarI = null;
        }
        if (e0VarI != null) {
            iD = e0VarI.d();
            listA = e0VarI.a(SpecialEventCommerceConstants.X_CONVERSATION_ID);
        } else if (th instanceof i0) {
            i0 i0Var = (i0) th;
            int statusCode = i0Var.getStatusCode();
            Map headers = i0Var.getHeaders();
            listA = headers != null ? (List) headers.get(SpecialEventCommerceConstants.X_CONVERSATION_ID) : null;
            iD = statusCode;
        } else {
            listA = null;
            iD = 0;
        }
        map.put("statusCode", Integer.valueOf(iD));
        if (e0VarI != null && e0VarI.c() != null && (e0VarI.c() instanceof SpecialEventsResponse) && ((SpecialEventsResponse) e0VarI.c()).getSpecialEventTickets() != null) {
            map.put(SpecialEventCommerceConstants.ANALYTICS_NUMBER_OF_TICKETS, Integer.valueOf(((SpecialEventsResponse) e0VarI.c()).getSpecialEventTickets().size()));
        }
        if (!d.a(listA)) {
            map.put(SpecialEventCommerceConstants.ANALYTICS_CONVERSATION_ID, listA.get(0));
        }
        this.crashHelper.trackTimedActionUpdate(SpecialEventCommerceConstants.ANALYTICS_PRODUCT_TYPES, map);
        if (th != null) {
            throw th;
        }
        if (e0VarI.c() != null) {
            return e0VarI.c();
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
    }
}
