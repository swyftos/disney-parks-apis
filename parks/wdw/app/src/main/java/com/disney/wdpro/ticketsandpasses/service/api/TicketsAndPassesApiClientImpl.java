package com.disney.wdpro.ticketsandpasses.service.api;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.BulkHttpApiClient;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.DatedTicketOrders;
import com.disney.wdpro.ticketsandpasses.service.model.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.GuestEntitlementCount;
import com.disney.wdpro.ticketsandpasses.service.model.Product;
import com.disney.wdpro.ticketsandpasses.service.model.ProductCalendarDTO;
import com.disney.wdpro.ticketsandpasses.service.model.SessionCommitResponse;
import com.disney.wdpro.ticketsandpasses.service.model.TickeratorSession;
import com.disney.wdpro.ticketsandpasses.service.model.TicketAgeMismatch;
import com.disney.wdpro.ticketsandpasses.service.model.TicketBlockoutDetails;
import com.disney.wdpro.ticketsandpasses.service.model.TicketOrders;
import com.disney.wdpro.ticketsandpasses.service.model.TicketPassEntitlementCount;
import com.disney.wdpro.ticketsandpasses.service.model.TicketTransfer;
import com.disney.wdpro.ticketsandpasses.service.model.TicketTransferResponse;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesAssignEntitlement;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesValidateEntitlement;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.ProductTypeRequest;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.ProductTypesResponse;
import com.disney.wdpro.ticketsandpasses.service.util.ResponseUtils;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes29.dex */
public class TicketsAndPassesApiClientImpl implements TicketsAndPassesApiClient {
    public static final String ADMISSION_TRANSFERS = "admission-transfers";
    public static final String BLOCKOUT_FETCH_URL = "%s/ticket-blockout-dates?ticket_idtype=ticket_code&ticketid_value=%s&start_date=%s&end_date=%s";
    public static final String EXPAND_SERVICE_URL_BASE = "%s/admission-entitlements?guest-id-type=xid&guest-id-value=%s&status=active";
    public static final String EXPAND_SERVICE_URL_PARAMS = "%s/expand?url=%s&expand=admissionEntitlements(.(self,wdproProduct(ticket),daysRemaining,guest(self))),packageAdmissionEntitlements(.(self,ticketProduct(self),wdproTicketCode(ticket),daysRemaining,guest(self)))&fields=admissionEntitlements(.(links(ticketProduct),errors,entitlementId,validityStartDate,validityEndDate,lastDateUsed,transferable,ticketStatus,guest(title,firstName,lastName,dateOfBirth,guestType,guestIdentifiers),wdproProduct(errors,id,name,options,category(id)),daysRemaining(entitlementDetails(.(ParkInfo(.(TotalNumberOfDaysRemaining,ParkType))))))),packageAdmissionEntitlements(.(errors,entitlementId,barCodeNumber,type,startDate,endDate,guest(firstName,lastName,guestIdentifiers),wdproTicketCode(errors,id,name,ticket(errors,category),options)))&ignoreMissingLinks=true";
    private static final String LEXVAS_PATH = "lexicon-view-assembler-service/product-calendars";
    private static final String PARAM_AFFILIATIONS = "affiliations";
    private static final String PARAM_DESTINATION_ID = "destinationId";
    private static final String PARAM_ENTITLEMENT_ID = "entitlementId";
    private static final String PARAM_GUEST_ID = "guestId";
    private static final String PARAM_GUEST_ID_TYPE = "guestIdType";
    private static final String PARAM_HIDE_BARCODE = "hideBarcode";
    private static final String PARAM_PRICE_GRID_TYPE = "priceGridType";
    private static final String PARAM_SESSION_ID = "sessionId";
    private static final String PARAM_SPECIAL_OFFER = "specialOffer";
    private static final String PARAM_STORE_ID = "storeId";
    private static final String PARAM_TYPE = "type";
    private static final String PARAM_VALUE = "value";
    private static final String PARAM_VIEW = "view";
    private static final String SEG_ASSIGN = "assign";
    private static final String SEG_COMMIT = "commit";
    private static final String SEG_ENTITLEMENT_COUNT = "entitlementCount";
    private static final String SEG_VALIDATE = "validate";
    public static final String SITE = "x-disney-internal-site";
    public static final String SWID = "swid";
    public static final String TICKERATE_SESSION = "tickerate-session";
    private static final String VAS_PATH = "ticket-view-assembler-service/v1/product-calendars";
    public static final String WDW_DESTINATION_ID_NUMBER = "80007798";
    private final BulkHttpApiClient bulkHttpApiClient;
    private final TnPClientServicesNewRelicCrashHelper crashHelper;
    private final TicketsAndPassesEnvironment environment;
    private final x oAuthApiClient;
    private final RemoteConfiguration remoteConfiguration;

