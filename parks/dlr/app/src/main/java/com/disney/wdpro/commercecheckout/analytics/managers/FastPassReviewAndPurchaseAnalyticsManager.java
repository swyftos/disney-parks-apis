package com.disney.wdpro.commercecheckout.analytics.managers;

import android.location.Location;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.AnalyticsData;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.fastpass.products.FastPassProductState;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.util.FastPassUtils;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.google.common.base.y;
import com.google.common.collect.d3;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class FastPassReviewAndPurchaseAnalyticsManager implements ReviewAndPurchaseAnalyticsManager {
    private static final String FAST_PASS_ALERT_MESSAGE = "alert.message";
    private static final String FAST_PASS_ALERT_MESSAGE_TITLE = "alert.title";
    private static final String FAST_PASS_PARK = "fastpass.park";
    private static final String FAST_PASS_TIMER_CART_ABANDON = "CartAbandon";
    private static final String FAST_PASS_TIMER_PAGE_DETAIL_NAME = "page.detailname";
    private static final String FAST_PASS_TIMER_PURCHASE_COMPLETE = "PurchaseComplete";
    private static final long NO_TIMER_INFO = 0;
    private AnalyticsConfiguration analyticsConfiguration;
    private final AnalyticsData analyticsData;
    private final k analyticsHelper;
    private final String callingPageName;
    private final o crashHelper;
    private final StringBuilder fastPassParkNames = new StringBuilder();
    private final StringBuilder fastPassProductNames = new StringBuilder();
    private l locationMonitor;
    private final String pageStem;
    private String residentValidationEntryValue;
    private ReviewAndPurchaseAnalyticsHelper reviewAndPurchaseAnalyticsHelper;

    public FastPassReviewAndPurchaseAnalyticsManager(k kVar, AnalyticsConfiguration analyticsConfiguration, String str, CheckoutBody checkoutBody, o oVar, ReviewAndPurchaseAnalyticsHelper reviewAndPurchaseAnalyticsHelper, l lVar) {
        this.analyticsConfiguration = analyticsConfiguration;
        this.analyticsHelper = kVar;
        this.pageStem = analyticsConfiguration.getTrackStateStem() + TrackStates.COMMERCE_CHECKOUT_LANDING_STEM;
        this.callingPageName = str;
        this.crashHelper = oVar;
        this.reviewAndPurchaseAnalyticsHelper = reviewAndPurchaseAnalyticsHelper;
        this.locationMonitor = lVar;
        if (checkoutBody instanceof AnalyticsData) {
            this.analyticsData = (AnalyticsData) checkoutBody;
            return;
        }
        throw new ClassCastException(CheckoutBody.class.getSimpleName() + " should implement " + AnalyticsData.class.getSimpleName());
    }

    private void trackAction(String str) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        this.analyticsHelper.b(str, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), (String) null, str, (String) null));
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

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void clearTrackTimeToPurchase() {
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
        if (this.fastPassParkNames.length() == 0 && this.fastPassProductNames.length() == 0) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            d3 d3VarJ = v0Var.j();
            while (d3VarJ.hasNext()) {
                CreateOrderModel.FastPassItem fastPassProductItem = ((CreateOrderModel.OrderItem) d3VarJ.next()).getFastPassProductItem();
                if (fastPassProductItem != null) {
                    hashSet.add(fastPassProductItem.getPark());
                    hashSet2.add(fastPassProductItem.getName());
                }
            }
            this.fastPassParkNames.append(hashSet.toString());
            this.fastPassProductNames.append(hashSet2.toString());
            this.fastPassProductNames.deleteCharAt(0);
            this.fastPassParkNames.deleteCharAt(0);
            StringBuilder sb = this.fastPassProductNames;
            sb.deleteCharAt(sb.length() - 1);
            StringBuilder sb2 = this.fastPassParkNames;
            sb2.deleteCharAt(sb2.length() - 1);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackAddCardManuallyAction() {
        trackAction(TrackActions.FAST_PASS_ADD_CARD_MANUALLY_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackAddDisneyCardAction() {
        trackAction(TrackActions.ADD_DISNEY_CARD_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackAddPassholderDetails() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackCancelAction() {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getProductString(this.analyticsData.getProductString()));
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.d(AnalyticsContextData.getFastPassWindow(this.analyticsData.getTicketDays()));
        iVar.d(AnalyticsContextData.getFastPassPartySize(this.analyticsData.getPartySize()));
        iVar.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
        i analyticsExtras = AnalyticsContextData.formatAnalyticsExtras(this.analyticsData.getAnalyticsExtras(), iVar);
        this.analyticsHelper.b(TrackActions.CANCEL_FAST_PASS_ACTION, analyticsExtras.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(analyticsExtras.e(), (String) null, TrackActions.CANCEL_FAST_PASS_ACTION, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackCancelConfirmation() {
        trackAction(TrackActions.CANCEL_FAST_PASS_CANCEL_MODIFICATION);
        trackTimeToPurchaseAction(0L, 0L, FAST_PASS_TIMER_CART_ABANDON);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackCheckoutPaymentWalletEditAction() {
        trackAction(TrackActions.CHECKOUT_PAYMENT_WALLET_EDIT);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackDeclineCancelAction() {
        trackAction(TrackActions.CANCEL_FAST_PASS_DECLINE_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackEditPassholderDetails() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackEditPaymentMethodAction() {
        trackAction(TrackActions.EDIT_PAYMENT_METHOD_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackGuestListCollapsed() {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.d(AnalyticsContextData.getFastPassPartySize(this.analyticsData.getPartySize()));
        this.analyticsHelper.b(TrackActions.VIEW_FAST_PASS_COLLAPSE_ACTION, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), (String) null, TrackActions.VIEW_FAST_PASS_COLLAPSE_ACTION, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackGuestListExpanded() {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.d(AnalyticsContextData.getFastPassPartySize(this.analyticsData.getPartySize()));
        this.analyticsHelper.b(TrackActions.VIEW_FAST_PASS_EXPAND_ACTION, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), (String) null, TrackActions.VIEW_FAST_PASS_EXPAND_ACTION, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackIdMeFinishResult(ResidencyVerificationStatus residencyVerificationStatus) {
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
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getProductString(this.analyticsData.getProductString()));
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.d(AnalyticsContextData.getAffiliation(StringUtils.join(StringUtils.COMMA_SPACE_DELIMITER, this.analyticsData.getTicketOrderItemAffiliations())));
        i analyticsExtras = AnalyticsContextData.formatAnalyticsExtras(this.analyticsData.getAnalyticsExtras(), iVar);
        analyticsExtras.d(AnalyticsContextData.getFastPassWindow(this.analyticsData.getTicketDays()));
        analyticsExtras.d(AnalyticsContextData.getFastPassPartySize(this.analyticsData.getPartySize()));
        analyticsExtras.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
        k kVar = this.analyticsHelper;
        String str = (String) this.analyticsData.getAnalyticsExtras().get("product_state_name");
        FastPassProductState fastPassProductState = FastPassProductState.NO_COST_MODIFICATION_STATE;
        boolean zEquals = str.equals(fastPassProductState.name());
        String str2 = TrackActions.PURCHASE_FAST_PASS_ACTION;
        kVar.b(zEquals ? TrackActions.PURCHASE_FAST_PASS_SUBMIT_CHANGES : TrackActions.PURCHASE_FAST_PASS_ACTION, analyticsExtras.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            if (((String) this.analyticsData.getAnalyticsExtras().get("product_state_name")).equals(fastPassProductState.name())) {
                str2 = TrackActions.PURCHASE_FAST_PASS_SUBMIT_CHANGES;
            }
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(analyticsExtras.e(), (String) null, str2, (String) null));
        }
        trackTimeToPurchaseAction(0L, 0L, FAST_PASS_TIMER_PURCHASE_COMPLETE);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackPurchaseTimeEnd() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackPurchaseTimeStart() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackReplacePaymentAction() {
        trackAction(TrackActions.REPLACE_PAYMENT_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackScanCardAction() {
        trackAction(TrackActions.FAST_PASS_SCAN_CARD_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackSeeImportantDetailsAction() {
        trackAction("ImportantDetails");
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackSeeTermsAndConditionsAction() {
        trackAction(TrackActions.SEE_TERMS_AND_CONDITIONS_ACTION);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackStartIdMeFlow() {
        trackAction(TrackActions.FL_RESIDENT_VERIFICATION_START);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackState() {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getProductString(this.analyticsData.getProductString()));
        iVar.d(AnalyticsContextData.getPartyMakeup(this.analyticsData.getPartyMakeup()));
        iVar.d(AnalyticsContextData.getFastPassWindow(this.analyticsData.getTicketDays()));
        iVar.d(AnalyticsContextData.getAffiliation(StringUtils.join(StringUtils.COMMA_SPACE_DELIMITER, this.analyticsData.getTicketOrderItemAffiliations())));
        i analyticsExtras = AnalyticsContextData.formatAnalyticsExtras(this.analyticsData.getAnalyticsExtras(), iVar);
        analyticsExtras.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
        analyticsExtras.d(AnalyticsContextData.getFastPassPartySize(this.analyticsData.getPartySize()));
        if (this.analyticsConfiguration.getLinkCategory().equalsIgnoreCase(AnalyticsContextData.FAST_PASS_MOD_LINK_CATEGORY) && this.analyticsData.getAnalyticsExtras().containsKey("product_state")) {
            analyticsExtras.d(AnalyticsContextData.getModificationType((String) this.analyticsData.getAnalyticsExtras().get("product_state")));
        }
        this.analyticsHelper.d(this.pageStem, this.callingPageName, analyticsExtras.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(analyticsExtras.e(), this.callingPageName, (String) null, this.pageStem));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackTimeToPurchaseAction(long j, long j2, String str) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.b(TrackActions.FAST_PASS_TIMER_START, 1);
        if (j != 0) {
            iVar.c(TrackActions.FAST_PASS_TIMER_TYPE, TrackActions.FAST_PASS_TIMER_TIME + FastPassUtils.formatTime(j));
        }
        iVar.c(FAST_PASS_PARK, this.fastPassParkNames.toString());
        iVar.c("page.detailname", this.fastPassProductNames.toString());
        if (j != 0) {
            iVar.c(TrackActions.FAST_PASS_TIMER_COMPLETE, String.valueOf(j2 / 60));
        }
        if (AnalyticsContextData.FAST_PASS_MOD_LINK_CATEGORY.equals(this.analyticsConfiguration.getLinkCategory())) {
            iVar.d(AnalyticsContextData.getModificationType((String) this.analyticsData.getAnalyticsExtras().get("product_state")));
        }
        if (!str.equals("")) {
            iVar.c(TrackActions.FAST_PASS_TIMER_STOP_TYPE, str);
        }
        iVar.d(AnalyticsContextData.getProductString(this.analyticsData.getProductString()));
        k kVar = this.analyticsHelper;
        boolean zEquals = AnalyticsContextData.FAST_PASS_LINK_CATEGORY.equals(this.analyticsConfiguration.getLinkCategory());
        String str2 = TrackActions.FAST_PASS_TIME_TO_PURCHASE_MOD_ACTION;
        kVar.b(zEquals ? "TimeToPurchase" : TrackActions.FAST_PASS_TIME_TO_PURCHASE_MOD_ACTION, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            o oVar = this.crashHelper;
            Map.Entry<String, Object>[] entryArrE = iVar.e();
            if (AnalyticsContextData.FAST_PASS_LINK_CATEGORY.equals(this.analyticsConfiguration.getLinkCategory())) {
                str2 = "TimeToPurchase";
            }
            oVar.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(entryArrE, (String) null, str2, (String) null));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackTimeoutAction(String str, String str2) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.c(FAST_PASS_ALERT_MESSAGE_TITLE, str2);
        iVar.c(FAST_PASS_ALERT_MESSAGE, str);
        iVar.c(FAST_PASS_PARK, this.fastPassParkNames.toString());
        iVar.c("page.detailname", this.fastPassProductNames.toString());
        iVar.d(AnalyticsContextData.getProductString(this.analyticsData.getProductString()));
        if (AnalyticsContextData.FAST_PASS_MOD_LINK_CATEGORY.equals(this.analyticsConfiguration.getLinkCategory())) {
            iVar.d(AnalyticsContextData.getModificationType((String) this.analyticsData.getAnalyticsExtras().get("product_state")));
        }
        k kVar = this.analyticsHelper;
        boolean zEquals = AnalyticsContextData.FAST_PASS_LINK_CATEGORY.equals(this.analyticsConfiguration.getLinkCategory());
        String str3 = TrackActions.FAST_PASS_MOD_TIMEOUT_ALERT_ACTION;
        kVar.b(zEquals ? TrackActions.FAST_PASS_TIMEOUT_ALERT_ACTION : TrackActions.FAST_PASS_MOD_TIMEOUT_ALERT_ACTION, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            o oVar = this.crashHelper;
            Map.Entry<String, Object>[] entryArrE = iVar.e();
            if (AnalyticsContextData.FAST_PASS_LINK_CATEGORY.equals(this.analyticsConfiguration.getLinkCategory())) {
                str3 = TrackActions.FAST_PASS_TIMEOUT_ALERT_ACTION;
            }
            oVar.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(entryArrE, (String) null, str3, (String) null));
        }
        this.analyticsHelper.d(this.pageStem + StringUtils.SLASH_SYMBOL + TrackActions.TIMEOUT_ACTION, this.callingPageName, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), this.callingPageName, (String) null, this.pageStem + StringUtils.SLASH_SYMBOL + TrackActions.TIMEOUT_ACTION));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackViewAgreementAction() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public void trackViewPassholderDetailsAction() {
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager
    public Map<String, Object> buildNewRelicMap(Map.Entry<String, Object> entry, String str, String str2, String str3) {
        return Collections.EMPTY_MAP;
    }
}
