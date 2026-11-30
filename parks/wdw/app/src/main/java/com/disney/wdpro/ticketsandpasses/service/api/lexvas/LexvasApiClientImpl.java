package com.disney.wdpro.ticketsandpasses.service.api.lexvas;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.ListOfCalendarDaysDatesResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts.ListOfRelatedProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.util.ResponseUtils;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes29.dex */
public class LexvasApiClientImpl implements LexvasApiClient {
    private static final String COMMA_SEPARATOR = ",";
    private static final String FORMAT_CALENDAR = "yyyy-MM-dd";
    private static final String HTTP_EXCEPTION = "HTTP response has status %s but body is empty";
    private static final String PARAM_ADD_ON = "addOn";
    private static final String PARAM_DISCOUNT_GROUP = "discountGroup";
    private static final String PARAM_END_DATE = "endDate";
    private static final String PARAM_FP_AVAILABILITY = "fpAvailability";
    private static final String PARAM_NUM_DAYS = "numDays";
    private static final String PARAM_PRODUCT_INSTANCES = "productInstances";
    private static final String PARAM_START_DATE = "startDate";
    private static final String PARAM_STORE_ID = "storeId";
    private static final String PATH_PRICES = "prices";
    private static final String PATH_PRODUCT_TYPES = "product-types";
    private static final String PRODUCT_INSTANCES_PATH = "product-instances";
    private static final String RELATIONSHIPS_PATH = "relationships";
    private static final String TICKETS_PATH = "tickets";
    private static final String X_DISNEY_INTERNAL_STACKED = "X-Disney-Internal-Stacked";
    private static final String X_DISNEY_INTERNAL_SYSTEM_DATE = "X-Disney-Internal-SystemDateOverride";
    private final TnPClientServicesNewRelicCrashHelper crashHelper;
    private final TicketsAndPassesEnvironment environment;
    private final x oAuthApiClient;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public LexvasApiClientImpl(x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, com.disney.wdpro.commons.x xVar2, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        this.oAuthApiClient = xVar;
        this.environment = ticketsAndPassesEnvironment;
        this.time = xVar2;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
    }

    private String formatCalendarDate(Calendar calendar) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(FORMAT_CALENDAR);
        simpleDateFormat.setTimeZone(calendar.getTimeZone());
        return simpleDateFormat.format(calendar.getTime());
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient
    public ListOfCalendarDaysDatesResponse getListOfCalendarDaysDatesResponse(CalendarRequestData calendarRequestData, boolean z) throws IOException {
        IOException iOException;
        e0 e0VarI;
        SimpleDateFormat simpleDateFormatG = this.time.G();
        l.d dVarT = this.oAuthApiClient.c(this.environment.getLexVasServiceUrl(), ListOfCalendarDaysDatesResponse.class).e().g(calendarRequestData.getDestinationId()).g(calendarRequestData.getCategory()).g(PATH_PRODUCT_TYPES).g(calendarRequestData.getUrlFriendlyId()).g(PATH_PRICES).u(PARAM_STORE_ID, calendarRequestData.getStoreId()).m().d().v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT).t(TicketAndPassesServiceConstants.X_DISNEY_PEARL_HEADER, "true");
        if (calendarRequestData.getSellableDate() != null) {
            dVarT.t("X-Disney-Internal-SystemDateOverride", simpleDateFormatG.format(calendarRequestData.getSellableDate().getTime()));
        }
        if (z) {
            dVarT.t(X_DISNEY_INTERNAL_STACKED, String.valueOf(z));
        }
        if (calendarRequestData.getStartDate() != null) {
            dVarT.u(PARAM_START_DATE, formatCalendarDate(calendarRequestData.getStartDate()));
        }
        if (calendarRequestData.getEndDate() != null) {
            dVarT.u(PARAM_END_DATE, formatCalendarDate(calendarRequestData.getEndDate()));
        }
        if (calendarRequestData.getDiscountGroup() != null) {
            dVarT.u(PARAM_DISCOUNT_GROUP, calendarRequestData.getDiscountGroup());
        }
        if (calendarRequestData.getAddOn() != null) {
            dVarT.u(PARAM_ADD_ON, calendarRequestData.getAddOn());
        }
        if (calendarRequestData.getNumDays() > 0) {
            dVarT.u(PARAM_NUM_DAYS, String.valueOf(calendarRequestData.getNumDays()));
        }
        dVarT.u(PARAM_FP_AVAILABILITY, String.valueOf(calendarRequestData.isFpAvailability()));
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getLexVasServiceUrl()).a().b(calendarRequestData.getDestinationId()).b(calendarRequestData.getCategory()).b(PATH_PRODUCT_TYPES).b(calendarRequestData.getUrlFriendlyId()).b(PATH_PRICES).c(PARAM_STORE_ID, calendarRequestData.getStoreId()).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_PRICING_CALENDAR, TicketAndPassesServiceConstants.ANALYTICS_TICKET_SALES);
        try {
            e0VarI = dVarT.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, iOException);
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_PRICING_CALENDAR, statusCode, ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI.c() != null) {
            return (ListOfCalendarDaysDatesResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(statusCode)));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient
    public ListOfRelatedProductsResponse getRelatedProductsResponse(String str, List<String> list, String str2, Date date, boolean z) throws IOException {
        IOException iOException;
        e0 e0VarI;
        SimpleDateFormat simpleDateFormatG = this.time.G();
        l.d dVarV = this.oAuthApiClient.c(this.environment.getLexVasServiceUrl(), ListOfRelatedProductsResponse.class).e().f(str).f(TICKETS_PATH).f(PRODUCT_INSTANCES_PATH).f(RELATIONSHIPS_PATH).u(PARAM_PRODUCT_INSTANCES, com.google.common.base.l.k(COMMA_SEPARATOR).f(list)).m().d().v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT);
        if (str2 != null) {
            dVarV.u(PARAM_START_DATE, str2);
        }
        if (date != null) {
            dVarV.t("X-Disney-Internal-SystemDateOverride", simpleDateFormatG.format(Long.valueOf(date.getTime())));
        }
        if (z) {
            dVarV.t(X_DISNEY_INTERNAL_STACKED, String.valueOf(z));
        }
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getLexVasServiceUrl()).a().a(str).a(TICKETS_PATH).a(PRODUCT_INSTANCES_PATH).a(RELATIONSHIPS_PATH).c(PARAM_PRODUCT_INSTANCES, com.google.common.base.l.k(COMMA_SEPARATOR).f(list)).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_RELATIONSHIPS, TicketAndPassesServiceConstants.ANALYTICS_TICKET_SALES);
        try {
            e0VarI = dVarV.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, iOException);
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_RELATIONSHIPS, statusCode, ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI.c() != null) {
            return (ListOfRelatedProductsResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(statusCode)));
    }
}
