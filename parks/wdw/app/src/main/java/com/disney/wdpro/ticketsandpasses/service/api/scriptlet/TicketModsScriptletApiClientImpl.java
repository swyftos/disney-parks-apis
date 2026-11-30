package com.disney.wdpro.ticketsandpasses.service.api.scriptlet;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ListOfModificationsProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.body.ModificationsProductsRequestData;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.ModificationsPricingCalendarResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body.GroupingRequest;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body.ModificationsPricingCalendarRequestData;
import com.disney.wdpro.ticketsandpasses.service.util.ResponseUtils;
import com.disney.wdpro.ticketsandpasses.service.util.SellableOnDateUtils;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes29.dex */
public class TicketModsScriptletApiClientImpl implements TicketModsScriptletApiClient {
    private static final String HTTP_EXCEPTION = "HTTP response has status %s but body is empty";
    private static final String HUB_OPTIONS_PATH = "hub-options";
    private static final String PRICING_CALENDAR_PATH = "pricing-calendar";
    private static final String VERSION_PATH = "api/v1";
    private static final String VERSION_PATH_2 = "api/v2";
    private static final String X_DISNEY_INTERNAL_STACKED = "X-Disney-Internal-Stacked";
    private final TnPClientServicesNewRelicCrashHelper crashHelper;
    private final TicketsAndPassesEnvironment environment;
    private final x oAuthApiClient;

