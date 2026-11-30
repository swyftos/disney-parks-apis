package com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.httpclient.AppIdentifierInterceptor;
import com.disney.wdpro.ticket_sales_base_lib.business.httpclient.ConversationIdInterceptor;
import com.disney.wdpro.ticket_sales_base_lib.business.product.HeroImageResponse;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.utils.ServiceDateFormatter;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.TicketSalesHttpHeader;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.DscribeResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketAssemblerResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.utils.NewRelicConstants;
import com.disney.wdpro.ticket_sales_booking_lib.business.utils.ResponseUtils;
import com.google.common.base.l;
import com.google.common.base.s;
import com.google.common.base.y;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes21.dex */
public class ProductAssemblerApiClient {
    private static final String DLR_STORE_ID = "dlr";
    private static final String FORMAT_HEADER_X_APP_ID = "%1$s-%2$s";
    private static final String HEADER_X_APP_ID = "x-app-id";
    private static final String HERO_IMAGE_PATH = "heroimages";
    private static final String HTTP_EXCEPTION = "HTTP response has status %s but body is empty";
    private static final String VERSION_PATH = "api/v1";
    private o crashHelper;
    private final ServiceDateFormatter dateFormatter;
    private final x httpApiClient;
    private final n parkAppConfiguration;
    private RemoteConfiguration remoteConfiguration;
    private final TicketSalesEnvironment ticketSalesEnvironment;
    private final TicketSalesHttpHeader ticketSalesHttpHeader;

    @Inject
    public ProductAssemblerApiClient(x xVar, TicketSalesEnvironment ticketSalesEnvironment, n nVar, TicketSalesHttpHeader ticketSalesHttpHeader, o oVar, RemoteConfiguration remoteConfiguration) {
        this(xVar, ticketSalesEnvironment, new ServiceDateFormatter(new com.disney.wdpro.commons.x(TimeZone.getTimeZone("Zulu"), Locale.US)), nVar, ticketSalesHttpHeader, oVar, remoteConfiguration);
    }

    public String constructUrlForTicketSalesProduct(ProductCategoryType productCategoryType, DestinationId destinationId, WebStoreId webStoreId, List<String> list, boolean z, boolean z2) {
        String ticketSalesLexVASExtUrl = Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableLexVASExtHostForAndroid", Boolean.class)) ? this.ticketSalesEnvironment.getTicketSalesLexVASExtUrl() : this.ticketSalesEnvironment.getTicketSalesLexVASUrl();
        if (!z) {
            ticketSalesLexVASExtUrl = this.ticketSalesEnvironment.getTicketSalesProductServiceUrl();
        }
        return ticketSalesLexVASExtUrl + "?storeId=" + webStoreId.getId() + "&destinationId=" + destinationId.getId() + "&category=" + productCategoryType.getId() + "&affiliations=" + l.k(",").f(list) + "&requestorId=mobile&showOffers=" + z2;
    }

