package com.disney.wdpro.secommerce.analytics.manager;

import android.text.TextUtils;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.secommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.secommerce.analytics.TrackActions;
import com.disney.wdpro.secommerce.analytics.TrackStates;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SpecialEventsConfigurationAnalyticsManager extends SpecialEventsBaseAnalyticsManager {
    private static final String TAG = "SpecialEventsConfigurationAnalyticsManager";

    public SpecialEventsConfigurationAnalyticsManager(k kVar) {
        super(kVar, TrackStates.SPECIAL_EVENTS_CONFIGURE_STEM, TAG);
    }

    public void trackContinueAction(String str, String str2, int i, int i2) {
        this.analyticsHelper.b(TrackActions.CONTINUE_ACTION, new i(false).d(AnalyticsContextData.LINK_CATEGORY_CONTINUE).d(AnalyticsContextData.getLinkCategoryConfigureTicket(str)).d(AnalyticsContextData.getCalendarDateEntry(str2)).d(AnalyticsContextData.getCalendarWindowEntry(i)).d(AnalyticsContextData.getPartySize(i2)).f());
    }

    public void trackLearnMoreAction(String str) {
        this.analyticsHelper.b("LearnMore", new i(false).d(AnalyticsContextData.LINK_CATEGORY_LEARN_MORE).d(AnalyticsContextData.getLinkCategoryConfigureTicket(str)).f());
    }

    public void trackSeeAdditionalPricingAction(String str) {
        this.analyticsHelper.b(TrackActions.SEE_ADDITIONAL_PRICES_ACTION, new i(false).d(AnalyticsContextData.LINK_CATEGORY_SEE_PRICES).d(AnalyticsContextData.getLinkCategoryConfigureTicket(str)).f());
    }

    public void trackSeeImportantDetailsAction(String str) {
        this.analyticsHelper.b(TrackActions.SEE_IMPORTANT_DETAILS_ACTION, new i(false).d(AnalyticsContextData.LINK_CATEGORY_SEE_IMPORTANT_DETAILS).d(AnalyticsContextData.getLinkCategoryConfigureTicket(str)).f());
    }

    public void trackStateLanding(List<String> list, String str, boolean z) {
        i iVarD = new i(false).d(AnalyticsContextData.getAffiliations(TextUtils.join(",", list))).d(AnalyticsContextData.getProductString(buildProductStringBasic())).d(AnalyticsContextData.getDetailPageName(str));
        if (z) {
            iVarD.b(AnalyticsContextData.ANALYTICS_CHAT_OPTION, 1);
        }
        this.analyticsHelper.d(getPageStem(), getCallingPageName(), iVarD.f());
    }
}
