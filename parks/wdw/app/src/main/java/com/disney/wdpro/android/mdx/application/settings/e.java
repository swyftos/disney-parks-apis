package com.disney.wdpro.android.mdx.application.settings;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.beaconanalytics.models.BeaconAnalyticsEnvironment;
import com.disney.wdpro.commerce.admissionsoverview.service.model.AdmissionsOverviewEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;
import com.disney.wdpro.eservices_ui.commons.business.CheckoutEnvironment;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsEnvironment;
import com.disney.wdpro.eservices_ui.dine_plans.business.DinePlansEnvironment;
import com.disney.wdpro.eservices_ui.folio.business.FolioEnvironment;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyEnvironment;
import com.disney.wdpro.eservices_ui.olci.business.ResortCheckInEnvironment;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.MagicBandEnvironment;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodingEnvironment;
import com.disney.wdpro.friendsservices.FriendEnvironment;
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
import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassTitusEnvironment;
import com.disney.wdpro.profile_ui.wallet.rest.WalletConfig;
import com.disney.wdpro.recommender.services.RecommenderEnvironment;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingEnvironment;
import com.disney.wdpro.virtualqueue.service.model.VirtualQueueEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public class e extends b implements FriendEnvironment, p50.d, z60.a, BeaconAnalyticsEnvironment, RoomDetailsEnvironment, ResortCheckInEnvironment, DinePlansEnvironment, FolioEnvironment, PhotoPassEnvironment, MobileOrderOrchestrationEnvironment, ResortKeyEnvironment, ArrivalWindowEnvironment, bm.b, AdmissionsOverviewEnvironment, SpecialEventsEnvironment, VirtualQueueEnvironment, MbleCoreEnvironment, DTREnvironment, CommerceHybridEnvironment, DineCheckInServiceEnvironment, LocationRegionsEnvironment, ScanAndGoEnvironment, RecommenderEnvironment, OrionEnvironment, MmdpEnvironment, MADetailEnvironment, ResortHybridEnvironment, CheckoutEnvironment, y70.a, SelfEncodingEnvironment, MagicBandEnvironment, com.disney.wdpro.hawkeye.services.environment.a, FdsEnvironment, ItineraryCacheEnvironment, GuestParkingEnvironment, PhotoPassTitusEnvironment, i40.c {
    public static final String PREF_FRIENDS_BY_PLANS_API = "friends_by_plans_url";
    private String admissionsOverviewUrl;
    private String apUpgradesUpliftListingPageUrl;
    private String arrivalWindowServiceUrl;
    private String chargeAccountServiceUrl;
    private String checkoutLandingPageUrl;
    private String checkoutServiceUrl;
    private String cmeParkReservationsHybridUrl;
    private String configPageUrl;
    private String dineHybridUrl;
    private String dineModsHybridUrl;
    private String dinePlansServiceUrl;
    private String dineSelfCheckInServiceBaseUrl;
    private String dtrDetailsApiUrl;
    private String explorersServiceBaseUrl;
    private String fastPassServiceUrl;
    private String fastPassThrottleServiceUrlGateway;
    private String fdsServiceUrl;
    private String folioServiceUrl;
    private String friendsByPlansServiceUrl;
    private String gamFriendsByPlansServiceUrl;
    private String geofencesRemoteConfigUrl;
    private String guestParkingApiUrl;
    private String hawkeyeVasBaseUrl;
    private String hybridAdmissionCalendarUrl;
    private String hybridLoginUrlRegEx;
    private String itineraryParkPassDetailsEnvironment;
    private String itineraryServiceUrl;
    private String listPageUrl;
    private String locationServicesBaseUrl;
    private String maDetailServiceUrl;
    private String magicBandPlusUrl;
    private String magicBleVmmsUrl;
    private String mepLinkURL;
    private String mmdpOrchestrationServiceUrl;
    private String mmdpServiceUrl;
    private String mobileOrderOrchestrationUrl;
    private String newProfileServiceBaseUrl;
    private String orionTipBoardVasBaseUrl;
    private String orionVasBaseUrl;
    private String photoPassBaseServiceUrl;
    private String photoPassEzPrints;
    private String photoPassServiceUrlAWS;
    private String photoPassV2ServiceUrlAWS;
    private String profilePageUrl;
    private String recommenderGenieVasServiceUrl;
    private String recommenderServiceUrl;
    private String resortCheckInApiUrl;
    private String resortKeyServiceBaseUrl;
    private String roomDetailApiUrl;
    private String salesforceCartUrl;
    private String salesforceDeveloperName;
    private String salesforceOrganizationId;
    private String salesforcePurchaseUrl;
    private String salesforceUrl;
    private ScanAndGoApiConfiguration scanAndGoApiConfiguration;
    private String selfEncodeEligibleUrl;
    private String selfEncodeUrl;
    private String specialEventsDscribeUrl;
    private String specialEventsLexVasExtUrl;
    private String specialEventsLexVasUrl;
    private String ticketTransferServiceUrl;
    private String titusUrl;
    private String unifiedCheckoutRemoteManifestUrl;
    private String virtualQueueServiceUrl;
    private WalletConfig walletIdConfig;

    public e(com.disney.wdpro.commons.i18n.a aVar) {
        super(aVar);
    }

    public String C() {
        return this.newProfileServiceBaseUrl;
    }

    public WalletConfig K() {
        return this.walletIdConfig;
    }

    public String c() {
        return this.selfEncodeUrl;
    }

    public String g() {
        return this.salesforcePurchaseUrl;
    }

    public String getAdmissionsOverviewServiceUrl() {
        return E(this.admissionsOverviewUrl);
    }

    public String getApUpgradesUpliftListingPageUrl() {
        return E(this.apUpgradesUpliftListingPageUrl);
    }

    public String getArrivalWindowServiceUrl() {
        return this.arrivalWindowServiceUrl;
    }

    public String getChargeAccountServiceUrl() {
        return this.chargeAccountServiceUrl;
    }

    public String getCheckInWebApiUrl() {
        return this.resortCheckInApiUrl;
    }

    public String getCheckoutApiUrl() {
        return this.checkoutServiceUrl;
    }

    public String getCheckoutLandingPageUrl() {
        return E(this.checkoutLandingPageUrl);
    }

    public String getCmeParkReservationsHybridUrl() {
        return E(this.cmeParkReservationsHybridUrl);
    }

    public String getConfigPageUrl() {
        return E(this.configPageUrl);
    }

    public String getDTRDetailsApiUrl() {
        return this.dtrDetailsApiUrl;
    }

    public String getDestinationCode() {
        return DestinationCode.WDW.getDestinationCode();
    }

    public String getDeveloperName() {
        return this.salesforceDeveloperName;
    }

    public String getDineHybridUrl() {
        return E(this.dineHybridUrl);
    }

    public String getDineModsHybridUrl() {
        return E(this.dineModsHybridUrl);
    }

    public String getDinePlansApiUrl() {
        return this.dinePlansServiceUrl;
    }

    public String getDineSelfCheckInServiceUrl() {
        return this.dineSelfCheckInServiceBaseUrl;
    }

    public String getFdsVasBaseUrl() {
        return this.fdsServiceUrl;
    }

    public String getFolioApiUrl() {
        return this.folioServiceUrl;
    }

    public int getFriendsByPlansAPIURLVersion() {
        return 0;
    }

    public String getFriendsByPlansServiceUrl() {
        return this.friendsByPlansServiceUrl;
    }

    public String getGamFriendsByPlansServiceUrl() {
        return this.gamFriendsByPlansServiceUrl;
    }

    public String getGuestParkingApiUrl() {
        return this.guestParkingApiUrl;
    }

    public String getHybridAdmissionCalendarUrl() {
        return this.hybridAdmissionCalendarUrl;
    }

    public String getHybridLoginUrlRegEx() {
        return this.hybridLoginUrlRegEx;
    }

    public String getHybridReservationBaseUrl() {
        return null;
    }

    public String getHybridReservationInjectionUrl() {
        return null;
    }

    public String getHybridReservationReserveDaysUrl() {
        return null;
    }

    public String getHybridReservationTokenUrl() {
        return null;
    }

    public String getHybridReservationViewCancelUrl() {
        return null;
    }

    public String getItineraryParkPassDetailsEnvironment() {
        return this.itineraryParkPassDetailsEnvironment;
    }

    public String getListPageUrl() {
        return E(this.listPageUrl);
    }

    public String getLocationServicesBaseUrl() {
        return this.locationServicesBaseUrl;
    }

    public String getLoginUrlRegex() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public String getMagicAccessDetailBaseUrl() {
        return this.maDetailServiceUrl;
    }

    public String getMagicBandPlusUrl() {
        return this.magicBandPlusUrl;
    }

    public String getMagicBleVmmsUrl() {
        return this.magicBleVmmsUrl;
    }

    public String getMmdpOrchestrationServicesUrl() {
        return this.mmdpOrchestrationServiceUrl;
    }

    public String getMmdpServiceUrl() {
        return this.mmdpServiceUrl;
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

    public String getProfileServicesUrl() {
        return this.newProfileServiceBaseUrl;
    }

    public String getRecommenderGenieVasServiceUrl() {
        return this.recommenderGenieVasServiceUrl;
    }

    public String getRecommenderServiceUrl() {
        return this.recommenderServiceUrl;
    }

    public String getResortChargeBarcodeUrl() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public String getResortCheckInUrl() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public String getResortCheckOutUrl() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public String getResortClaimUrl() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public String getResortDetailsUrl() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public String getResortKeyServiceBaseUrl() {
        return this.resortKeyServiceBaseUrl;
    }

    public String getResortSummaryListUrl() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public String getRoomDetailsApiUrl() {
        return this.roomDetailApiUrl;
    }

    public ScanAndGoApiConfiguration getScanAndGoApiConfiguration() {
        return this.scanAndGoApiConfiguration;
    }

    public String getSelfEncodingUrl() {
        return this.selfEncodeEligibleUrl;
    }

    public String getSpecialEventsDscribeUrl() {
        return F(this.specialEventsDscribeUrl);
    }

    public String getSpecialEventsLexVasExtServiceUrl() {
        return this.specialEventsLexVasExtUrl;
    }

    public String getSpecialEventsLexVasServiceUrl() {
        return this.specialEventsLexVasUrl;
    }

    public String getTicketModsPageUrl() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public String getTicketSalesListPageUrl() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.wdpro.android.mdx.application.settings.b
    public String getTicketTransferServiceUrl() {
        return this.ticketTransferServiceUrl;
    }

    public String getUnifiedCheckoutRemoteManifestUrl() {
        return this.unifiedCheckoutRemoteManifestUrl;
    }

    public String getVirtualQueueServiceUrl() {
        return this.virtualQueueServiceUrl;
    }

    public String k() {
        return this.hawkeyeVasBaseUrl;
    }

    public String o() {
        return this.salesforceUrl;
    }

    public String photoPassTitusBaseServiceUrl() {
        return this.titusUrl;
    }

    public String q() {
        return this.mepLinkURL;
    }

    public String t() {
        return this.salesforceCartUrl;
    }
}
