package com.disney.wdpro.dlr.settings;

import com.disney.wdpro.beaconanalytics.models.BeaconAnalyticsEnvironment;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commerce.admissionsoverview.service.model.AdmissionsOverviewEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsEnvironment;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyEnvironment;
import com.disney.wdpro.itinerary_cache.ItineraryCacheEnvironment;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;
import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;
import com.disney.wdpro.ma.orion.services.environment.OrionEnvironment;
import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.disney.wdpro.mmdp.services.MmdpEnvironment;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;
import com.disney.wdpro.opp.dine.data.services.order.arrival.ArrivalWindowEnvironment;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import com.disney.wdpro.profile_ui.wallet.rest.WalletConfig;
import com.disney.wdpro.recommender.services.RecommenderEnvironment;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingEnvironment;
import com.disney.wdpro.virtualqueue.service.model.VirtualQueueEnvironment;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Instrumented
public class DLREnvironment extends ReservationEnvironment implements BeaconAnalyticsEnvironment, PhotoPassEnvironment, MobileOrderOrchestrationEnvironment, ArrivalWindowEnvironment, AdmissionsOverviewEnvironment, SpecialEventsEnvironment, CommerceCheckoutEnvironment, u30.c, u30.b, MbleCoreEnvironment, VirtualQueueEnvironment, il.b, CommerceHybridEnvironment, DineCheckInServiceEnvironment, LocationRegionsEnvironment, ScanAndGoEnvironment, MmdpEnvironment, ln.c, RecommenderEnvironment, OrionEnvironment, MADetailEnvironment, ResortKeyEnvironment, RoomDetailsEnvironment, ResortHybridEnvironment, FdsEnvironment, DTREnvironment, ItineraryCacheEnvironment, com.disney.wdpro.hawkeye.services.environment.a, GuestParkingEnvironment {
    private String admissionsOverviewUrl;
    private String apUpgradesUpliftListingPageUrl;
    private String arrivalWindowServiceUrl;
    private String checkoutLandingPageUrl;
    private String cmeParkReservationsHybridUrl;
    private String configPageUrl;
    private String dineHybridUrl;
    private String dineModsHybridUrl;
    private String dineSelfCheckInServiceBaseUrl;
    private String entryReservationUrl;
    private String fastPassServiceUrl;
    private String fdsServiceUrl;
    private String geofencesRemoteConfigUrl;
    private String guestParkingApiUrl;
    private String hawkeyeVasBaseUrl;
    private String hubFAQUrl;
    private String hubImportantMessagesUrl;
    private String hubTipsAndInformationUrl;
    private String hybridAdmissionCalendarUrl;
    private String hybridLoginUrlRegEx;
    private String hybridReservationBaseUrl;
    private String hybridReservationInjectionUrl;
    private String hybridReservationReserveDaysUrl;
    private String hybridReservationTokenUrl;
    private String hybridReservationViewCancelUrl;
    private String itineraryParkPassDetailsEnvironment;
    private String listPageUrl;
    private String locationServicesBaseUrl;
    private String loginUrlRegex;
    private String magicBleVmmsUrl;
    private String mepLinkURL;
    private String mobileOrderOrchestrationUrl;
    private String orionTipBoardVasBaseUrl;
    private String orionVasBaseUrl;
    private String parkReservationUrl;
    private String paymentsEnv;
    private String photoPassBaseServiceUrl;
    private String photoPassEzPrints;
    private String photoPassServiceUrlAWS;
    private String photoPassV2ServiceUrlAWS;
    private String profilePageUrl;
    private String recommenderGenieVasServiceUrl;
    private String recommenderServiceUrl;
    private String residencyValidationUrl;
    private String resortChargeBarcodeUrl;
    private String resortCheckInUrl;
    private String resortCheckOutUrl;
    private String resortClaimHybridUrl;
    private String resortDetailsUrl;
    private String resortKeyServiceBaseUrl;
    private String resortSummaryListUrl;
    private String roomDetailsServiceUrl;
    private long salesChatAnnualPassEngagementId;
    private long salesChatCampaignId;
    private long salesChatSpecialEventsEngagementId;
    private long salesChatTicketSalesEngagementId;
    private String salesforceCartUrl;
    private String salesforceDeveloperName;
    private String salesforceOrganizationId;
    private String salesforcePurchaseUrl;
    private String salesforceUrl;
    private ScanAndGoApiConfiguration scanAndGoApiConfiguration;
    private String specialEventsDscribeUrl;
    private String specialEventsLexVasExtUrl;
    private String specialEventsLexVasUrl;
    private String ticketCommerceScriptletUrl;
    private String ticketModsPageUrl;
    private String ticketSalesListPageUrl;
    private String unifiedCheckoutRemoteManifestUrl;
    private String virtualQueueServiceUrl;
    private WalletConfig walletIdConfig;

