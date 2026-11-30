package com.disney.wdpro.opp.dine.data.services.util;

import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.opp.dine.data.services.order.arrival.ArrivalWindowEnvironment;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import com.google.common.base.s;
import com.google.common.base.y;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class UrlBuilderImpl implements UrlBuilder {
    private final ArrivalWindowEnvironment arrivalWindowEnvironment;
    private final BookingEnvironment bookingEnvironment;
    private final MobileOrderOrchestrationEnvironment environment;

    @Inject
    public UrlBuilderImpl(MobileOrderOrchestrationEnvironment mobileOrderOrchestrationEnvironment, ArrivalWindowEnvironment arrivalWindowEnvironment, BookingEnvironment bookingEnvironment) {
        this.environment = mobileOrderOrchestrationEnvironment;
        this.arrivalWindowEnvironment = arrivalWindowEnvironment;
        this.bookingEnvironment = bookingEnvironment;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildCancelArrivalWindowUrl(String str) {
        s.e(!y.b(str), "Booking id is not valid");
        return new k0.c().h(this.arrivalWindowEnvironment.getArrivalWindowServiceUrl()).a(String.format(ArrivalWindowsPath.URL_CANCEL_ARRIVAL_WINDOWS, this.arrivalWindowEnvironment.getDestinationCode(), str)).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildCurrentPromotionsUrl(String str) {
        s.d(!y.b(str));
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(MooPath.PATH_GUESTS).b(str).a(MooPath.PATH_CURRENT_PROMOTIONS).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildCustomApplicabilityUrl() {
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(MooPath.PATH_CUSTOM_APPLICABILITY).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildDefaultApplicabilityUrl() {
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(MooPath.PATH_DEFAULT_APPLICABILITY).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildDinePlanEligibilityUrl(String str, String str2, String str3) {
        s.d(!y.b(str));
        s.d(!y.b(str2));
        s.d(!y.b(str3));
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_DINING_PLAN_ELIGIBILITY).b(str).c(ServicesConstants.URL_PARAM_DESTINATION, this.environment.getDestinationCode()).c(ServicesConstants.URL_PARAM_XID, str2).c(ServicesConstants.URL_PARAM_START_DATE, str3).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildFacilityMenuUrl(String str, String str2, String str3, String str4) {
        s.d(!y.b(str));
        s.d(!y.b(str2));
        k0.c cVarC = new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V1_DESTINATIONS).b(this.environment.getDestinationCode()).a(MooPath.PATH_RESTAURANTS).a(str).a(MooPath.PATH_MENUS).c(ServicesConstants.URL_PARAM_SWID, str2);
        if (!y.b(str3) && !y.b(str4)) {
            cVarC.c(ServicesConstants.URL_PARAM_MENU_START_TIME, str3).c(ServicesConstants.URL_PARAM_MENU_END_TIME, str4);
        }
        return cVarC.g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildFacilityWebDiningMenuUrl(String str) {
        return buildFacilityWebDiningMenuUrl(str, Boolean.TRUE);
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildFreezeArrivalWindowsUrl(String str, String str2) {
        return new k0.c().h(this.arrivalWindowEnvironment.getArrivalWindowServiceUrl()).a(String.format(ArrivalWindowsPath.URL_FREEZE_ARRIVAL_WINDOWS, str)).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildGetAllArrivalWindowsUrl() {
        return new k0.c().h(this.arrivalWindowEnvironment.getArrivalWindowServiceUrl()).a(String.format(ArrivalWindowsPath.URL_GET_ARRIVAL_WINDOWS, this.arrivalWindowEnvironment.getDestinationCode())).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildGetArrivalWindowsByFacilityUrl(String str, String str2, String str3, String str4, boolean z) {
        s.e(!y.b(str), "Facility id is not valid");
        s.e(!y.b(str2), "Swid is not valid");
        k0.c cVarC = new k0.c().h(this.arrivalWindowEnvironment.getArrivalWindowServiceUrl()).a(String.format(ArrivalWindowsPath.URL_GET_ARRIVAL_WINDOWS_BY_FACILITY_ID, this.arrivalWindowEnvironment.getDestinationCode(), com.disney.wdpro.fnb.commons.util.y.e(str))).c(ServicesConstants.URL_PARAM_SWID, str2);
        if (!y.b(str3) && !y.b(str4)) {
            cVarC.c(ServicesConstants.URL_PARAM_START_TIME, str3).c(ServicesConstants.URL_PARAM_END_TIME, str4);
        }
        cVarC.c(ServicesConstants.URL_PARAM_FILTER_BY_INTERVAL, String.valueOf(z));
        return cVarC.g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildGetArrivalWindowsWithTimeRange(String str, String str2) {
        s.e(!y.b(str), "startTime should not be empty");
        s.e(!y.b(str2), "endTime should not be empty");
        return new k0.c().h(this.arrivalWindowEnvironment.getArrivalWindowServiceUrl()).a(String.format(ArrivalWindowsPath.URL_GET_ARRIVAL_WINDOWS, this.arrivalWindowEnvironment.getDestinationCode())).c(ServicesConstants.URL_PARAM_START_TIME, str).c(ServicesConstants.URL_PARAM_END_TIME, str2).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildGetFacilitySettingsUrl(String str) {
        s.d(!y.b(str));
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(MooPath.PATH_LOCATIONS).a(str).a(MooPath.PATH_SETTINGS).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildGuestEligibilityGatingUrl(String str) {
        s.d(!y.b(str));
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(MooPath.PATH_GUESTS).b(str).a(MooPath.PATH_MOBILE_ORDER_GATING).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildModifyGuestArrivalWindowUrl(String str) {
        s.d(!y.b(str));
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V1_DESTINATIONS).a(this.environment.getDestinationCode()).a(MooPath.PATH_GUESTS).b(str).a(MooPath.PATH_MODIFY_GUEST_ARRIVAL_WINDOW).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildOrderTotalUrl(String str) {
        s.d(!y.b(str));
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V5_DESTINATIONS).a(this.environment.getDestinationCode()).a(MooPath.PATH_GUESTS).b(str).a(MooPath.PATH_ORDER_TOTAL).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildPlaceOrderUrl(String str) {
        s.d(!y.b(str));
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V5_DESTINATIONS).a(this.environment.getDestinationCode()).a(MooPath.PATH_GUEST).b(str).a(MooPath.PATH_PLACE_ORDER).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildRejectOrderUrl(String str, String str2) {
        s.d(!y.b(str));
        s.d(!y.b(str2));
        return new k0.c().h(this.environment.getMobileOrderOrchestrationUrl()).a(MooPath.PATH_V1_DESTINATIONS).b(str).a(MooPath.PATH_GUESTS).b(str2).a(MooPath.PATH_REJECT_ORDER).g().toString();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.UrlBuilder
    public String buildThawArrivalWindowsUrl(String str, String str2) {
        s.e(!y.b(str), "Request id is not valid");
        k0.c cVarA = new k0.c().h(this.arrivalWindowEnvironment.getArrivalWindowServiceUrl()).a(String.format(ArrivalWindowsPath.URL_THAW_ARRIVAL_WINDOWS, this.arrivalWindowEnvironment.getDestinationCode(), str));
        if (!y.b(str2)) {
            cVarA.c(ServicesConstants.URL_PARAM_KEEP_OFFER_ID, str2);
        }
        return cVarA.g().toString();
    }

    private String buildFacilityWebDiningMenuUrl(String str, Boolean bool) {
        s.d(!y.b(str));
        return new k0.c().h(this.bookingEnvironment.getItineraryServiceBaseUrl()).a(MooPath.PATH_DINNING).a(str).a(MooPath.PATH_MENUS).c(MooPath.QUERY_HYBRID, bool.toString()).g().toString();
    }
}
