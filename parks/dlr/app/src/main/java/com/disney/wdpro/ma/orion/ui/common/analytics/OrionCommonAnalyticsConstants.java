package com.disney.wdpro.ma.orion.ui.common.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bN\n\u0002\u0010\b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001[B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020T2\b\b\u0002\u0010V\u001a\u00020\u0005J\u000e\u0010W\u001a\u00020\u00052\u0006\u0010X\u001a\u00020TJ\u000e\u0010Y\u001a\u00020\u00052\u0006\u0010X\u001a\u00020TR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalyticsConstants;", "", "<init>", "()V", "KEY_LINK_CATEGORY", "", "KEY_STORE", "KEY_PAGE_DETAIL_NAME", "KEY_PARK_NAME", "KEY_PARTY_SIZE", "KEY_PARTY_ELIGIBILITY", "KEY_CHANGE_DETAILS", "KEY_SEARCH_PARTY_SIZE", "KEY_TOTAL_PARTY_SIZE", "KEY_STATUS", "KEY_PRODUCTS", "KEY_EVENTS", "KEY_ONE_SOURCE_ID", "KEY_BOOKING_WINDOW", "KEY_BOOKING_DATE", "KEY_BOOKING_TIME", "KEY_ALERT_TITLE", "KEY_ALERT_MESSAGE", "KEY_CONFLICT_MESSAGE", "KEY_LOCATION", "KEY_SEARCH_WINDOW_DAYS", "KEY_SEARCH_WINDOW", "KEY_SEARCH_DATE", "KEY_SEARCH_TIME", "KEY_FLOW_NAME", "KEY_USER_ALERT", "KEY_MOD_TYPE", "KEY_PAGE_VARIANT", "KEY_S_LIST1", "KEY_S_LIST2", "KEY_VIEW_TYPE", "KEY_GENIEPLUS_BANNER_MESSAGE", "KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE", "KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE", "KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE", "KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE", "KEY_GENIEPLUS_BANNER_FLEX_ELIGIBILITY_WINDOW_TIME", "KEY_GENIEPLUS_BANNER_FLEX_ELIGIBILITY_WINDOW_TIME_STATUS", "KEY_LIGHTNING_LANE_BANNER_DISPLAY_STATE", "KEY_PREMIER_PASS_BANNER_DISPLAY_STATE", "VALUE_ORION_LINK_CATEGORY", "VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE", "VALUE_RESERVE_PRODUCT_CODE", "VALUE_ORION_PRODUCT_CATEGORY", "VALUE_STORE", "VALUE_STORE_EXPERIENCE", "VALUE_BOOKING_WINDOW", "VALUE_ONBOARDING_STATUS_COMPLETE", "VALUE_ONBOARDING_STATUS_NOT_COMPLETE", "VALUE_ERROR", "VALUE_GENIE_EXPEDITED_ACCESS", "VALUE_GENIE_PLUS", "VALUE_TIP_BOARD", "VALUE_GENIE_TIP_BOARD", "VALUE_GENIE_PLUS_PURCHASE_LINK_CATEGORY", "VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME", "VALUE_GENIE_PLUS_PURCHASE_PRODUCT_CATEGORY", "VALUE_ON_BOARDED", "VALUE_NOT_ON_BOARDED", "VALUE_EA_FLOW_NAME", "VALUE_DAY_VIEW_LINK_CATEGORY", "VALUE_FAVORED_UNAVAIL", "VALUE_DISNEY_GENIEPLUSS", "VALUE_BOOK_OTHER_SELECTION", "VALUE_SOLD_OUT", "VALUE_BANNER_RESERVE", "VALUE_PREMIER_BANNER", "VALUE_BANNER_PURCHASE", "VALUE_BANNER_EXPAND_PURCHASE", "VALUE_BANNER", "VALUE_BANNER_LL_BOOKED", "ACTION_USER_ALERT", "ACTION_TIP_BOARD_USER_ALERT", "ACTION_CLOSE", "ACTION_BACK", "ACTION_WDW_BOOKED_BANNER_CLICK", "ACTION_DLR_BOOKED_BANNER_CLICK", "getValuePartyEligibility", "eligibilityNum", "", "ineligibilityNum", "ineligibilityReason", "getMaxPartySizeAlertMessage", "partySize", "getMaxPartySizeAlertTitle", "EVENT_140_ACCOUNT_HOLDER_INCLUDED", "Flows", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCommonAnalyticsConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCommonAnalyticsConstants.kt\ncom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalyticsConstants\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class OrionCommonAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_BACK = "Back";

    @NotNull
    public static final String ACTION_CLOSE = "Close";

    @NotNull
    public static final String ACTION_DLR_BOOKED_BANNER_CLICK = "dlr_experience_tipboard_experiences_banner_click";

    @NotNull
    public static final String ACTION_TIP_BOARD_USER_ALERT = "TipBoard_User Alert";

    @NotNull
    public static final String ACTION_USER_ALERT = "User Alert";

    @NotNull
    public static final String ACTION_WDW_BOOKED_BANNER_CLICK = "wdw_experience_tipboard_experiences_banner_click";

    @NotNull
    public static final String EVENT_140_ACCOUNT_HOLDER_INCLUDED = "event140";

    @NotNull
    public static final OrionCommonAnalyticsConstants INSTANCE = new OrionCommonAnalyticsConstants();

    @NotNull
    public static final String KEY_ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String KEY_ALERT_TITLE = "alert.title";

    @NotNull
    public static final String KEY_BOOKING_DATE = "booking.date";

    @NotNull
    public static final String KEY_BOOKING_TIME = "booking.time";

    @NotNull
    public static final String KEY_BOOKING_WINDOW = "booking.window";

    @NotNull
    public static final String KEY_CHANGE_DETAILS = "change.detail";

    @NotNull
    public static final String KEY_CONFLICT_MESSAGE = "conflict.message";

    @NotNull
    public static final String KEY_EVENTS = "&&events";

    @NotNull
    public static final String KEY_FLOW_NAME = "flow.name";

    @NotNull
    public static final String KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE = "bannerCTADisplayState";

    @NotNull
    public static final String KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE = "bannerBookingSelectionDisplayState";

    @NotNull
    public static final String KEY_GENIEPLUS_BANNER_FLEX_ELIGIBILITY_WINDOW_TIME = "flexeligibilitywindow.time";

    @NotNull
    public static final String KEY_GENIEPLUS_BANNER_FLEX_ELIGIBILITY_WINDOW_TIME_STATUS = "flexeligibilitywindow.timestatus";

    @NotNull
    public static final String KEY_GENIEPLUS_BANNER_MESSAGE = "banner.message";

    @NotNull
    public static final String KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE = "bannerNotPurchasedDisplayState";

    @NotNull
    public static final String KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE = "purchasedFooterDisplayState";

    @NotNull
    public static final String KEY_LIGHTNING_LANE_BANNER_DISPLAY_STATE = "LightningLaneBannerDisplay";

    @NotNull
    public static final String KEY_LINK_CATEGORY = "link.category";

    @NotNull
    public static final String KEY_LOCATION = "location";

    @NotNull
    public static final String KEY_MOD_TYPE = "mod.type";

    @NotNull
    public static final String KEY_ONE_SOURCE_ID = "onesourceid";

    @NotNull
    public static final String KEY_PAGE_DETAIL_NAME = "page.detailname";

    @NotNull
    public static final String KEY_PAGE_VARIANT = "page.variant";

    @NotNull
    public static final String KEY_PARK_NAME = "fastpass.park";

    @NotNull
    public static final String KEY_PARTY_ELIGIBILITY = "party.eligibility";

    @NotNull
    public static final String KEY_PARTY_SIZE = "party.size";

    @NotNull
    public static final String KEY_PREMIER_PASS_BANNER_DISPLAY_STATE = "PremierPassBannerDisplay";

    @NotNull
    public static final String KEY_PRODUCTS = "&&products";

    @NotNull
    public static final String KEY_SEARCH_DATE = "search.date";

    @NotNull
    public static final String KEY_SEARCH_PARTY_SIZE = "search.partysize";

    @NotNull
    public static final String KEY_SEARCH_TIME = "search.time";

    @NotNull
    public static final String KEY_SEARCH_WINDOW = "search.window";

    @NotNull
    public static final String KEY_SEARCH_WINDOW_DAYS = "search.windowdays";

    @NotNull
    public static final String KEY_STATUS = "status";

    @NotNull
    public static final String KEY_STORE = "store";

    @NotNull
    public static final String KEY_S_LIST1 = "s.list1";

    @NotNull
    public static final String KEY_S_LIST2 = "s.list2";

    @NotNull
    public static final String KEY_TOTAL_PARTY_SIZE = "total.partysize";

    @NotNull
    public static final String KEY_USER_ALERT = "user.alert";

    @NotNull
    public static final String KEY_VIEW_TYPE = "view.type";

    @NotNull
    public static final String VALUE_BANNER = "Banner";

    @NotNull
    public static final String VALUE_BANNER_EXPAND_PURCHASE = "ReserveBanner:Purchase";

    @NotNull
    public static final String VALUE_BANNER_LL_BOOKED = "LLBanner:Booked";

    @NotNull
    public static final String VALUE_BANNER_PURCHASE = "Banner:Purchase";

    @NotNull
    public static final String VALUE_BANNER_RESERVE = "Banner:Reserve";

    @NotNull
    public static final String VALUE_BOOKING_WINDOW = "0";

    @NotNull
    public static final String VALUE_BOOK_OTHER_SELECTION = "Book another selection";

    @NotNull
    public static final String VALUE_DAY_VIEW_LINK_CATEGORY = "MyDay";

    @NotNull
    public static final String VALUE_DISNEY_GENIEPLUSS = "Disney GeniePlus";

    @NotNull
    public static final String VALUE_EA_FLOW_NAME = "Genie_Expedited_Access";

    @NotNull
    public static final String VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE = "entitlementpurchase";

    @NotNull
    public static final String VALUE_ERROR = "Error";

    @NotNull
    public static final String VALUE_FAVORED_UNAVAIL = "FAVORED_UNAVAIL";

    @NotNull
    public static final String VALUE_GENIE_EXPEDITED_ACCESS = "Genie_Expedited_Access";

    @NotNull
    public static final String VALUE_GENIE_PLUS = "GeniePlus";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME = "Genie_Plus_Purchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_LINK_CATEGORY = "GeniePlusPurchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_PRODUCT_CATEGORY = "gplus";

    @NotNull
    public static final String VALUE_GENIE_TIP_BOARD = "Genie_TipBoard";

    @NotNull
    public static final String VALUE_NOT_ON_BOARDED = "NotOnboarded";

    @NotNull
    public static final String VALUE_ONBOARDING_STATUS_COMPLETE = "Onboarding_Complete";

    @NotNull
    public static final String VALUE_ONBOARDING_STATUS_NOT_COMPLETE = "Onboarding_NotComplete";

    @NotNull
    public static final String VALUE_ON_BOARDED = "Onboarded";

    @NotNull
    public static final String VALUE_ORION_LINK_CATEGORY = "ExpeditedAccess";

    @NotNull
    public static final String VALUE_ORION_PRODUCT_CATEGORY = "EA";

    @NotNull
    public static final String VALUE_PREMIER_BANNER = "PermierBanner:Booked";

    @NotNull
    public static final String VALUE_RESERVE_PRODUCT_CODE = "reserve";

    @NotNull
    public static final String VALUE_SOLD_OUT = "SoldOut";

    @NotNull
    public static final String VALUE_STORE = "gexp";

    @NotNull
    public static final String VALUE_STORE_EXPERIENCE = "Experience";

    @NotNull
    public static final String VALUE_TIP_BOARD = "TipBoard";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalyticsConstants$Flows;", "", "<init>", "()V", "VALUE_EA_FLOW_NAME", "", "VALUE_GENIE_PLUS_RESERVATION_FLOW_NAME", "VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Flows {
        public static final int $stable = 0;

        @NotNull
        public static final Flows INSTANCE = new Flows();

        @NotNull
        public static final String VALUE_EA_FLOW_NAME = "Genie_Expedited_Access";

        @NotNull
        public static final String VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME = "Genie_Plus_Purchase";

        @NotNull
        public static final String VALUE_GENIE_PLUS_RESERVATION_FLOW_NAME = "Genie_Plus_Reservation";

        private Flows() {
        }
    }

    private OrionCommonAnalyticsConstants() {
    }

    public static /* synthetic */ String getValuePartyEligibility$default(OrionCommonAnalyticsConstants orionCommonAnalyticsConstants, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str = "";
        }
        return orionCommonAnalyticsConstants.getValuePartyEligibility(i, i2, str);
    }

    @NotNull
    public final String getMaxPartySizeAlertMessage(int partySize) {
        return "PARTY_LIMIT_REACHED:" + partySize;
    }

    @NotNull
    public final String getMaxPartySizeAlertTitle(int partySize) {
        return "Your party size is limited to " + partySize + " Guests";
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @NotNull
    public final String getValuePartyEligibility(int eligibilityNum, int ineligibilityNum, @NotNull String ineligibilityReason) {
        String str;
        Intrinsics.checkNotNullParameter(ineligibilityReason, "ineligibilityReason");
        if (ineligibilityReason.length() <= 0) {
            ineligibilityReason = null;
        }
        if (ineligibilityReason != null) {
            str = "," + ineligibilityReason;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return "Eligible:" + eligibilityNum + ",Ineligible:" + ineligibilityNum + str;
    }
}