    public DLREnvironment(com.disney.wdpro.commons.i18n.a aVar) {
        super(aVar);
    }

    public String getAdmissionsOverviewServiceUrl() {
        return formatHybridUrlWithDisneyLocale(this.admissionsOverviewUrl);
    }

    public String getApUpgradesUpliftListingPageUrl() {
        return formatHybridUrlWithDisneyLocale(this.apUpgradesUpliftListingPageUrl);
    }

    public String getArrivalWindowServiceUrl() {
        return this.arrivalWindowServiceUrl;
    }

    public String getBookingServiceValidationUrl() {
        return null;
    }

    public String getCheckoutLandingPageUrl() {
        return formatHybridUrlWithDisneyLocale(this.checkoutLandingPageUrl);
    }

    public String getCmeParkReservationsHybridUrl() {
        return formatHybridUrlWithDisneyLocale(this.cmeParkReservationsHybridUrl);
    }

    public String getConfigPageUrl() {
        return formatHybridUrlWithDisneyLocale(this.configPageUrl);
    }

    public String getDTRDetailsApiUrl() {
        return "";
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment
    public String getDestinationCode() {
        return DestinationCode.DLR.getDestinationCode();
    }

    public String getDeveloperName() {
        return this.salesforceDeveloperName;
    }

    public String getDineHybridUrl() {
        return formatHybridUrlWithDisneyLocale(this.dineHybridUrl);
    }

    public String getDineModsHybridUrl() {
        return formatHybridUrlWithDisneyLocale(this.dineModsHybridUrl);
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment
    public String getDineSelfCheckInServiceUrl() {
        return this.dineSelfCheckInServiceBaseUrl;
    }

    public String getEntryReservationUrl() {
        return this.entryReservationUrl;
    }

    public String getFdsVasBaseUrl() {
        return this.fdsServiceUrl;
    }

    public String getGuestParkingApiUrl() {
        return this.guestParkingApiUrl;
    }

    public String getHawkeyeVasBaseUrl() {
        return this.hawkeyeVasBaseUrl;
    }

    public String getHybridAdmissionCalendarUrl() {
        return this.hybridAdmissionCalendarUrl;
    }

    public String getHybridLoginUrlRegEx() {
        return this.hybridLoginUrlRegEx;
    }

    public String getHybridReservationBaseUrl() {
        return this.hybridReservationBaseUrl;
    }

    public String getHybridReservationInjectionUrl() {
        return this.hybridReservationInjectionUrl;
    }

    public String getHybridReservationReserveDaysUrl() {
        return this.hybridReservationReserveDaysUrl;
    }

    public String getHybridReservationTokenUrl() {
        return this.hybridReservationTokenUrl;
    }

    public String getHybridReservationViewCancelUrl() {
        return this.hybridReservationViewCancelUrl;
    }

    public String getItineraryParkPassDetailsEnvironment() {
        return this.itineraryParkPassDetailsEnvironment;
    }

    public String getListPageUrl() {
        return formatHybridUrlWithDisneyLocale(this.listPageUrl);
    }

    public String getLocationServicesBaseUrl() {
        return this.locationServicesBaseUrl;
    }

    public String getLoginUrlRegex() {
        return this.loginUrlRegex;
    }

    public String getMagicAccessDetailBaseUrl() {
        return "";
    }

    public String getMagicBleVmmsUrl() {
        return this.magicBleVmmsUrl;
    }

    public String getMepLinkURL() {
        return this.mepLinkURL;
    }

    public String getMmdpOrchestrationServicesUrl() {
        return "";
    }

    public String getMmdpServiceUrl() {
        return "";
    }

    public String getMobileOrderOrchestrationUrl() {
        return this.mobileOrderOrchestrationUrl;
    }

    public String getOrganizationId() {
        return this.salesforceOrganizationId;
    }

    public String getOrionVASBaseUrl() {
        return this.orionVasBaseUrl;
    }

    public String getOrionVASTipBoardBaseUrl() {
        return this.orionTipBoardVasBaseUrl;
    }

    public String getParkReservationUrl() {
        return this.parkReservationUrl;
    }

    public PaymentsEnvironment.PaymentServiceEnv getPaymentServiceEnvironment() {
        return PaymentsEnvironment.PaymentServiceEnv.valueOf(this.paymentsEnv);
    }

    public PaymentsEnvironment.PaymentSheetChannelType getPaymentSheetChannelType() {
        return super/*com.disney.wdpro.payments.models.PaymentsEnvironment*/.getPaymentSheetChannelType();
    }

    public String getPaymentsEnv() {
        return this.paymentsEnv;
    }

    public String getPhotoPassBaseServiceUrl() {
        return this.photoPassBaseServiceUrl;
    }

    public String getPhotoPassEzPrintsUrl() {
        return this.photoPassEzPrints;
    }

    public String getPhotoPassLexVasBaseServiceUrl() {
        return getTicketSalesLexVASUrl();
    }

    public String getPhotoPassServiceUrlAWS() {
        return this.photoPassServiceUrlAWS;
    }

    public String getPhotoPassV2ServiceUrlAWS() {
        return this.photoPassV2ServiceUrlAWS;
    }

    public String getProfilePageUrl() {
        return this.profilePageUrl;
    }

    public String getRecommenderGenieVasServiceUrl() {
        return this.recommenderGenieVasServiceUrl;
    }

    public String getRecommenderServiceUrl() {
        return this.recommenderServiceUrl;
    }

    public String getResidencyValidationUrl() {
        return this.residencyValidationUrl;
    }

    public String getResortChargeBarcodeUrl() {
        return formatHybridUrlWithDisneyLocale(this.resortChargeBarcodeUrl);
    }

    public String getResortCheckInUrl() {
        return formatHybridUrlWithDisneyLocale(this.resortCheckInUrl);
    }

    public String getResortCheckOutUrl() {
        return formatHybridUrlWithDisneyLocale(this.resortCheckOutUrl);
    }

    public String getResortClaimUrl() {
        return formatHybridUrlWithDisneyLocale(this.resortClaimHybridUrl);
    }

    public String getResortDetailsUrl() {
        return formatHybridUrlWithDisneyLocale(this.resortDetailsUrl);
    }

    public String getResortKeyServiceBaseUrl() {
        return this.resortKeyServiceBaseUrl;
    }

    public String getResortSummaryListUrl() {
        return formatHybridUrlWithDisneyLocale(this.resortSummaryListUrl);
    }

    public String getRoomDetailsApiUrl() {
        return this.roomDetailsServiceUrl;
    }

    public long getSalesChatAnnualPassEngagementId() {
        return this.salesChatAnnualPassEngagementId;
    }

    public long getSalesChatCampaignId() {
        return this.salesChatCampaignId;
    }

    public long getSalesChatSpecialEventsEngagementId() {
        return this.salesChatSpecialEventsEngagementId;
    }

    public long getSalesChatTicketSalesEngagementId() {
        return this.salesChatTicketSalesEngagementId;
    }

    public String getSalesforceCartUrl() {
        return this.salesforceCartUrl;
    }

    public String getSalesforcePurchaseUrl() {
        return this.salesforcePurchaseUrl;
    }

    public String getSalesforceUrl() {
        return this.salesforceUrl;
    }

    public ScanAndGoApiConfiguration getScanAndGoApiConfiguration() {
        return this.scanAndGoApiConfiguration;
    }

    public String getSpecialEventsDscribeUrl() {
        return formatHybridUrlWithDisneyLocaleParameter(this.specialEventsDscribeUrl);
    }

    public String getSpecialEventsLexVasExtServiceUrl() {
        return this.specialEventsLexVasExtUrl;
    }

    public String getSpecialEventsLexVasServiceUrl() {
        return this.specialEventsLexVasUrl;
    }

    @Override // com.disney.wdpro.dlr.settings.ReservationEnvironment
    public String getTicketCommerceScriptletUrl() {
        return this.ticketCommerceScriptletUrl;
    }

    public String getTicketModsPageUrl() {
        return formatHybridUrlWithDisneyLocale(this.ticketModsPageUrl);
    }

    public String getTicketSalesListPageUrl() {
        return formatHybridUrlWithDisneyLocale(this.ticketSalesListPageUrl);
    }

    public String getUnifiedCheckoutRemoteManifestUrl() {
        return this.unifiedCheckoutRemoteManifestUrl;
    }

    public String getUrlPathForBle() {
        return super.getUrlPathForBle();
    }

    public String getVirtualQueueServiceUrl() {
        return this.virtualQueueServiceUrl;
    }

    public WalletConfig getWalletIdConfig() {
        return this.walletIdConfig;
    }

    public String toString() {
        Gson gsonCreate = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("\n");
        sb.append(gsonCreate == null ? gsonCreate.toJson(this) : GsonInstrumentation.toJson(gsonCreate, this));
        return sb.toString();
    }
}