    public DscribeResponse getImportantOneDayTicketDetails() throws IOException {
        com.disney.wdpro.httpclient.l.d dVarT = this.httpApiClient.c(this.ticketSalesEnvironment.getTicketSalesCmsUrl(), DscribeResponse.class).e().t(HEADER_X_APP_ID, String.format(FORMAT_HEADER_X_APP_ID, this.ticketSalesEnvironment.getAuthzClientId(), this.parkAppConfiguration.f()));
        j0 j0VarG = j0.s(this.ticketSalesEnvironment.getTicketSalesCmsUrl()).a().g();
        HashMap map = new HashMap();
        map.put(NewRelicConstants.ANALYTICS_ENDPOINT, j0VarG.toString());
        map.put(NewRelicConstants.ANALYTICS_FLOW, NewRelicConstants.ANALYTICS_TICKET_SALES);
        this.crashHelper.trackTimedActionStart(NewRelicConstants.ANALYTICS_FETCH_CMS, map);
        e0 e0VarI = null;
        try {
            e0VarI = dVarT.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put(NewRelicConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put(NewRelicConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate(NewRelicConstants.ANALYTICS_FETCH_CMS, map);
        if (e != null) {
            throw e;
        }
        if (e0VarI.c() != null) {
            return (DscribeResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(e0VarI.d())));
    }

    public TicketAssemblerResponse getTicketProducts(ProductCategoryType productCategoryType, DestinationId destinationId, WebStoreId webStoreId, List<String> list, String str, Calendar calendar, boolean z, boolean z2) throws IOException {
        s.t(productCategoryType, "ProductCategory is required");
        s.t(webStoreId, "Web StoreId is required");
        s.t(list, "Affiliation is required");
        s.t(destinationId, "destinationId is required");
        String zuluDateStringForServiceRequest = this.dateFormatter.getZuluDateStringForServiceRequest(calendar);
        h.a aVar = new h.a(TicketAssemblerResponse.getGsonBuilder(webStoreId, str, calendar));
        String strConstructUrlForTicketSalesProduct = constructUrlForTicketSalesProduct(productCategoryType, destinationId, webStoreId, list, z, z2);
        com.disney.wdpro.httpclient.l.d dVarY = this.httpApiClient.c(strConstructUrlForTicketSalesProduct, TicketAssemblerResponse.class).e().d().x(new ConversationIdInterceptor(str)).t("User-Agent", this.ticketSalesHttpHeader.getHttpHeader()).x(new AppIdentifierInterceptor(this.parkAppConfiguration.f(), webStoreId)).y(aVar);
        if (!y.b(zuluDateStringForServiceRequest)) {
            dVarY.t("X-Disney-Internal-SystemDateOverride", zuluDateStringForServiceRequest);
        }
        HashMap map = new HashMap();
        map.put(NewRelicConstants.ANALYTICS_ENDPOINT, strConstructUrlForTicketSalesProduct);
        map.put(NewRelicConstants.ANALYTICS_FLOW, NewRelicConstants.ANALYTICS_TICKET_SALES);
        this.crashHelper.trackTimedActionStart(NewRelicConstants.ANALYTICS_PRODUCT_TYPES, map);
        e0 e0VarI = null;
        try {
            e0VarI = dVarY.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put(NewRelicConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put(NewRelicConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate(NewRelicConstants.ANALYTICS_PRODUCT_TYPES, map);
        if (e != null) {
            throw e;
        }
        TicketAssemblerResponse ticketAssemblerResponse = (TicketAssemblerResponse) e0VarI.c();
        if (ticketAssemblerResponse != null) {
            return ticketAssemblerResponse;
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(e0VarI.d())));
    }

    public HeroImageResponse getTicketSalesHeroImage() throws IOException {
        com.disney.wdpro.httpclient.l.d dVarT = this.httpApiClient.c(this.ticketSalesEnvironment.getTicketCommerceScriptletUrl(), HeroImageResponse.class).e().f(VERSION_PATH).f(DLR_STORE_ID).f(HERO_IMAGE_PATH).t(HEADER_X_APP_ID, String.format(FORMAT_HEADER_X_APP_ID, this.ticketSalesEnvironment.getAuthzClientId(), this.parkAppConfiguration.f()));
        j0 j0VarG = j0.s(this.ticketSalesEnvironment.getTicketCommerceScriptletUrl()).a().a(VERSION_PATH).a(DLR_STORE_ID).a(HERO_IMAGE_PATH).g();
        HashMap map = new HashMap();
        map.put(NewRelicConstants.ANALYTICS_ENDPOINT, j0VarG.toString());
        map.put(NewRelicConstants.ANALYTICS_FLOW, NewRelicConstants.ANALYTICS_TICKET_SALES);
        this.crashHelper.trackTimedActionStart(NewRelicConstants.ANALYTICS_HERO_IMAGES, map);
        e0 e0VarI = null;
        try {
            e0VarI = dVarT.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put(NewRelicConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put(NewRelicConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate(NewRelicConstants.ANALYTICS_HERO_IMAGES, map);
        if (e != null) {
            throw e;
        }
        if (e0VarI.c() != null) {
            return (HeroImageResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(e0VarI.d())));
    }

    ProductAssemblerApiClient(x xVar, TicketSalesEnvironment ticketSalesEnvironment, ServiceDateFormatter serviceDateFormatter, n nVar, TicketSalesHttpHeader ticketSalesHttpHeader, o oVar, RemoteConfiguration remoteConfiguration) {
        this.httpApiClient = xVar;
        this.ticketSalesEnvironment = ticketSalesEnvironment;
        this.dateFormatter = serviceDateFormatter;
        this.parkAppConfiguration = nVar;
        this.ticketSalesHttpHeader = ticketSalesHttpHeader;
        this.crashHelper = oVar;
        this.remoteConfiguration = remoteConfiguration;
    }
}
