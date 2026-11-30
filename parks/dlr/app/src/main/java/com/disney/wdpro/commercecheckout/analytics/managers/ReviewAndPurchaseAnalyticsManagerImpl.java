package com.disney.wdpro.commercecheckout.analytics.managers;

import android.location.Location;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ReviewAndPurchaseAnalyticsManagerImpl implements ReviewAndPurchaseAnalyticsManager {
    private final AnalyticsConfiguration analyticsConfiguration;
    private final k analyticsHelper;
    private final String callingPageName;
    private final o crashHelper;
    private l locationMonitor;
    private final String pageStem;
    private String residentValidationEntryValue;
    private final ReviewAndPurchaseAnalyticsHelper reviewAndPurchaseAnalyticsHelper;

    public ReviewAndPurchaseAnalyticsManagerImpl(k kVar, AnalyticsConfiguration analyticsConfiguration, String str, ReviewAndPurchaseAnalyticsHelper reviewAndPurchaseAnalyticsHelper, o oVar, l lVar) {
        this.analyticsConfiguration = analyticsConfiguration;
        this.reviewAndPurchaseAnalyticsHelper = reviewAndPurchaseAnalyticsHelper;
        this.analyticsHelper = kVar;
        this.pageStem = analyticsConfiguration.getTrackStateStem() + TrackStates.COMMERCE_CHECKOUT_LANDING_STEM;
        this.callingPageName = str;
        this.crashHelper = oVar;
        this.locationMonitor = lVar;
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public Map<String, Object> buildNewRelicMap(Map.Entry<String, Object> entry, String str, String str2, String str3) {
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void clearTrackTimeToPurchase() {
        this.reviewAndPurchaseAnalyticsHelper.clearMapForAction("TimeToPurchase");
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public String getLinkCategory() {
        return this.analyticsConfiguration.getLinkCategory();
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public String getResidentValidationEntryValue() {
        return this.residentValidationEntryValue;
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void setProductInformation(v0<CreateOrderModel.OrderItem> v0Var) {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackAddCardManuallyAction() {
        this.reviewAndPurchaseAnalyticsHelper.trackAction(TrackActions.ADD_CARD_MANUALLY_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackAddDisneyCardAction() {
        this.reviewAndPurchaseAnalyticsHelper.trackAction(TrackActions.ADD_DISNEY_CARD_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackAddPassholderDetails() {
        i trackAddPassholderDetails = this.reviewAndPurchaseAnalyticsHelper.getTrackAddPassholderDetails();
        this.analyticsHelper.b(TrackActions.ADD_GUEST_INFO, trackAddPassholderDetails.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(trackAddPassholderDetails.e(), (String) null, TrackActions.ADD_GUEST_INFO, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackCancelAction() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackCancelConfirmation() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackCheckoutPaymentWalletEditAction() {
        this.reviewAndPurchaseAnalyticsHelper.trackAction(TrackActions.CHECKOUT_PAYMENT_WALLET_EDIT);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackDeclineCancelAction() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackEditPassholderDetails() {
        i trackEditPassholderDetails = this.reviewAndPurchaseAnalyticsHelper.getTrackEditPassholderDetails();
        this.analyticsHelper.b(TrackActions.EDIT_PASSHOLDER_DETAILS, trackEditPassholderDetails.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(trackEditPassholderDetails.e(), (String) null, TrackActions.EDIT_PASSHOLDER_DETAILS, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackEditPaymentMethodAction() {
        this.reviewAndPurchaseAnalyticsHelper.trackAction(TrackActions.EDIT_PAYMENT_METHOD_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackGuestListCollapsed() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackGuestListExpanded() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackIdMeFinishResult(ResidencyVerificationStatus residencyVerificationStatus) {
        this.reviewAndPurchaseAnalyticsHelper.trackIdMeFinishResult(residencyVerificationStatus);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackLifetimeValueIncrease(String str) {
        this.analyticsHelper.b(TrackActions.ACTION_ADB_INTERNAL, this.reviewAndPurchaseAnalyticsHelper.getADBInternalActionActionBuilder(str).f());
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackLocation() {
        Location locationC = this.locationMonitor.c(false);
        Map mapR = this.analyticsHelper.r();
        if (locationC != null) {
            mapR.put(TrackActions.LATITUDE, String.valueOf(locationC.getLatitude()));
            mapR.put(TrackActions.LONGITUDE, String.valueOf(locationC.getLongitude()));
        }
        this.analyticsHelper.p(locationC, mapR);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackPurchaseAction(boolean z, ResidencyVerificationStatus residencyVerificationStatus) {
        String residentValidationEntryValue = this.reviewAndPurchaseAnalyticsHelper.getResidentValidationEntryValue(z, residencyVerificationStatus);
        this.residentValidationEntryValue = residentValidationEntryValue;
        i trackPurchaseActionBuilder = this.reviewAndPurchaseAnalyticsHelper.getTrackPurchaseActionBuilder(residentValidationEntryValue);
        String linkCategory = this.analyticsConfiguration.getLinkCategory();
        linkCategory.getClass();
        if (linkCategory.equals("TktSales")) {
            this.analyticsHelper.b(AnalyticsContextData.TICKET_SALES_PURCHASE, trackPurchaseActionBuilder.f());
            if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
                this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(trackPurchaseActionBuilder.e(), (String) null, AnalyticsContextData.TICKET_SALES_PURCHASE, (String) null));
                return;
            }
            return;
        }
        this.analyticsHelper.b(TrackActions.PURCHASE_ACTION, trackPurchaseActionBuilder.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(trackPurchaseActionBuilder.e(), (String) null, TrackActions.PURCHASE_ACTION, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackPurchaseTimeEnd() {
        this.reviewAndPurchaseAnalyticsHelper.trackTimedActionEnd("TimeToPurchase");
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackPurchaseTimeStart() {
        if (this.analyticsConfiguration.getLinkCategory().contains("SpecialEvent")) {
            i iVar = new i(false);
            iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory() + AnalyticsContextData.PAGE_DETAIL_CONFIRMATION);
            this.reviewAndPurchaseAnalyticsHelper.trackTimedActionStart("TimeToPurchase", (HashMap) iVar.f());
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackReplacePaymentAction() {
        this.reviewAndPurchaseAnalyticsHelper.trackAction(TrackActions.REPLACE_PAYMENT_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackScanCardAction() {
        this.reviewAndPurchaseAnalyticsHelper.trackAction(TrackActions.SCAN_CARD_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackSeeImportantDetailsAction() {
        this.reviewAndPurchaseAnalyticsHelper.trackAction("ImportantDetails");
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackSeeTermsAndConditionsAction() {
        i trackSeeTermsAndConditionsActionBuilder = this.reviewAndPurchaseAnalyticsHelper.getTrackSeeTermsAndConditionsActionBuilder();
        this.analyticsHelper.b(TrackActions.SEE_TERMS_AND_CONDITIONS_ACTION, trackSeeTermsAndConditionsActionBuilder.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(trackSeeTermsAndConditionsActionBuilder.e(), (String) null, TrackActions.SEE_TERMS_AND_CONDITIONS_ACTION, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackStartIdMeFlow() {
        this.reviewAndPurchaseAnalyticsHelper.trackAction(TrackActions.FL_RESIDENT_VERIFICATION_START);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackState() {
        i trackStateBuilder = this.reviewAndPurchaseAnalyticsHelper.getTrackStateBuilder();
        this.analyticsHelper.d(this.pageStem, this.callingPageName, trackStateBuilder.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(trackStateBuilder.e(), this.callingPageName, (String) null, this.pageStem));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackTimeToPurchaseAction(long j, long j2, String str) {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackTimeoutAction(String str, String str2) {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackViewAgreementAction() {
        i trackViewAgreementAction = this.reviewAndPurchaseAnalyticsHelper.getTrackViewAgreementAction();
        this.analyticsHelper.b(TrackActions.VIEW_AGREEMENT, trackViewAgreementAction.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(trackViewAgreementAction.e(), (String) null, TrackActions.VIEW_AGREEMENT, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackViewPassholderDetailsAction() {
        i trackViewPassholderDetailsActionBuilder = this.reviewAndPurchaseAnalyticsHelper.getTrackViewPassholderDetailsActionBuilder();
        String str = "APUpgrade".equals(this.analyticsConfiguration.getLinkCategory()) ? TrackActions.VIEW_PASSHOLDER_DETAILS : TrackActions.VIEW_GUEST_DETAILS;
        this.analyticsHelper.b(str, trackViewPassholderDetailsActionBuilder.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(trackViewPassholderDetailsActionBuilder.e(), (String) null, str, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public Map<String, Object> buildNewRelicMap(Map.Entry<String, Object>[] entryArr, String str, String str2, String str3) {
        HashMap mapT = q1.t();
        if (!y.b(str)) {
            mapT.put("callingPageName", str);
        }
        if (y.b(str2)) {
            mapT.put("state", str3);
            mapT.put("eventName", "TrackState");
        } else {
            mapT.put("action", str2);
            mapT.put("eventName", "TrackAction");
        }
        for (Map.Entry<String, Object> entry : entryArr) {
            mapT.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return mapT;
    }
}
