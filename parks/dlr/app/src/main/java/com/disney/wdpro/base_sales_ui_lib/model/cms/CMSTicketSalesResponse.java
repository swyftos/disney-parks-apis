package com.disney.wdpro.base_sales_ui_lib.model.cms;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class CMSTicketSalesResponse {
    private static final String DLR_BUTTON_TEXT = "button.text";
    private static final String DLR_CMS_BLOCKOUT_NOTIFICATION_RESOURCES_PREFIX = "dlr.site.cmsResourceBundle.ticket-sales.config.blockoutNotification.";
    private static final String DLR_CMS_KEY_LEARN_MORE_ONE_DAY_TICKET_MOBILE = "learnMore.oneDayTickets.mobile";
    private static final String DLR_CMS_TICKETS_RESOURCES_PREFIX = "dlr.site.cmsResourceBundle.tickets.";
    private static final String DLR_CONTENT_MOBILE = "missingTieredData.content.mobile";
    private static final String DLR_DESCRIPTION = "description";
    private static final String DLR_DISCLAIMER_TIER_LEGEND_MOBILE = "disclaimer.tierLegend.mobile";
    private static final String DLR_TIER_HIGH_VALIDITY_DETAIL_MOBILE = "tier-high.validityDetail.mobile";
    private static final String DLR_TIER_LOW_VALIDITY_DETAIL_MOBILE = "tier-low.validityDetail.mobile";
    private static final String DLR_TITLE = "title";
    private static final String DLR_TITLE_MOBILE = "missingTieredData.title.mobile";
    private static final String DLR_URL = "url";
    private static final String DLR_VALIDITY_DETAIL_MOBILE = "validityTitle.mobile";
    private static final String PEP_TIERED_CALENDAR_DRAWER_PREFIX = "pepTieredCalendar.drawer.";
    private static final String PEP_TIERED_CALENDAR_SEASONAL_PREFIX = "pepTieredCalendar.seasonal.";

    @SerializedName("dlr.site.cmsResourceBundle.tickets.learnMore.oneDayTickets.mobile")
    private p<String> learnMoreOneDayTicketsMobile = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.tickets.pepTieredCalendar.seasonal.missingTieredData.title.mobile")
    private p<String> pepTieredCalendarSeasonalTitleMobile = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.tickets.pepTieredCalendar.seasonal.missingTieredData.content.mobile")
    private p<String> pepTieredCalendarSeasonalContentMobile = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.tickets.pepTieredCalendar.drawer.validityTitle.mobile")
    private p<String> validityTitleMobile = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.tickets.pepTieredCalendar.drawer.tier-low.validityDetail.mobile")
    private p<String> tierLowValidityDetailMobile = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.tickets.pepTieredCalendar.drawer.tier-high.validityDetail.mobile")
    private p<String> tierHighValidityDetailMobile = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.tickets.disclaimer.tierLegend.mobile")
    private p<String> disclaimerTierLegendMobile = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticket-sales.config.blockoutNotification.title")
    private p<String> blockoutNotificationTitle = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticket-sales.config.blockoutNotification.description")
    private p<String> blockoutNotificationDescription = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticket-sales.config.blockoutNotification.button.text")
    private p<String> blockoutNotificationButtonText = p.a();

    @SerializedName("dlr.site.cmsResourceBundle.ticket-sales.config.blockoutNotification.url")
    private p<String> blockoutNotificationUrl = p.a();

    public p<String> getBlockoutNotificationButtonText() {
        return this.blockoutNotificationButtonText;
    }

    public p<String> getBlockoutNotificationDescription() {
        return this.blockoutNotificationDescription;
    }

    public p<String> getBlockoutNotificationTitle() {
        return this.blockoutNotificationTitle;
    }

    public p<String> getBlockoutNotificationUrl() {
        return this.blockoutNotificationUrl;
    }

    public p<String> getDisclaimerTierLegendMobile() {
        return this.disclaimerTierLegendMobile;
    }

    public p<String> getLearnMoreOneDayTicketsMobile() {
        return this.learnMoreOneDayTicketsMobile;
    }

    public p<String> getPepTieredCalendarSeasonalContentMobile() {
        return this.pepTieredCalendarSeasonalContentMobile;
    }

    public p<String> getPepTieredCalendarSeasonalTitleMobile() {
        return this.pepTieredCalendarSeasonalTitleMobile;
    }

    public p<String> getTierHighValidityDetailMobile() {
        return this.tierHighValidityDetailMobile;
    }

    public p<String> getTierLowValidityDetailMobile() {
        return this.tierLowValidityDetailMobile;
    }

    public p<String> getValidityTitleMobile() {
        return this.validityTitleMobile;
    }
}