    private static final class AssignEntitlementGuest {
        String entitlementId;
        String guestId;
        String guestIdType;

        public AssignEntitlementGuest(String str, String str2, String str3) {
            this.guestIdType = str;
            this.guestId = str2;
            this.entitlementId = str3;
        }
    }

    public static class Entitlements {

        @SerializedName("entitlements")
        EntitlementData entitlement;
    }

    public static class EntitlementsList {
        List<EntitlementData> entitlements;
    }

    @Inject
    public TicketsAndPassesApiClientImpl(x xVar, BulkHttpApiClient bulkHttpApiClient, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration) {
        s.s(xVar);
        s.s(ticketsAndPassesEnvironment);
        this.oAuthApiClient = xVar;
        this.bulkHttpApiClient = bulkHttpApiClient;
        this.environment = ticketsAndPassesEnvironment;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.remoteConfiguration = remoteConfiguration;
    }

    private String getTickeratorSessionUrl() {
        String str = (String) this.remoteConfiguration.getAsType("tickeratorUrl", String.class);
        if (y.b(str)) {
            return this.environment.getTickeratorSessionUrl();
        }
        return str + "/" + TICKERATE_SESSION;
    }

    private String getTicketTransferServiceUrl() {
        String str = (String) this.remoteConfiguration.getAsType("tickeratorUrl", String.class);
        if (y.b(str)) {
            return this.environment.getTicketTransferServiceUrl();
        }
        return str + "/" + ADMISSION_TRANSFERS;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TicketsAndPassesAssignEntitlement assignEntitlement(String str, String str2, String str3, String str4, String str5, String str6) throws IOException {
        IOException iOException;
        e0 e0VarI;
        s.s(str);
        s.s(str6);
        String tickeratorSessionUrl = getTickeratorSessionUrl();
        l.d dVarD = this.oAuthApiClient.d(tickeratorSessionUrl, TicketsAndPassesAssignEntitlement.class).b().t("swid", str6).t(SITE, str5).g(SEG_ASSIGN).g(str).p(new AssignEntitlementGuest(str2, str3, str4)).m().d();
        this.crashHelper.trackTimedActionStart(j0.s(tickeratorSessionUrl).a().b(SEG_ASSIGN).b(str).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_ASSIGN_ENTITLEMENT, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_ASSIGN_ENTITLEMENT, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI == null) {
            return new TicketsAndPassesAssignEntitlement("Assignment Failed", "response was null");
        }
        TicketsAndPassesAssignEntitlement ticketsAndPassesAssignEntitlement = (TicketsAndPassesAssignEntitlement) e0VarI.c();
        if (e0VarI.d() == 204) {
            return new TicketsAndPassesAssignEntitlement(true);
        }
        if (ticketsAndPassesAssignEntitlement != null) {
            return ticketsAndPassesAssignEntitlement;
        }
        return new TicketsAndPassesAssignEntitlement("Assignment Failed", "TicketPassAssignEntitlement in response was null, status: " + e0VarI.d());
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public List<EntitlementData> commitCollectionSession(String str, String str2) throws IOException {
        s.s(str);
        s.s(str2);
        return ((EntitlementsList) this.oAuthApiClient.d(getTickeratorSessionUrl(), EntitlementsList.class).b().t("swid", str2).g(SEG_COMMIT).g(str).m().d().i().c()).entitlements;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public EntitlementData commitSession(String str, String str2, String str3) throws IOException {
        IOException iOException;
        e0 e0VarI;
        s.s(str);
        s.s(str3);
        String tickeratorSessionUrl = getTickeratorSessionUrl();
        l.d dVarD = this.oAuthApiClient.d(tickeratorSessionUrl, SessionCommitResponse.class).b().t("swid", str3).t(SITE, str2).g(SEG_COMMIT).g(str).m().d();
        this.crashHelper.trackTimedActionStart(j0.s(tickeratorSessionUrl).a().b(SEG_COMMIT).b(str).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_COMMIT_SESSION, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_COMMIT_SESSION, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException == null) {
            return ((SessionCommitResponse) e0VarI.c()).getEntitlements();
        }
        throw iOException;
    }

    public String constructUrlForDateFetch(Set<String> set, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb.append(it.next() + ",");
        }
        sb.deleteCharAt(sb.length() - 1);
        return String.format(Locale.US, BLOCKOUT_FETCH_URL, "", sb.toString(), str, str2);
    }

    public String constructUrlforAdmissionEntitlements(String str, String str2) {
        String strEncode = String.format(Locale.US, EXPAND_SERVICE_URL_BASE, str, str2.replace(LocationModel.DELIMITER, "%2D"));
        try {
            strEncode = URLEncoder.encode(strEncode, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
        }
        return String.format(Locale.US, EXPAND_SERVICE_URL_PARAMS, this.environment.getApimExpandServiceUrl(), strEncode);
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TickeratorSession createSession(String str, String str2) throws IOException {
        IOException iOException;
        e0 e0VarI;
        s.d(!str.isEmpty());
        String tickeratorSessionUrl = getTickeratorSessionUrl();
        l.d dVarD = this.oAuthApiClient.d(tickeratorSessionUrl, TickeratorSession.class).b().t("swid", str).t(SITE, str2).m().d();
        this.crashHelper.trackTimedActionStart(j0.s(tickeratorSessionUrl).a().g().toString(), TicketAndPassesServiceConstants.ANALYTICS_CREATE_SESSION, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_CREATE_SESSION, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException == null) {
            return (TickeratorSession) e0VarI.c();
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public DatedTicketOrders fetchDatedTicketOrders(String str, boolean z) throws IOException {
        s.t(str, "swid can not be null");
        l.d dVarM = this.oAuthApiClient.c(this.environment.getTicketManagementServiceUrl(), DatedTicketOrders.class).b().f("owners/B2C").g(str).f("tickets").u(PARAM_HIDE_BARCODE, String.valueOf(z)).d().m();
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getTicketManagementServiceUrl()).a().a("owners/B2C").b(str).a("tickets").c(PARAM_HIDE_BARCODE, String.valueOf(z)).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_FETCH_DATED_TICKET_ORDERS, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        e0 e0VarI = null;
        try {
            e = null;
            e0VarI = dVarM.i();
        } catch (IOException e) {
            e = e;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_FETCH_DATED_TICKET_ORDERS, ResponseUtils.getStatusCode(e0VarI, e), ResponseUtils.getConversationIdHeader(e0VarI, e), (e0VarI == null || e0VarI.c() == null || ((DatedTicketOrders) e0VarI.c()).getTickets() == null) ? "" : String.valueOf(((DatedTicketOrders) e0VarI.c()).getTickets().size()));
        if (e == null) {
            return (DatedTicketOrders) e0VarI.c();
        }
        throw e;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public ProductTypesResponse fetchProductTypes(ProductTypeRequest productTypeRequest) throws IOException {
        l.d dVarD = this.oAuthApiClient.c(this.environment.getLexVasServiceUrl(), ProductTypesResponse.class).e().f("product-types").u(PARAM_PRICE_GRID_TYPE, productTypeRequest.getPriceGridType()).u(PARAM_AFFILIATIONS, productTypeRequest.getAffiliations()).u(PARAM_DESTINATION_ID, productTypeRequest.getDestinationId()).u(PARAM_VIEW, productTypeRequest.getView()).u(PARAM_STORE_ID, productTypeRequest.getStoreId()).u(PARAM_SPECIAL_OFFER, productTypeRequest.getSpecialOffer()).m().d();
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getLexVasServiceUrl()).a().a("product-types").c(PARAM_PRICE_GRID_TYPE, productTypeRequest.getPriceGridType()).c(PARAM_AFFILIATIONS, productTypeRequest.getAffiliations()).c(PARAM_DESTINATION_ID, productTypeRequest.getDestinationId()).c(PARAM_VIEW, productTypeRequest.getView()).c(PARAM_STORE_ID, productTypeRequest.getStoreId()).c(PARAM_SPECIAL_OFFER, productTypeRequest.getSpecialOffer()).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_FETCH_PRODUCT_TYPES, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        e0 e0Var = null;
        try {
            e0 e0VarI = dVarD.i();
            e = null;
            e0Var = e0VarI;
        } catch (IOException e) {
            e = e;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_FETCH_PRODUCT_TYPES, ResponseUtils.getStatusCode(e0Var, e), ResponseUtils.getConversationIdHeader(e0Var, e), (e0Var == null || e0Var.c() == null || ((ProductTypesResponse) e0Var.c()).getEntries() == null) ? "" : String.valueOf(((ProductTypesResponse) e0Var.c()).getEntries().size()));
        if (e == null) {
            return (ProductTypesResponse) e0Var.c();
        }
        throw e;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TicketBlockoutDetails fetchTicketBlockoutDetails(Set<String> set, String str, String str2) throws IOException {
        return (TicketBlockoutDetails) this.oAuthApiClient.c(constructUrlForDateFetch(set, str, str2), TicketBlockoutDetails.class).b().m().d().i().c();
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TicketOrders fetchTickets(String str, String str2) throws IOException {
        s.d(!str.isEmpty());
        l.d dVarT = this.oAuthApiClient.c(this.environment.getBookingUrl(), TicketOrders.class).b().u("swid", str).m().d().t(TicketAndPassesServiceConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, str2);
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getBookingUrl()).a().c("swid", str).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_FETCH_TICKETS, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        e0 e0Var = null;
        try {
            e0 e0VarI = dVarT.i();
            e = null;
            e0Var = e0VarI;
        } catch (IOException e) {
            e = e;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_FETCH_TICKETS, ResponseUtils.getStatusCode(e0Var, e), ResponseUtils.getConversationIdHeader(e0Var, e), (e0Var == null || e0Var.c() == null || ((TicketOrders) e0Var.c()).getTicketOrders() == null) ? "" : String.valueOf(((TicketOrders) e0Var.c()).getTicketOrders().size()));
        if (e == null) {
            return (TicketOrders) e0Var.c();
        }
        throw e;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public ProductCalendarDTO findTicketProductCalendar(String str, boolean z) throws IOException {
        IOException iOException;
        e0 e0VarI;
        s.s(str);
        l.d dVarB = this.oAuthApiClient.c(this.environment.getServiceBaseUrl(), ProductCalendarDTO.class).b();
        String str2 = VAS_PATH;
        l.d dVarD = dVarB.f(z ? LEXVAS_PATH : VAS_PATH).u(PARAM_STORE_ID, "wdw").u(PARAM_DESTINATION_ID, WDW_DESTINATION_ID_NUMBER).u("productInstanceId", str).m().d();
        j0.c cVarA = j0.s(this.environment.getServiceBaseUrl()).a();
        if (z) {
            str2 = LEXVAS_PATH;
        }
        this.crashHelper.trackTimedActionStart(cVarA.a(str2).c(PARAM_STORE_ID, "wdw").c(PARAM_DESTINATION_ID, WDW_DESTINATION_ID_NUMBER).c("productInstanceId", str).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_FIND_TICKET_PRODUCT_CALENDAR, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_FIND_TICKET_PRODUCT_CALENDAR, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException == null) {
            return (ProductCalendarDTO) e0VarI.c();
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TicketPassEntitlementCount getEntitlementCount(String str, String str2, String str3, int i) throws IOException {
        s.s(str2);
        s.s(str);
        s.s(str3);
        return new TicketPassEntitlementCount((GuestEntitlementCount) this.oAuthApiClient.c(getTickeratorSessionUrl(), GuestEntitlementCount.class).b().t("swid", str3).g(SEG_ENTITLEMENT_COUNT).u(PARAM_GUEST_ID_TYPE, str).u(PARAM_GUEST_ID, str2).m().d().i().c(), str, str2, i);
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TicketsAndPassesEntitlementData getListOfTicketsAndPasses(String str) throws IOException {
        s.s(str);
        return (TicketsAndPassesEntitlementData) this.oAuthApiClient.c(str, TicketsAndPassesEntitlementData.class).b().m().d().i().c();
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TicketAgeMismatch requestTicketAgeGroup(String str) throws IOException {
        s.s(str);
        return (TicketAgeMismatch) this.oAuthApiClient.c(str, TicketAgeMismatch.class).b().m().i().c();
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public e0<TicketTransferResponse> requestTicketTransfer(TicketTransfer ticketTransfer) throws IOException {
        IOException iOException;
        e0<TicketTransferResponse> e0VarI;
        s.t(ticketTransfer, "The ticketTransferRequest object cannot be null");
        String ticketTransferServiceUrl = getTicketTransferServiceUrl();
        l.d dVarM = this.oAuthApiClient.d(ticketTransferServiceUrl, TicketTransferResponse.class).b().t("swid", ticketTransfer.getGuestIdentifier()).w(new j.b()).p(ticketTransfer).r(TicketTransferResponse.class).d().m();
        this.crashHelper.trackTimedActionStart(j0.s(ticketTransferServiceUrl).a().g().toString(), TicketAndPassesServiceConstants.ANALYTICS_REQUEST_TICKET_TRANSFER, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarM.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_REQUEST_TICKET_TRANSFER, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException == null) {
            return e0VarI;
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public Product retrieveProductInformation(String str, String str2) throws IOException {
        IOException iOException;
        e0 e0VarI;
        s.d(!str.isEmpty());
        s.d(!str2.isEmpty());
        l.d dVarD = this.oAuthApiClient.c(this.environment.getProductFinderUrl(), Product.class).b().u(PARAM_TYPE, str).u(PARAM_VALUE, str2).m().d();
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getProductFinderUrl()).a().c(PARAM_TYPE, str).c(PARAM_VALUE, str2).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_RETRIEVE_PRODUCT_INFORMATION, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_RETRIEVE_PRODUCT_INFORMATION, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException == null) {
            return (Product) e0VarI.c();
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public EntitlementData retrieveSession(String str, String str2, String str3) throws IOException {
        IOException iOException;
        e0 e0VarI;
        s.d(!str.isEmpty());
        s.d(!str3.isEmpty());
        String tickeratorSessionUrl = getTickeratorSessionUrl();
        l.d dVarD = this.oAuthApiClient.c(tickeratorSessionUrl, Entitlements.class).b().u(PARAM_SESSION_ID, str).t("swid", str3).t(SITE, str2).m().d();
        this.crashHelper.trackTimedActionStart(j0.s(tickeratorSessionUrl).a().c(PARAM_SESSION_ID, str).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_RETRIEVE_SESSION, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_RETRIEVE_SESSION, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException == null) {
            return ((Entitlements) e0VarI.c()).entitlement;
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public List<EntitlementData> retrieveWillCallSession(String str, String str2) throws IOException {
        s.s(str);
        s.s(str2);
        return ((EntitlementsList) this.oAuthApiClient.c(getTickeratorSessionUrl(), EntitlementsList.class).b().u(PARAM_SESSION_ID, str).t("swid", str2).m().d().i().c()).entitlements;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TicketsAndPassesValidateEntitlement validateEntitlement(String str, String str2, String str3, String str4) throws IOException {
        IOException iOException;
        e0 e0VarI;
        s.d(!str.isEmpty());
        s.d(!str2.isEmpty());
        s.d(!str4.isEmpty());
        String tickeratorSessionUrl = getTickeratorSessionUrl();
        l.d dVarD = this.oAuthApiClient.c(tickeratorSessionUrl, TicketsAndPassesValidateEntitlement.class).b().t("swid", str4).t(SITE, str3).g(SEG_VALIDATE).u(PARAM_SESSION_ID, str).u(PARAM_ENTITLEMENT_ID, str2).m().d();
        this.crashHelper.trackTimedActionStart(j0.s(tickeratorSessionUrl).a().b(SEG_VALIDATE).c(PARAM_SESSION_ID, str).c(PARAM_ENTITLEMENT_ID, str2).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_VALIDATE_ENTITLEMENT, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_VALIDATE_ENTITLEMENT, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException == null) {
            return (TicketsAndPassesValidateEntitlement) e0VarI.c();
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public Product retrieveProductInformation(String str) throws IOException {
        IOException iOException;
        e0 e0VarI;
        s.d(!str.isEmpty());
        l.d dVarD = this.oAuthApiClient.c(str, Product.class).b().m().d();
        this.crashHelper.trackTimedActionStart(j0.s(str).a().g().toString(), TicketAndPassesServiceConstants.ANALYTICS_RETRIEVE_PRODUCT_INFORMATION, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarD.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_RETRIEVE_PRODUCT_INFORMATION, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException == null) {
            return (Product) e0VarI.c();
        }
        throw iOException;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient
    public TicketOrders fetchTickets(String str) throws IOException {
        s.d(!str.isEmpty());
        l.d dVarD = this.oAuthApiClient.c(this.environment.getBookingUrl(), TicketOrders.class).b().u("swid", str).m().d();
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getBookingUrl()).a().c("swid", str).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_FETCH_TICKETS, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        e0 e0Var = null;
        try {
            e0 e0VarI = dVarD.i();
            e = null;
            e0Var = e0VarI;
        } catch (IOException e) {
            e = e;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_FETCH_TICKETS, ResponseUtils.getStatusCode(e0Var, e), ResponseUtils.getConversationIdHeader(e0Var, e), (e0Var == null || e0Var.c() == null || ((TicketOrders) e0Var.c()).getTicketOrders() == null) ? "" : String.valueOf(((TicketOrders) e0Var.c()).getTicketOrders().size()));
        if (e == null) {
            return (TicketOrders) e0Var.c();
        }
        throw e;
    }
}
