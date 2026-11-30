package com.disney.wdpro.ticketsandpasses.service.api.tms;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.ListOfSellableProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.tms.DirtyWordCheck;
import com.disney.wdpro.ticketsandpasses.service.model.tms.EntitlementResponse;
import com.disney.wdpro.ticketsandpasses.service.model.tms.GuestShareRequestContext;
import com.disney.wdpro.ticketsandpasses.service.model.tms.GuestShareResponseContext;
import com.disney.wdpro.ticketsandpasses.service.model.tms.LinkEntitlementGuestRequest;
import com.disney.wdpro.ticketsandpasses.service.model.tms.NicknameResource;
import com.disney.wdpro.ticketsandpasses.service.model.tms.NicknameResourceResponse;
import com.disney.wdpro.ticketsandpasses.service.model.tms.PrimaryGuestMultipleLinkResponse;
import com.disney.wdpro.ticketsandpasses.service.util.ResponseUtils;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.base.s;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Instrumented
public class TicketsAndPassesTmsApiClientImpl implements TicketsAndPassesTmsApiClient {
    private static final String AP_MOCK_DATA_HEADER = "X-Disney-Internal-Mock-AP";
    private static final String AP_MOCK_DATA_HEADER_DLR_VALUE = "dlr_qep_upgrade";
    private static final String AP_MOCK_DATA_HEADER_WDW_VALUE = "wdw_qep_upgrade";
    private static final String AP_PRODUCTS = "ap-products";
    private static final String CONTEXT_ID = "contextId";
    private static final String DESTINATION_DLR = "DLR";
    private static final String DESTINATION_EMPTY = "";
    private static final String DESTINATION_WDW = "WDW";
    private static final String ENV2_REDIRECT_HEADER_KEY = "X-Disney-Internal-SFServiceHost";
    private static final String ENV2_REDIRECT_HEADER_VALUE = "https://env2.nge.api.go.com";
    private static final String EVAS_V2_PATH = "entitlements/v2/B2C";
    private static final String FIELDS_ENTITLEMENTS_FILTER = "entitlements,productInstances{names/policies/options},guestId,policies,blockoutDates";
    private static final String FIELDS_ENTITLEMENT_FILTER = "productInstance.names,entitlement";
    private static final String HIDEBARCODE_VALUE = "true";
    private static final String INCLUDE_RENEWAL_INFORMATION = "includeRenewalInformation";
    private static final String INCLUDE_RESERVATIONS = "includeReservations";
    private static final String INCLUDE_UPGRADE_INFORMATION = "includeUpgradeInformation";
    private static final String PARAM_DESTINATION = "destination";
    private static final String PARAM_FIELDS = "fields";
    private static final String PARAM_HIDEBARCODE = "hideBarcode";
    private static final String PARAM_NUMDAYSTOFILTER = "numDaysToFilter";
    private static final String PARAM_STOREID = "storeId";
    private static final String PARAM_TEXT = "text";
    private static final String TICKETS = "tickets";
    private static final String UPGRADES_MOCK_DATA_HEADER = "X-Disney-Internal-Mock-Upgrade";
    private final TnPClientServicesNewRelicCrashHelper crashHelper;
    private final TicketsAndPassesEnvironment environment;
    private final y oAuthApiClient;
    private final x time;

    @Inject
    public TicketsAndPassesTmsApiClientImpl(y yVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        this.oAuthApiClient = yVar;
        this.environment = ticketsAndPassesEnvironment;
        this.time = xVar;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
    }

