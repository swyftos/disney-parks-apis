package com.disney.wdpro.ticketsandpasses.service.api.scriptlet;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KListOfSellableTicketsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ListOfSellableTicketsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.HeroImageResponse;
import com.disney.wdpro.ticketsandpasses.service.util.ResponseUtils;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import java.io.IOException;
import java.text.SimpleDateFormat;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes29.dex */
public class TicketSalesScriptletApiClientImpl implements TicketSalesScriptletApiClient {
    private static final String FORMAT_HEADER_X_APP_ID = "%1$s-%2$s";
    private static final String HEADER_X_APP_ID = "x-app-id";
    private static final String HERO_IMAGE_PATH = "heroimages";
    private static final String HTTP_EXCEPTION = "HTTP response has status %s but body is empty";
    private static final String LISTING_ENDPOINT = "tickets/product-types";
    private static final String PARAM_AFFILIATIONS = "affiliations";
    private static final String PARAM_DISCOUNT_GROUP = "discountGroup";
    private static final String PARAM_PRODUCT_TYPE_ID = "productTypeId";
    private static final String PARAM_STORE_ID = "storeId";
    private static final String VERSION_PATH = "api/v1";
    private static final String VERSION_PATH_V2 = "api/v2";
    private static final String X_DISNEY_INTERNAL_STACKED = "X-Disney-Internal-Stacked";
    private static final String X_DISNEY_INTERNAL_SYSTEM_DATE = "X-Disney-Internal-SystemDateOverride";
    private final TnPClientServicesNewRelicCrashHelper crashHelper;
    private final TicketsAndPassesEnvironment environment;
    private String headerXAppIDValue;
    private final x oAuthApiClient;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public TicketSalesScriptletApiClientImpl(x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, com.disney.wdpro.commons.x xVar2, n nVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        this.oAuthApiClient = xVar;
        this.environment = ticketsAndPassesEnvironment;
        this.time = xVar2;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.headerXAppIDValue = String.format(FORMAT_HEADER_X_APP_ID, ticketsAndPassesEnvironment.getAuthzClientId(), nVar.f());
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient
    public KListOfSellableTicketsResponse getKListOfSellableTicketsResponse(SellableTicketsRequestData sellableTicketsRequestData) throws IOException {
        IOException iOException;
        e0 e0VarI;
        SimpleDateFormat simpleDateFormatG = this.time.G();
        l.d dVarT = this.oAuthApiClient.c(this.environment.getTicketCommerceScriptletUrl(), KListOfSellableTicketsResponse.class).e().f(VERSION_PATH_V2).f(sellableTicketsRequestData.getThemePark()).f(LISTING_ENDPOINT).u(PARAM_STORE_ID, sellableTicketsRequestData.getStoreId()).u(PARAM_AFFILIATIONS, sellableTicketsRequestData.getAffiliations()).u(PARAM_DISCOUNT_GROUP, sellableTicketsRequestData.getDiscountGroup()).m().d().v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT).t(HEADER_X_APP_ID, this.headerXAppIDValue).t(TicketAndPassesServiceConstants.X_DISNEY_PEARL_HEADER, "true");
        if (sellableTicketsRequestData.getSellableDate() != null) {
            dVarT.t("X-Disney-Internal-SystemDateOverride", simpleDateFormatG.format(sellableTicketsRequestData.getSellableDate().getTime()));
        }
        if (sellableTicketsRequestData.getProductTypeId() != null) {
            dVarT.u(PARAM_PRODUCT_TYPE_ID, sellableTicketsRequestData.getProductTypeId());
        }
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getTicketCommerceScriptletUrl()).a().a(VERSION_PATH_V2).a(sellableTicketsRequestData.getThemePark()).a(LISTING_ENDPOINT).c(PARAM_STORE_ID, sellableTicketsRequestData.getStoreId()).c(PARAM_AFFILIATIONS, sellableTicketsRequestData.getAffiliations()).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_PRODUCT_TYPES, TicketAndPassesServiceConstants.ANALYTICS_TICKET_SALES);
        try {
            e0VarI = dVarT.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, iOException);
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_PRODUCT_TYPES, statusCode, ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI.c() != null) {
            return (KListOfSellableTicketsResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(statusCode)));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient
    public ListOfSellableTicketsResponse getListOfSellableTicketsResponse(SellableTicketsRequestData sellableTicketsRequestData, boolean z) throws IOException {
        IOException iOException;
        e0 e0VarI;
        SimpleDateFormat simpleDateFormatG = this.time.G();
        l.d dVarT = this.oAuthApiClient.c(this.environment.getTicketCommerceScriptletUrl(), ListOfSellableTicketsResponse.class).e().f(VERSION_PATH).f(sellableTicketsRequestData.getThemePark()).f(LISTING_ENDPOINT).u(PARAM_STORE_ID, sellableTicketsRequestData.getStoreId()).u(PARAM_AFFILIATIONS, sellableTicketsRequestData.getAffiliations()).m().d().v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT).t(HEADER_X_APP_ID, this.headerXAppIDValue);
        if (sellableTicketsRequestData.getSellableDate() != null) {
            dVarT.t("X-Disney-Internal-SystemDateOverride", simpleDateFormatG.format(sellableTicketsRequestData.getSellableDate().getTime()));
        }
        if (z) {
            dVarT.t(X_DISNEY_INTERNAL_STACKED, "true");
        }
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getTicketCommerceScriptletUrl()).a().a(VERSION_PATH).a(sellableTicketsRequestData.getThemePark()).a(LISTING_ENDPOINT).c(PARAM_STORE_ID, sellableTicketsRequestData.getStoreId()).c(PARAM_AFFILIATIONS, sellableTicketsRequestData.getAffiliations()).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_PRODUCT_TYPES, TicketAndPassesServiceConstants.ANALYTICS_TICKET_SALES);
        try {
            e0VarI = dVarT.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, iOException);
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_PRODUCT_TYPES, statusCode, ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI.c() != null) {
            return (ListOfSellableTicketsResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(statusCode)));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient
    public HeroImageResponse getTicketSalesHeroImage(String str, String str2) throws IOException {
        IOException iOException;
        e0 e0VarI;
        l.d dVarT = this.oAuthApiClient.c(this.environment.getTicketCommerceScriptletUrl(), HeroImageResponse.class).e().f(VERSION_PATH).f(str2).f(HERO_IMAGE_PATH).f(str).v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT).t(HEADER_X_APP_ID, this.headerXAppIDValue);
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getTicketCommerceScriptletUrl()).a().a(VERSION_PATH).a(str2).a(HERO_IMAGE_PATH).a(str).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_HERO_IMAGES, TicketAndPassesServiceConstants.ANALYTICS_TICKET_SALES);
        try {
            e0VarI = dVarT.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, iOException);
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_HERO_IMAGES, statusCode, ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI.c() != null) {
            return (HeroImageResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(statusCode)));
    }
}
