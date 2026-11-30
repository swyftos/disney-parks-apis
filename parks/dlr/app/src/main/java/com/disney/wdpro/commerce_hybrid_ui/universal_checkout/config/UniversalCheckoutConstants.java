package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commons.deeplink.l0;
import com.disney.wdpro.commons.deeplink.q;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b=\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConstants;", "", "<init>", "()V", "CHECKOUT_LANDING_PAGE_ENTRYPOINT", "", "DVIC_LANDING_PAGE_ENTRYPOINT", "CHASE_LANDING_PAGE_ENTRYPOINT", "GUEST_AUTH_REFRESH_TOKEN_TYPE", "GUEST_AUTH_TOKEN_TYPE", "USER_AUTHENTICATION_ERROR_MESSAGE", "DINING_PLANS_LINK", "MY_PLANS_LINK", "DLR_MY_PLANS_DEEP_LINK", "getDLR_MY_PLANS_DEEP_LINK", "()Ljava/lang/String;", "MDX_MY_PLANS_DEEP_LINK", "getMDX_MY_PLANS_DEEP_LINK", "SECURE_CHECKOUT", "CHECKOUT_BOOKING", "DOMAIN_OVERRIDE_URL", "EMBEDDED_CHECKOUT_BOOKING_URL", "ERROR_CODE_PARAM", "ERROR_CODE_UNDERAGE", "TICKETS_AND_PASSES_LINK", "PHOTOPASS_LIST_LINK", "DLR_TICKETS_AND_PASSES_DEEP_LINK", "getDLR_TICKETS_AND_PASSES_DEEP_LINK", "MDX_TICKETS_AND_PASSES_DEEP_LINK", "getMDX_TICKETS_AND_PASSES_DEEP_LINK", "VISA_CARD_PATH", "CHASE_GATEWAY_PATH", "CHASE_CONFIRM_URL", "CHASE_APPLY_LANDING_URL", "CHASE_CIGSERVICES", "CHASE_SESSION_MANAGEMENT_ACTION", "CHASE_ERROR_URL", "CHASE_PREFILL_URL", "SITE_ID_PARAM", "VALID_CHASE_URLS", "TICKET_SALES_URL", "ADMISSION_TICKETS", "MODS_URL", "DFM_URL", "AP_SALES_URL", "PASSES_BLOCKOUT_DATES", "MY_HOTEL_RESERVATION_URL", "ENTRY_RESERVATION_URL", "ENCHANTING_EXTRAS_COLLECTION", "DINE_RES", "MODS_HUB_URL", "TIME_MACHINE_FORMAT", "USE_ORION_HELP_PHONE_NUMBER", "ANALYTICS_MOBILE_UNIFIED_CHECKOUT_EVENT", "ANALYTICS_CONTENT_BUNDLING", "ANALYTICS_ENVIRONMENT", "ANALYTICS_NEW_VERSION", "ANALYTICS_OLD_VERSION", "ANALYTICS_BUNDLE_SYNC_STATUS", "ANALYTICS_FAILURE_REASON", "LATEST", "STAGE", "PRODUCTION", "BUNDLE_SYNC_STATUS_UPDATED", "BUNDLE_SYNC_STATUS_FAILED", "BUNDLE_SYNC_STATUS_NO_CHANGE", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutConstants {

    @NotNull
    public static final String ADMISSION_TICKETS = "admission/tickets";

    @NotNull
    public static final String ANALYTICS_BUNDLE_SYNC_STATUS = "bundleSyncStatus";

    @NotNull
    public static final String ANALYTICS_CONTENT_BUNDLING = "ContentBundling";

    @NotNull
    public static final String ANALYTICS_ENVIRONMENT = "environment";

    @NotNull
    public static final String ANALYTICS_FAILURE_REASON = "failureReason";

    @NotNull
    public static final String ANALYTICS_MOBILE_UNIFIED_CHECKOUT_EVENT = "Mobile_UnifiedCheckout";

    @NotNull
    public static final String ANALYTICS_NEW_VERSION = "newVersion";

    @NotNull
    public static final String ANALYTICS_OLD_VERSION = "oldVersion";

    @NotNull
    public static final String AP_SALES_URL = "/passes";

    @NotNull
    public static final String BUNDLE_SYNC_STATUS_FAILED = "failed";

    @NotNull
    public static final String BUNDLE_SYNC_STATUS_NO_CHANGE = "no change";

    @NotNull
    public static final String BUNDLE_SYNC_STATUS_UPDATED = "updated";

    @NotNull
    public static final String CHASE_APPLY_LANDING_URL = "chase.com/FlexAppWeb/samlLanding";

    @NotNull
    public static final String CHASE_CIGSERVICES = "chase.com/cigservices/disney";

    @NotNull
    public static final String CHASE_CONFIRM_URL = "chase.com/FlexAppWeb/verifyApp";

    @NotNull
    public static final String CHASE_ERROR_URL = "chase.com/FlexAppWeb/error";

    @NotNull
    public static final String CHASE_GATEWAY_PATH = "chase-gateway";

    @NotNull
    public static final String CHASE_LANDING_PAGE_ENTRYPOINT = "chase-landing-page";

    @NotNull
    public static final String CHASE_PREFILL_URL = "chase.com/web/oao/application/card";

    @NotNull
    public static final String CHASE_SESSION_MANAGEMENT_ACTION = "chase.com/FlexAppWeb/SessionManagementAction";

    @NotNull
    public static final String CHECKOUT_BOOKING = "checkout-booking";

    @NotNull
    public static final String CHECKOUT_LANDING_PAGE_ENTRYPOINT = "checkout-landing-page";

    @NotNull
    public static final String DFM_URL = "down-for-maintenance";

    @NotNull
    public static final String DINE_RES = "dine-res";

    @NotNull
    public static final String DINING_PLANS_LINK = "/dining/plans";

    @NotNull
    private static final String DLR_MY_PLANS_DEEP_LINK;

    @NotNull
    private static final String DLR_TICKETS_AND_PASSES_DEEP_LINK;

    @NotNull
    public static final String DOMAIN_OVERRIDE_URL = "https://embedded.disney.go.com";

    @NotNull
    public static final String DVIC_LANDING_PAGE_ENTRYPOINT = "dvic-landing-page";

    @NotNull
    public static final String EMBEDDED_CHECKOUT_BOOKING_URL = "https://embedded.disney.go.com/checkout-booking";

    @NotNull
    public static final String ENCHANTING_EXTRAS_COLLECTION = "enchanting-extras-collection";

    @NotNull
    public static final String ENTRY_RESERVATION_URL = "/entry-reservation";

    @NotNull
    public static final String ERROR_CODE_PARAM = "error_code=";

    @NotNull
    public static final String ERROR_CODE_UNDERAGE = "129";

    @NotNull
    public static final String GUEST_AUTH_REFRESH_TOKEN_TYPE = "com.disney.android.guest.refresh";

    @NotNull
    public static final String GUEST_AUTH_TOKEN_TYPE = "com.disney.android.guest";

    @NotNull
    public static final UniversalCheckoutConstants INSTANCE = new UniversalCheckoutConstants();

    @NotNull
    public static final String LATEST = "latest";

    @NotNull
    private static final String MDX_MY_PLANS_DEEP_LINK;

    @NotNull
    private static final String MDX_TICKETS_AND_PASSES_DEEP_LINK;

    @NotNull
    public static final String MODS_HUB_URL = "mods-start-over";

    @NotNull
    public static final String MODS_URL = "trip/my-vacation/modify-tickets/change-guests";

    @NotNull
    public static final String MY_HOTEL_RESERVATION_URL = "/my-hotel-reservation";

    @NotNull
    public static final String MY_PLANS_LINK = "/plan";

    @NotNull
    public static final String PASSES_BLOCKOUT_DATES = "/passes/blockout-dates";

    @NotNull
    public static final String PHOTOPASS_LIST_LINK = "tickets/photopass-list";

    @NotNull
    public static final String PRODUCTION = "production";

    @NotNull
    public static final String SECURE_CHECKOUT = "secure-checkout";

    @NotNull
    public static final String SITE_ID_PARAM = "SiteId=";

    @NotNull
    public static final String STAGE = "stage";

    @NotNull
    public static final String TICKETS_AND_PASSES_LINK = "tickets/my-ticket-list";

    @NotNull
    public static final String TICKET_SALES_URL = "admission/tickets/theme-parks";

    @NotNull
    public static final String TIME_MACHINE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    @NotNull
    public static final String USER_AUTHENTICATION_ERROR_MESSAGE = "There was an issue with authentication";

    @NotNull
    public static final String USE_ORION_HELP_PHONE_NUMBER = "ORION_HELP_PHONE";

    @NotNull
    public static final String VALID_CHASE_URLS = "chase-gateway|chase.com/FlexAppWeb/verifyApp|chase.com/FlexAppWeb/samlLanding|chase.com/cigservices/disney|visa-card|chase.com/FlexAppWeb/SessionManagementAction|chase.com/FlexAppWeb/error|chase.com/web/oao/application/card";

    @NotNull
    public static final String VISA_CARD_PATH = "visa-card";

    static {
        q qVar = q.MY_PLANS;
        DLR_MY_PLANS_DEEP_LINK = CommerceHybridConstants.DLR_DEEP_LINK_BASE_URL + qVar.getLink();
        MDX_MY_PLANS_DEEP_LINK = CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL + qVar.getLink();
        l0 l0Var = l0.MY_TICKETS;
        DLR_TICKETS_AND_PASSES_DEEP_LINK = CommerceHybridConstants.DLR_DEEP_LINK_BASE_URL + l0Var.getLink();
        MDX_TICKETS_AND_PASSES_DEEP_LINK = CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL + l0Var.getLink();
    }

    private UniversalCheckoutConstants() {
    }

    @NotNull
    public final String getDLR_MY_PLANS_DEEP_LINK() {
        return DLR_MY_PLANS_DEEP_LINK;
    }

    @NotNull
    public final String getDLR_TICKETS_AND_PASSES_DEEP_LINK() {
        return DLR_TICKETS_AND_PASSES_DEEP_LINK;
    }

    @NotNull
    public final String getMDX_MY_PLANS_DEEP_LINK() {
        return MDX_MY_PLANS_DEEP_LINK;
    }

    @NotNull
    public final String getMDX_TICKETS_AND_PASSES_DEEP_LINK() {
        return MDX_TICKETS_AND_PASSES_DEEP_LINK;
    }
}