    private String formatSellableOnDate(Calendar calendar) {
        SimpleDateFormat simpleDateFormatG = this.time.G();
        simpleDateFormatG.setTimeZone(calendar.getTimeZone());
        return simpleDateFormatG.format(calendar.getTime());
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient
    public NicknameResourceResponse assignTicketNickname(String str, NicknameResource nicknameResource) throws IOException {
        IOException iOException;
        f0 f0VarI;
        s.e(!com.google.common.base.y.b(str), "visualId is null or empty");
        l.d dVarP = this.oAuthApiClient.d(this.environment.getTicketManagementServiceUrl(), Object.class).b().f("entitlements/").g(str).g("nicknames").m().p(nicknameResource);
        this.crashHelper.trackTimedActionStart(k0.s(this.environment.getTicketManagementServiceUrl()).a().a("entitlements/").b(str).b("nicknames").g().toString(), TicketAndPassesServiceConstants.ANALYTICS_ASSIGN_TICKET_NICKNAME, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            f0VarI = dVarP.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_ASSIGN_TICKET_NICKNAME, ResponseUtils.getStatusCode(f0VarI, iOException), ResponseUtils.getConversationIdHeader(f0VarI, iOException), null);
        if (iOException == null) {
            return new NicknameResourceResponse(f0VarI.d() == 200);
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient
    public DirtyWordCheck checkDirtyWordsNickname(String str) throws IOException {
        IOException iOException;
        f0 f0VarI;
        s.d(!com.google.common.base.y.b(str));
        l.d dVarD = this.oAuthApiClient.c(this.environment.getServiceBaseUrl(), DirtyWordCheck.class).b().g("lists-service").g("dirty-words").g("default").g("check").u(PARAM_TEXT, str).m().d();
        this.crashHelper.trackTimedActionStart(k0.s(this.environment.getServiceBaseUrl()).a().b("lists-service").b("dirty-words").b("default").b("check").c(PARAM_TEXT, str).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_CHECK_DIRTY_WORDS_NICKNAME, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            f0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_CHECK_DIRTY_WORDS_NICKNAME, ResponseUtils.getStatusCode(f0VarI, iOException), ResponseUtils.getConversationIdHeader(f0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        DirtyWordCheck dirtyWordCheck = (DirtyWordCheck) f0VarI.c();
        if (dirtyWordCheck != null) {
            return dirtyWordCheck;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(f0VarI.d())));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient
    public EntitlementResponse getEntitlement(String str) throws IOException {
        IOException iOException;
        f0 f0VarI;
        s.e(!com.google.common.base.y.b(str), "visualId is null or empty");
        l.d dVarD = this.oAuthApiClient.c(this.environment.getEntitlementViewAssemblyServiceUrl(), EntitlementResponse.class).b().f("entitlements/").g(str).u(PARAM_FIELDS, FIELDS_ENTITLEMENT_FILTER).m().d();
        this.crashHelper.trackTimedActionStart(k0.s(this.environment.getEntitlementViewAssemblyServiceUrl()).a().a("entitlements/").b(str).c(PARAM_FIELDS, FIELDS_ENTITLEMENT_FILTER).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_GET_ENTITLEMENT, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            f0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_GET_ENTITLEMENT, ResponseUtils.getStatusCode(f0VarI, iOException), ResponseUtils.getConversationIdHeader(f0VarI, iOException), null);
        if (iOException == null) {
            return (EntitlementResponse) f0VarI.c();
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient
    public ListOfEntitlementsResponse getListOfEntitlementsResponse(EntitlementRequestData entitlementRequestData) throws IOException {
        String str;
        IOException iOException;
        f0 f0VarI;
        l.d dVarD = this.oAuthApiClient.c(this.environment.getEntitlementViewAssemblyServiceUrl(), ListOfEntitlementsResponse.class).b().f(EVAS_V2_PATH).g(entitlementRequestData.getOwnerId()).g(TICKETS).t("Cache-Control", "no-cache, max-age=0").t(TicketAndPassesServiceConstants.X_DISNEY_PEARL_HEADER, HIDEBARCODE_VALUE).t(TicketAndPassesServiceConstants.X_DISNEY_PARK_SPECIFIC, HIDEBARCODE_VALUE).u(PARAM_HIDEBARCODE, HIDEBARCODE_VALUE).u(PARAM_STOREID, entitlementRequestData.getStoreId()).u(PARAM_DESTINATION, entitlementRequestData.getDestination()).u(CONTEXT_ID, entitlementRequestData.getContextId()).u(INCLUDE_UPGRADE_INFORMATION, Boolean.toString(entitlementRequestData.isIncludeUpgradeInformation())).u(INCLUDE_RENEWAL_INFORMATION, Boolean.toString(entitlementRequestData.isIncludeRenewalInformation())).m().d();
        k0.c cVarC = k0.s(this.environment.getEntitlementViewAssemblyServiceUrl()).a().a(EVAS_V2_PATH).b(entitlementRequestData.getOwnerId()).b(TICKETS).c(PARAM_HIDEBARCODE, HIDEBARCODE_VALUE).c(PARAM_STOREID, entitlementRequestData.getStoreId()).c(PARAM_DESTINATION, entitlementRequestData.getDestination()).c(CONTEXT_ID, entitlementRequestData.getContextId()).c(INCLUDE_UPGRADE_INFORMATION, Boolean.toString(entitlementRequestData.isIncludeUpgradeInformation())).c(INCLUDE_RENEWAL_INFORMATION, Boolean.toString(entitlementRequestData.isIncludeRenewalInformation()));
        if (entitlementRequestData.isUseEnv2()) {
            dVarD.t(ENV2_REDIRECT_HEADER_KEY, ENV2_REDIRECT_HEADER_VALUE);
        }
        if (entitlementRequestData.getDestination() == DESTINATION_DLR) {
            dVarD.u(INCLUDE_RESERVATIONS, Boolean.toString(entitlementRequestData.isIncludeReservations()));
            cVarC.c(INCLUDE_RESERVATIONS, Boolean.toString(entitlementRequestData.isIncludeReservations()));
        }
        if (entitlementRequestData.getSellableOnDate() != null) {
            dVarD.t("X-Disney-Internal-SystemDateOverride", formatSellableOnDate(entitlementRequestData.getSellableOnDate()));
        }
        if (entitlementRequestData.getNumDaysToFilter() != null) {
            dVarD.u(PARAM_NUMDAYSTOFILTER, entitlementRequestData.getNumDaysToFilter());
            cVarC.c(PARAM_NUMDAYSTOFILTER, entitlementRequestData.getNumDaysToFilter());
        }
        if (entitlementRequestData.isIncludeMainEntrancePass()) {
            dVarD.t(TicketAndPassesServiceConstants.X_DISNEY_INTERNAL_SHOW_DLR_MEP_SELFADMIT, HIDEBARCODE_VALUE);
        }
        if (entitlementRequestData.isIncludeUpgradeInformation()) {
            str = TicketAndPassesServiceConstants.ANALYTICS_AP_UPGRADES;
        } else {
            str = entitlementRequestData.isIncludeRenewalInformation() ? TicketAndPassesServiceConstants.ANALYTICS_AP_RENEWALS : TicketAndPassesServiceConstants.ANALYTICS_TNP;
        }
        this.crashHelper.trackTimedActionStart(cVarC.g().toString(), TicketAndPassesServiceConstants.ANALYTICS_FETCH_ENTITLEMENTS, str);
        try {
            f0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(f0VarI, iOException);
        List<String> conversationIdHeader = ResponseUtils.getConversationIdHeader(f0VarI, iOException);
        ListOfEntitlementsResponse listOfEntitlementsResponse = f0VarI != null ? (ListOfEntitlementsResponse) f0VarI.c() : null;
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_FETCH_ENTITLEMENTS, statusCode, conversationIdHeader, (listOfEntitlementsResponse == null || listOfEntitlementsResponse.getEntitlements() == null) ? "" : String.valueOf(listOfEntitlementsResponse.getEntitlements().size()));
        if (iOException != null) {
            throw iOException;
        }
        if (listOfEntitlementsResponse != null) {
            return listOfEntitlementsResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(statusCode)));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient
    public ListOfSellableProductsResponse getListOfSellableProductsResponse(SellableProductsRequestData sellableProductsRequestData) throws IOException {
        IOException iOException;
        f0 f0VarI;
        l.d dVarU = this.oAuthApiClient.c(this.environment.getEntitlementViewAssemblyServiceUrl(), ListOfSellableProductsResponse.class).b().f(EVAS_V2_PATH).g(sellableProductsRequestData.getOwnerId()).g(AP_PRODUCTS).t("Cache-Control", "no-cache, max-age=0").u(PARAM_HIDEBARCODE, HIDEBARCODE_VALUE).u(PARAM_STOREID, sellableProductsRequestData.getStoreId()).u(PARAM_DESTINATION, sellableProductsRequestData.getDestination()).u(CONTEXT_ID, sellableProductsRequestData.getContextId());
        Boolean bool = Boolean.FALSE;
        l.d dVarD = dVarU.u(INCLUDE_RENEWAL_INFORMATION, bool.toString()).m().d();
        if (sellableProductsRequestData.isUseEnv2()) {
            dVarD.t(ENV2_REDIRECT_HEADER_KEY, ENV2_REDIRECT_HEADER_VALUE);
        }
        if (sellableProductsRequestData.getSellableOnDate() != null) {
            dVarD.t("X-Disney-Internal-SystemDateOverride", formatSellableOnDate(sellableProductsRequestData.getSellableOnDate()));
        }
        this.crashHelper.trackTimedActionStart(k0.s(this.environment.getEntitlementViewAssemblyServiceUrl()).a().a(EVAS_V2_PATH).b(sellableProductsRequestData.getOwnerId()).b(AP_PRODUCTS).c(PARAM_HIDEBARCODE, HIDEBARCODE_VALUE).c(PARAM_STOREID, sellableProductsRequestData.getStoreId()).c(PARAM_DESTINATION, sellableProductsRequestData.getDestination()).c(CONTEXT_ID, sellableProductsRequestData.getContextId()).c(INCLUDE_RENEWAL_INFORMATION, bool.toString()).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_PRODUCT_TYPES, TicketAndPassesServiceConstants.ANALYTICS_AP_SALES);
        try {
            f0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(f0VarI, iOException);
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_PRODUCT_TYPES, statusCode, ResponseUtils.getConversationIdHeader(f0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        ListOfSellableProductsResponse listOfSellableProductsResponse = (ListOfSellableProductsResponse) f0VarI.c();
        if (listOfSellableProductsResponse != null) {
            return listOfSellableProductsResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(statusCode)));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient
    public GuestShareResponseContext linkEntitlement(String str, GuestShareRequestContext guestShareRequestContext) throws IOException {
        IOException iOException;
        f0 f0VarI;
        s.e(!com.google.common.base.y.b(str), "visualId is null or empty");
        s.t(guestShareRequestContext, "guestContext is null");
        l.d dVarP = this.oAuthApiClient.d(this.environment.getTicketManagementServiceUrl(), GuestShareResponseContext.class).b().f("entitlements/").g(str).g("guests").m().d().p(guestShareRequestContext);
        this.crashHelper.trackTimedActionStart(k0.s(this.environment.getTicketManagementServiceUrl()).a().a("entitlements/").b(str).b("guests").g().toString(), TicketAndPassesServiceConstants.ANALYTICS_LINK_ENTITLEMENT, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            f0VarI = dVarP.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_LINK_ENTITLEMENT, ResponseUtils.getStatusCode(f0VarI, iOException), ResponseUtils.getConversationIdHeader(f0VarI, iOException), null);
        if (iOException == null) {
            return (GuestShareResponseContext) f0VarI.c();
        }
        throw iOException;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.j0 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    @Override // com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient
    public boolean linkEntitlementPrimaryGuest(LinkEntitlementGuestRequest linkEntitlementGuestRequest, String str) throws j0, JsonParseException, IOException {
        IOException iOException;
        f0 f0VarI;
        l.d dVarP = this.oAuthApiClient.d(this.environment.getTicketManagementServiceUrl(), JsonObject.class).b().f("entitlements/primary-guest-multiple-link").m().d().p(linkEntitlementGuestRequest);
        this.crashHelper.trackTimedActionStart(k0.s(this.environment.getTicketManagementServiceUrl()).a().a("entitlements/primary-guest-multiple-link").g().toString(), TicketAndPassesServiceConstants.ANALYTICS_LINK_ENTITLEMENT_PRIMARY_GUEST, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            f0VarI = dVarP.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_LINK_ENTITLEMENT_PRIMARY_GUEST, ResponseUtils.getStatusCode(f0VarI, iOException), ResponseUtils.getConversationIdHeader(f0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        JsonElement jsonElement = ((JsonObject) f0VarI.c()).get(str);
        if (jsonElement == null) {
            throw new JsonParseException("The entitlement information is not present in the response body");
        }
        PrimaryGuestMultipleLinkResponse primaryGuestMultipleLinkResponse = (PrimaryGuestMultipleLinkResponse) GsonInstrumentation.fromJson(new Gson(), jsonElement, PrimaryGuestMultipleLinkResponse.class);
        int code = primaryGuestMultipleLinkResponse.getCode();
        if (code == 200) {
            return true;
        }
        throw new j0(code, primaryGuestMultipleLinkResponse.getMessage(), (Object) null);
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient
    public void unlinkEntitlement(String str, String str2) throws IOException {
        IOException iOException;
        f0 f0VarI;
        s.e(!com.google.common.base.y.b(str), "visualId is null or empty");
        s.e(!com.google.common.base.y.b(str2), "guestId is null or empty");
        l.d dVarG = this.oAuthApiClient.b(this.environment.getTicketManagementServiceUrl(), Object.class).b().m().f("entitlements/").g(str).g("guests").g(str2);
        this.crashHelper.trackTimedActionStart(k0.s(this.environment.getTicketManagementServiceUrl()).a().a("entitlements/").b(str).b("guests").b(str2).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_UNLINK_ENTITLEMENT, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            f0VarI = dVarG.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_UNLINK_ENTITLEMENT, ResponseUtils.getStatusCode(f0VarI, iOException), ResponseUtils.getConversationIdHeader(f0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
    }
}
