package com.disney.wdpro.commercecheckout.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.AnalyticsData;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.google.common.base.y;
import com.google.common.collect.q1;
import hy.c;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ConfirmationAnalyticsManager {
    private AnalyticsConfiguration analyticsConfiguration;
    private AnalyticsData analyticsData;
    private final k analyticsHelper;
    private final String callingPageName;
    private CheckoutBody checkoutBody;
    private final o crashHelper;
    private final String pageStem;
    private String paymentMethod;
    private f secretConfig;
    private x time;
    private String purchaseId = "";
    private String bookingId = "";
    private String visualId = "";
    private String monthlyPayment = "";

    public ConfirmationAnalyticsManager(k kVar, AnalyticsConfiguration analyticsConfiguration, String str, CheckoutBody checkoutBody, o oVar, x xVar, f fVar) {
        this.analyticsConfiguration = analyticsConfiguration;
        this.analyticsHelper = kVar;
        this.pageStem = analyticsConfiguration.getTrackStateStem() + (AnalyticsContextData.PHOTO_PASS_AR_PLUS_LINK_CATEGORY.equals(analyticsConfiguration.getLinkCategory()) ? TrackStates.PHOTOPASS_AR_PLUS_CHECKOUT_CONFIRMATION_STEM : TrackStates.COMMERCE_CHECKOUT_CONFIRMATION_STEM);
        this.callingPageName = str;
        this.checkoutBody = checkoutBody;
        this.crashHelper = oVar;
        this.time = xVar;
        this.secretConfig = fVar;
        if (checkoutBody instanceof AnalyticsData) {
            this.analyticsData = (AnalyticsData) checkoutBody;
            return;
        }
        throw new ClassCastException(CheckoutBody.class.getSimpleName() + " should implement " + AnalyticsData.class.getSimpleName());
    }

    private void appendEvarsToProductString(StringBuilder sb, String str, Date date) {
        sb.append(str.contains(AnalyticsContextData.PIPELINE_SYMBOL) ? AnalyticsContextData.PIPELINE_SYMBOL : AnalyticsContextData.DOUBLE_SEMICOLON_SYMBOL);
        sb.append("eVar15=" + this.purchaseId + AnalyticsContextData.PIPELINE_SYMBOL);
        sb.append("eVar16=" + this.analyticsData.getPartySize() + ":" + this.analyticsData.getPartyMakeup() + AnalyticsContextData.PIPELINE_SYMBOL);
        if (date != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("eVar17=");
            x xVar = this.time;
            sb2.append(xVar.f(xVar.j(xVar.i().getTimeInMillis()), date));
            sb2.append(AnalyticsContextData.PIPELINE_SYMBOL);
            sb.append(sb2.toString());
            sb.append("eVar18=" + simpleDateFormat.format(date) + AnalyticsContextData.PIPELINE_SYMBOL);
        }
        sb.append("eVar20=" + this.paymentMethod);
    }

    private Map<String, Object> buildNewRelicMap(Map.Entry<String, Object>[] entryArr, String str, String str2, String str3) {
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

    private Map<String, Object> buildSuccessPurchaseNewRelicMap(int i) {
        HashMap mapT = q1.t();
        mapT.put(DineCrashHelper.DINE_ERROR_ENVIRONMENT, this.secretConfig.getSelectedEnvironment());
        mapT.put("partySize", Integer.valueOf(i));
        mapT.put(c.VISUAL_ID, this.visualId);
        mapT.put("confirmationNumber", this.purchaseId);
        mapT.put("orderId", this.bookingId);
        mapT.put("paymentMethod", this.paymentMethod);
        return mapT;
    }

    private String getProductStringWithEvars(String str, Date date) {
        StringBuilder sb = new StringBuilder();
        if (str.contains(",")) {
            for (String str2 : str.split(",")) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
                appendEvarsToProductString(sb, str2, date);
            }
        } else {
            sb.append(str);
            appendEvarsToProductString(sb, str, date);
        }
        return sb.toString();
    }

    private void trackAction(String str) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        if (this.analyticsConfiguration.getLinkCategory().equals(AnalyticsContextData.FAST_PASS_LINK_CATEGORY) || this.analyticsConfiguration.getLinkCategory().equals(AnalyticsContextData.FAST_PASS_MOD_LINK_CATEGORY)) {
            iVar.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
        }
        this.analyticsHelper.b(str, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), null, str, null));
        }
    }

    public void setBookingOrderId(String str) {
        this.bookingId = str;
    }

    public void setMonthlyPayment(String str) {
        this.monthlyPayment = str;
    }

    public void setPaymentMethod(String str) {
        this.paymentMethod = str;
    }

    public void setPurchaseId(String str) {
        this.purchaseId = str;
    }

    public void setVisualId(String str) {
        this.visualId = str;
    }

    public void trackAddAnotherExperienceAction() {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
        this.analyticsHelper.b(TrackActions.ADD_ANOTHER_EXPERIENCE_ACTION, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), null, TrackActions.ADD_ANOTHER_EXPERIENCE_ACTION, null));
        }
    }

    public void trackExitCTAAction(String str) {
        i iVar = new i(false);
        if ("TktSales".equals(this.analyticsConfiguration.getLinkCategory())) {
            iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory() + AnalyticsContextData.PAGE_DETAIL_CONFIRMATION);
        } else {
            iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        }
        this.analyticsHelper.b(str, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), null, str, null));
        }
    }

    public void trackGuestListCollapsed() {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.d(AnalyticsContextData.getFastPassPartySize(this.analyticsData.getPartySize()));
        this.analyticsHelper.b(TrackActions.VIEW_FAST_PASS_COLLAPSE_ACTION, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), null, TrackActions.VIEW_FAST_PASS_COLLAPSE_ACTION, null));
        }
    }

    public void trackGuestListExpanded() {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.d(AnalyticsContextData.getFastPassPartySize(this.analyticsData.getPartySize()));
        this.analyticsHelper.b(TrackActions.VIEW_FAST_PASS_EXPAND_ACTION, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), null, TrackActions.VIEW_FAST_PASS_EXPAND_ACTION, null));
        }
    }

    public void trackSeeImportantDetailsAction() {
        trackAction("ImportantDetails");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x015c  */
    public void trackState(String str) {
        String str2;
        AnalyticsData analyticsData = this.analyticsData;
        if (analyticsData == null || this.paymentMethod == null || this.purchaseId == null) {
            return;
        }
        boolean z = analyticsData.getAnalyticsExtras().get("mod.type") != null;
        i iVar = new i(false);
        TicketOrderItemListProvider ticketOrderItemListProvider = this.checkoutBody;
        iVar.d(AnalyticsContextData.getProductString(getProductStringWithEvars(this.analyticsData.getProductString(), (!(ticketOrderItemListProvider instanceof TicketOrderItemListProvider) || d.a(ticketOrderItemListProvider.getTicketOrderItemList())) ? null : ((TicketOrderItem) this.checkoutBody.getTicketOrderItemList().get(0)).getValidityStartDate())));
        iVar.d(AnalyticsContextData.getPartySize(this.analyticsData.getPartySize()));
        iVar.d(AnalyticsContextData.getPartyMakeup(this.analyticsData.getPartyMakeup()));
        iVar.d(AnalyticsContextData.getPaymentMethod(this.paymentMethod));
        iVar.d(AnalyticsContextData.getBookingOrderId(this.bookingId));
        if (!z) {
            iVar.d(AnalyticsContextData.getPurchaseId(this.purchaseId));
            iVar.d(AnalyticsContextData.LINK_M_PURCHASE);
        }
        iVar.d(AnalyticsContextData.getTicketDays(this.analyticsData.getTicketDays()));
        iVar.d(AnalyticsContextData.getVisualId(this.visualId));
        iVar.d(AnalyticsContextData.getAffiliation(StringUtils.join(StringUtils.COMMA_SPACE_DELIMITER, this.analyticsData.getTicketOrderItemAffiliations())));
        if (!y.b(str)) {
            iVar.c(AnalyticsContextData.RESIDENT_VALIDATION, str);
        }
        i analyticsExtras = AnalyticsContextData.formatAnalyticsExtras(this.analyticsData.getAnalyticsExtras(), iVar);
        String linkCategory = this.analyticsConfiguration.getLinkCategory();
        switch (linkCategory.hashCode()) {
            case -2090248078:
                linkCategory.equals(AnalyticsContextData.LINK_CATEGORY);
                analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                str2 = null;
                break;
            case -1287936946:
                if (!linkCategory.equals(AnalyticsContextData.PHOTO_PASS_AR_PLUS_LINK_CATEGORY)) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "DisneyMemoryOrderSuccess";
                }
                break;
            case -1072401335:
                if (!linkCategory.equals("APRenewal")) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "APRenewalsOrderSuccess";
                }
                break;
            case -71821795:
                if (!linkCategory.equals("APSales")) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "APSalesOrderSuccess";
                }
                break;
            case 656772373:
                if (linkCategory.equals(AnalyticsContextData.FAST_PASS_MOD_LINK_CATEGORY)) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
                    analyticsExtras.d(AnalyticsContextData.getFastPassWindow(this.analyticsData.getTicketDays()));
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                }
                str2 = null;
                break;
            case 1155845443:
                if (!linkCategory.equals(AnalyticsContextData.PHOTO_PASS_LINK_CATEGORY)) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "PhotoPassOrderSuccess";
                }
                break;
            case 1898931949:
                if (!linkCategory.equals("APUpgrade")) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "APUpgradesOrderSuccess";
                }
                break;
            case 1962692382:
                if (linkCategory.equals(AnalyticsContextData.FAST_PASS_LINK_CATEGORY)) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
                    analyticsExtras.d(AnalyticsContextData.getFastPassWindow(this.analyticsData.getTicketDays()));
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                }
                str2 = null;
                break;
            default:
                analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                str2 = null;
                break;
        }
        this.analyticsHelper.d(this.pageStem, this.callingPageName, analyticsExtras.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(analyticsExtras.e(), this.callingPageName, null, this.pageStem));
        }
        this.crashHelper.recordCustomEvent("Mobile_NativeCheckoutPurchases", str2, buildSuccessPurchaseNewRelicMap(this.analyticsData.getPartySize()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x011e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0165  */
    public void trackStateForTimedTrackedAction(String str) {
        String str2;
        if (this.analyticsData == null || this.paymentMethod == null || this.purchaseId == null) {
            return;
        }
        i iVar = new i(false);
        TicketOrderItemListProvider ticketOrderItemListProvider = this.checkoutBody;
        iVar.d(AnalyticsContextData.getProductString(getProductStringWithEvars(this.analyticsData.getProductString(), (!(ticketOrderItemListProvider instanceof TicketOrderItemListProvider) || d.a(ticketOrderItemListProvider.getTicketOrderItemList())) ? null : ((TicketOrderItem) this.checkoutBody.getTicketOrderItemList().get(0)).getValidityStartDate())));
        iVar.d(AnalyticsContextData.getBookingPartySize(this.analyticsData.getPartySize()));
        iVar.d(AnalyticsContextData.getPartyMakeup(this.analyticsData.getPartyMakeup()));
        iVar.d(AnalyticsContextData.getPaymentMethod(this.paymentMethod));
        iVar.d(AnalyticsContextData.getPurchaseId(this.bookingId));
        iVar.d(AnalyticsContextData.getAPConfirmation(this.purchaseId));
        iVar.d(AnalyticsContextData.getTicketDays(this.analyticsData.getTicketDays()));
        iVar.d(AnalyticsContextData.getVisualId(this.visualId));
        iVar.d(AnalyticsContextData.LINK_M_PURCHASE);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        iVar.d(AnalyticsContextData.getAffiliation(StringUtils.join(StringUtils.COMMA_SPACE_DELIMITER, this.analyticsData.getTicketOrderItemAffiliations())));
        if (!y.b(this.monthlyPayment)) {
            iVar.d(AnalyticsContextData.getSList1(this.monthlyPayment));
        }
        if (!y.b(str)) {
            iVar.c(AnalyticsContextData.RESIDENT_VALIDATION, str);
        }
        i analyticsExtras = AnalyticsContextData.formatAnalyticsExtras(this.analyticsData.getAnalyticsExtras(), iVar);
        String linkCategory = this.analyticsConfiguration.getLinkCategory();
        switch (linkCategory.hashCode()) {
            case -2090248078:
                linkCategory.equals(AnalyticsContextData.LINK_CATEGORY);
                analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                str2 = null;
                break;
            case -1287936946:
                if (!linkCategory.equals(AnalyticsContextData.PHOTO_PASS_AR_PLUS_LINK_CATEGORY)) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "DisneyMemoryOrderSuccess";
                }
                break;
            case -1072401335:
                if (!linkCategory.equals("APRenewal")) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "APRenewalsOrderSuccess";
                }
                break;
            case -71821795:
                if (!linkCategory.equals("APSales")) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "APSalesOrderSuccess";
                }
                break;
            case 656772373:
                if (linkCategory.equals(AnalyticsContextData.FAST_PASS_MOD_LINK_CATEGORY)) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
                    analyticsExtras.d(AnalyticsContextData.getFastPassWindow(this.analyticsData.getTicketDays()));
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                }
                str2 = null;
                break;
            case 1155845443:
                if (!linkCategory.equals(AnalyticsContextData.PHOTO_PASS_LINK_CATEGORY)) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "PhotoPassOrderSuccess";
                }
                break;
            case 1898931949:
                if (!linkCategory.equals("APUpgrade")) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = null;
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                    str2 = "APUpgradesOrderSuccess";
                }
                break;
            case 1962692382:
                if (linkCategory.equals(AnalyticsContextData.FAST_PASS_LINK_CATEGORY)) {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_FAST_PASS);
                    analyticsExtras.d(AnalyticsContextData.getFastPassWindow(this.analyticsData.getTicketDays()));
                } else {
                    analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                }
                str2 = null;
                break;
            default:
                analyticsExtras.d(AnalyticsContextData.LINK_STORE_CONSUMER);
                str2 = null;
                break;
        }
        this.analyticsHelper.d(this.pageStem, this.callingPageName, analyticsExtras.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(analyticsExtras.e(), this.callingPageName, null, this.pageStem));
        }
        this.crashHelper.recordCustomEvent("Mobile_NativeCheckoutPurchases", str2, buildSuccessPurchaseNewRelicMap(this.analyticsData.getPartySize()));
    }

    public void trackViewMyPlansAction() {
        trackAction(TrackActions.VIEW_MY_PLANS_ACTION);
    }
}