    @Inject
    public TicketModsScriptletApiClientImpl(x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        this.oAuthApiClient = xVar;
        this.environment = ticketsAndPassesEnvironment;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient
    public ListOfModificationsProductsResponse getGeniePlusResponse(ModificationsProductsRequestData modificationsProductsRequestData, TicketModsScriptletApiClient.PathType pathType, Calendar calendar, boolean z, boolean z2) throws IOException {
        IOException iOException;
        e0 e0VarI;
        l.d dVarF = this.oAuthApiClient.e(this.environment.getTicketCommerceScriptletUrl(), ListOfModificationsProductsResponse.class).b().p(modificationsProductsRequestData).m().d().v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT).f(VERSION_PATH).f(pathType.getPathName());
        if (calendar != null) {
            dVarF.t(TicketAndPassesServiceConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, SellableOnDateUtils.formatSellableOnDate(calendar));
        }
        if (z2) {
            dVarF.t(X_DISNEY_INTERNAL_STACKED, String.valueOf(z2));
        }
        j0 j0VarG = j0.s(this.environment.getTicketCommerceScriptletUrl()).a().a(VERSION_PATH).a(pathType.getPathName()).g();
        TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper = this.crashHelper;
        String string = j0VarG.toString();
        TicketModsScriptletApiClient.PathType pathType2 = TicketModsScriptletApiClient.PathType.NUM_OF_DAYS;
        String str = TicketAndPassesServiceConstants.ANALYTICS_TICKET_TYPES;
        tnPClientServicesNewRelicCrashHelper.trackTimedActionStart(string, pathType == pathType2 ? TicketAndPassesServiceConstants.ANALYTICS_NUMBER_OF_DAYS : TicketAndPassesServiceConstants.ANALYTICS_TICKET_TYPES, z ? TicketAndPassesServiceConstants.ANALYTICS_TICKET_UPGRADES : TicketAndPassesServiceConstants.ANALYTICS_TICKET_MODS);
        try {
            e0VarI = dVarF.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, iOException);
        List<String> conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, iOException);
        TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper2 = this.crashHelper;
        if (pathType == TicketModsScriptletApiClient.PathType.NUM_OF_DAYS) {
            str = TicketAndPassesServiceConstants.ANALYTICS_NUMBER_OF_DAYS;
        }
        tnPClientServicesNewRelicCrashHelper2.trackTimedActionUpdate(str, statusCode, conversationIdHeader, null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI.c() != null) {
            return (ListOfModificationsProductsResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(e0VarI.d())));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient
    public GroupingResponse getGroupingResponse(GroupingRequest groupingRequest) throws IOException {
        return getGroupingResponse(groupingRequest, null, false, false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient
    public ModificationsPricingCalendarResponse getModificationsPricingCalendarResponse(ModificationsPricingCalendarRequestData modificationsPricingCalendarRequestData) throws IOException {
        return getModificationsPricingCalendarResponse(modificationsPricingCalendarRequestData, null, false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient
    @Deprecated
    public ListOfModificationsProductsResponse getModificationsProductsResponse(ModificationsProductsRequestData modificationsProductsRequestData, TicketModsScriptletApiClient.PathType pathType) throws IOException {
        return getModificationsProductsResponse(modificationsProductsRequestData, pathType, null, false, false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient
    public GroupingResponse getGroupingResponse(GroupingRequest groupingRequest, Calendar calendar, boolean z, boolean z2) throws IOException {
        IOException iOException;
        e0 e0VarI;
        l.d dVarF = this.oAuthApiClient.d(this.environment.getTicketCommerceScriptletUrl(), GroupingResponse.class).b().t(TicketAndPassesServiceConstants.X_DISNEY_PEARL_HEADER, "true").t(TicketAndPassesServiceConstants.X_DISNEY_PARK_SPECIFIC, "true").p(groupingRequest).m().d().v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT).f(VERSION_PATH).f(HUB_OPTIONS_PATH);
        if (calendar != null) {
            dVarF.t(TicketAndPassesServiceConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, SellableOnDateUtils.formatSellableOnDate(calendar));
        }
        if (z2) {
            dVarF.t(X_DISNEY_INTERNAL_STACKED, String.valueOf(z2));
        }
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getTicketCommerceScriptletUrl()).a().a(VERSION_PATH).a(HUB_OPTIONS_PATH).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_HUB_OPTIONS, z ? TicketAndPassesServiceConstants.ANALYTICS_TICKET_UPGRADES : TicketAndPassesServiceConstants.ANALYTICS_TICKET_MODS);
        try {
            e0VarI = dVarF.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, iOException);
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_HUB_OPTIONS, statusCode, ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI.c() != null) {
            return (GroupingResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(statusCode)));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient
    public ModificationsPricingCalendarResponse getModificationsPricingCalendarResponse(ModificationsPricingCalendarRequestData modificationsPricingCalendarRequestData, Calendar calendar, boolean z) throws IOException {
        IOException iOException;
        e0 e0VarI;
        l.d dVarF = this.oAuthApiClient.e(this.environment.getTicketCommerceScriptletUrl(), ModificationsPricingCalendarResponse.class).b().t(TicketAndPassesServiceConstants.X_DISNEY_PEARL_HEADER, "true").t(TicketAndPassesServiceConstants.X_DISNEY_PARK_SPECIFIC, "true").p(modificationsPricingCalendarRequestData).m().d().v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT).f(VERSION_PATH).f(PRICING_CALENDAR_PATH);
        if (calendar != null) {
            dVarF.t(TicketAndPassesServiceConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, SellableOnDateUtils.formatSellableOnDate(calendar));
        }
        if (z) {
            dVarF.t(X_DISNEY_INTERNAL_STACKED, String.valueOf(z));
        }
        this.crashHelper.trackTimedActionStart(j0.s(this.environment.getTicketCommerceScriptletUrl()).a().a(VERSION_PATH).a(PRICING_CALENDAR_PATH).g().toString(), TicketAndPassesServiceConstants.ANALYTICS_PRICING_CALENDAR, TicketAndPassesServiceConstants.ANALYTICS_TICKET_MODS);
        try {
            e0VarI = dVarF.i();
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
            return (ModificationsPricingCalendarResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(statusCode)));
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient
    public ListOfModificationsProductsResponse getModificationsProductsResponse(ModificationsProductsRequestData modificationsProductsRequestData, TicketModsScriptletApiClient.PathType pathType, Calendar calendar, boolean z, boolean z2) throws IOException {
        IOException iOException;
        e0 e0VarI;
        l.d dVarF = this.oAuthApiClient.e(this.environment.getTicketCommerceScriptletUrl(), ListOfModificationsProductsResponse.class).b().t(TicketAndPassesServiceConstants.X_DISNEY_PEARL_HEADER, "true").t(TicketAndPassesServiceConstants.X_DISNEY_PARK_SPECIFIC, "true").p(modificationsProductsRequestData).m().d().v(TicketAndPassesServiceConstants.LONG_READ_TIMEOUT).f(VERSION_PATH).f(pathType.getPathName());
        if (calendar != null) {
            dVarF.t(TicketAndPassesServiceConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, SellableOnDateUtils.formatSellableOnDate(calendar));
        }
        if (z2) {
            dVarF.t(X_DISNEY_INTERNAL_STACKED, String.valueOf(z2));
        }
        j0 j0VarG = j0.s(this.environment.getTicketCommerceScriptletUrl()).a().a(VERSION_PATH).a(pathType.getPathName()).g();
        TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper = this.crashHelper;
        String string = j0VarG.toString();
        TicketModsScriptletApiClient.PathType pathType2 = TicketModsScriptletApiClient.PathType.NUM_OF_DAYS;
        String str = TicketAndPassesServiceConstants.ANALYTICS_TICKET_TYPES;
        tnPClientServicesNewRelicCrashHelper.trackTimedActionStart(string, pathType == pathType2 ? TicketAndPassesServiceConstants.ANALYTICS_NUMBER_OF_DAYS : TicketAndPassesServiceConstants.ANALYTICS_TICKET_TYPES, z ? TicketAndPassesServiceConstants.ANALYTICS_TICKET_UPGRADES : TicketAndPassesServiceConstants.ANALYTICS_TICKET_MODS);
        try {
            e0VarI = dVarF.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, iOException);
        List<String> conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, iOException);
        TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper2 = this.crashHelper;
        if (pathType == TicketModsScriptletApiClient.PathType.NUM_OF_DAYS) {
            str = TicketAndPassesServiceConstants.ANALYTICS_NUMBER_OF_DAYS;
        }
        tnPClientServicesNewRelicCrashHelper2.trackTimedActionUpdate(str, statusCode, conversationIdHeader, null);
        if (iOException != null) {
            throw iOException;
        }
        if (e0VarI.c() != null) {
            return (ListOfModificationsProductsResponse) e0VarI.c();
        }
        throw new IOException(String.format(HTTP_EXCEPTION, Integer.valueOf(e0VarI.d())));
    }
}
